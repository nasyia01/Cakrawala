package com.app.cakrawala.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.app.cakrawala.R
import com.app.cakrawala.model.EventItem

class EventAdapter(
    private val context: Context,
    private val list: List<EventItem>
) : BaseAdapter() {

    override fun getCount(): Int = list.size
    override fun getItem(position: Int): Any = list[position]
    override fun getItemId(position: Int): Long = list[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context)
                .inflate(R.layout.item_event, parent, false)

            holder = ViewHolder(
                view.findViewById(R.id.ivEvent),
                view.findViewById(R.id.tvNamaEvent),
                view.findViewById(R.id.tvTanggal),
                view.findViewById(R.id.tvLokasi)
            )

            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val event = list[position]

        holder.img.setImageResource(event.imageResId)
        holder.nama.text = event.namaEvent
        holder.tanggal.text = event.tanggal
        holder.lokasi.text = event.lokasi

        return view
    }

    private data class ViewHolder(
        val img: ImageView,
        val nama: TextView,
        val tanggal: TextView,
        val lokasi: TextView
    )
}