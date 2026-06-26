package com.example.task3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    var recyclerView: RecyclerView? = null

    @Override
    protected fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.setLayoutManager(LinearLayoutManager(this))

        val apiService: ApiService = RetrofitClient
            .getRetrofitInstance()
            .create(ApiService::class.java)

        apiService.getUsers().enqueue(object : Callback<List<User?>?>() {
            @Override
            fun onResponse(
                call: Call<List<User?>?>?,
                response: Response<List<User?>?>
            ) {
                recyclerView.setAdapter(
                    UserAdapter(response.body())
                )
            }

            @Override
            fun onFailure(call: Call<List<User?>?>?, t: Throwable) {
                t.printStackTrace()
            }
        })
    }
}