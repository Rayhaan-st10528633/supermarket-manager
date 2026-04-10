package com.example.supermarketstockmanager

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtOutput = findViewById<TextView>(R.id.txtOutput)

        // Parallel arrays
        val productNames = arrayOf("Meat", "Milk", "Bread", "Eggs", "Rice")
        val productPrices = arrayOf(100.0, 20.0, 15.0, 60.0, 80.0)
        val productStock = arrayOf(22, 5, 10, 3, 18)

        var output = ""

        // Loop through products
        for (i in productNames.indices) {

            val name = productNames[i]
            val price = productPrices[i]
            val stock = productStock[i]

            output += "Product: $name | Price: R$price | Stock: $stock\n"

            // Low stock alert
            if (stock < 5) {
                output += "LOW STOCK for $name!\n"
            }

            output += "\n"

            }

            txtOutput.text = output
        }
    }