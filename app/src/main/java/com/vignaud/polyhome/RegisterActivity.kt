package com.vignaud.polyhome

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.view.View
import android.widget.EditText
import android.widget.Toast

data class RegisterData(
    val login: String,
    val password: String)
class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun LoginMenu(view: View){
        val intent= Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    val url_register = "https://polyhome.lesmoulinsdudev.com/api/users/register"

    fun register(view: View) {
        val login = findViewById<EditText>(R.id.id).text.toString().trim()
        val password = findViewById<EditText>(R.id.Password).text.toString().trim()
        if (login.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Parties non complétées, réessayez", Toast.LENGTH_SHORT).show()
            return
        }
        val body = RegisterData(login, password)
        Api().post<RegisterData>(
            url_register,
            body,
            ::registerSuccess
        )
    }
        private fun registerSuccess(responseCode: Int) { runOnUiThread {
                if (responseCode == 200) {
                        Toast.makeText(this, "Compte créé avec succès !", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                else if (responseCode == 409) {
                    Toast.makeText(this, "Cet identifiant existe déjà", Toast.LENGTH_SHORT).show()
                }
                else {
                    Toast.makeText(this, "Erreur lors de l'inscription ($responseCode)", Toast.LENGTH_SHORT).show()
                }
            }
        }
}