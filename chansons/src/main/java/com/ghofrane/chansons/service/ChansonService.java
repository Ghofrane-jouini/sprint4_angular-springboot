package com.ghofrane.chansons.service;

import com.ghofrane.chansons.model.Chanson;
import com.ghofrane.chansons.model.Genre;
import com.ghofrane.chansons.repository.ChansonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ChansonService {

    private final ChansonRepository repository;

    public ChansonService(ChansonRepository repository) {
        this.repository = repository;
    }

    public List<Chanson> getAllChansons() {
        return repository.findAll();
    }

    public Optional<Chanson> getChansonById(Long id) {
        return repository.findById(id);
    }

    public List<Chanson> getChansonsByGenre(Genre genre) {
        return repository.findByGenre(genre);
    }

    public Chanson createChanson(Chanson chanson) {
        return repository.save(chanson);
    }

    public Optional<Chanson> updateChanson(Long id, Chanson updated) {
        return repository.findById(id).map(existing -> {
            existing.setTitre(updated.getTitre());
            existing.setArtiste(updated.getArtiste());
            existing.setGenre(updated.getGenre());
            existing.setAnnee(updated.getAnnee());
            existing.setDureeEnMinutes(updated.getDureeEnMinutes());
            return repository.save(existing);
        });
    }

    public boolean deleteChanson(Long id) {
        return repository.deleteById(id);
    }
}
