package com.example.trembachve_01_04

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            goToSignIn()
        }
    }

    fun goToSignIn() {
        replaceFragment(SignInFragment())
    }

    fun goToCalculator() {
        replaceFragment(CalculatorFragment())
    }

    fun goToResult(amount: String, term: String, monthlyPayment: String) {
        val fragment = ResultFragment()
        val bundle = Bundle()
        bundle.putString("AMOUNT", amount)
        bundle.putString("TERM", term)
        bundle.putString("PAYMENT", monthlyPayment)
        fragment.arguments = bundle

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}