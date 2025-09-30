package io.ashkay.learnandroid.flow.heartrate

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import io.ashkay.learnandroid.databinding.HeartRateViewBinding
import io.ashkay.learnandroid.flow.heartrate.HeartBeatAdapter.ItemViewHolder

class HeartBeatAdapter : ListAdapter<HeartRate, ItemViewHolder>(DiffCallback())  {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        return ItemViewHolder(
            HeartRateViewBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ItemViewHolder(private val binding: HeartRateViewBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: HeartRate) {
            binding.heartRate.text = item.heartRate.toString()
            binding.status.text = item.state.toString()
        }
    }
}

class DiffCallback : DiffUtil.ItemCallback<HeartRate>() {
    override fun areItemsTheSame(oldItem: HeartRate, newItem: HeartRate): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: HeartRate, newItem: HeartRate): Boolean {
        return oldItem == newItem
    }
}