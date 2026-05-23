package com.naruto.service.service;

import com.naruto.service.model.Personaje;
import com.naruto.service.repository.PersonajeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class PersonajeService {

    @Autowired
    private PersonajeRepository repository;

    @PostConstruct
    public void seedData() {
        if (repository.count() == 0) {
            List<Personaje> personajes = Arrays.asList(
                new Personaje(null, "Naruto Uzumaki", "Konoha", "Hokage", "Ninguno", "Rasengan"),
                new Personaje(null, "Sasuke Uchiha", "Konoha", "Jonin", "Sharingan", "Chidori"),
                new Personaje(null, "Sakura Haruno", "Konoha", "Jonin", "Ninguno", "Fuerza Sobrehumana"),
                new Personaje(null, "Kakashi Hatake", "Konoha", "Jonin", "Sharingan Copiado", "Raikiri"),
                new Personaje(null, "Itachi Uchiha", "Konoha", "S-Rank", "Sharingan/Mangekyo", "Tsukuyomi"),
                new Personaje(null, "Gaara", "Sunagakure", "Kazekage", "Ninguno", "Control de Arena"),
                new Personaje(null, "Rock Lee", "Konoha", "Jonin", "Ninguno", "Apertura de las 8 Puertas"),
                new Personaje(null, "Neji Hyuga", "Konoha", "Jonin", "Byakugan", "Palma de los 64 Puntos"),
                new Personaje(null, "Hinata Hyuga", "Konoha", "Chunin", "Byakugan", "Puño Gentil"),
                new Personaje(null, "Shikamaru Nara", "Konoha", "Chunin", "Ninguno", "Control de Sombras"),
                new Personaje(null, "Jiraiya", "Konoha", "Sannin", "Ninguno", "Rasengan Gigante"),
                new Personaje(null, "Tsunade", "Konoha", "Hokage", "Ninguno", "Sello de los Cien")
            );
            repository.saveAll(personajes);
        }
    }

    public List<Personaje> getAll() {
        return repository.findAll();
    }

    public Optional<Personaje> getById(Long id) {
        return repository.findById(id);
    }

    public Personaje create(Personaje personaje) {
        return repository.save(personaje);
    }

    public Optional<Personaje> update(Long id, Personaje personaje) {
        return repository.findById(id).map(p -> {
            p.setNombre(personaje.getNombre());
            p.setAldea(personaje.getAldea());
            p.setRango(personaje.getRango());
            p.setKekkeiGenkai(personaje.getKekkeiGenkai());
            p.setTecnicaEspecial(personaje.getTecnicaEspecial());
            return repository.save(p);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
