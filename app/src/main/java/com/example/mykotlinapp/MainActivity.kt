package com.example.mykotlinapp

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.*

class MainActivity : AppCompatActivity() {
    
    // Displays
    private lateinit var inputDisplay: TextView
    private lateinit var resultDisplay: TextView
    
    // Number buttons
    private lateinit var button0: Button
    private lateinit var button1: Button
    private lateinit var button2: Button
    private lateinit var button3: Button
    private lateinit var button4: Button
    private lateinit var button5: Button
    private lateinit var button6: Button
    private lateinit var button7: Button
    private lateinit var button8: Button
    private lateinit var button9: Button
    private lateinit var decimalButton: Button
    
    // Operation buttons
    private lateinit var addButton: Button
    private lateinit var subtractButton: Button
    private lateinit var multiplyButton: Button
    private lateinit var divideButton: Button
    private lateinit var equalsButton: Button
    
    // Special buttons
    private lateinit var clearButton: Button
    private lateinit var clearEntryButton: Button
    private lateinit var backspaceButton: Button
    private lateinit var plusMinusButton: Button
    
    // Scientific buttons
    private lateinit var sinButton: Button
    private lateinit var cosButton: Button
    private lateinit var tanButton: Button
    private lateinit var logButton: Button
    private lateinit var lnButton: Button
    private lateinit var sqrtButton: Button
    private lateinit var powerButton: Button
    private lateinit var expButton: Button
    private lateinit var piButton: Button
    private lateinit var factorialButton: Button
    
    // Calculator state
    private var currentInput = "0"
    private var previousInput = ""
    private var currentOperation = ""
    private var waitingForOperand = false
    private var hasDecimal = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        initializeViews()
        setupClickListeners()
        updateDisplay()
    }
    
    private fun initializeViews() {
        // Displays
        inputDisplay = findViewById(R.id.inputDisplay)
        resultDisplay = findViewById(R.id.resultDisplay)
        
        // Number buttons
        button0 = findViewById(R.id.button0)
        button1 = findViewById(R.id.button1)
        button2 = findViewById(R.id.button2)
        button3 = findViewById(R.id.button3)
        button4 = findViewById(R.id.button4)
        button5 = findViewById(R.id.button5)
        button6 = findViewById(R.id.button6)
        button7 = findViewById(R.id.button7)
        button8 = findViewById(R.id.button8)
        button9 = findViewById(R.id.button9)
        decimalButton = findViewById(R.id.decimalButton)
        
        // Operation buttons
        addButton = findViewById(R.id.addButton)
        subtractButton = findViewById(R.id.subtractButton)
        multiplyButton = findViewById(R.id.multiplyButton)
        divideButton = findViewById(R.id.divideButton)
        equalsButton = findViewById(R.id.equalsButton)
        
        // Special buttons
        clearButton = findViewById(R.id.clearButton)
        clearEntryButton = findViewById(R.id.clearEntryButton)
        backspaceButton = findViewById(R.id.backspaceButton)
        plusMinusButton = findViewById(R.id.plusMinusButton)
        
        // Scientific buttons
        sinButton = findViewById(R.id.sinButton)
        cosButton = findViewById(R.id.cosButton)
        tanButton = findViewById(R.id.tanButton)
        logButton = findViewById(R.id.logButton)
        lnButton = findViewById(R.id.lnButton)
        sqrtButton = findViewById(R.id.sqrtButton)
        powerButton = findViewById(R.id.powerButton)
        expButton = findViewById(R.id.expButton)
        piButton = findViewById(R.id.piButton)
        factorialButton = findViewById(R.id.factorialButton)
    }
    
    private fun setupClickListeners() {
        // Number buttons
        button0.setOnClickListener { inputNumber("0") }
        button1.setOnClickListener { inputNumber("1") }
        button2.setOnClickListener { inputNumber("2") }
        button3.setOnClickListener { inputNumber("3") }
        button4.setOnClickListener { inputNumber("4") }
        button5.setOnClickListener { inputNumber("5") }
        button6.setOnClickListener { inputNumber("6") }
        button7.setOnClickListener { inputNumber("7") }
        button8.setOnClickListener { inputNumber("8") }
        button9.setOnClickListener { inputNumber("9") }
        decimalButton.setOnClickListener { inputDecimal() }
        
        // Operation buttons
        addButton.setOnClickListener { inputOperation("+") }
        subtractButton.setOnClickListener { inputOperation("-") }
        multiplyButton.setOnClickListener { inputOperation("×") }
        divideButton.setOnClickListener { inputOperation("÷") }
        equalsButton.setOnClickListener { calculate() }
        
        // Special buttons
        clearButton.setOnClickListener { clearAll() }
        clearEntryButton.setOnClickListener { clearEntry() }
        backspaceButton.setOnClickListener { backspace() }
        plusMinusButton.setOnClickListener { toggleSign() }
        
        // Scientific buttons
        sinButton.setOnClickListener { performScientificFunction("sin") }
        cosButton.setOnClickListener { performScientificFunction("cos") }
        tanButton.setOnClickListener { performScientificFunction("tan") }
        logButton.setOnClickListener { performScientificFunction("log") }
        lnButton.setOnClickListener { performScientificFunction("ln") }
        sqrtButton.setOnClickListener { performScientificFunction("sqrt") }
        powerButton.setOnClickListener { performScientificFunction("power") }
        expButton.setOnClickListener { performScientificFunction("exp") }
        piButton.setOnClickListener { inputPi() }
        factorialButton.setOnClickListener { performScientificFunction("factorial") }
    }
    
    private fun inputNumber(number: String) {
        animateButton(findViewById<Button>(when (number) {
            "0" -> R.id.button0
            "1" -> R.id.button1
            "2" -> R.id.button2
            "3" -> R.id.button3
            "4" -> R.id.button4
            "5" -> R.id.button5
            "6" -> R.id.button6
            "7" -> R.id.button7
            "8" -> R.id.button8
            "9" -> R.id.button9
            else -> return
        }))
        
        if (waitingForOperand) {
            currentInput = number
            waitingForOperand = false
        } else {
            currentInput = if (currentInput == "0") number else currentInput + number
        }
        updateDisplay()
    }
    
    private fun inputDecimal() {
        animateButton(decimalButton)
        
        if (waitingForOperand) {
            currentInput = "0."
            waitingForOperand = false
        } else if (!hasDecimal) {
            currentInput += "."
            hasDecimal = true
        }
        updateDisplay()
    }
    
    private fun inputOperation(operation: String) {
        animateButton(findViewById<Button>(when (operation) {
            "+" -> R.id.addButton
            "-" -> R.id.subtractButton
            "×" -> R.id.multiplyButton
            "÷" -> R.id.divideButton
            else -> return
        }))
        
        if (currentOperation.isNotEmpty() && !waitingForOperand) {
            calculate()
        }
        
        previousInput = currentInput
        currentOperation = operation
        waitingForOperand = true
        hasDecimal = false
        updateDisplay()
    }
    
    private fun calculate() {
        animateButton(equalsButton)
        
        if (currentOperation.isNotEmpty() && previousInput.isNotEmpty()) {
            try {
                val prev = previousInput.toDouble()
                val current = currentInput.toDouble()
                val result = performCalculation(prev, current, currentOperation)
                
                currentInput = formatResult(result)
                previousInput = ""
                currentOperation = ""
                waitingForOperand = true
                hasDecimal = currentInput.contains(".")
                
                updateDisplay()
                showResult(result)
                
            } catch (e: Exception) {
                showError("Erro no cálculo")
            }
        }
    }
    
    private fun performCalculation(a: Double, b: Double, operation: String): Double {
        return when (operation) {
            "+" -> a + b
            "-" -> a - b
            "×" -> a * b
            "÷" -> {
                if (b == 0.0) throw ArithmeticException("Divisão por zero")
                a / b
            }
            else -> throw IllegalArgumentException("Operação inválida")
        }
    }
    
    private fun performScientificFunction(function: String) {
        animateButton(findViewById<Button>(when (function) {
            "sin" -> R.id.sinButton
            "cos" -> R.id.cosButton
            "tan" -> R.id.tanButton
            "log" -> R.id.logButton
            "ln" -> R.id.lnButton
            "sqrt" -> R.id.sqrtButton
            "power" -> R.id.powerButton
            "exp" -> R.id.expButton
            "factorial" -> R.id.factorialButton
            else -> return
        }))
        
        try {
            val value = currentInput.toDouble()
            val result = when (function) {
                "sin" -> sin(Math.toRadians(value))
                "cos" -> cos(Math.toRadians(value))
                "tan" -> tan(Math.toRadians(value))
                "log" -> log10(value)
                "ln" -> ln(value)
                "sqrt" -> sqrt(value)
                "power" -> value * value
                "exp" -> exp(value)
                "factorial" -> factorial(value.toInt().toDouble())
                else -> throw IllegalArgumentException("Função inválida")
            }
            
            currentInput = formatResult(result)
            waitingForOperand = true
            hasDecimal = currentInput.contains(".")
            
            updateDisplay()
            showResult(result)
            
        } catch (e: Exception) {
            showError("Erro na função científica")
        }
    }
    
    private fun factorial(n: Double): Double {
        if (n < 0 || n != n.toInt().toDouble()) {
            throw IllegalArgumentException("Fatorial apenas para inteiros não negativos")
        }
        var result = 1.0
        for (i in 1..n.toInt()) {
            result *= i
        }
        return result
    }
    
    private fun inputPi() {
        animateButton(piButton)
        currentInput = PI.toString()
        waitingForOperand = true
        hasDecimal = true
        updateDisplay()
    }
    
    private fun clearAll() {
        animateButton(clearButton)
        currentInput = "0"
        previousInput = ""
        currentOperation = ""
        waitingForOperand = false
        hasDecimal = false
        resultDisplay.visibility = View.GONE
        updateDisplay()
    }
    
    private fun clearEntry() {
        animateButton(clearEntryButton)
        currentInput = "0"
        hasDecimal = false
        updateDisplay()
    }
    
    private fun backspace() {
        animateButton(backspaceButton)
        if (currentInput.length > 1) {
            if (currentInput.endsWith(".")) {
                hasDecimal = false
            }
            currentInput = currentInput.dropLast(1)
        } else {
            currentInput = "0"
            hasDecimal = false
        }
        updateDisplay()
    }
    
    private fun toggleSign() {
        animateButton(plusMinusButton)
        if (currentInput != "0") {
            currentInput = if (currentInput.startsWith("-")) {
                currentInput.substring(1)
            } else {
                "-$currentInput"
            }
        }
        updateDisplay()
    }
    
    private fun updateDisplay() {
        inputDisplay.text = currentInput
        animateDisplay()
    }
    
    private fun showResult(result: Double) {
        resultDisplay.text = formatResult(result)
        resultDisplay.visibility = View.VISIBLE
    }
    
    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        currentInput = "0"
        waitingForOperand = true
        hasDecimal = false
        updateDisplay()
    }
    
    private fun formatResult(result: Double): String {
        return when {
            result == result.toLong().toDouble() -> result.toLong().toString()
            result.isInfinite() -> "∞"
            result.isNaN() -> "Erro"
            else -> String.format("%.10g", result)
        }
    }
    
    private fun animateButton(button: Button) {
        val pressAnimation = AnimationUtils.loadAnimation(this, R.anim.button_press)
        val releaseAnimation = AnimationUtils.loadAnimation(this, R.anim.button_release)
        
        button.startAnimation(pressAnimation)
        pressAnimation.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(animation: android.view.animation.Animation?) {}
            override fun onAnimationEnd(animation: android.view.animation.Animation?) {
                button.startAnimation(releaseAnimation)
            }
            override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
        })
    }
    
    private fun animateDisplay() {
        val displayAnimation = AnimationUtils.loadAnimation(this, R.anim.display_update)
        inputDisplay.startAnimation(displayAnimation)
    }
    
}