package com.vignaud.polyhome

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


data class House(
    val houseId: Int,
    val owner: Boolean
)
data class Device(
    val id: String,
    val type: String,
    val availableCommands: List<String>,
    val opening: Double? = null,
    val power: Int? = null)
data class DevicesResponse(
    val devices: List<Device>
)
class DeviceActivity : AppCompatActivity() {
    private var token: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_device)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        token = intent.getStringExtra("token") ?: ""
        getHouses()

    }

private fun getHouses() {
    val urlHouses = "https://polyhome.lesmoulinsdudev.com/api/houses"
    Api().get<List<House>>(urlHouses, ::getHousesSuccess, token)
}

private fun getHousesSuccess(responseCode: Int, houses: List<House>?) {
    runOnUiThread {
        if (responseCode == 200 && !houses.isNullOrEmpty()) {
            val houseId = houses[0].houseId
            Log.d("POLYHOME", "Maison trouvée : houseId = $houseId") //veriification dans logCat
            getDevices(houseId)
        } else {
            Log.e("POLYHOME", "Erreur houses ($responseCode) : $houses") //veriification dans logCat
        }
    }
}
private fun getDevices(houseId: Int) {
    val urlDevices = "https://polyhome.lesmoulinsdudev.com/api/houses/$houseId/devices"
    Api().get<DevicesResponse>(urlDevices, ::getDevicesSuccess, token)
}
private fun getDevicesSuccess(responseCode: Int, response: DevicesResponse?) {
    runOnUiThread {
        if (responseCode == 200 && response != null) {
            Log.d("POLYHOME", "Périphériques récupérés (${response.devices.size}) : ${response.devices}")
        } else {
            Log.e("POLYHOME", "Erreur devices ($responseCode)")
        }
    }
}}