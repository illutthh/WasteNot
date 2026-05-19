package com.example.wastenot

import android.app.Application
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest


class LoginRegister : Application() {
    companion object {
        lateinit var supabase: SupabaseClient
    }

    override fun onCreate() {
        super.onCreate()

        // Inisialisasi Supabase
        supabase = createSupabaseClient(
            supabaseUrl = "https://oopsxjqgnutknckjblgo.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im9vcHN4anFnbnV0a25ja2pibGdvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzkxNTY3NTcsImV4cCI6MjA5NDczMjc1N30.VGLPEMP5vrOH3V6pdsXoIdt1_sbf09P6x1s12LihXHY"
        ) {
            install(Auth)
            install(Postgrest)
        }
    }
}