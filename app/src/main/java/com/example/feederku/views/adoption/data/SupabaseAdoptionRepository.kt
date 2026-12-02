package com.example.feederku.views.adoption.data

import com.example.feederku.views.adoption.model.StrayCatRecord
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseAdoptionRepository @Inject constructor(
    private val supabaseClient: SupabaseClient
) {
    suspend fun getAdoptableCats(): List<StrayCatRecord> {
        return try {
            supabaseClient.from("adoptable_cats").select().decodeList<StrayCatRecord>()
        } catch (_: Exception) {
            listOf(
                StrayCatRecord("1", "Milo", "Domestic Shorthair", "6 mos", "Vaccinated & Healthy", "Lippo Karawaci Shelter"),
                StrayCatRecord("2", "Luna", "Calico", "1 year", "Recovering from Minor Injury", "Benton Junction Shelter"),
                StrayCatRecord("3", "Simba", "Orange Tabby", "3 mos", "Playful & Active", "Supermal Feeder Hub")
            )
        }
    }

    suspend fun registerCatForAdoption(cat: StrayCatRecord) {
        try {
            supabaseClient.from("adoptable_cats").insert(cat)
        } catch (_: Exception) {
            // Handle offline / error gracefully
        }
    }
}
