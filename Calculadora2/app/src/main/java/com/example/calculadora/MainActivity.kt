package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadora.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    //Variables
    //Aqui vive todo el salchichon de metodos
    private val logica = CalculadoraCientifica();
    // Las dos pantallas que tenemos
    private lateinit var viewPrevio: TextView
    private lateinit var viewResultado : TextView

    companion object{
        //Clave para guarda el estado de la calculadora al girar
        private const val CLAVE_ESTADO = "estado_calculadora"
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Mantiene el margen con las barras del sistema (hora, bateria, gestos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Enlazamos las dos pantalla o las que tuvieras
        viewPrevio = findViewById(R.id.viewPrevio)
        viewResultado = findViewById(R.id.viewResultado)

        //Si vas a girar, restauramos como lo que habiamos escrito
        savedInstanceState?.getStringArray(CLAVE_ESTADO)?.let {
            estadoGuardado -> logica.restaurarEstado(estadoGuardado)
        }

        configurarBotonesNumericos()
        configurarBotonesAccion()
        configurarBotonesOperadores()
        actualizarPantalla()
        }
    // Guarda las 3 fracciones antes de que Android recree la Activity al rotar
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArray(CLAVE_ESTADO, logica.exportarEstado())
    }

    // Funciona que todo los botones se agrupen
    private fun configurarBotonesNumericos(){
        val idsNumeros = listOf(R.id.btn0,R.id.btn1,R.id.btn2,R.id.btn3,R.id.btn4,R.id.btn5,R.id.btn6,R.id.btn7,R.id.btn8,R.id.btn9)

        for(id in idsNumeros){
            val boton = findViewById<Button>(id)
            boton.setOnClickListener {
                logica.agregarNumero(boton.text.toString())
                actualizarPantalla()
            }
        }
    }

    private fun configurarBotonesOperadores(){
        val idsOperadores = listOf(R.id.btnSumar,R.id.btnRestar,R.id.btnMultiplicar,R.id.btnDividir)

        for (id in idsOperadores){
            val boton = findViewById<Button>(id)
            boton.setOnClickListener {
                logica.selecionarOperador(boton.text.toString())
                actualizarPantalla()
            }
        }
    }

    //Botones de acciones
    private fun configurarBotonesAccion(){
        findViewById<Button>(R.id.btnPunto).setOnClickListener {
            logica.agregarPunto()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btnPorcentaje).setOnClickListener {
            logica.aplicarPorcentaje()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            logica.limpiar()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btnIgual).setOnClickListener {
            logica.calcular()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btnBorrar).setOnClickListener {
            logica.borrarUltimo()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btnSigno).setOnClickListener {
            logica.cambiarSigno()
            actualizarPantalla()
        }
    }

    private fun actualizarPantalla(){
        viewPrevio.text = logica.textoPrevio
        viewResultado.text = logica.textoResultado
    }




}
