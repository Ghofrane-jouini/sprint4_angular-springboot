package com.ghofrane.chansons.model;

public class Chanson {

    private Long id;
    private String titre;
    private String artiste;
    private Genre genre;
    private int annee;
    private double dureeEnMinutes;

    public Chanson() {}

    public Chanson(Long id, String titre, String artiste, Genre genre, int annee, double dureeEnMinutes) {
        this.id = id;
        this.titre = titre;
        this.artiste = artiste;
        this.genre = genre;
        this.annee = annee;
        this.dureeEnMinutes = dureeEnMinutes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getArtiste() { return artiste; }
    public void setArtiste(String artiste) { this.artiste = artiste; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public double getDureeEnMinutes() { return dureeEnMinutes; }
    public void setDureeEnMinutes(double dureeEnMinutes) { this.dureeEnMinutes = dureeEnMinutes; }
}
