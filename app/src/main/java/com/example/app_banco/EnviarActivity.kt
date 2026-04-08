package com.example.app_banco

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class EnviarActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.enviar)

        val volver = findViewById<Button>(R.id.Volver)
        val prefs = getSharedPreferences("datos", MODE_PRIVATE)
        val cuentaActual = prefs.getString("cuenta_actual", "") ?: ""

        val json = prefs.getString("cuentas", "") ?: ""

        val type = object : TypeToken<MutableList<Cuenta>>() {}.type
        val lista: MutableList<Cuenta> =
            Gson().fromJson(json, type) ?: mutableListOf()

        val destinario = findViewById<EditText>(R.id.Destinatario)
        val montoEnviar = findViewById<EditText>(R.id.MontoEnviar)
        val enviar = findViewById<Button>(R.id.ConfirmarEnvio)

        enviar.setOnClickListener {

            val cuentaDestino = destinario.text.toString()
            val montoTexto = montoEnviar.text.toString()

            if (cuentaDestino.isEmpty() || montoTexto.isEmpty()) {
                Toast.makeText(this, "Ingrese todos los valores", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val monto = montoTexto.toFloatOrNull()

            if (monto == null) {
                Toast.makeText(this, "Monto inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (cuentaDestino == cuentaActual) {
                Toast.makeText(this, "No puedes enviarte dinero a ti mismo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val usuarioOrigen = lista.find { it.numero == cuentaActual }
            val usuarioDestino = lista.find { it.numero == cuentaDestino }

            if (usuarioDestino == null) {
                Toast.makeText(this, "Cuenta destino no existe", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (usuarioOrigen == null) {
                Toast.makeText(this, "Error con cuenta origen", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (usuarioOrigen.saldo < monto) {
                Toast.makeText(this, "Saldo insuficiente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            usuarioOrigen.saldo -= monto
            usuarioDestino.saldo += monto


            val nuevoJson = Gson().toJson(lista)
            prefs.edit().putString("cuentas", nuevoJson).apply()
            prefs.edit().putFloat("saldo_actual", usuarioOrigen.saldo).apply()

            Toast.makeText(this, "Transferencia exitosa", Toast.LENGTH_SHORT).show()

            finish()
        }

        volver.setOnClickListener {
            finish()
        }

    }
}