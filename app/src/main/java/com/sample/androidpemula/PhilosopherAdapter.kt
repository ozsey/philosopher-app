package com.sample.androidpemula

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PhilosopherAdapter(
    private val philosophers: List<Philosopher>,
    private val onItemClick: (Philosopher) -> Unit
) : RecyclerView.Adapter<PhilosopherAdapter.PhilosopherViewHolder>() {

    inner class PhilosopherViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imgPhilosopher: ImageView = itemView.findViewById(R.id.img_philosopher)
        private val tvName: TextView = itemView.findViewById(R.id.tv_philosopher_name)
        private val tvEra: TextView = itemView.findViewById(R.id.tv_philosopher_era)
        private val tvOverview: TextView = itemView.findViewById(R.id.tv_philosopher_overview)

        fun bind(philosopher: Philosopher) {
            tvName.text = philosopher.name
            tvEra.text = philosopher.era
            tvOverview.text = philosopher.overview

            Glide.with(itemView.context)
                .load(philosopher.photoUrl)
                .placeholder(android.R.color.darker_gray)
                .error(android.R.color.darker_gray)
                .into(imgPhilosopher)

            itemView.setOnClickListener {
                onItemClick(philosopher)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhilosopherViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_philosopher, parent, false)
        return PhilosopherViewHolder(view)
    }

    override fun onBindViewHolder(holder: PhilosopherViewHolder, position: Int) {
        holder.bind(philosophers[position])
    }

    override fun getItemCount(): Int = philosophers.size
}
