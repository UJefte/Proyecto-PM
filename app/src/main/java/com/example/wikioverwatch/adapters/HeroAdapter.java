package com.example.wikioverwatch.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.wikioverwatch.R;
import com.example.wikioverwatch.models.Hero;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class HeroAdapter extends RecyclerView.Adapter<HeroAdapter.HeroViewHolder> {
    private List<Hero> heroes;
    private List<Hero> heroesFull;
    private OnHeroClickListener listener;

    public interface OnHeroClickListener {
        void onHeroClick(Hero hero, ImageView ivHero);
    }

    public HeroAdapter(List<Hero> heroes, OnHeroClickListener listener) {
        this.heroes = new ArrayList<>(heroes);
        this.heroesFull = new ArrayList<>(heroes);
        this.listener = listener;
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hero, parent, false);
        return new HeroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HeroViewHolder holder, int position) {
        Hero hero = heroes.get(position);
        Context context = holder.itemView.getContext();
        
        holder.tvNombre.setText(hero.getNombre().toUpperCase());

        Glide.with(context)
                .load(hero.getImagenResId())
                .override(200, 200)
                .centerCrop()
                .into(holder.ivHero);
        
        int roleIcon;
        switch (hero.getRol()) {
            case "Tanque": roleIcon = R.drawable.ic_role_tank; break;
            case "Daño": roleIcon = R.drawable.ic_role_damage; break;
            default: roleIcon = R.drawable.ic_role_support; break;
        }
        holder.ivRoleIcon.setImageResource(roleIcon);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onHeroClick(hero, holder.ivHero);
            }
        });
    }

    @Override
    public int getItemCount() {
        return heroes == null ? 0 : heroes.size();
    }

    public void actualizarLista(List<Hero> nuevaLista) {
        this.heroes = new ArrayList<>(nuevaLista);
        notifyDataSetChanged();
    }

    public void filtrar(String query, String rol, List<Integer> favoritosIds) {
        List<Hero> filtrados = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();
        for (Hero h : heroesFull) {
            boolean matchesName = h.getNombre().toLowerCase().contains(lowerQuery);
            boolean matchesRol = rol.equals("TODOS") || h.getRol().equalsIgnoreCase(rol);
            boolean matchesFav = rol.equalsIgnoreCase("FAVORITOS") && favoritosIds.contains(h.getId());
            if (matchesName && (matchesRol || matchesFav)) {
                filtrados.add(h);
            }
        }
        this.heroes = filtrados;
        notifyDataSetChanged();
    }

    static class HeroViewHolder extends RecyclerView.ViewHolder {
        ImageView ivHero, ivRoleIcon;
        TextView tvNombre;

        public HeroViewHolder(@NonNull View itemView) {
            super(itemView);
            ivHero = itemView.findViewById(R.id.ivHero);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            ivRoleIcon = itemView.findViewById(R.id.ivRoleIcon);
        }
    }
}
