package com.app.cakrawala.data

import com.app.cakrawala.R
import com.app.cakrawala.model.EventItem

object EventRepository {

    private val eventList = listOf(
        EventItem(
            id = 1,
            namaEvent = "Pintar Memilih Magang",
            penyelenggara = "Informatika",
            tanggal = "20 April 2026",
            lokasi = "Aula Kampus Cakrawala",
            deskripsi = "Seminar membahas strategi dan tips memilih program magang yang berkualitas",
            imageResId = R.drawable.event1,
            kategori = "Seminar"
        ),
        EventItem(
            id = 2,
            namaEvent = "Public Speaking",
            penyelenggara = "Himpunan Mahasiswa",
            tanggal = "15 Mei 2026",
            lokasi = "Auditorium",
            deskripsi = "Pelajari teknik, latihan langsung, dan pola pikir unggul untuk mengatasi rasa gugup saat berbicara di depan umum.",
            imageResId = R.drawable.event2,
            kategori = "Workshop"
        ),
        EventItem(
            id = 3,
            namaEvent = "Lomba Debat Mahasiswa",
            penyelenggara = "Design Club",
            tanggal = "18 April 2026",
            lokasi = "Gedung Serbaguna",
            deskripsi = "Ikuti debat dengan mosi: Pendidikan Karakter vs Akademik. Mana yang lebih penting?",
            imageResId = R.drawable.event3,
            kategori = "Lomba"
        ),
        EventItem(
            id = 4,
            namaEvent = "Seminar Kewirausahaan",
            penyelenggara = "Ekonomi Bisnis",
            tanggal = "17 April 2026",
            lokasi = "Auditorium",
            deskripsi = "Belajar memulai bisnis dari modal kecil hingga berkembang.",
            imageResId = R.drawable.event4,
            kategori = "Seminar"
        )
    )

    fun getEvents(): List<EventItem> = eventList

    fun getEventById(id: Int): EventItem? {
        return eventList.find { it.id == id }
    }
}