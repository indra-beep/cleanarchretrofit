package com.example.retrofit.presentation.ui.main

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofit.R
import com.example.retrofit.databinding.ActivityMainBinding
import com.example.retrofit.presentation.adapter.UserAdapter
import com.example.retrofit.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

//Pengerjaan terakhir : 30/07/2025 18:30
//NIM                 : 10122334
//NAMA                : Berry Abdul Ghany
//KELAS               : PA-4

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val mainViewModel: MainViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = UserAdapter(mutableListOf())

        binding.rvUsers.setHasFixedSize(true)
        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        observeViewModel()
        mainViewModel.getUsers("1")
    }

    private fun observeViewModel() {
        mainViewModel.users.observe(this) { users ->
            users?.let {
                adapter.clear()
                for (data in it) {
                    adapter.addUser(data)
                }
            }
        }

        mainViewModel.isLoading.observe(this) { isLoading ->
            // Anda bisa menambahkan logika untuk menampilkan/menyembunyikan ProgressBar di sini
            // binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        mainViewModel.errorMessage.observe(this) { errorMessage ->
            errorMessage?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }
    }
}