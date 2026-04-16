package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private static final String TAG = "ResultActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        Log.d(TAG, "onCreate called");

        // Receive passed data
        int score    = getIntent().getIntExtra("SCORE", 0);
        int total    = getIntent().getIntExtra("TOTAL", 5);
        String name  = getIntent().getStringExtra("USER_NAME");

        TextView tvCongrats = findViewById(R.id.tvCongrats);
        TextView tvScore    = findViewById(R.id.tvScore);
        Button btnRestart   = findViewById(R.id.btnRestart);

        tvCongrats.setText("Well done, " + name + "!");
        tvScore.setText("Your Score: " + score + "/" + total);

        Toast.makeText(this, "You scored " + score + " out of " + total, Toast.LENGTH_LONG).show();

        btnRestart.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // clears back stack
            startActivity(intent);
        });
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy"); }
}