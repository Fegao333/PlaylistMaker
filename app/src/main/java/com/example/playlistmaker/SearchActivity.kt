package com.example.playlistmaker

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var nothingFoundPlaceholder: View
    private lateinit var connectionErrorPlaceholder: View
    private lateinit var refreshButton: Button
    private val tracks = mutableListOf<Track>()
    private lateinit var adapter: TrackAdapter
    fun searchTracks(query: String){NetworkClient.api.search(query).enqueue(object :
        Callback<TrackResponse> {
        override fun onResponse(
            call: Call<TrackResponse>,
            response: Response<TrackResponse>
        ) {
            if (response.isSuccessful) {
                val results = response.body()?.results
                if (!results.isNullOrEmpty()) {
                    tracks.clear()
                    recyclerView.visibility = View.VISIBLE
                    nothingFoundPlaceholder.visibility = View.GONE
                    connectionErrorPlaceholder.visibility = View.GONE
                    tracks.addAll(results)
                    adapter.notifyDataSetChanged()

                } else {
                    recyclerView.visibility = View.GONE
                    tracks.clear()
                    nothingFoundPlaceholder.visibility = View.VISIBLE
                    connectionErrorPlaceholder.visibility = View.GONE
                    adapter.notifyDataSetChanged()
                }
            } else {
                connectionErrorPlaceholder.visibility = View.VISIBLE
                nothingFoundPlaceholder.visibility = View.GONE
                tracks.clear()
                recyclerView.visibility = View.GONE
                adapter.notifyDataSetChanged()
            }//в этот else можно попасть только при ответе 403 и 500, но его надо обязательно прописать, иначе экран останется пустым
        }

        override fun onFailure(call: Call<TrackResponse>, t: Throwable) {
            connectionErrorPlaceholder.visibility = View.VISIBLE
            nothingFoundPlaceholder.visibility = View.GONE
            tracks.clear()
            recyclerView.visibility = View.GONE
            adapter.notifyDataSetChanged()
        }
    })
    }
    private var searchText: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)
        recyclerView = findViewById<RecyclerView>(R.id.tracksRecyclerView)
        refreshButton = findViewById<Button>(R.id.refreshButton)
        nothingFoundPlaceholder = findViewById<LinearLayout>(R.id.nothingFoundPlaceholder)
        connectionErrorPlaceholder = findViewById<LinearLayout>(R.id.connectionErrorPlaceholder)
        val backSearchButton = findViewById<ImageButton>(R.id.backSearch)
        val clearButton = findViewById<ImageView>(R.id.clearIcon)
        val editText = findViewById<EditText>(R.id.searchEditText)
        adapter = TrackAdapter(tracks)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)


        backSearchButton.setOnClickListener {
            finish()
        }



        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        editText.doOnTextChanged { text, _, _, _ ->
            searchText = text.toString()

            if (text.isNullOrEmpty()) {
                clearButton.visibility = View.GONE
            } else {
                clearButton.visibility = View.VISIBLE
            }
        }
        editText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                if (editText.text.isNotEmpty()) {
                    searchTracks(editText.text.toString())
                }
                true
            }
            false
        }

refreshButton.setOnClickListener {
    searchTracks(editText.text.toString())
    connectionErrorPlaceholder.visibility = View.GONE}
        clearButton.setOnClickListener {
            tracks.clear()
            adapter.notifyDataSetChanged()
            recyclerView.visibility = View.GONE
            connectionErrorPlaceholder.visibility = View.GONE
            nothingFoundPlaceholder.visibility = View.GONE
            editText.text.clear()
            val inputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.hideSoftInputFromWindow(editText.windowToken, 0)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("SEARCH_TEXT", searchText)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        val restoredText = savedInstanceState.getString("SEARCH_TEXT", "")
        val search = findViewById<EditText>(R.id.searchEditText)
        search.setText(restoredText)
    }
}