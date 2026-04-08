package com.example.app_banco

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class Cuenta(
    val nombre: String,
    val numero: String,
    var saldo: Float
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main)

        val prefs = getSharedPreferences("datos", MODE_PRIVATE)

        if (prefs.getString("cuentas", null) == null) {

            val listaInicial = mutableListOf(
                Cuenta("Harlan", "112", 50000f),
                Cuenta("Ana", "113", 80000f)
            )

            val json = Gson().toJson(listaInicial)
            prefs.edit().putString("cuentas", json).apply()
        }

        val cuenta = findViewById<EditText>(R.id.NumeroCuenta)
        val ingresar = findViewById<Button>(R.id.Ingresar)

        ingresar.setOnClickListener {

            val cuentaIngresada = cuenta.text.toString()

            val json = prefs.getString("cuentas", "") ?: ""

            val type = object : TypeToken<MutableList<Cuenta>>() {}.type
            val lista: MutableList<Cuenta> =
                Gson().fromJson(json, type) ?: mutableListOf()

            val usuario = lista.find { it.numero == cuentaIngresada }

            if (usuario != null) {

                prefs.edit()
                    .putString("nombre_actual", usuario.nombre)
                    .putString("cuenta_actual", usuario.numero)
                    .putFloat("saldo_actual", usuario.saldo.toFloat())
                    .apply()

                startActivity(Intent(this, CuentaActivity::class.java))

            } else {
                Toast.makeText(this, "Cuenta no existe", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
