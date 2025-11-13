package com.example.polyquiz;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;


public class QuizActivity extends AppCompatActivity {

    TextView tvQuestion;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button btnNext;

    List<Question> questions;  // server se aayenge
    int currentIndex = 0;      // konsa question chal raha hai
    int score = 0;             // correct answers count

    String branch, name, roll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // ✅ Step 2: IDs link karo
        tvQuestion = findViewById(R.id.tvQuestion);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        btnNext = findViewById(R.id.btnNext);

        // ✅ Data from MainActivity
        roll = getIntent().getStringExtra("roll");
        name = getIntent().getStringExtra("name");
        branch = getIntent().getStringExtra("branch");

        // ✅ API se questions fetch karo
        fetchQuestions(branch);

        // ✅ Step 4: Next Button ka logic yahin likhna hai
        btnNext.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedOption = findViewById(selectedId);
            String answer = selectedOption.getText().toString();

            // correct check
            if (answer.equals(questions.get(currentIndex).getAnswer())) {
                score++;
            }

            currentIndex++;

            if (currentIndex < questions.size()) {
                showQuestion(currentIndex); // next question
            } else {
                // ✅ quiz khatam
                Toast.makeText(this, "Quiz Finished! Score: " + score, Toast.LENGTH_LONG).show();

                // ResultActivity kholna
                Intent i = new Intent(QuizActivity.this, ResultActivity.class);
                i.putExtra("score", score);
                i.putExtra("total", questions.size());
                i.putExtra("name", name);
                i.putExtra("roll", roll);
                i.putExtra("branch", branch);
                startActivity(i);
                finish();
            }
        });
    }

    // ✅ Step 3: Question dikhane ka method
    private void showQuestion(int index) {
        if (index < questions.size()) {
            Question q = questions.get(index);
            tvQuestion.setText(q.getQuestion());
            option1.setText(q.getOptions().get(0));
            option2.setText(q.getOptions().get(1));
            option3.setText(q.getOptions().get(2));
            option4.setText(q.getOptions().get(3));
            optionsGroup.clearCheck();
        }
    }

    // ✅ fetchQuestions() ke andar last me showQuestion(0) call karo
    private void fetchQuestions(String branch) {
        String url = "http://10.200.63.134:5000/quiz/" + branch;

        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    Gson gson = new Gson();
                    Type listType = new TypeToken<List<Question>>() {}.getType();
                    questions = gson.fromJson(response, listType);

                    if (questions != null && !questions.isEmpty()) {
                        showQuestion(0);
                    } else {
                        Toast.makeText(this, "No questions found!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error: " + error.toString(), Toast.LENGTH_LONG).show());

        queue.add(stringRequest);
    }
}
