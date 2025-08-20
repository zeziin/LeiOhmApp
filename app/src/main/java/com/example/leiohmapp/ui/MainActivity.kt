package com.example.leiohmapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.leiohmapp.R
import com.example.leiohmapp.model.LeiOhm
import com.example.leiohmapp.service.LeiOhmService

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val r = findViewById<EditText>(R.id.edt_resistencia)
        val i = findViewById<EditText>(R.id.edt_corrente)
        val btn = findViewById<Button>(R.id.btn_calcular)
        val txvResult = findViewById<TextView>(R.id.txv_resultado)

        val calc = LeiOhm()
        val service = LeiOhmService()

        btn.setOnClickListener{
            try {
                calc.resistR = r.text.toString().toFloat()
                calc.correnteI = i.text.toString().toFloat()

                val result = service.calcV(calc)

                txvResult.text = "Tensão (V) = ${result}"

            } catch (e: Exception){
                txvResult.text = "Erro ${e.message}"
            }
        }
    }
}