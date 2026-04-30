package com.ghofrane.chansons.entities;

import java.util.Date;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class Chanson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChanson;

    @NotBlank(message = "Le titre de la chanson est obligatoire")
    @Size(min = 2, max = 100, message = "Le titre doit contenir entre 2 et 100 caractères")
    private String titreChanson;

    @NotBlank(message = "L'artiste est obligatoire")
    private String artiste;

    @NotNull(message = "La date de sortie est obligatoire")
    @Temporal(TemporalType.DATE)
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateSortie;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    private String email;

    @ManyToOne(optional = true)
    private Genre genre;

    public Chanson() { super(); }

    public Chanson(String titreChanson, String artiste, Date dateSortie, String email) {
        this.titreChanson = titreChanson;
        this.artiste = artiste;
        this.dateSortie = dateSortie;
        this.email = email;
    }

    public Long getIdChanson() { return idChanson; }
    public void setIdChanson(Long idChanson) { this.idChanson = idChanson; }

    public String getTitreChanson() { return titreChanson; }
    public void setTitreChanson(String titreChanson) { this.titreChanson = titreChanson; }

    public String getArtiste() { return artiste; }
    public void setArtiste(String artiste) { this.artiste = artiste; }

    public Date getDateSortie() { return dateSortie; }
    public void setDateSortie(Date dateSortie) { this.dateSortie = dateSortie; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }

    @Override
    public String toString() {
        return "Chanson [idChanson=" + idChanson + ", titreChanson=" + titreChanson +
                ", artiste=" + artiste + ", dateSortie=" + dateSortie +
                ", email=" + email + "]";
    }
}