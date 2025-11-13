package com.example.polyquiz;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    ListView listView;
    List<Student> studentsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        listView = findViewById(R.id.listView);

        fetchLeaderboard();
    }

    private void fetchLeaderboard() {
        String branch = getIntent().getStringExtra("branch");
        String url = "http://10.200.63.134:5000/leaderboard/" + branch;

        // backend API

        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<Student>>() {}.getType();
                    studentsList = gson.fromJson(response, listType);

                    List<String> displayList = new ArrayList<>();
                    int rank = 1;
                    for (Student s : studentsList) {
                        displayList.add(rank + ". " + s.getName() +
                                " (" + s.getRollNo() + ", " + s.getBranch() + ") → Score: " + s.getScore());
                        rank++;
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                            android.R.layout.simple_list_item_1, displayList);
                    listView.setAdapter(adapter);
                },
                error -> {
                    Toast.makeText(this, "Error fetching leaderboard", Toast.LENGTH_SHORT).show();
                    Log.e("LEADERBOARD_ERROR", error.toString());
                });

        queue.add(stringRequest);
    }
}
