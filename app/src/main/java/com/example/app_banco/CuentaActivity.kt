package com.example.app_banco

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge


class CuentaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.cuenta)

        val prefs = getSharedPreferences("datos", MODE_PRIVATE)

        val nombre = prefs.getString("nombre_actual", "")
        val cuenta = prefs.getString("cuenta_actual", "")
        val saldo = prefs.getFloat("saldo_actual", 0f)

        val nombreUsuario = findViewById<TextView>(R.id.NombreUsuario);
        val numeroCuenta = findViewById<TextView>(R.id.NumeroCuenta);
        val saldoUi = findViewById<TextView>(R.id.Saldo);

        nombreUsuario.text = "Hola, $nombre"
        numeroCuenta.text = "Cuenta: $cuenta"
        saldoUi.text = "$ $saldo"

        val retirar = findViewById<Button>(R.id.Retirar);
        val depositar = findViewById<Button>(R.id.Depositar);
        val enviar = findViewById<Button>(R.id.Enviar);
        val salir = findViewById<Button>(R.id.Salir);

        retirar.setOnClickListener {
            val intent = Intent(this, RetirarActivity::class.java)
            startActivity(intent)
        }

        depositar.setOnClickListener {
            val intent = Intent(this, DepositarActivity::class.java)
            startActivity(intent)
        }

        enviar.setOnClickListener {
            val intent = Intent(this, EnviarActivity::class.java)
            startActivity(intent)
        }

        salir.setOnClickListener {
            finish()
        }

    }

    override fun onResume() {
        super.onResume()
        val prefs = getSharedPreferences("datos", MODE_PRIVATE)
        val saldo = prefs.getFloat("saldo_actual", 0f)
        val saldoUi = findViewById<TextView>(R.id.Saldo);
        saldoUi.text = "Saldo: $${saldo}"
    }
}