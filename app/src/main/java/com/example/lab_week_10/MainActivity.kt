package com.example.lab_week_10

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.example.lab_week_10.viewmodels.TotalViewModel

class MainActivity : AppCompatActivity() {

    // Inisialisasi ViewModel [cite: 110-112]
    private val viewModel by lazy {
        ViewModelProvider(this)[TotalViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) { // [cite: 57]
        super.onCreate(savedInstanceState) // [cite: 58]
        setContentView(R.layout.activity_main) // [cite: 59]

        // Atur teks awal dari nilai 'total' di ViewModel [cite: 98-99]
        updateText(viewModel.total) // [cite: 61]

        findViewById<Button>(R.id.button_increment).setOnClickListener { // [cite: 64]
            incrementTotal() // [cite: 65]
        }
    }

    private fun incrementTotal() { // [cite: 68]
        // Panggil incrementTotal di ViewModel dan update UI [cite: 102]
        val newTotal = viewModel.incrementTotal()
        updateText(newTotal) // [cite: 70]
    }

    private fun updateText(total: Int) { // [cite: 72]
        findViewById<TextView>(R.id.text_total).text = // [cite: 73]
            getString(R.string.text_total, total) // [cite: 74]
    }
}