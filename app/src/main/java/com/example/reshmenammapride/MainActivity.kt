package com.example.reshmenammapride

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempInput =
            findViewById<EditText>(R.id.tempInput)

        val humidityInput =
            findViewById<EditText>(R.id.humidityInput)

        val batchInput =
            findViewById<EditText>(R.id.batchInput)

        val breedInput =
            findViewById<EditText>(R.id.breedInput)

        val dayInput =
            findViewById<EditText>(R.id.dayInput)

        val instarSpinner =
            findViewById<Spinner>(R.id.instarSpinner)

        val checkButton =
            findViewById<Button>(R.id.checkButton)

        val resultText =
            findViewById<TextView>(R.id.resultText)

        // Spinner Values

        val instars = arrayOf(
            "Instar 1",
            "Instar 2",
            "Instar 3",
            "Instar 4",
            "Instar 5"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            instars
        )

        instarSpinner.adapter = adapter

        // Button Click

        checkButton.setOnClickListener {

            val tempText =
                tempInput.text.toString()

            val humidityText =
                humidityInput.text.toString()

            val dayText =
                dayInput.text.toString()

            if (
                tempText.isEmpty() ||
                humidityText.isEmpty() ||
                dayText.isEmpty()
            ) {

                resultText.text =
                    "Please enter all values"

                return@setOnClickListener
            }

            val temp = tempText.toDouble()
            val humidity = humidityText.toDouble()
            val days = dayText.toInt()

            val selectedInstar =
                instarSpinner.selectedItem.toString()

            // Temperature Validation

            if (temp < 10 || temp > 45) {

                resultText.setBackgroundColor(
                    Color.parseColor("#FF5252")
                )

                resultText.text =
                    "Temperature must be between 10°C and 45°C"
            }

            // Humidity Validation

            else if (humidity < 30 || humidity > 95) {

                resultText.setBackgroundColor(
                    Color.parseColor("#FF5252")
                )

                resultText.text =
                    "Humidity must be between 30% and 95%"
            }

            // High Temperature

            else if (temp > 32) {

                resultText.setBackgroundColor(
                    Color.parseColor("#FF5252")
                )

                if (selectedInstar == "Instar 1") {

                    resultText.text =
                        "Instar 1: Keep room cool and spray water."
                }

                else if (selectedInstar == "Instar 2") {

                    resultText.text =
                        "Instar 2: Open windows slightly."
                }

                else if (selectedInstar == "Instar 3") {

                    resultText.text =
                        "Instar 3: Maintain moderate cooling."
                }

                else if (selectedInstar == "Instar 4") {

                    resultText.text =
                        "Instar 4: Increase airflow immediately."
                }

                else if (selectedInstar == "Instar 5") {

                    resultText.text =
                        "Instar 5: High danger! Cool room quickly."
                }
            }

            // Low Humidity

            else if (humidity < 50) {

                resultText.setBackgroundColor(
                    Color.parseColor("#FFD54F")
                )

                resultText.text =
                    "Humidity is low. Spray water gently."
            }

            // Harvest Alert

            else if (days >= 25) {

                resultText.setBackgroundColor(
                    Color.parseColor("#FFA726")
                )

                resultText.text =
                    "Cocoon harvest time is near. Prepare spinning trays."
            }

            // Safe Climate

            else {

                resultText.setBackgroundColor(
                    Color.parseColor("#66BB6A")
                )

                resultText.text =
                    "Climate is safe for silkworm growth."
            }
        }
    }
}