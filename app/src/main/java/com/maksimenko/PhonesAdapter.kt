package com.maksimenko

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PhonesAdapter : RecyclerView.Adapter<PhonesAdapter.PhonesViewHolder>() {

    private var mPhonesList: ArrayList<PhoneModel> = ArrayList()

    fun setupPhones(phonesList: ArrayList<PhoneModel>) {
        mPhonesList.clear()
        mPhonesList.addAll(phonesList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhonesViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val itemView = inflater.inflate(R.layout.recyclerview_item, parent, false)
        return PhonesViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: PhonesViewHolder, position: Int) {
        holder.bind(mPhonesList[position])
    }

    override fun getItemCount(): Int {
        return mPhonesList.size
    }

    class PhonesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val phoneName: TextView = itemView.findViewById(R.id.textViewPhoneName)
        private val price: TextView = itemView.findViewById(R.id.textViewPrice)
        private val date: TextView = itemView.findViewById(R.id.textViewDate)
        private val score: TextView = itemView.findViewById(R.id.textViewScore)

        fun bind(phone: PhoneModel) {
            phoneName.text = phone.name
            price.text = phone.price
            date.text = phone.date
            score.text = phone.score
        }
    }
}