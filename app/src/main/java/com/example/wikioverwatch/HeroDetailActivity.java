package com.example.wikioverwatch;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.example.wikioverwatch.database.FavoritosDB;
import com.example.wikioverwatch.models.Hero;
import com.example.wikioverwatch.repositories.HeroRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

public class HeroDetailActivity extends AppCompatActivity {

    private FavoritosDB db;
    private Hero hero;
    private FloatingActionButton fabFav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hero_detail);

        int heroId = getIntent().getIntExtra("hero_id", 1);
        hero = HeroRepository.getHeroById(heroId, this);
        db = new FavoritosDB(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(hero.getNombre());
        }

        ImageView ivHeroHeader = findViewById(R.id.ivHeroHeader);
        TextView tvNombre = findViewById(R.id.tvNombre);
        TextView tvRolBadge = findViewById(R.id.tvRolBadge);
        TextView tvSubRolBadge = findViewById(R.id.tvSubRolBadge);
        TextView tvOrigen = findViewById(R.id.tvOrigen);
        TextView tvCumpleanos = findViewById(R.id.tvCumpleanos);
        TextView tvEdad = findViewById(R.id.tvEdad);
        TextView tvRol = findViewById(R.id.tvRol);
        TextView tvDescripcionCorta = findViewById(R.id.tvDescripcionCorta);
        TextView tvHistoria = findViewById(R.id.tvHistoria);
        fabFav = findViewById(R.id.fabFav);

        Glide.with(this).load(hero.getImagenResId()).centerCrop().into(ivHeroHeader);
        
        tvNombre.setText(hero.getNombre().toUpperCase());
        tvRolBadge.setText(hero.getRol().toUpperCase());
        tvSubRolBadge.setText(hero.getSubRol().toUpperCase());
        tvOrigen.setText(hero.getOrigen());
        tvCumpleanos.setText(hero.getCumpleanos());
        tvEdad.setText(hero.getEdad());
        tvRol.setText(hero.getRol());
        tvDescripcionCorta.setText(hero.getDescripcionCorta());
        tvHistoria.setText(hero.getHistoriaCompleta());

        actualizarEstiloFavorito();

        fabFav.setOnClickListener(v -> {
            if (db.esFavorito(hero.getId())) {
                db.eliminarFavorito(hero.getId());
                Snackbar.make(v, "Eliminado de favoritos", Snackbar.LENGTH_SHORT).show();
            } else {
                db.agregarFavorito(hero.getId());
                Snackbar.make(v, "¡Agregado a favoritos! ⭐", Snackbar.LENGTH_SHORT).show();
            }
            actualizarEstiloFavorito();
        });
    }

    private void actualizarEstiloFavorito() {
        if (db.esFavorito(hero.getId())) {
            fabFav.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.ow_gold_accent)));
        } else {
            fabFav.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.ow_white)));
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
