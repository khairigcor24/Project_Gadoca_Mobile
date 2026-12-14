package com.example.project_farhangadoca_mobilee

import android.content.Context
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityEditProfilBinding

/**
 * Halaman Edit Profil.
 * Komponen: Form (TextInputLayout + validasi), Input, Switch, Button.
 * Data disimpan ke SharedPreferences "UserPrefs" (sama dengan yang dipakai Login & OTP).
 * Alur: Profil -> Edit Profil -> Simpan -> kembali ke Profil (data ter-update di onResume).
 */
class EditProfilActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityEditProfilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarEditProfil) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.scrollEditProfil) { v, insets ->
            val bottom = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            ).bottom
            v.setPadding(0, 0, 0, bottom)
            insets
        }

        setSupportActionBar(binding.toolbarEditProfil)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarEditProfil.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        loadProfile()
        binding.btnSaveProfile.setOnClickListener { saveProfile() }
    }

    private fun loadProfile() {
        val prefs = getSharedPreferences(UserPrefs.NAME, Context.MODE_PRIVATE)
        binding.etEditName.setText(prefs.getString(UserPrefs.KEY_NAME, ""))
        binding.etEditEmail.setText(prefs.getString(UserPrefs.KEY_EMAIL, ""))
        binding.etEditPhone.setText(prefs.getString(UserPrefs.KEY_PHONE, ""))
        binding.etEditBio.setText(prefs.getString(UserPrefs.KEY_FAVORITE, ""))
        binding.switchPromo.isChecked = prefs.getBoolean(UserPrefs.KEY_PROMO, true)
    }

    private fun saveProfile() {
        val name = binding.etEditName.text.toString().trim()
        val email = binding.etEditEmail.text.toString().trim()
        val phone = binding.etEditPhone.text.toString().trim()
        val favorite = binding.etEditBio.text.toString().trim()

        // Validasi form: error ditampilkan langsung di bawah field
        binding.tilEditName.error = if (name.length < 3) "Nama minimal 3 huruf" else null
        binding.tilEditEmail.error =
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) "Format email tidak valid" else null
        binding.tilEditPhone.error =
            if (!phone.matches(Regex("^08[0-9]{8,11}$"))) "Nomor harus diawali 08 (10–13 digit)" else null

        val isValid = binding.tilEditName.error == null &&
            binding.tilEditEmail.error == null &&
            binding.tilEditPhone.error == null
        if (!isValid) return

        getSharedPreferences(UserPrefs.NAME, Context.MODE_PRIVATE).edit()
            .putString(UserPrefs.KEY_NAME, name)
            .putString(UserPrefs.KEY_EMAIL, email)
            .putString(UserPrefs.KEY_PHONE, phone)
            .putString(UserPrefs.KEY_FAVORITE, favorite)
            .putBoolean(UserPrefs.KEY_PROMO, binding.switchPromo.isChecked)
            .apply()

        Toast.makeText(this, "Profil berhasil disimpan.", Toast.LENGTH_SHORT).show()
        finish()
    }
}
