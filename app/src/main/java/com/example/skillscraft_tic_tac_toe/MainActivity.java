package com.example.skillscraft_tic_tac_toe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    public void firstActivity(View view) {
        Toast.makeText(this, "Let's Play", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, first.class);
        startActivity(intent);

    }

}

