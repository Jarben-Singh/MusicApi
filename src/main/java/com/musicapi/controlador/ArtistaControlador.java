package com.musicapi.controlador;

import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaControlador {


    private ArtistaServicio artistaServicio;

    public ArtistaControlador(ArtistaServicio artistaServicio) {
        this.artistaServicio = artistaServicio;
    }

    @GetMapping
    public List<Artista> getArtistas() {
        return artistaServicio.getArtistas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artista> getArtistaPorId(@PathVariable Long id) {
        Artista artista = artistaServicio.getArtista(id);
        if (artista == null) {return ResponseEntity.notFound().build();}
        return ResponseEntity.ok(artista);
    }

    @PostMapping
    public ResponseEntity createArtista(@RequestBody Artista artista) {
        Artista artista1 = artistaServicio.createArtista(artista);
        return new ResponseEntity<>(artista.getNombre(), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtista(@PathVariable Long id) {
        artistaServicio.deleteArtista(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity putArtista(@PathVariable Long id, @RequestBody Artista artista) {
        Artista actualizado = artistaServicio.updateArtista(id, artista);
        return ResponseEntity.ok(artistaServicio.updateArtista(id, artista));
    }

}
