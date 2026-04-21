package com.example.mymailapp

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MailAdapter(private val mList: List<MailItems>) : RecyclerView.Adapter<MailAdapter.ViewHolder>() {

    companion object {
        var objekDiciptakan = 0
    }

    // Memegang referensi view untuk menghemat memori (Cache)
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val senderTV: TextView = itemView.findViewById(R.id.txt_sender)
        val subjectTV: TextView = itemView.findViewById(R.id.txt_subject)
        val bodyTV: TextView = itemView.findViewById(R.id.txt_body)
        val timeTV: TextView = itemView.findViewById(R.id.txt_time)
    }

    // Mencetak XML menjadi View
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        objekDiciptakan++
        // Log ini muncul HANYA jika sistem mengalokasikan RAM untuk objek baru
        Log.d("DEMO_RV", "🔥 CREATE: Objek XML ke-$objekDiciptakan diciptakan ke RAM!")

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mail, parent, false)
        return ViewHolder(view)
    }

    // Menyuntikkan data ke View
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mail = mList[position]

        // Log ini muncul setiap kali data baru disuntikkan ke tampilan (Binding)
        Log.d("DEMO_RV", "🔄 BINDING: Menyuntikkan data [${mail.sender}] ke posisi $position")

        holder.senderTV.text = mail.sender
        holder.subjectTV.text = mail.subject
        holder.bodyTV.text = mail.body
        holder.timeTV.text = mail.time
    }

    // Menghitung total data
    override fun getItemCount(): Int {
        return mList.size
    }
}