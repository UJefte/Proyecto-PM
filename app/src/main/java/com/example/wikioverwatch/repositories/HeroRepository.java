package com.example.wikioverwatch.repositories;

import android.content.Context;
import android.util.Log;
import com.example.wikioverwatch.R;
import com.example.wikioverwatch.models.Hero;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HeroRepository {
    private static List<Hero> heroes = null;
    private static final Set<String> NOMBRES_HEROES = new HashSet<>();

    static {
        String[] nombres = {"Ana", "Anran", "Ashe", "Baptiste", "Bastion", "Brigitte", "Cassidy", "D.Va", "Domina", "Doomfist", "Echo", "Emre", "Freja", "Genji", "Hanzo", "Hazard", "Illari", "Jetpack Cat", "Junker Queen", "Junkrat", "Juno", "Kiriko", "Lifeweaver", "Lúcio", "Mauga", "Mei", "Mercy", "Mizuki", "Moira", "Orisa", "Pharah", "Ramattra", "Reaper", "Reinhardt", "Roadhog", "Sierra", "Sigma", "Sojourn", "Soldado: 76", "Sombra", "Symmetra", "Torbjörn", "Tracer", "Vendetta", "Venture", "Widowmaker", "Winston", "Wrecking Ball", "Wuyang", "Zarya", "Zenyatta"};
        for (String n : nombres) NOMBRES_HEROES.add(normalize(n));
    }

    public static List<Hero> getHeroes(Context context) {
        if (heroes == null) {
            heroes = new ArrayList<>();
            Map<String, String> historiasMap = cargarHistorias(context);

            heroes.add(new Hero(1, "Ana", "Apoyo", "Estratega", "Egipto", "1 ene", "62", "Fundadora de Overwatch.", historiasMap.getOrDefault("ana", "Lore completo no disponible."), R.drawable.ana));
            heroes.add(new Hero(2, "Anran", "Daño", "Flanqueador", "China", "8 ago", "22", "Estrella de la Facultad del Fuego.", historiasMap.getOrDefault("anran", "Lore completo no disponible."), R.drawable.anran));
            heroes.add(new Hero(3, "Ashe", "Daño", "Tirador", "EE. UU.", "1 oct", "41", "Líder de Deadlock Rebels.", historiasMap.getOrDefault("ashe", "Lore completo no disponible."), R.drawable.ashe));
            heroes.add(new Hero(4, "Baptiste", "Apoyo", "Estratega", "Haití", "12 mar", "38", "Médico de combate.", historiasMap.getOrDefault("baptiste", "Lore completo no disponible."), R.drawable.baptiste));
            heroes.add(new Hero(5, "Bastion", "Daño", "Especialista", "Suecia", "N/A", "32", "Unidad de combate curiosa.", historiasMap.getOrDefault("bastion", "Lore completo no disponible."), R.drawable.bastion));
            heroes.add(new Hero(6, "Brigitte", "Apoyo", "Superviviente", "Suecia", "22 sep", "25", "Escudera de Reinhardt.", historiasMap.getOrDefault("brigitte", "Lore completo no disponible."), R.drawable.brigitte));
            heroes.add(new Hero(7, "Cassidy", "Daño", "Tirador", "EE. UU.", "31 jul", "39", "Forajido con revólver.", historiasMap.getOrDefault("cassidy", "Lore completo no disponible."), R.drawable.cassidy));
            heroes.add(new Hero(8, "D.Va", "Tanque", "Iniciador", "Corea del Sur", "22 jun", "21", "Exjugadora profesional.", historiasMap.getOrDefault("d.va", "Lore completo no disponible."), R.drawable.d_va));
            heroes.add(new Hero(9, "Domina", "Tanque", "Valeroso", "India", "28 ago", "32", "Negociadora de Vishkar.", historiasMap.getOrDefault("domina", "Lore completo no disponible."), R.drawable.domina));
            heroes.add(new Hero(10, "Doomfist", "Tanque", "Iniciador", "Nigeria", "25 may", "47", "Líder de Talon.", historiasMap.getOrDefault("doomfist", "Lore completo no disponible."), R.drawable.doomfist));
            heroes.add(new Hero(11, "Echo", "Daño", "Reconocimiento", "Suiza", "5 feb", "14", "IA polivalente.", historiasMap.getOrDefault("echo", "Lore completo no disponible."), R.drawable.echo));
            heroes.add(new Hero(12, "Emre", "Daño", "Especialista", "Turquía", "8 nov", "44", "Exagente de Overwatch.", historiasMap.getOrDefault("emre", "Lore completo no disponible."), R.drawable.emre));
            heroes.add(new Hero(13, "Freja", "Daño", "Reconocimiento", "Dinamarca", "6 sep", "34", "Cazarrecompensas.", historiasMap.getOrDefault("freja", "Lore completo no disponible."), R.drawable.freja));
            heroes.add(new Hero(14, "Genji", "Daño", "Flanqueador", "Japón", "28 oct", "37", "Cíborg ninja.", historiasMap.getOrDefault("genji", "Lore completo no disponible."), R.drawable.genji));
            heroes.add(new Hero(15, "Hanzo", "Daño", "Tirador", "Japón", "3 nov", "40", "Maestro arquero.", historiasMap.getOrDefault("hanzo", "Lore completo no disponible."), R.drawable.hanzo));
            heroes.add(new Hero(16, "Hazard", "Tanque", "Iniciador", "Escocia", "11 nov", "24", "Arma imparable.", historiasMap.getOrDefault("hazard", "Lore completo no disponible."), R.drawable.hazard));
            heroes.add(new Hero(17, "Illari", "Apoyo", "Superviviente", "Perú", "21 dic", "18", "Última guerrera Inti.", historiasMap.getOrDefault("illari", "Lore completo no disponible."), R.drawable.illari));
            heroes.add(new Hero(18, "Jetpack Cat", "Apoyo", "Estratega", "Gibraltar", "N/A", "N/A", "Felina intrépida.", historiasMap.getOrDefault("jetpack cat", "Lore completo no disponible."), R.drawable.jetpack_cat));
            heroes.add(new Hero(19, "Junker Queen", "Tanque", "Valeroso", "Australia", "14 jun", "31", "Líder de Junkertown.", historiasMap.getOrDefault("junker queen", "Lore completo no disponible."), R.drawable.junker_queen));
            heroes.add(new Hero(20, "Junkrat", "Daño", "Especialista", "Australia", "29 feb", "27", "Fanático de explosivos.", historiasMap.getOrDefault("junkrat", "Lore completo no disponible."), R.drawable.junkrat));
            heroes.add(new Hero(21, "Juno", "Apoyo", "Superviviente", "Marte", "22 mar", "19", "Primera marciana.", historiasMap.getOrDefault("juno", "Lore completo no disponible."), R.drawable.juno));
            heroes.add(new Hero(22, "Kiriko", "Apoyo", "Médico", "Japón", "7 jul", "21", "Miko protectora.", historiasMap.getOrDefault("kiriko", "Lore completo no disponible."), R.drawable.kiriko));
            heroes.add(new Hero(23, "Lifeweaver", "Apoyo", "Médico", "Tailandia", "28 abr", "31", "Inventor de la bioluz.", historiasMap.getOrDefault("lifeweaver", "Lore completo no disponible."), R.drawable.lifeweaver));
            heroes.add(new Hero(24, "Lúcio", "Apoyo", "Estratega", "Brasil", "20 mar", "28", "DJ y activista.", historiasMap.getOrDefault("lucio", "Lore completo no disponible."), R.drawable.lucio));
            heroes.add(new Hero(25, "Mauga", "Tanque", "Fuerte", "Samoa", "19 ago", "37", "Guerrero samoano.", historiasMap.getOrDefault("mauga", "Lore completo no disponible."), R.drawable.mauga));
            heroes.add(new Hero(26, "Mei", "Daño", "Especialista", "China", "5 sep", "33", "Climatóloga.", historiasMap.getOrDefault("mei", "Lore completo no disponible."), R.drawable.mei));
            heroes.add(new Hero(27, "Mercy", "Apoyo", "Médico", "Suiza", "13 may", "39", "Ángel de la guarda.", historiasMap.getOrDefault("mercy", "Lore completo no disponible."), R.drawable.mercy));
            heroes.add(new Hero(28, "Mizuki", "Apoyo", "Superviviente", "Japón", "9 abr", "22", "Nacido bajo la desgracia.", historiasMap.getOrDefault("mizuki", "Lore completo no disponible."), R.drawable.mizuki));
            heroes.add(new Hero(29, "Moira", "Apoyo", "Médico", "Irak", "4 abr", "50", "Genetista brillante.", historiasMap.getOrDefault("moira", "Lore completo no disponible."), R.drawable.moira));
            heroes.add(new Hero(30, "Orisa", "Tanque", "Fuerte", "África", "9 may", "1", "Protectora de Numbani.", historiasMap.getOrDefault("orisa", "Lore completo no disponible."), R.drawable.orisa));
            heroes.add(new Hero(31, "Pharah", "Daño", "Reconocimiento", "Egipto", "15 abr", "34", "Líder de seguridad.", historiasMap.getOrDefault("pharah", "Lore completo no disponible."), R.drawable.pharah));
            heroes.add(new Hero(32, "Ramattra", "Tanque", "Valeroso", "Nepal", "29 mar", "28", "Líder de Null Sector.", historiasMap.getOrDefault("ramattra", "Lore completo no disponible."), R.drawable.ramattra));
            heroes.add(new Hero(33, "Reaper", "Daño", "Flanqueador", "Italia", "14 dic", "60", "Terrorista de negro.", historiasMap.getOrDefault("reaper", "Lore completo no disponible."), R.drawable.reaper));
            heroes.add(new Hero(34, "Reinhardt", "Tanque", "Valeroso", "Alemania", "26 jun", "63", "Caballero con honor.", historiasMap.getOrDefault("reinhardt", "Lore completo no disponible."), R.drawable.reinhardt));
            heroes.add(new Hero(35, "Roadhog", "Tanque", "Fuerte", "Australia", "12 sep", "50", "Sicario implacable.", historiasMap.getOrDefault("roadhog", "Lore completo no disponible."), R.drawable.roadhog));
            heroes.add(new Hero(36, "Sierra", "Daño", "Reconocimiento", "EE. UU.", "17 abr", "25", "Jefa de seguridad.", historiasMap.getOrDefault("sierra", "Lore completo no disponible."), R.drawable.sierra));
            heroes.add(new Hero(37, "Sigma", "Tanque", "Valeroso", "Holanda", "15 mar", "64", "Astrofísico errante.", historiasMap.getOrDefault("sigma", "Lore completo no disponible."), R.drawable.sigma));
            heroes.add(new Hero(38, "Sojourn", "Daño", "Tirador", "Canadá", "12 ene", "51", "Veterana de Overwatch.", historiasMap.getOrDefault("sojourn", "Lore completo no disponible."), R.drawable.sojourn));
            heroes.add(new Hero(39, "Soldado: 76", "Daño", "Especialista", "N/A", "27 ene", "58", "Justiciero solitario.", historiasMap.getOrDefault("soldado: 76", "Lore completo no disponible."), R.drawable.soldado_76));
            heroes.add(new Hero(40, "Sombra", "Daño", "Reconocimiento", "México", "31 dic", "32", "Hacker notoria.", historiasMap.getOrDefault("sombra", "Lore completo no disponible."), R.drawable.sombra));
            heroes.add(new Hero(41, "Symmetra", "Daño", "Especialista", "India", "2 oct", "30", "Arquitécnica de Vishkar.", historiasMap.getOrDefault("symmetra", "Lore completo no disponible."), R.drawable.symmetra));
            heroes.add(new Hero(42, "Torbjörn", "Daño", "Especialista", "Suecia", "21 sep", "59", "Ingeniero brillante.", historiasMap.getOrDefault("torbjorn", "Lore completo no disponible."), R.drawable.torbjorn));
            heroes.add(new Hero(43, "Tracer", "Daño", "Flanqueador", "Inglaterra", "17 feb", "28", "Aventurera temporal.", historiasMap.getOrDefault("tracer", "Lore completo no disponible."), R.drawable.tracer));
            heroes.add(new Hero(44, "Vendetta", "Daño", "Flanqueador", "Italia", "15 feb", "29", "Campeona del Colosseo.", historiasMap.getOrDefault("vendetta", "Lore completo no disponible."), R.drawable.vendetta));
            heroes.add(new Hero(45, "Venture", "Daño", "Flanqueador", "Canadá", "6 ago", "26", "Arqueólogue exploradore.", historiasMap.getOrDefault("venture", "Lore completo no disponible."), R.drawable.venture));
            heroes.add(new Hero(46, "Widowmaker", "Daño", "Tirador", "Francia", "19 nov", "35", "Asesina perfecta.", historiasMap.getOrDefault("widowmaker", "Lore completo no disponible."), R.drawable.widowmaker));
            heroes.add(new Hero(47, "Winston", "Tanque", "Iniciador", "Luna", "6 jun", "31", "Gorila científico.", historiasMap.getOrDefault("winston", "Lore completo no disponible."), R.drawable.winston));
            heroes.add(new Hero(48, "Wrecking Ball", "Tanque", "Iniciador", "Luna", "15 oct", "16", "Mecánico experto.", historiasMap.getOrDefault("wrecking ball", "Lore completo no disponible."), R.drawable.wrecking_ball));
            heroes.add(new Hero(49, "Wuyang", "Apoyo", "Superviviente", "China", "1 may", "19", "Portador de tecnología.", historiasMap.getOrDefault("wuyang", "Lore completo no disponible."), R.drawable.wuyang));
            heroes.add(new Hero(50, "Zarya", "Tanque", "Fuerte", "Rusia", "4 dic", "30", "Mujer más fuerte.", historiasMap.getOrDefault("zarya", "Lore completo no disponible."), R.drawable.zarya));
            heroes.add(new Hero(51, "Zenyatta", "Apoyo", "Estratega", "Nepal", "14 jul", "33", "Monje ómnico.", historiasMap.getOrDefault("zenyatta", "Lore completo no disponible."), R.drawable.zenyatta));
        }
        return heroes;
    }

    private static String normalize(String s) {
        String normalized = Normalizer.normalize(s, Normalizer.Form.NFD);
        return normalized.replaceAll("[^\\p{ASCII}]", "").toLowerCase();
    }

    private static Map<String, String> cargarHistorias(Context context) {
        Map<String, String> historias = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(context.getAssets().open("historias.txt")))) {
            String line;
            String currentHeroKey = "";
            StringBuilder currentContent = new StringBuilder();
            boolean readingHistory = false;

            while ((line = reader.readLine()) != null) {
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty()) continue;

                String normalizedLine = normalize(trimmedLine);
                if (NOMBRES_HEROES.contains(normalizedLine)) {
                    if (!currentHeroKey.isEmpty()) {
                        historias.put(currentHeroKey, currentContent.toString().trim());
                    }
                    currentHeroKey = normalizedLine;
                    currentContent = new StringBuilder();
                    readingHistory = false;
                } else if (trimmedLine.equalsIgnoreCase("Historia")) {
                    readingHistory = true;
                } else if (readingHistory) {
                    currentContent.append(line).append("\n\n");
                }
            }
            if (!currentHeroKey.isEmpty()) {
                historias.put(currentHeroKey, currentContent.toString().trim());
            }
        } catch (Exception e) {
            Log.e("HeroRepository", "Error: " + e.getMessage());
        }
        return historias;
    }

    public static Hero getHeroById(int id, Context context) {
        for (Hero hero : getHeroes(context)) {
            if (hero.getId() == id) return hero;
        }
        return getHeroes(context).get(0);
    }
}
