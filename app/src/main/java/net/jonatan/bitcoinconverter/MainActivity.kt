package net.jonatan.bitcoinconverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        // Configuración del edge-to-edge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Inicialización de vistas
        val etBitcoinAmount = findViewById<EditText>(R.id.etBitcoinAmount)
        val etBitcoinPrice = findViewById<EditText>(R.id.etBitcoinPrice)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        
        // Configuración de tasas de cambio (valores de ejemplo)
        val exchangeRates = mapOf(
            "Dólares (SV)" to 1.0,
            "Lempiras" to 24.50,
            "Quetzales" to 7.85,
            "Córdobas" to 36.10,
            "Colones" to 570.50
        )
        
        // Configuración de listeners para todos los botones
        findViewById<Button>(R.id.btnToDollars).setOnClickListener {
            convertCurrency("Dólares (SV)", exchangeRates["Dólares (SV)"]!!, etBitcoinAmount, etBitcoinPrice, tvResult)
        }
        
        findViewById<Button>(R.id.btnToLempiras).setOnClickListener {
            convertCurrency("Lempiras", exchangeRates["Lempiras"]!!, etBitcoinAmount, etBitcoinPrice, tvResult)
        }
        
        findViewById<Button>(R.id.btnToQuetzales).setOnClickListener {
            convertCurrency("Quetzales", exchangeRates["Quetzales"]!!, etBitcoinAmount, etBitcoinPrice, tvResult)
        }
        
        findViewById<Button>(R.id.btnToCordobas).setOnClickListener {
            convertCurrency("Córdobas", exchangeRates["Córdobas"]!!, etBitcoinAmount, etBitcoinPrice, tvResult)
        }
        
        findViewById<Button>(R.id.btnToColones).setOnClickListener {
            convertCurrency("Colones", exchangeRates["Colones"]!!, etBitcoinAmount, etBitcoinPrice, tvResult)
        }
    }
    
    private fun convertCurrency(
        currencyName: String,
        rate: Double,
        etAmount: EditText,
        etPrice: EditText,
        tvResult: TextView
    ) {
        try {
            val bitcoinAmount = etAmount.text.toString().toDoubleOrNull()
            val bitcoinPrice = etPrice.text.toString().toDoubleOrNull()
            
            if (bitcoinAmount == null || bitcoinPrice == null) {
                Toast.makeText(this, getString(R.string.invalid_values), Toast.LENGTH_SHORT).show()
                return
            }
            
            val result = bitcoinAmount * bitcoinPrice * rate
            tvResult.text = String.format("%.8f BTC = %.2f %s", bitcoinAmount, result, currencyName)
            
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.invalid_values), Toast.LENGTH_SHORT).show()
        }
    }
}