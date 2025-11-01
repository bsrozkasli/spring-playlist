package org.example.simpleapideployment.song;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SongService {
    private final Map<Long, Song> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public Song create(Song song) {
        long id = idSeq.getAndIncrement();
        Song toSave = new Song(id, song.getTitle(), song.getArtist(), song.getDurationSeconds());
        store.put(id, toSave);
        return toSave;
    }

    public List<Song> findAll() {
        Collection<Song> values = store.values();
        return new ArrayList<>(values);
    }

    public Song findById(long id) {
        Song song = store.get(id);
        if (song == null) {
            throw new SongNotFoundException(id);
        }
        return song;
    }

    public Song update(long id, Song update) {
        Song existing = store.get(id);
        if (existing == null) {
            throw new SongNotFoundException(id);
        }
        existing.setTitle(update.getTitle());
        existing.setArtist(update.getArtist());
        existing.setDurationSeconds(update.getDurationSeconds());
        return existing;
    }

    public void delete(long id) {
        Song removed = store.remove(id);
        if (removed == null) {
            throw new SongNotFoundException(id);
        }
    }
}
