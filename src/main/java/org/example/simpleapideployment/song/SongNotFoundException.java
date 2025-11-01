package org.example.simpleapideployment.song;

public class SongNotFoundException extends RuntimeException {
    private final long songId;

    public SongNotFoundException(long songId) {
        super("Song not found: id=" + songId);
        this.songId = songId;
    }

    public long getSongId() {
        return songId;
    }
}
