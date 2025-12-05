package com.example.userlistapp.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.userlistapp.databinding.ItemUserBinding
import com.example.userlistapp.model.User

class UserAdapter(private val onClick: (User) -> Unit = {}) :
    ListAdapter<User, UserAdapter.UserVH>(UserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserVH {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserVH(binding)
    }

    override fun onBindViewHolder(holder: UserVH, position: Int) = holder.bind(getItem(position))

    inner class UserVH(private val b: ItemUserBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(user: User) {
            b.tvName.text = user.name
            b.tvEmail.text = user.email
            if (!user.avatar.isNullOrBlank()) Glide.with(b.imgAvatar.context).load(user.avatar).into(b.imgAvatar)
            else b.imgAvatar.setImageResource(android.R.drawable.sym_def_app_icon)
            b.root.setOnClickListener { onClick(user) }
        }
    }

    class UserDiffCallback : DiffUtil.ItemCallback<User>() {
        override fun areItemsTheSame(old: User, new: User) = old.id == new.id
        override fun areContentsTheSame(old: User, new: User) = old == new
    }
}
