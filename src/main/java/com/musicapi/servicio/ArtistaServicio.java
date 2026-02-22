package com.musicapi.servicio;

import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaServicio {

    private ArtistaRepositorio artistaRepositorio;

    public ArtistaServicio(ArtistaRepositorio artistaRepositorio) {
        this.artistaRepositorio = artistaRepositorio;
    }

    public List<Artista> getArtistas() {
        return artistaRepositorio.getArtistas();
    }

    public Artista getArtista(long id) {
        return artistaRepositorio.getArtista(id);
    }

    public Artista createArtista(Artista artista) {
        artistaRepositorio.createArtista(artista);
        return artista;
    }

    public void deleteArtista(Long id) {
        artistaRepositorio.deleteArtista(id);
    }

    public Artista updateArtista(Long id, Artista artista) {
        artistaRepositorio.updateArtista(id, artista);
        return artista;
    }
}
