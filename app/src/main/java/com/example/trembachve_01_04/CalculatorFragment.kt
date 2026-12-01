package com.example.trembachve_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.slider.Slider
import java.util.Locale

class CalculatorFragment : Fragment() {

    private var loanAmount: Double = 30000.0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_calculator, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<TextView>(R.id.btnBack)
        val slider = view.findViewById<Slider>(R.id.sliderAmount)
        val editTerm = view.findViewById<EditText>(R.id.editTerm)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)

        btnBack.setOnClickListener {
            (activity as? MainActivity)?.goToSignIn()
        }

        slider.addOnChangeListener { _, value, _ ->
            loanAmount = value.toDouble()
        }

        btnCalculate.setOnClickListener {
            val termStr = editTerm.text.toString().trim()
            if (termStr.isEmpty()) {
                Toast.makeText(requireContext(), "Введите срок кредита", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val termMonths = termStr.toInt()

            val monthlyPayment = calculatePayment(loanAmount, termMonths)

            val resultText = String.format(Locale.getDefault(), "%.2f", monthlyPayment) + " тыс. руб."
            tvResult.text = resultText

            (activity as? MainActivity)?.goToResult(
                amount = loanAmount.toInt().toString(),
                term = termMonths.toString(),
                monthlyPayment = resultText
            )
        }
    }

    private fun calculatePayment(amount: Double, termMonths: Int): Double {
        val principal = amount / termMonths
        var result = 0.0

        if (termMonths <= 12) {
            result = principal + (amount * 0.059)
        } else if (termMonths <= 24) {
            val paid12 = principal * 12
            result = principal + ((amount - paid12) * 0.051)
        } else {
            val paidN = principal * termMonths
            result = principal + ((amount - paidN) * 0.042)
        }
        return result
    }
}