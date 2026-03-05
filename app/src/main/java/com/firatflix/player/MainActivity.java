package com.firatflix.player;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText streamInput;
    Button playButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        streamInput = findViewById(R.id.streamInput);
        playButton = findViewById(R.id.playButton);

        playButton.setOnClickListener(v -> {
            String url = streamInput.getText().toString();

            Intent intent = new Intent(this, PlayerActivity.class);
            intent.putExtra("stream", url);

            startActivity(intent);
        });
    }
}