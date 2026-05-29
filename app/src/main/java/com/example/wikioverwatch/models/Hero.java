package com.example.wikioverwatch.models;

public class Hero {
    private int id;
    private String nombre;
    private String rol;
    private String subRol;
    private String origen;
    private String cumpleanos;
    private String edad;
    private String descripcionCorta;
    private String historiaCompleta;
    private int imagenResId;

    public Hero(int id, String nombre, String rol, String subRol, String origen, String cumpleanos, String edad, String descripcionCorta, String historiaCompleta, int imagenResId) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.subRol = subRol;
        this.origen = origen;
        this.cumpleanos = cumpleanos;
        this.edad = edad;
        this.descripcionCorta = descripcionCorta;
        this.historiaCompleta = historiaCompleta;
        this.imagenResId = imagenResId;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public String getSubRol() { return subRol; }
    public String getOrigen() { return origen; }
    public String getCumpleanos() { return cumpleanos; }
    public String getEdad() { return edad; }
    public String getDescripcionCorta() { return descripcionCorta; }
    public String getHistoriaCompleta() { return historiaCompleta; }
    public int getImagenResId() { return imagenResId; }

    public int getEdadNumerica() {
        try {
            String edadStr = this.edad.replace(" años", "").replace(" año", "").trim();
            return Integer.parseInt(edadStr);
        } catch (NumberFormatException e) {
            return 999; // Desconocida va al final
        }
    }
}
