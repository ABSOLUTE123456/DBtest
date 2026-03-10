package com.example.dbtest

import android.database.Cursor
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: SQLHelper
    private lateinit var listView: ListView
    private lateinit var adapter: SimpleCursorAdapter
    private lateinit var searchView: SearchView
    private lateinit var btnSearch: Button
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView1)
        searchView = findViewById(R.id.searchView)
        btnSearch = findViewById(R.id.btnSearch)
        dbHelper = SQLHelper(this)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        viewModel.searchResults.observe(this) { cursor ->
            updateList(cursor)
        }

        viewModel.loadAllData(dbHelper)

        btnSearch.setOnClickListener {
            val text = searchView.query.toString()
            viewModel.search(text)
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    viewModel.search(query)
                } else {
                    viewModel.loadAllData(dbHelper)
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    viewModel.loadAllData(dbHelper)
                }
                return false
            }
        })
    }

    private fun updateList(cursor: Cursor) {
        val from = arrayOf(SQLHelper.COLUMN_NAME, SQLHelper.COLUMN_AGE, SQLHelper.COLUMN_CAR)
        val to = intArrayOf(R.id.textName, R.id.textAge, R.id.textCar)

        if (::adapter.isInitialized) {
            adapter.changeCursor(cursor)
        } else {
            adapter = SimpleCursorAdapter(this, R.layout.list_item, cursor, from, to, 0)
            listView.adapter = adapter
        }
    }

    override fun onDestroy() {
        if (::adapter.isInitialized) {
            adapter.cursor?.close()
        }
        dbHelper.close()
        super.onDestroy()
    }
}