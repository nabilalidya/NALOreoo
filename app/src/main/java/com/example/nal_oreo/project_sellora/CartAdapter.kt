package com.example.nal_oreo.project_sellora

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.nal_oreo.R
import java.text.NumberFormat
import java.util.Locale

data class CartItem(val name: String, val price: Int, val qty: Int)

class CartAdapter(private val items: List<CartItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvCartName)
        val tvPrice: TextView = view.findViewById(R.id.tvCartPrice)
        val tvSubtotal: TextView = view.findViewById(R.id.tvCartSubtotal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart_sellora, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        val subtotal = item.price * item.qty
        val formatter = NumberFormat.getNumberInstance(Locale("in", "ID"))

        holder.tvName.text = item.name
        holder.tvPrice.text = "Rp ${formatter.format(item.price)} x ${item.qty}"
        holder.tvSubtotal.text = "Rp ${formatter.format(subtotal)}"
    }

    override fun getItemCount(): Int = items.size
}