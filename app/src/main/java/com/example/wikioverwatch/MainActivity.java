package com.example.wikioverwatch;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvMejorPuntaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHeroes = findViewById(R.id.btnHeroes);
        Button btnQuiz = findViewById(R.id.btnQuiz);
        Button btnCredits = findViewById(R.id.btnCredits);
        tvMejorPuntaje = findViewById(R.id.tvMejorPuntaje);

        btnHeroes.setOnClickListener(v -> startActivity(new Intent(this, HeroesActivity.class)));
        btnQuiz.setOnClickListener(v -> startActivity(new Intent(this, QuizActivity.class)));
        btnCredits.setOnClickListener(v -> startActivity(new Intent(this, CreditsActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarPuntaje();
    }

    private void actualizarPuntaje() {
        SharedPreferences prefs = getSharedPreferences("quiz_prefs", MODE_PRIVATE);
        int mejor = prefs.getInt("mejor_puntaje", 0);
        if (mejor > 0) {
            tvMejorPuntaje.setText("🏆 Mejor puntaje: " + mejor + " / 5");
            tvMejorPuntaje.setVisibility(View.VISIBLE);
        } else {
            tvMejorPuntaje.setVisibility(View.GONE);
        }
    }
}
