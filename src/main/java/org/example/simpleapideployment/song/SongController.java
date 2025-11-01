package org.example.simpleapideployment.song;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group2/songs")
public class SongController {

    private final SongService service;

    public SongController(SongService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Song> create(@Valid @RequestBody Song song) {
        Song created = service.create(song);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Song> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Song get(@PathVariable long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Song update(@PathVariable long id, @Valid @RequestBody Song song) {
        return service.update(id, song);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
