package com.example.wastenot.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wastenot.LoginRegister
import com.example.wastenot.model.UserProfile
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class AuthViewModel : ViewModel() {
    private val client = LoginRegister.supabase

    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var isSuccess by mutableStateOf(false)
        private set
    var needsEmailConfirmation by mutableStateOf(false)
        private set
    var currentUserProfile by mutableStateOf<UserProfile?>(null)
        private set

    fun signUp(email: String, pass: String, confirmPass: String, nama: String, nim: String = "") {
        if (nama.isBlank() || email.isBlank() || pass.isBlank()) {
            errorMessage = "Semua kolom wajib diisi"
            return
        }
        if (pass != confirmPass) {
            errorMessage = "Konfirmasi kata sandi tidak cocok"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            needsEmailConfirmation = false
            try {
                client.auth.signUpWith(Email) {
                    this.email = email
                    this.password = pass
                    data = buildJsonObject {
                        put("nama", nama)
                        put("nim", nim)
                    }
                }

                if (client.auth.currentSessionOrNull() == null) {
                    needsEmailConfirmation = true
                } else {
                    isSuccess = true
                }
            } catch (e: Exception) {
                errorMessage = "Gagal: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun signIn(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            errorMessage = "Isi email dan password"
            return
        }
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                client.auth.signInWith(Email) {
                    this.email = email
                    this.password = pass
                }
                isSuccess = true
            } catch (e: Exception) {
                errorMessage = "Login Gagal: Email atau password salah."
            } finally {
                isLoading = false
            }
        }
    }

    fun fetchUserData() {
        viewModelScope.launch {
            try {
                val userId = client.auth.currentUserOrNull()?.id
                if (userId != null) {
                    val profile = client.postgrest.from("profiles")
                        .select {
                            filter { eq("id", userId) }
                        }.decodeSingle<UserProfile>()
                    currentUserProfile = profile
                }
            } catch (e: Exception) {
                currentUserProfile = UserProfile(null, "Eco Hero", "", 0, 0.0, 0.0)
            }
        }
    }
    fun updateProfileData(newNama: String, onComplete: (Boolean) -> Unit) {
        if (newNama.isBlank()) {
            errorMessage = "Nama tidak boleh kosong"
            onComplete(false)
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val userId = client.auth.currentUserOrNull()?.id
                if (userId != null) {
                    // Update field 'nama' pada tabel 'profiles' di Supabase
                    client.postgrest.from("profiles").update(
                        mapOf("nama" to newNama)
                    ) {
                        filter {
                            eq("id", userId)
                        }
                    }

                    // Tarik data ulang (Refresh) agar UI Dashboard & Profile langsung berubah otomatis
                    fetchUserData()
                    onComplete(true)
                } else {
                    onComplete(false)
                }
            } catch (e: Exception) {
                errorMessage = "Gagal memperbarui nama: ${e.localizedMessage}"
                onComplete(false)
            } finally {
                isLoading = false
            }
        }
    }

    fun resetState() {
        errorMessage = null
        isSuccess = false
        needsEmailConfirmation = false
    }
}
