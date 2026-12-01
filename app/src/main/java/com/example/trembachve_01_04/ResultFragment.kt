package com.example.trembachve_01_04

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val amount = arguments?.getString("AMOUNT") ?: "0"
        val term = arguments?.getString("TERM") ?: "0"
        val payment = arguments?.getString("PAYMENT") ?: "0"

        view.findViewById<TextView>(R.id.tvAmount).text = "Сумма: $amount"
        view.findViewById<TextView>(R.id.tvTerm).text = "Срок: $term мес."
        view.findViewById<TextView>(R.id.tvPayment).text = "Платеж: $payment"

        val btnBackToMain = view.findViewById<Button>(R.id.btnBackToMain)

        btnBackToMain.setOnClickListener {
            (activity as? MainActivity)?.goToSignIn()
        }
    }
}