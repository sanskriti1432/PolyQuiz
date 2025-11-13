package com.example.polyquiz;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText etRoll, etName;
    Spinner spBranch, spYear;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Background layout
        RelativeLayout layout = findViewById(R.id.rootLayout);

        // UI References
        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        spBranch = findViewById(R.id.spBranch);
        spYear = findViewById(R.id.spYear);
        btnLogin = findViewById(R.id.btnLogin);

        // 🔹 Branch Spinner List with Hint
        // Branch Spinner List
        String[] branches = {"CSE", "ECE", "ME", "EEE", "CIVIL"};
        ArrayAdapter<String> adapterBranch = new ArrayAdapter<>(
                this,
                R.layout.spinner_item,   // custom layout for white text
                branches
        );
        adapterBranch.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spBranch.setAdapter(adapterBranch);

// Year Spinner List
        String[] years = {"1st Year", "2nd Year", "3rd Year"};
        ArrayAdapter<String> adapterYear = new ArrayAdapter<>(
                this,
                R.layout.spinner_item,
                years
        );
        adapterYear.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spYear.setAdapter(adapterYear);

        spYear.setSelection(0);

        // 🔹 Login Button Click
        btnLogin.setOnClickListener(v -> {
            String roll = etRoll.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String branch = spBranch.getSelectedItem().toString();
            String year = spYear.getSelectedItem().toString();

            // Validation
            if (roll.isEmpty() || name.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (branch.equals("Select Branch") || year.equals("Select Year")) {
                Toast.makeText(MainActivity.this, "Please select Branch and Year", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!roll.matches("\\d+")) {
                Toast.makeText(MainActivity.this, "Roll number must be numeric", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ API Call
            RequestQueue queue = Volley.newRequestQueue(MainActivity.this);
            String url = "http://10.200.63.134:5000/register";

            JSONObject studentData = new JSONObject();
            try {
                studentData.put("rollNo", roll);
                studentData.put("name", name);
                studentData.put("branch", branch);
                studentData.put("year", year);
            } catch (Exception e) {
                e.printStackTrace();
            }

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                    Request.Method.POST,
                    url,
                    studentData,
                    response -> {
                        Log.d("API_RESPONSE", response.toString());
                        Toast.makeText(MainActivity.this, "Registered Successfully", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(MainActivity.this, QuizActivity.class);
                        i.putExtra("roll", roll);
                        i.putExtra("name", name);
                        i.putExtra("branch", branch);
                        i.putExtra("year", year);
                        startActivity(i);
                    },
                    error -> {
                        Log.e("API_ERROR", error.toString());
                        Toast.makeText(MainActivity.this,
                                "Error: " + error.toString(),
                                Toast.LENGTH_LONG).show();
                    }
            );

            queue.add(jsonObjectRequest);
        });
    }
}
