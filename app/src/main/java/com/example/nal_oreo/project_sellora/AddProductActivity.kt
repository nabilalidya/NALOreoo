package com.example.nal_oreo.project_sellora

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.nal_oreo.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AddProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        val toolbar = findViewById<Toolbar>(R.id.toolbarAddProduct)
        toolbar.setNavigationOnClickListener { finish() }

        val ivPreview = findViewById<ImageView>(R.id.ivPreviewProduct)
        val edtName = findViewById<TextInputEditText>(R.id.edtProductName)
        val edtPrice = findViewById<TextInputEditText>(R.id.edtProductPrice)
        val spinner = findViewById<Spinner>(R.id.spinnerCategory)

        val categories = listOf("Oreo Box", "Snack & Biskuit", "Paket Bundling", "Minuman")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            if (bitmap != null) {
                ivPreview.setImageBitmap(bitmap)
                Toast.makeText(this, "Foto produk berhasil diambil!", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<MaterialButton>(R.id.btnTakeProductPhoto).setOnClickListener {
            cameraLauncher.launch(null)
        }

        findViewById<MaterialButton>(R.id.btnSaveProduct).setOnClickListener {
            val name = edtName.text.toString().trim()
            val price = edtPrice.text.toString().trim()
            if (name.isEmpty() || price.isEmpty()) {
                Toast.makeText(this, "Nama dan harga produk wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "Produk '$name' (${spinner.selectedItem}) tersimpan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}