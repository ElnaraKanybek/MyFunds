package com.example.myfunds.Supabase

import io.github.jan.supabase.SupabaseClient
import com.example.myfunds.Data.Secrets
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage

/** The one Supabase client for the whole app. */
object SupabaseProvider {
    val client: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = Secrets.SUPABASE_URL,
            supabaseKey = Secrets.SUPABASE_KEY,
        ) {
            install(Auth)
            install(Postgrest)
            install(Storage)
        }
    }
}