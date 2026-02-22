package com.musicapi.repositorio;

import com.musicapi.model.Artista;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ArtistaRepositorio {

    private final List<Artista> artistas = new ArrayList<>();
    long artistaID = 1;


    public List<Artista> getArtistas() {
        return artistas;
    }
    public Artista getArtista(long artistaID) {
        for (Artista artista : artistas) {
            if (artista.getArtistaId() == artistaID) {
                return artista;
            }
        }
        return null;
    }
    public Artista createArtista(Artista artista) {
        artistas.add(artista);
        artista.setArtistaId(artistaID++); // Evita id duplicados, toma la variable de la clase
        return artista;
    }

    public boolean deleteArtista(Long id) {
        return artistas.removeIf(a ->
                a.getArtistaId() != null && a.getArtistaId().equals(id)
        );
    }

    public Artista updateArtista(Long id, Artista artista) {

        for (Artista a : artistas) {
            if (a.getArtistaId() != null && a.getArtistaId().equals(id)) {
                a.setNombre(artista.getNombre());
                a.setGeneroPrincipal(artista.getGeneroPrincipal());
                a.setSolitsta(artista.getSolista());
                return a;
            }
        }
        return null;
    }
}
