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


data class LoginData(
    val login: String,
    val password: String)

data class AuthResponse(
    val token: String)

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    fun CreateAccount(view: View){
        val intent= Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }

    val url_login = "https://polyhome.lesmoulinsdudev.com/api/users/auth"

    fun LoginAccount(view: View){
        val login = findViewById<EditText>(R.id.id).text.toString().trim()
        val password = findViewById<EditText>(R.id.Password).text.toString().trim()
        if (login.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Parties non complétées, réessayez", Toast.LENGTH_SHORT).show()
            return
        }
        val body = LoginData(login, password)
        Api().post<LoginData, AuthResponse>(url_login, body, ::loginSuccess)
    }

    private fun loginSuccess(responseCode: Int, response: AuthResponse?) { runOnUiThread {
        if (responseCode == 200 && response != null) {
            Toast.makeText(this, "Compte connecté !", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DeviceActivity::class.java)
            intent.putExtra("token", response.token)
            startActivity(intent)
        }
        else if (responseCode == 400 || responseCode == 404) {
            Toast.makeText(this, "Identifiants incorrects", Toast.LENGTH_SHORT).show()
        }
        else if (responseCode == 401){
            Toast.makeText(this, "Mot de passe incorrect", Toast.LENGTH_SHORT).show()
        }
        else {
            Toast.makeText(this, "Erreur ($responseCode)", Toast.LENGTH_SHORT).show()
        }
    }
    }

}