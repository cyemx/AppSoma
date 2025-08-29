package br.unimes.appsoma

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSoma = findViewById<Button>(R.id.btn_somar)
        btnSoma.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1 + num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A soma é: $soma")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }
        val btnDiminuir = findViewById<Button>(R.id.btn_somar2)
        btnDiminuir.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val Diminuir = num1 - num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("Seu resultado é: $Diminuir")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }

        val btnMultiplicar = findViewById<Button>(R.id.btn_somar3)
        btnMultiplicar.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val Multiplicar = num1 * num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("Seu resultado é: $Multiplicar")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }

        val btnDividir = findViewById<Button>(R.id.btn_somar4)
        btnDividir.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val Dividir = num1 / num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("Seu resultado é: $Dividir")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
        }

    }
}