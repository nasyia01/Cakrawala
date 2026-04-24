package com.app.cakrawala.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.app.cakrawala.R
import com.app.cakrawala.adapter.EventAdapter
import com.app.cakrawala.data.EventRepository

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewEvent)

        val events = EventRepository.getEvents()
        val adapter = EventAdapter(this, events)

        listView.adapter = adapter

        // 🔥 Klik item → kirim ID saja
        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedEvent = events[position]

            val intent = Intent(this, EventDetailActivity::class.java)
            intent.putExtra("EVENT_ID", selectedEvent.id)
            startActivity(intent)
        }
    }
}