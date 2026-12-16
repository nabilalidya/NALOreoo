package com.example.nal_oreo.project_sellora

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nal_oreo.R
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val toolbar = findViewById<Toolbar>(R.id.toolbarCart)
        toolbar.navigationIcon?.setTint(Color.WHITE)
        toolbar.setNavigationOnClickListener { finish() }

        val cartList = listOf(
            CartItem("Hydra Glow Peptide Serum", 110000, 1),
            CartItem("Rosewater Soothing Toner", 75000, 2),
            CartItem("Daily UV Shield Sunscreen SPF 50", 85000, 1)
        )

        val totalAmount = cartList.sumOf { it.price * it.qty }
        val formatter = NumberFormat.getNumberInstance(Locale("in", "ID"))
        findViewById<TextView>(R.id.tvTotalCart).text = "Rp ${formatter.format(totalAmount)}"

        val rvCart = findViewById<RecyclerView>(R.id.rvCart)
        rvCart.layoutManager = LinearLayoutManager(this)
        rvCart.adapter = CartAdapter(cartList)

        findViewById<MaterialButton>(R.id.btnCheckout).setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", totalAmount)
            startActivity(intent)
        }
    }
}