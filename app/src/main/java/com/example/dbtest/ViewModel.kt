package com.example.dbtest

import android.database.Cursor
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    private val _searchResults = MutableLiveData<Cursor>()
    val searchResults: LiveData<Cursor> = _searchResults

    private var currentDbHelper: SQLHelper? = null

    fun loadAllData(dbHelper: SQLHelper) {
        currentDbHelper = dbHelper
        val cursor = dbHelper.getAllDataFromTable1()
        _searchResults.postValue(cursor)
    }

    fun search(query: String) {
        currentDbHelper?.let { dbHelper ->
            val cursor = if (query.isEmpty()) {
                dbHelper.getAllDataFromTable1()
            } else {
                dbHelper.searchByName(query)
            }
            _searchResults.postValue(cursor)
        }
    }

    override fun onCleared() {
        super.onCleared()
        _searchResults.value?.let { cursor ->
            if (!cursor.isClosed) {
                cursor.close()
            }
        }
    }
}