package org.example.simpleapideployment.song;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group2/songs")
@Tag(name = "Songs", description = "Songs API for managing a playlist")
public class SongController {

    private final SongService service;

    public SongController(SongService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a new song", description = "Creates a new song in the playlist")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Song created successfully",
                    content = @Content(schema = @Schema(implementation = Song.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<Song> create(@Valid @RequestBody Song song) {
        Song created = service.create(song);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Get all songs", description = "Retrieves a list of all songs in the playlist")
    @ApiResponse(responseCode = "200", description = "List of songs retrieved successfully")
    public List<Song> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get song by ID", description = "Retrieves a specific song by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Song found",
                    content = @Content(schema = @Schema(implementation = Song.class))),
            @ApiResponse(responseCode = "404", description = "Song not found")
    })
    public Song get(@Parameter(description = "ID of the song to retrieve") @PathVariable long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a song", description = "Updates an existing song by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Song updated successfully",
                    content = @Content(schema = @Schema(implementation = Song.class))),
            @ApiResponse(responseCode = "404", description = "Song not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public Song update(@Parameter(description = "ID of the song to update") @PathVariable long id, 
                       @Valid @RequestBody Song song) {
        return service.update(id, song);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a song", description = "Deletes a song from the playlist by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Song deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Song not found")
    })
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Parameter(description = "ID of the song to delete") @PathVariable long id) {
        service.delete(id);
    }
}
