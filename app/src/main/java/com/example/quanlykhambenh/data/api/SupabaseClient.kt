package com.example.quanlykhambenh.data.api

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.ktor.client.engine.android.Android

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://gjxvvkakztqzvwjbqsmw.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImdqeHZ2a2FrenRxenZ3amJxc213Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3ODA1Nzk4NTYsImV4cCI6MjA5NjE1NTg1Nn0.FpsOtq7kuIFBjj7-Fd4tdLQzSwF6qDK6tnvodFTpdPk"
    ) {
        // Cấu hình engine mạng cho Android
        httpEngine = Android.create()

        install(Auth)
        install(Postgrest)
    }
}
