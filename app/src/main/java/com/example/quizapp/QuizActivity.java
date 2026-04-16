package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private static final String TAG = "QuizActivity";
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private String userName;

    private TextView tvQuestion, tvProgress;
    private RadioGroup radioGroup;
    private RadioButton rb0, rb1, rb2, rb3;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);
        Log.d(TAG, "onCreate called");

        // Receive passed data
        userName = getIntent().getStringExtra("USER_NAME");
        Toast.makeText(this, "Good luck, " + userName + "!", Toast.LENGTH_SHORT).show();

        tvQuestion = findViewById(R.id.tvQuestion);
        tvProgress = findViewById(R.id.tvProgress);
        radioGroup  = findViewById(R.id.radioGroup);
        rb0 = findViewById(R.id.rb0);
        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        btnNext = findViewById(R.id.btnNext);

        setupQuestions();
        loadQuestion();

        btnNext.setOnClickListener(v -> {
            int selected = radioGroup.getCheckedRadioButtonId();
            if (selected == -1) {
                Toast.makeText(this, "Please select an answer!", Toast.LENGTH_SHORT).show();
                return;
            }
            int selectedIndex = getSelectedIndex(selected);
            if (selectedIndex == questions.get(currentIndex).getCorrectIndex()) {
                score++;
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
            }
            currentIndex++;
            if (currentIndex < questions.size()) {
                loadQuestion();
            } else {
                // Explicit Intent + passing data to ResultActivity
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("SCORE", score);
                intent.putExtra("TOTAL", questions.size());
                intent.putExtra("USER_NAME", userName);
                startActivity(intent);
                finish();
            }
        });
    }

    private void setupQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question("What is the capital of France?",
                new String[]{"London", "Paris", "Berlin", "Rome"}, 1));
        questions.add(new Question("Which planet is closest to the Sun?",
                new String[]{"Earth", "Venus", "Mercury", "Mars"}, 2));
        questions.add(new Question("What is 7 x 8?",
                new String[]{"54", "56", "64", "48"}, 1));
        questions.add(new Question("Which language runs on the JVM?",
                new String[]{"Python", "Swift", "Java", "C++"}, 2));
        questions.add(new Question("What does HTML stand for?",
                new String[]{"HyperText Markup Language", "HighText Machine Language",
                        "HyperText Machine Learning", "None of these"}, 0));
    }

    private void loadQuestion() {
        Question q = questions.get(currentIndex);
        tvProgress.setText("Question " + (currentIndex + 1) + "/" + questions.size());
        tvQuestion.setText(q.getQuestion());
        rb0.setText(q.getOptions()[0]);
        rb1.setText(q.getOptions()[1]);
        rb2.setText(q.getOptions()[2]);
        rb3.setText(q.getOptions()[3]);
        radioGroup.clearCheck();
    }

    private int getSelectedIndex(int selectedId) {
        if (selectedId == R.id.rb0) return 0;
        if (selectedId == R.id.rb1) return 1;
        if (selectedId == R.id.rb2) return 2;
        return 3;
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy"); }
}