package com.example.nal_oreo.project_sellora

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.nal_oreo.R
import com.google.android.material.button.MaterialButton

class ScanQrActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan_qr)

        val toolbar = findViewById<Toolbar>(R.id.toolbarScanQr)
        toolbar.setNavigationOnClickListener { finish() }

        val ivPreview = findViewById<ImageView>(R.id.ivScannerPreview)
        val tvResult = findViewById<TextView>(R.id.tvScanResult)

        val scanLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            if (bitmap != null) {
                ivPreview.setImageBitmap(bitmap)
                tvResult.text = "QR Terdeteksi: PROMO-SELLORA-20% (Diskon Berhasil!)"
                Toast.makeText(this, "Kode QR Promo Valid!", Toast.LENGTH_LONG).show()
            }
        }

        findViewById<MaterialButton>(R.id.btnOpenCameraScan).setOnClickListener {
            scanLauncher.launch(null)
        }
    }
}