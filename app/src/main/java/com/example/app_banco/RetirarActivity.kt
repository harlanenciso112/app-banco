package com.example.app_banco

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class RetirarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.retirar)
        val prefs = getSharedPreferences("datos", MODE_PRIVATE)
        val saldo = prefs.getFloat("saldo_actual", 0f)

        val volver = findViewById<Button>(R.id.Volver)
        val monto = findViewById<EditText>(R.id.MontoRetirar)
        val retirar = findViewById<Button>(R.id.ConfirmarRetiro)

        retirar.setOnClickListener {
            val montoTexto = monto.text.toString()
            val montoRetiro = montoTexto.toFloatOrNull()

            if (montoRetiro == null || montoRetiro <= 0f) {
                Toast.makeText(this, "Monto invalido", Toast.LENGTH_SHORT).show()
            } else {
                if (montoRetiro > saldo) {
                    Toast.makeText(this, "Dinero insuficiente", Toast.LENGTH_SHORT).show()
                } else {
                    val nuevoSaldo = saldo - montoRetiro

                    val json = prefs.getString("cuentas", "") ?: ""
                    val type = object : TypeToken<MutableList<Cuenta>>() {}.type
                    val lista: MutableList<Cuenta> = Gson().fromJson(json, type) ?: mutableListOf()

                    val cuentaActiva = prefs.getString("cuenta_actual", "")

                    val cuenta = lista.find { it.numero == cuentaActiva }
                    cuenta?.saldo = nuevoSaldo

                    val jsonActualizado = Gson().toJson(lista)
                    prefs.edit().putString("cuentas", jsonActualizado).apply()

                    Toast.makeText(this, "Retiro exitoso", Toast.LENGTH_SHORT).show()
                    prefs.edit().putFloat("saldo_actual", nuevoSaldo).apply()
                    finish()
                }
            }
        }

        volver.setOnClickListener {
            finish()
        }
    }
}