package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import com.joysistvi.recordingapp.repository.SongRepository;
import java.util.ArrayList;
import java.util.List;

public class SongServiceImpl implements SongService {
    private final SongRepository songRepository;
    private final AlbumRepository albumRepository;

    public SongServiceImpl(SongRepository songRepository, AlbumRepository albumRepository) {
        this.songRepository = songRepository;
        this.albumRepository = albumRepository;
    }

    @Override
    public List<Song> getAllActiveSongs() {
        return songRepository.findAllActive();
    }

    @Override
    public List<Song> getAllArchivedSongs() {
        return songRepository.findAllArchived();
    }

    @Override
    public Song getSongById(int id) {
        return isValidId(id) ? songRepository.findById(id) : null;
    }

    @Override
    public boolean createSong(String title, String genre, String length, int albumId) {
        return isValid(title, genre, length, albumId)
                && songRepository.save(new Song(title.trim(), genre.trim(), length.trim(), albumId));
    }

    @Override
    public boolean updateSong(int id, String title, String genre, String length, int albumId) {
        return isValidId(id) && isValid(title, genre, length, albumId)
                && songRepository.update(new Song(id, title.trim(), genre.trim(), length.trim(), albumId));
    }

    @Override
    public boolean deleteSong(int id) {
        return isValidId(id) && songRepository.deleteById(id);
    }

    @Override
    public boolean archiveSong(int id) {
        return isValidId(id) && songRepository.archiveById(id);
    }

    @Override
    public boolean restoreSong(int id) {
        return isValidId(id) && songRepository.restoreById(id);
    }

    @Override
    public List<Song> searchSongs(String keyword) {
        if (isBlank(keyword)) {
            fail("Search keyword cannot be blank.");
            return new ArrayList<>();
        }
        return songRepository.searchByTitle(keyword.trim());
    }

    private boolean isValid(String title, String genre, String length, int albumId) {
        if (isBlank(title)) {
            return fail("Song title cannot be blank.");
        }
        if (isBlank(genre)) {
            return fail("Song genre cannot be blank.");
        }
        if (isBlank(length)) {
            return fail("Song length cannot be blank.");
        }
        if (albumId <= 0) {
            return fail("Album ID must be greater than 0.");
        }
        if (albumRepository.findById(albumId) == null) {
            return fail("No active album found with ID " + albumId + ".");
        }
        return true;
    }

    private boolean isValidId(int id) {
        return id > 0 || fail("Song ID must be greater than 0.");
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    private boolean fail(String message) {
        System.out.println("Validation Error: " + message);
        return false;
    }
}
