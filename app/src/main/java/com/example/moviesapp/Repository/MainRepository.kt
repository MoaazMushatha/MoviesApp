package com.example.moviesapp.Repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.moviesapp.Domain.FilmItemModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import android.util.Log


class MainRepository {
    private val firebaseDatabase = FirebaseDatabase.getInstance()

    fun loadUpcoming(): LiveData<MutableList<FilmItemModel>> { //LiveData is data live and change

        val listData = MutableLiveData<MutableList<FilmItemModel>>()

        val ref = firebaseDatabase.getReference("Upcoming")

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) { //snapshot is data

                val lists = mutableListOf<FilmItemModel>()

                for (childSnapshot in snapshot.children) {
                    val item = childSnapshot.getValue(FilmItemModel::class.java)
                    item?.let { lists.add(it) }
                }
                listData.value = lists
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("MainRepository", "Failed to load upcoming: ${error.message}", error.toException())
            }
        })
        return listData
    }

    fun loadItems(): LiveData<MutableList<FilmItemModel>> { //LiveData is data live and change

        val listData = MutableLiveData<MutableList<FilmItemModel>>()

        val ref = firebaseDatabase.getReference("Items")

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) { //snapshot is data

                val lists = mutableListOf<FilmItemModel>()

                for (childSnapshot in snapshot.children) {
                    val item = childSnapshot.getValue(FilmItemModel::class.java)
                    item?.let { lists.add(it) }
                }
                listData.value = lists
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("MainRepository", "Failed to load items: ${error.message}", error.toException())
            }
        })
        return listData
    }
}
