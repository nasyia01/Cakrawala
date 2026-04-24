package com.app.cakrawala.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.app.cakrawala.R
import com.app.cakrawala.data.EventRepository

class EventDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_detail)

        val eventId = intent.getIntExtra("EVENT_ID", -1)
        val event = EventRepository.getEventById(eventId)

        if (event == null) {
            Toast.makeText(this, "Event tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val img = findViewById<ImageView>(R.id.imgDetail)
        val nama = findViewById<TextView>(R.id.tvNamaDetail)
        val penyelenggara = findViewById<TextView>(R.id.tvPenyelenggara)
        val tanggal = findViewById<TextView>(R.id.tvTanggalDetail)
        val lokasi = findViewById<TextView>(R.id.tvLokasiDetail)
        val kategori = findViewById<TextView>(R.id.tvKategori)
        val deskripsi = findViewById<TextView>(R.id.tvDeskripsi)
        val btn = findViewById<Button>(R.id.btnDaftar)

        img.setImageResource(event.imageResId)
        nama.text = event.namaEvent
        penyelenggara.text = "Penyelenggara: ${event.penyelenggara}"
        tanggal.text = "Tanggal: ${event.tanggal}"
        lokasi.text = "Lokasi: ${event.lokasi}"
        kategori.text = "Kategori: ${event.kategori}"
        deskripsi.text = event.deskripsi

        btn.setOnClickListener {
            Toast.makeText(
                this,
                "Berhasil daftar ke ${event.namaEvent}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}