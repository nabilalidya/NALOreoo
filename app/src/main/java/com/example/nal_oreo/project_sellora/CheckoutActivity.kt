package com.example.nal_oreo.project_sellora

import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.nal_oreo.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.util.Random

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val toolbar = findViewById<Toolbar>(R.id.toolbarCheckout)
        toolbar.setNavigationOnClickListener { finish() }

        val total = intent.getIntExtra("TOTAL_AMOUNT", 115000)
        findViewById<TextView>(R.id.tvCheckoutTotal).text = "Total Tagihan: Rp $total"

        val edtName = findViewById<TextInputEditText>(R.id.edtReceiverName)
        val edtAddress = findViewById<TextInputEditText>(R.id.edtAddress)
        val rgPayment = findViewById<RadioGroup>(R.id.rgPayment)

        findViewById<MaterialButton>(R.id.btnConfirmOrder).setOnClickListener {
            val name = edtName.text.toString().trim()
            val address = edtAddress.text.toString().trim()

            if (name.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Lengkapi nama dan alamat pengiriman", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedId = rgPayment.checkedRadioButtonId
            val paymentMethod = findViewById<RadioButton>(selectedId).text.toString()

            if (selectedId == R.id.rbQris) {
                showQrisPaymentDialog(name, total)
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Pesanan Berhasil Dibuat!")
                    .setMessage("Penerima: $name\nMetode: $paymentMethod\nTotal: Rp $total\n\nPesananmu sedang diproses oleh Sellora.")
                    .setPositiveButton("Selesai") { _, _ -> finish() }
                    .setCancelable(false)
                    .show()
            }
        }
    }

    private fun showQrisPaymentDialog(name: String, total: Int) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(48, 32, 48, 16)
        }

        val tvInfo = TextView(this).apply {
            text = "Scan QRIS Sellora Pay di bawah ini:\nTotal: Rp $total"
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(Color.parseColor("#0F2851"))
        }

        val ivQris = ImageView(this).apply {
            layoutParams = LinearLayout.LayoutParams(450, 450).apply {
                topMargin = 24
                bottomMargin = 16
            }
            setImageBitmap(generateQrBitmap("SELLORA-QRIS-$name-$total"))
        }

        val tvNote = TextView(this).apply {
            text = "a.n. SELLORA OFFICIAL STORE"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
        }

        layout.addView(tvInfo)
        layout.addView(ivQris)
        layout.addView(tvNote)

        AlertDialog.Builder(this)
            .setTitle("Pembayaran QRIS")
            .setView(layout)
            .setPositiveButton("Sudah Bayar") { _, _ ->
                Toast.makeText(this, "Pembayaran QRIS terverifikasi!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Batal", null)
            .setCancelable(false)
            .show()
    }

    private fun generateQrBitmap(seedText: String): Bitmap {
        val size = 25
        val scale = 16
        val bitmap = Bitmap.createBitmap(size * scale, size * scale, Bitmap.Config.RGB_565)
        val random = Random(seedText.hashCode().toLong())

        for (x in 0 until size) {
            for (y in 0 until size) {
                val isFinder = (x < 7 && y < 7) || (x >= size - 7 && y < 7) || (x < 7 && y >= size - 7)
                val isBlack = if (isFinder) {
                    val fx = if (x >= size - 7) x - (size - 7) else x
                    val fy = if (y >= size - 7) y - (size - 7) else y
                    fx == 0 || fx == 6 || fy == 0 || fy == 6 || (fx in 2..4 && fy in 2..4)
                } else {
                    random.nextBoolean()
                }
                val color = if (isBlack) Color.parseColor("#0F2851") else Color.WHITE
                for (dx in 0 until scale) {
                    for (dy in 0 until scale) {
                        bitmap.setPixel(x * scale + dx, y * scale + dy, color)
                    }
                }
            }
        }
        return bitmap
    }
}