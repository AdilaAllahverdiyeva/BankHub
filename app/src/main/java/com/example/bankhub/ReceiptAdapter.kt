package com.example.bankhub

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReceiptAdapter(
    private var list: List<ReceiptModel>,
    private val onItemClick: (ReceiptModel) -> Unit
) : RecyclerView.Adapter<ReceiptAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {

        val title: TextView = view.findViewById(R.id.tvTitle)
        val date: TextView = view.findViewById(R.id.tvDate)
        val amount: TextView = view.findViewById(R.id.tvAmount)
        val image: ImageView = view.findViewById(R.id.imgLogo1)

        init {
            view.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(list[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.rv_check_item, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.date.text = item.date
        holder.amount.text = item.amount
        holder.image.setImageResource(item.image)

        when (item.status) {
            CheckStatus.RETURNED -> {
                holder.amount.setTextColor(
                    holder.itemView.context.getColor(R.color.bankhub_red)
                )
            }

            CheckStatus.PENDING -> {
                holder.amount.setTextColor(
                    holder.itemView.context.getColor(R.color.bankhub_orange)
                )
            }

            CheckStatus.CANCELLED -> {
                holder.amount.setTextColor(
                    holder.itemView.context.getColor(R.color.bankhub_green)
                )
            }
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<ReceiptModel>) {
        list = newList
        notifyDataSetChanged()
    }
}