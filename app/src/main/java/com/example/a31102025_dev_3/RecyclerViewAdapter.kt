package com.example.a31102025_dev_3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.a31102025_dev_3.databinding.ListItemBinding
import com.example.a31102025_dev_3.models.UserPost

class RecyclerViewAdapter
    : ListAdapter<UserPost, RecyclerViewAdapter.MyViewHolder>(DiffUtilsCallback()){

    inner class MyViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView){
        val binding = ListItemBinding.bind(itemView)
        fun bind(item : UserPost) = with(binding) {
            userNameTV.text = item.name
            userDetailsTV.text = item.details
            Glide.with(binding.root).load(item.image).into(userImageView)
        }
    }

    class DiffUtilsCallback : DiffUtil.ItemCallback<UserPost>(){
        override fun areItemsTheSame(oldItem: UserPost, newItem: UserPost): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: UserPost, newItem: UserPost): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item,parent,false)
        return MyViewHolder(view) // დახატვა
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position)) // შევსება
    }
}