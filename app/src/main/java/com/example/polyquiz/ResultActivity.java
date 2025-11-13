package com.example.polyquiz;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONObject;
import android.content.Intent;
import android.widget.Button;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult, tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        tvDetails = findViewById(R.id.tvDetails);

        // Data from QuizActivity
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);
        String name = getIntent().getStringExtra("name");
        String roll = getIntent().getStringExtra("roll");
        String branch = getIntent().getStringExtra("branch");
        // ✅ Backend me score update karna
        String url = "http://10.200.63.134:5000/update-score";  // emulator ke liye

        RequestQueue queue = Volley.newRequestQueue(this);

        JSONObject postData = new JSONObject();
        try {
            postData.put("rollNo", roll);
            postData.put("score", score);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, postData,
                response -> {
                    Toast.makeText(this, "Score updated on server", Toast.LENGTH_SHORT).show();
                },
                error -> {
                    Toast.makeText(this, "Error updating score: " + error.toString(), Toast.LENGTH_SHORT).show();
                });

        queue.add(request);


        // Show result
        tvResult.setText("Score: " + score + " / " + total);
        tvDetails.setText("Name: " + name + "\nRoll: " + roll + "\nBranch: " + branch);
        Button btnLeaderboard = findViewById(R.id.btnLeaderboard);
        btnLeaderboard.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, LeaderboardActivity.class);
            intent.putExtra("branch", branch); // 👈 yeh add kiya
            startActivity(intent);
        });
    }
}