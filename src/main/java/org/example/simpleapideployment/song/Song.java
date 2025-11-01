package org.example.simpleapideployment.song;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "songs")
@Schema(description = "A song entity representing a track in a playlist")
public class Song {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier of the song", example = "1")
    private Long id;

    @NotBlank(message = "title is required")
    @Schema(description = "Title of the song", example = "Imagine", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @NotBlank(message = "artist is required")
    @Schema(description = "Artist or band name", example = "John Lennon", requiredMode = Schema.RequiredMode.REQUIRED)
    private String artist;

    @NotNull(message = "durationSeconds is required")
    @Min(value = 1, message = "durationSeconds must be >= 1")
    @Schema(description = "Duration of the song in seconds", example = "183", requiredMode = Schema.RequiredMode.REQUIRED, minimum = "1")
    private Integer durationSeconds;

    public Song() {
    }

    public Song(Long id, String title, String artist, Integer durationSeconds) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
    }
}
