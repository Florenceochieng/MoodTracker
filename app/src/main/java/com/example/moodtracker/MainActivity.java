package com.example.moodtracker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText moodInput;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        moodInput = findViewById(R.id.moodInput);
        Button submitButton = findViewById(R.id.submitButton);
        resultText = findViewById(R.id.resultText);

        submitButton.setOnClickListener(v -> {
            String mood = moodInput.getText().toString().trim();

            if (mood.isEmpty()) {
                resultText.setText(R.string.error_empty_mood);
            } else {
                resultText.setText(getString(R.string.mood_result, mood));
            }
        });
    }
}
