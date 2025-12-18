package com.example.personaldataapp.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.personaldataapp.data.AppDatabase
import com.example.personaldataapp.data.PersonEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PersonViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.get(app).personDao()

    val people = dao.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addPerson(p: PersonEntity) = viewModelScope.launch {
        dao.insert(p)
    }

    fun deleteById(id: Long) = viewModelScope.launch {
        dao.deleteById(id)
    }

    fun deleteAll() = viewModelScope.launch {
        dao.deleteAll()
    }
}