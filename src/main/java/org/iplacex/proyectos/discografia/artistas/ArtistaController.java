package org.iplacex.proyectos.discografia.artistas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ArtistaController {

    @Autowired
    private IArtistaRepository artistaRepository;

    @PostMapping(
            value = "/artista",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Object HandleInsertArtistaRequest(@RequestBody Artista artista) {
        artista._id = null; // MongoDB genera el id
        Artista guardado = artistaRepository.save(artista);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping(
            value = "/artistas",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<Artista> HandleGetAristasRequest() {
        return artistaRepository.findAll();
    }

    @GetMapping(
            value = "/artista/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Object HandleGetArtistaRequest(@PathVariable("id") String id) {
        Optional<Artista> artista = artistaRepository.findById(id);
        if (artista.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(artista.get());
    }

    @PutMapping(
            value = "/artista/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Object HandleUpdateArtistaRequest(@PathVariable("id") String id,
                                             @RequestBody Artista datos) {
        Optional<Artista> existente = artistaRepository.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        Artista artista = existente.get();
        artista.nombre = datos.nombre;
        artista.estilos = datos.estilos;
        artista.anioFundacion = datos.anioFundacion;
        artista.estaActivo = datos.estaActivo;
        return ResponseEntity.ok(artistaRepository.save(artista));
    }

    @DeleteMapping(
            value = "/artista/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Object HandleDeleteArtistaRequest(@PathVariable("id") String id) {
        Optional<Artista> artista = artistaRepository.findById(id);
        if (artista.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        artistaRepository.deleteById(id);
        return ResponseEntity.ok(artista.get());
    }
}
