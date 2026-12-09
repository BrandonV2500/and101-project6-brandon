package com.brandon.characterexplorer

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import okhttp3.Headers
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private val characterList = mutableListOf<Character>()
    private lateinit var characterAdapter: CharacterAdapter
    private val client = AsyncHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewCharacters)
        characterAdapter = CharacterAdapter(characterList)
        recyclerView.adapter = characterAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchCharacters()
    }

    private fun fetchCharacters() {
        val url = "https://rickandmortyapi.com/api/character?page=1"
        client.get(url, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                try {
                    val jsonObject = json.jsonObject
                    val resultsArray = jsonObject.getJSONArray("results")
                    for (i in 0 until resultsArray.length()) {
                        val characterObj = resultsArray.getJSONObject(i)
                        val name = characterObj.optString("name", "Unknown")
                        val species = characterObj.optString("species", "Unknown")
                        val status = characterObj.optString("status", "Unknown")
                        val image = characterObj.optString("image", "")

                        characterList.add(Character(name, species, status, image))
                    }
                    characterAdapter.notifyDataSetChanged()
                } catch (e: JSONException) {
                    Log.e("MainActivity", "JSON parsing error", e)
                    Toast.makeText(this@MainActivity, "Error parsing character list", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers,
                response: String,
                throwable: Throwable?
            ) {
                Log.e("MainActivity", "API request failed with status code $statusCode", throwable)
                Toast.makeText(this@MainActivity, "Failed to load characters (Error $statusCode)", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
