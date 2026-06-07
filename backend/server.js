const express = require('express');
const sqlite3 = require('sqlite3').verbose();
const jwt = require('jsonwebtoken');
const bcrypt = require('bcryptjs');
const cors = require('cors');
const path = require('path');

const app = express();
const PORT = 3000;
const SECRET_KEY = "HEALHUB_SUPER_SECRET_KEY";

app.use(cors());
app.use(express.json());

// --- DATABASE INITIALIZATION ---
const db = new sqlite3.Database(path.join(__dirname, 'healhub.db'), (err) => {
    if (err) console.error('Database connection error:', err.message);
    else console.log('Connected to HealHub SQLite database.');
});

db.serialize(() => {
    // 1. Users Table
    db.run(`CREATE TABLE IF NOT EXISTS users (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        email TEXT UNIQUE,
        password TEXT,
        name TEXT,
        role TEXT, -- admin, doctor, hospital, patient
        phoneNumber TEXT,
        isActive INTEGER DEFAULT 1,
        lockReason TEXT
    )`);

    // 2. Patient Profiles
    db.run(`CREATE TABLE IF NOT EXISTS patient_profiles (
        userId INTEGER PRIMARY KEY,
        height TEXT,
        weight TEXT,
        bloodType TEXT,
        allergies TEXT,
        chronicDiseases TEXT,
        FOREIGN KEY(userId) REFERENCES users(id)
    )`);

    // 3. Hospitals Table
    db.run(`CREATE TABLE IF NOT EXISTS hospitals (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        userId INTEGER,
        name TEXT,
        address TEXT,
        taxId TEXT,
        rating REAL DEFAULT 5.0,
        FOREIGN KEY(userId) REFERENCES users(id)
    )`);

    // 4. Doctors Table
    db.run(`CREATE TABLE IF NOT EXISTS doctors (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        userId INTEGER,
        hospitalId INTEGER,
        name TEXT,
        specialty TEXT,
        bio TEXT,
        rating REAL DEFAULT 5.0,
        FOREIGN KEY(userId) REFERENCES users(id),
        FOREIGN KEY(hospitalId) REFERENCES hospitals(id)
    )`);

    // 5. Appointments Table
    db.run(`CREATE TABLE IF NOT EXISTS appointments (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        patientId INTEGER,
        doctorId INTEGER,
        hospitalId INTEGER,
        date TEXT,
        shift TEXT,
        status TEXT DEFAULT 'Pending', -- Pending, Confirmed, Done, Cancelled
        diagnosis TEXT,
        prescription TEXT,
        doctorNote TEXT,
        FOREIGN KEY(patientId) REFERENCES users(id),
        FOREIGN KEY(doctorId) REFERENCES doctors(id)
    )`);

    // 6. Categories (Specialties) Table
    db.run(`CREATE TABLE IF NOT EXISTS categories (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        name TEXT UNIQUE
    )`);

    // --- SEED DATA (Optional, for demo) ---
    db.get("SELECT count(*) as count FROM users", (err, row) => {
        if (row.count === 0) {
            const salt = bcrypt.genSaltSync(10);
            const hashedPass = bcrypt.hashSync('123', salt);

            // Admin
            db.run("INSERT INTO users (email, password, name, role) VALUES (?, ?, ?, ?)",
                ['admin@healhub.com', hashedPass, 'System Admin', 'admin']);

            // Hospital
            db.run("INSERT INTO users (email, password, name, role) VALUES (?, ?, ?, ?)",
                ['hospital@gmail.com', hashedPass, 'PK Đa khoa Quốc tế', 'hospital'], function() {
                    db.run("INSERT INTO hospitals (userId, name, address, taxId) VALUES (?, ?, ?, ?)",
                        [this.lastID, 'PK Đa khoa Quốc tế', '123 Quận 1, TP.HCM', '123456789']);
                });

            // Doctor
            db.run("INSERT INTO users (email, password, name, role) VALUES (?, ?, ?, ?)",
                ['doctor@gmail.com', hashedPass, 'BS. Nguyễn Văn B', 'doctor'], function() {
                    db.run("INSERT INTO doctors (userId, hospitalId, name, specialty, bio) VALUES (?, ?, ?, ?, ?)",
                        [this.lastID, 1, 'BS. Nguyễn Văn B', 'Nội tổng quát', '10 năm kinh nghiệm']);
                });

            // Patient
            db.run("INSERT INTO users (email, password, name, role) VALUES (?, ?, ?, ?)",
                ['patient@gmail.com', hashedPass, 'Nguyễn Văn A', 'patient'], function() {
                    db.run("INSERT INTO patient_profiles (userId, height, weight, bloodType) VALUES (?, ?, ?, ?)",
                        [this.lastID, '170', '65', 'O+']);
                });

            // Initial Categories
            ['Khoa Nội', 'Khoa Nhi', 'Khoa Sản', 'Khoa Ngoại', 'Răng Hàm Mặt'].forEach(cat => {
                db.run("INSERT INTO categories (name) VALUES (?)", [cat]);
            });
        }
    });
});

// --- API ENDPOINTS ---

// 1. AUTH
app.post('/api/auth/login', (req, res) => {
    const { emailOrPhone, password } = req.body;
    db.get("SELECT * FROM users WHERE email = ? OR phoneNumber = ?", [emailOrPhone, emailOrPhone], (err, user) => {
        if (err || !user) return res.status(401).json({ message: "Tài khoản không tồn tại" });
        if (user.isActive === 0) return res.status(403).json({ message: "Tài khoản bị khóa", reason: user.lockReason });

        const isMatch = bcrypt.compareSync(password, user.password);
        if (!isMatch) return res.status(401).json({ message: "Mật khẩu không chính xác" });

        const token = jwt.sign({ id: user.id, role: user.role }, SECRET_KEY, { expiresIn: '7d' });
        res.json({ token, user: { id: user.id, email: user.email, name: user.name, role: user.role } });
    });
});

app.post('/api/auth/signup', (req, res) => {
    const { email, password, name, role, phoneNumber } = req.body;
    const salt = bcrypt.genSaltSync(10);
    const hashedPass = bcrypt.hashSync(password, salt);

    db.run("INSERT INTO users (email, password, name, role, phoneNumber) VALUES (?, ?, ?, ?, ?)",
        [email, hashedPass, name, role || 'patient', phoneNumber], function(err) {
            if (err) return res.status(400).json({ message: "Email hoặc SĐT đã tồn tại" });
            const userId = this.lastID;

            // Create sub-profile based on role
            if (role === 'patient') db.run("INSERT INTO patient_profiles (userId) VALUES (?)", [userId]);

            res.json({ id: userId, email, name, role });
    });
});

// 2. PATIENT FEATURES
app.get('/api/patient/profile/:userId', (req, res) => {
    const query = `
        SELECT u.name, u.email, u.phoneNumber, p.*
        FROM users u
        LEFT JOIN patient_profiles p ON u.id = p.userId
        WHERE u.id = ?`;
    db.get(query, [req.params.userId], (err, row) => res.json(row));
});

app.put('/api/patient/profile/:userId', (req, res) => {
    const { height, weight, bloodType, allergies, chronicDiseases } = req.body;
    db.run(`UPDATE patient_profiles SET height=?, weight=?, bloodType=?, allergies=?, chronicDiseases=? WHERE userId=?`,
        [height, weight, bloodType, allergies, chronicDiseases, req.params.userId], (err) => {
            res.json({ message: "Cập nhật hồ sơ thành công" });
        });
});

app.get('/api/patient/hospitals', (req, res) => {
    db.all("SELECT * FROM hospitals", [], (err, rows) => res.json(rows));
});

app.get('/api/patient/doctors', (req, res) => {
    db.all("SELECT d.*, h.name as hospitalName FROM doctors d JOIN hospitals h ON d.hospitalId = h.id", [], (err, rows) => res.json(rows));
});

app.post('/api/patient/booking', (req, res) => {
    const { patientId, doctorId, hospitalId, date, shift } = req.body;
    db.run("INSERT INTO appointments (patientId, doctorId, hospitalId, date, shift) VALUES (?, ?, ?, ?, ?)",
        [patientId, doctorId, hospitalId, date, shift], (err) => {
            if (err) return res.status(500).json({ message: err.message });
            res.json({ message: "Đặt lịch thành công" });
        });
});

app.get('/api/patient/history/:patientId', (req, res) => {
    const query = `
        SELECT a.*, d.name as doctorName, h.name as hospitalName
        FROM appointments a
        JOIN doctors d ON a.doctorId = d.id
        JOIN hospitals h ON a.hospitalId = h.id
        WHERE a.patientId = ? ORDER BY a.id DESC`;
    db.all(query, [req.params.patientId], (err, rows) => res.json(rows));
});

// 3. DOCTOR FEATURES
app.get('/api/doctor/appointments/:doctorId', (req, res) => {
    const query = `
        SELECT a.*, u.name as patientName
        FROM appointments a
        JOIN users u ON a.patientId = u.id
        WHERE a.doctorId = (SELECT id FROM doctors WHERE userId = ?) AND a.status != 'Done'`;
    db.all(query, [req.params.doctorId], (err, rows) => res.json(rows));
});

app.put('/api/doctor/appointments/:id/result', (req, res) => {
    const { diagnosis, prescription, doctorNote } = req.body;
    db.run("UPDATE appointments SET diagnosis=?, prescription=?, doctorNote=?, status='Done' WHERE id=?",
        [diagnosis, prescription, doctorNote, req.params.id], (err) => res.json({ message: "Lưu kết quả khám thành công" }));
});

// 4. ADMIN FEATURES
app.get('/api/admin/users', (req, res) => {
    db.all("SELECT id, name, email, role, isActive, lockReason FROM users WHERE role != 'admin'", [], (err, rows) => res.json(rows));
});

app.put('/api/admin/users/:id/status', (req, res) => {
    const { isActive, lockReason } = req.body;
    db.run("UPDATE users SET isActive = ?, lockReason = ? WHERE id = ?", [isActive, lockReason, req.params.id], (err) => {
        res.json({ message: "Cập nhật trạng thái người dùng thành công" });
    });
});

app.get('/api/admin/categories', (req, res) => {
    db.all("SELECT * FROM categories", [], (err, rows) => res.json(rows));
});

app.post('/api/admin/categories', (req, res) => {
    db.run("INSERT INTO categories (name) VALUES (?)", [req.body.name], (err) => res.json({ message: "Thêm chuyên khoa thành công" }));
});

app.get('/api/admin/stats', (req, res) => {
    const stats = {};
    db.get("SELECT count(*) as count FROM users WHERE role='patient'", (err, row) => {
        stats.totalPatients = row.count;
        db.get("SELECT count(*) as count FROM hospitals", (err, row) => {
            stats.totalHospitals = row.count;
            db.get("SELECT count(*) as count FROM appointments", (err, row) => {
                stats.totalAppointments = row.count;
                res.json(stats);
            });
        });
    });
});

// 5. HOSPITAL FEATURES
app.get('/api/hospital/doctors/:userId', (req, res) => {
    const query = `SELECT * FROM doctors WHERE hospitalId = (SELECT id FROM hospitals WHERE userId = ?)`;
    db.all(query, [req.params.userId], (err, rows) => res.json(rows));
});

// --- START SERVER ---
app.listen(PORT, () => {
    console.log(`=========================================`);
    console.log(`HEALHUB BACKEND IS RUNNING ON PORT ${PORT}`);
    console.log(`API Base URL: http://localhost:${PORT}/api/`);
    console.log(`=========================================`);
});
