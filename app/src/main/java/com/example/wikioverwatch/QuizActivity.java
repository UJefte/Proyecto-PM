package com.example.wikioverwatch;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import com.example.wikioverwatch.models.Hero;
import com.example.wikioverwatch.repositories.HeroRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private View layoutQuiz, layoutResultados;
    private TextView tvPreguntaNum, tvTimer, tvPuntajeFinal, tvMensajeResultado;
    private ImageView ivHeroQuiz;
    private ProgressBar progressBarTimer;
    private Button[] btnOptions = new Button[4];
    
    private List<Hero> listaHeroes;
    private List<Hero> preguntasRonda;
    private int preguntaActual = 0;
    private int puntaje = 0;
    private CountDownTimer timer;
    private final int TIEMPO_POR_PREGUNTA = 15000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        listaHeroes = HeroRepository.getHeroes(this);
        iniciarJuego();
    }

    private void initViews() {
        layoutQuiz = findViewById(R.id.layoutQuiz);
        layoutResultados = findViewById(R.id.layoutResultados);
        tvPreguntaNum = findViewById(R.id.tvPreguntaNum);
        tvTimer = findViewById(R.id.tvTimer);
        ivHeroQuiz = findViewById(R.id.ivHeroQuiz);
        progressBarTimer = findViewById(R.id.progressBarTimer);
        
        btnOptions[0] = findViewById(R.id.btnOpt1);
        btnOptions[1] = findViewById(R.id.btnOpt2);
        btnOptions[2] = findViewById(R.id.btnOpt3);
        btnOptions[3] = findViewById(R.id.btnOpt4);

        tvPuntajeFinal = findViewById(R.id.tvPuntajeFinal);
        tvMensajeResultado = findViewById(R.id.tvMensajeResultado);

        findViewById(R.id.btnReintentar).setOnClickListener(v -> iniciarJuego());
        findViewById(R.id.btnMenuPrincipal).setOnClickListener(v -> finish());
    }

    private void iniciarJuego() {
        preguntaActual = 0;
        puntaje = 0;
        layoutQuiz.setVisibility(View.VISIBLE);
        layoutResultados.setVisibility(View.GONE);
        
        List<Hero> shuffleList = new ArrayList<>(listaHeroes);
        Collections.shuffle(shuffleList);
        preguntasRonda = shuffleList.subList(0, 5);
        
        cargarPregunta(0);
    }

    private void cargarPregunta(int indice) {
        if (indice >= 5) {
            mostrarResultados();
            return;
        }

        preguntaActual = indice;
        Hero correcto = preguntasRonda.get(indice);
        
        Glide.with(this).load(correcto.getImagenResId()).into(ivHeroQuiz);
        tvPreguntaNum.setText("Pregunta " + (indice + 1) + " de 5");

        List<String> opciones = new ArrayList<>();
        opciones.add(correcto.getNombre());
        
        List<Hero> incorrectos = new ArrayList<>(listaHeroes);
        incorrectos.remove(correcto);
        Collections.shuffle(incorrectos);
        for (int i = 0; i < 3; i++) opciones.add(incorrectos.get(i).getNombre());
        Collections.shuffle(opciones);

        for (int i = 0; i < 4; i++) {
            btnOptions[i].setText(opciones.get(i));
            btnOptions[i].setEnabled(true);
            btnOptions[i].setBackgroundTintList(null);
            btnOptions[i].setBackgroundColor(Color.parseColor("#1A2035")); 
            
            String seleccion = opciones.get(i);
            btnOptions[i].setOnClickListener(v -> validarRespuesta(seleccion, correcto.getNombre(), (Button) v));
        }

        startTimer();
    }

    private void validarRespuesta(String seleccion, String correcta, Button btnSeleccionado) {
        if (timer != null) timer.cancel();
        for (Button b : btnOptions) b.setEnabled(false);

        boolean esCorrecto = seleccion.equals(correcta);
        if (esCorrecto) {
            if (btnSeleccionado != null) {
                btnSeleccionado.setBackgroundColor(Color.parseColor("#1A4731"));
                btnSeleccionado.setText("¡CORRECTO!");
            }
            puntaje++;
        } else {
            if (btnSeleccionado != null) btnSeleccionado.setBackgroundColor(Color.parseColor("#4A1A1A"));
            for (Button b : btnOptions) {
                if (b.getText().toString().equals(correcta)) {
                    b.setBackgroundColor(Color.parseColor("#1A4731"));
                }
            }
        }

        new Handler().postDelayed(() -> cargarPregunta(preguntaActual + 1), 1500);
    }

    private void startTimer() {
        if (timer != null) timer.cancel();
        progressBarTimer.setProgress(TIEMPO_POR_PREGUNTA);
        
        timer = new CountDownTimer(TIEMPO_POR_PREGUNTA, 100) {
            @Override
            public void onTick(long millisUntilFinished) {
                progressBarTimer.setProgress((int) millisUntilFinished);
                tvTimer.setText("00:" + String.format("%02d", millisUntilFinished / 1000));
            }
            @Override
            public void onFinish() {
                validarRespuesta("", preguntasRonda.get(preguntaActual).getNombre(), null);
            }
        }.start();
    }

    private void mostrarResultados() {
        layoutQuiz.setVisibility(View.GONE);
        layoutResultados.setVisibility(View.VISIBLE);
        tvPuntajeFinal.setText(puntaje + " / 5");
        
        String mensaje = "";
        switch (puntaje) {
            case 0: mensaje = "¿Ni uno? Hay que repasar la wiki... 😅"; break;
            case 1: mensaje = "Casi... ¡sigue intentándolo!"; break;
            case 2: mensaje = "No está mal, pero puedes mejorar."; break;
            case 3: mensaje = "¡Buen trabajo! Conoces a los héroes."; break;
            case 4: mensaje = "¡Casi perfecto! Eres un gran fan."; break;
            case 5: mensaje = "¡PERFECTO! ¡Eres un verdadero experto!"; break;
        }
        tvMensajeResultado.setText(mensaje);

        SharedPreferences prefs = getSharedPreferences("quiz_prefs", MODE_PRIVATE);
        int mejor = prefs.getInt("mejor_puntaje", 0);
        if (puntaje > mejor) {
            prefs.edit().putInt("mejor_puntaje", puntaje).apply();
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        if (timer != null) timer.cancel();
        super.onDestroy();
    }
}
