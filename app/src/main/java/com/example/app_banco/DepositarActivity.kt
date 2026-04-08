package com.example.app_banco

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DepositarActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.depositar)

        val volver = findViewById<Button>(R.id.Volver)
        val prefs = getSharedPreferences("datos", MODE_PRIVATE)
        val saldo = prefs.getFloat("saldo_actual", 0f)

        val monto = findViewById<EditText>(R.id.MontoDepositar)
        val depositar = findViewById<Button>(R.id.ConfirmarDeposito)

        depositar.setOnClickListener {
            val montoTexto = monto.text.toString();
            val montoDepositar = montoTexto.toFloatOrNull()

            if (montoDepositar == null || montoDepositar<= 0f) {
                Toast.makeText(this, "Monto invalido", Toast.LENGTH_SHORT).show()
            } else {

                val nuevoSaldo = saldo + montoDepositar

                val json = prefs.getString("cuentas", "") ?: ""
                val type = object : TypeToken<MutableList<Cuenta>>() {}.type
                val lista: MutableList<Cuenta> = Gson().fromJson(json, type) ?: mutableListOf()

                val cuentaActiva = prefs.getString("cuenta_actual", "")

                val cuenta = lista.find { it.numero == cuentaActiva }
                cuenta?.saldo = nuevoSaldo

                val jsonActualizado = Gson().toJson(lista)
                prefs.edit().putString("cuentas", jsonActualizado).apply()
                prefs.edit().putFloat("saldo_actual", nuevoSaldo).apply()
                Toast.makeText(this, "Deposito exitoso", Toast.LENGTH_SHORT).show()
                finish()

            }
        }

        volver.setOnClickListener {
            finish()
        }
    }
}