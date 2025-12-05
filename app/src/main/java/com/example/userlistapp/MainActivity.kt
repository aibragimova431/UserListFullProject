package com.example.userlistapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userlistapp.databinding.ActivityMainBinding
import com.example.userlistapp.ui.UserAdapter
import com.example.userlistapp.viewmodel.UiState
import com.example.userlistapp.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val vm: UserViewModel by viewModels()
    private val adapter = UserAdapter { user -> Toast.makeText(this, user.name, Toast.LENGTH_SHORT).show() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        binding.swipe.setOnRefreshListener { vm.loadUsers() }

        vm.uiState.observe(this) { state ->
            when (state) {
                is UiState.Loading -> { binding.progress.visibility = View.VISIBLE; binding.swipe.isRefreshing = false }
                is UiState.Success -> { binding.progress.visibility = View.GONE; adapter.submitList(state.users); binding.swipe.isRefreshing = false }
                is UiState.Error -> { binding.progress.visibility = View.GONE; binding.swipe.isRefreshing = false; Toast.makeText(this, "Error: ${state.message}", Toast.LENGTH_LONG).show() }
            }
        }

        vm.loadUsers()
    }
}
