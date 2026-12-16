package com.example.nal_oreo.project_sellora

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nal_oreo.R

class OrderStatusFragment : Fragment() {

    companion object {
        private const val ARG_STATUS = "status_pesanan"

        fun newInstance(status: String): OrderStatusFragment {
            val fragment = OrderStatusFragment()
            val args = Bundle()
            args.putString(ARG_STATUS, status)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_order_status, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val status = arguments?.getString(ARG_STATUS) ?: "Dikemas"
        val rvOrders = view.findViewById<RecyclerView>(R.id.rvOrderStatus)
        rvOrders.layoutManager = LinearLayoutManager(requireContext())

        val dummyOrders = when (status) {
            "Dikemas" -> listOf(
                CartItem("INV-001 • Oreo Red Velvet (Dikemas)", 25000, 2),
                CartItem("INV-002 • Paket Hemat Snack (Dikemas)", 50000, 1)
            )
            "Dikirim" -> listOf(
                CartItem("INV-003 • Oreo Vanilla Box (Kurir J&T)", 20000, 3)
            )
            else -> listOf(
                CartItem("INV-004 • Oreo Chocolate (Selesai)", 25000, 4),
                CartItem("INV-005 • Oreo Golden Pack (Selesai)", 22000, 2)
            )
        }

        rvOrders.adapter = CartAdapter(dummyOrders)
    }
}