package com.ghofrane.chansons.repository;

import com.ghofrane.chansons.model.Chanson;
import com.ghofrane.chansons.model.Genre;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class ChansonRepository {

    private final Map<Long, Chanson> store = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ChansonRepository() {
        // Données initiales
        save(new Chanson(null, "Blinding Lights", "The Weeknd", Genre.POP, 2019, 3.22));
        save(new Chanson(null, "Bohemian Rhapsody", "Queen", Genre.ROCK, 1975, 5.55));
        save(new Chanson(null, "Lose Yourself", "Eminem", Genre.RAP, 2002, 5.26));
        save(new Chanson(null, "No Woman No Cry", "Bob Marley", Genre.REGGAE, 1974, 7.08));
        save(new Chanson(null, "Clair de Lune", "Debussy", Genre.CLASSIQUE, 1905, 5.00));
    }

    public List<Chanson> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Chanson> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Chanson> findByGenre(Genre genre) {
        return store.values().stream()
                .filter(c -> c.getGenre() == genre)
                .collect(Collectors.toList());
    }

    public Chanson save(Chanson chanson) {
        if (chanson.getId() == null) {
            chanson.setId(idGenerator.getAndIncrement());
        }
        store.put(chanson.getId(), chanson);
        return chanson;
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
