package com.codesroots.doctors

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class StepperActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_fragment)

        val step1 = findViewById<LinearLayout>(R.id.step1)
        val step2 = findViewById<LinearLayout>(R.id.step2)
        val step3 = findViewById<LinearLayout>(R.id.step3)

        // Example to activate Step 2
        activateStep(step2)

        // Example to reset to Step 1
        resetSteps()
        activateStep(step1)
    }

    private fun activateStep(step: LinearLayout) {
        val circle = step.findViewById<TextView>(R.id.step1_circle)
        val label = step.findViewById<TextView>(R.id.step1_label)

        circle.setBackgroundResource(R.drawable.step_active)
        label.setTextColor(ContextCompat.getColor(this, R.color.primary_color))
    }

    private fun resetSteps() {
        listOf(R.id.step1, R.id.step2, R.id.step3).forEach { id ->
            val step = findViewById<LinearLayout>(id)
            val circle = step.findViewById<TextView>(R.id.step1_circle)
            val label = step.findViewById<TextView>(R.id.step1_label)

            circle.setBackgroundResource(R.drawable.step_inactive)
            label.setTextColor(ContextCompat.getColor(this, android.R.color.black))
        }
    }
}
