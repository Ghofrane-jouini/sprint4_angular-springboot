package com.ghofrane.chansons.web;

import com.ghofrane.chansons.model.Chanson;
import com.ghofrane.chansons.model.Genre;
import com.ghofrane.chansons.service.ChansonService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chansons")
public class ChansonController {

    private final ChansonService service;

    public ChansonController(ChansonService service) {
        this.service = service;
    }

    // GET /api/chansons — liste toutes les chansons
    @GetMapping
    public ResponseEntity<List<Chanson>> getAllChansons(@AuthenticationPrincipal OAuth2User principal) {
        String login = principal.getAttribute("login");
        System.out.println("Requête par : " + login);
        return ResponseEntity.ok(service.getAllChansons());
    }

    // GET /api/chansons/{id} — récupère une chanson par id
    @GetMapping("/{id}")
    public ResponseEntity<Chanson> getChansonById(@PathVariable Long id) {
        return service.getChansonById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/chansons/genre/{genre} — filtre par genre
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Chanson>> getByGenre(@PathVariable Genre genre) {
        return ResponseEntity.ok(service.getChansonsByGenre(genre));
    }

    // POST /api/chansons — ajouter une chanson
    @PostMapping
    public ResponseEntity<Chanson> createChanson(@RequestBody Chanson chanson) {
        return ResponseEntity.ok(service.createChanson(chanson));
    }

    // PUT /api/chansons/{id} — modifier une chanson
    @PutMapping("/{id}")
    public ResponseEntity<Chanson> updateChanson(@PathVariable Long id, @RequestBody Chanson chanson) {
        return service.updateChanson(id, chanson)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/chansons/{id} — supprimer une chanson
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChanson(@PathVariable Long id) {
        if (service.deleteChanson(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
