package org.example.simpleapideployment.song;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService {

    private final SongRepository repository;

    public SongService(SongRepository repository) {
        this.repository = repository;
    }

    public Song create(Song song) {
        // Ensure ID is null so JPA generates it
        song.setId(null);
        return repository.save(song);
    }

    public List<Song> findAll() {
        return repository.findAll();
    }

    public Song findById(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));
    }

    public Song update(long id, Song update) {
        Song existing = repository.findById(id)
                .orElseThrow(() -> new SongNotFoundException(id));
        existing.setTitle(update.getTitle());
        existing.setArtist(update.getArtist());
        existing.setDurationSeconds(update.getDurationSeconds());
        return repository.save(existing);
    }

    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new SongNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
