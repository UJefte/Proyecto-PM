package com.example.wikioverwatch;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.wikioverwatch.adapters.HeroAdapter;
import com.example.wikioverwatch.database.FavoritosDB;
import com.example.wikioverwatch.models.Hero;
import com.example.wikioverwatch.repositories.HeroRepository;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HeroesActivity extends AppCompatActivity {

    private HeroAdapter adapter;
    private FavoritosDB db;
    private List<Hero> listaCompleta;
    private List<Hero> listaFiltrada;
    
    private String currentQuery = "";
    private int currentChipId = R.id.chipAll; 
    private Spinner spinnerOrden;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_heroes);

        try {
            Toolbar toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("HÉROES");
            }

            RecyclerView rvHeroes = findViewById(R.id.rvHeroes);
            rvHeroes.setLayoutManager(new GridLayoutManager(this, 3));
            rvHeroes.setHasFixedSize(true);

            db = new FavoritosDB(this);
            listaCompleta = HeroRepository.getHeroes(this);
            listaFiltrada = new ArrayList<>(listaCompleta);

            adapter = new HeroAdapter(listaFiltrada, (hero, ivHero) -> {
                Intent intent = new Intent(HeroesActivity.this, HeroDetailActivity.class);
                intent.putExtra("hero_id", hero.getId());
                startActivity(intent);
            });
            rvHeroes.setAdapter(adapter);

            setupSearchView();
            setupFilterChips();
            setupSortSpinner();

        } catch (Exception e) {
            Toast.makeText(this, "Error al iniciar", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void setupSearchView() {
        SearchView searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }
            @Override
            public boolean onQueryTextChange(String newText) {
                currentQuery = newText;
                aplicarTodosFiltros();
                return true;
            }
        });
    }

    private void setupFilterChips() {
        ChipGroup chipGroup = findViewById(R.id.chipGroup);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (!checkedIds.isEmpty()) {
                currentChipId = checkedIds.get(0);
                aplicarTodosFiltros();
            }
        });
    }

    private void setupSortSpinner() {
        spinnerOrden = findViewById(R.id.spinnerOrden);
        ArrayAdapter<CharSequence> spinnerAdapter = new ArrayAdapter<CharSequence>(
                this, R.layout.item_spinner_ow, getResources().getTextArray(R.array.opciones_orden)) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                View v = super.getView(position, convertView, parent);
                if (v instanceof TextView) ((TextView) v).setText("");
                return v;
            }
        };
        spinnerOrden.setAdapter(spinnerAdapter);
        spinnerOrden.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                aplicarTodosFiltros();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void aplicarTodosFiltros() {
        if (listaCompleta == null) return;
        
        String query = currentQuery.toLowerCase().trim();
        List<Integer> favoritosIds = db.obtenerFavoritos();
        
        listaFiltrada = new ArrayList<>();
        
        for (Hero h : listaCompleta) {
            boolean matchNombre = h.getNombre().toLowerCase().contains(query);
            
            boolean matchFiltro = false;
            if (currentChipId == R.id.chipAll) {
                matchFiltro = true;
            } else if (currentChipId == R.id.chipTank) {
                matchFiltro = h.getRol().equalsIgnoreCase("Tanque");
            } else if (currentChipId == R.id.chipDamage) {
                matchFiltro = h.getRol().equalsIgnoreCase("Daño");
            } else if (currentChipId == R.id.chipSupport) {
                matchFiltro = h.getRol().equalsIgnoreCase("Apoyo");
            } else if (currentChipId == R.id.chipFavs) {
                matchFiltro = favoritosIds.contains(h.getId());
            }

            if (matchNombre && matchFiltro) {
                listaFiltrada.add(h);
            }
        }
        
        ordenarYActualizar();
    }

    private void ordenarYActualizar() {
        if (spinnerOrden == null) return;
        int opcion = spinnerOrden.getSelectedItemPosition();
        
        switch (opcion) {
            case 0: Collections.sort(listaFiltrada, (a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre())); break;
            case 1: Collections.sort(listaFiltrada, (a, b) -> b.getNombre().compareToIgnoreCase(a.getNombre())); break;
            case 2: Collections.sort(listaFiltrada, Comparator.comparingInt(Hero::getEdadNumerica)); break;
            case 3: Collections.sort(listaFiltrada, (a, b) -> b.getEdadNumerica() - a.getEdadNumerica()); break;
            case 4: Collections.sort(listaFiltrada, (a, b) -> a.getOrigen().compareToIgnoreCase(b.getOrigen())); break;
            case 5: Collections.sort(listaFiltrada, (a, b) -> b.getOrigen().compareToIgnoreCase(a.getOrigen())); break;
        }
        
        if (adapter != null) {
            adapter.actualizarLista(listaFiltrada);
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

    @Override
    protected void onResume() {
        super.onResume();
        aplicarTodosFiltros();
    }
}
