package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.repository.ArtistRepository;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import java.util.ArrayList;
import java.util.List;

public class AlbumServiceImpl implements AlbumService {
    private final AlbumRepository albumRepository;
    private final ArtistRepository artistRepository;

    public AlbumServiceImpl(AlbumRepository albumRepository, ArtistRepository artistRepository) {
        this.albumRepository = albumRepository;
        this.artistRepository = artistRepository;
    }

    @Override
    public List<Album> getAllActiveAlbums() {
        return albumRepository.findAllActive();
    }

    @Override
    public List<Album> getAllArchivedAlbums() {
        return albumRepository.findAllArchived();
    }

    @Override
    public Album getAlbumById(int id) {
        return isValidId(id) ? albumRepository.findById(id) : null;
    }

    @Override
    public boolean createAlbum(String name, int year, int artistId) {
        return isValid(name, year, artistId)
                && albumRepository.save(new Album(name.trim(), year, artistId));
    }

    @Override
    public boolean updateAlbum(int id, String name, int year, int artistId) {
        return isValidId(id) && isValid(name, year, artistId)
                && albumRepository.update(new Album(id, name.trim(), year, artistId));
    }

    @Override
    public boolean deleteAlbum(int id) {
        return isValidId(id) && albumRepository.deleteById(id);
    }

    @Override
    public boolean archiveAlbum(int id) {
        return isValidId(id) && albumRepository.archiveById(id);
    }

    @Override
    public boolean restoreAlbum(int id) {
        return isValidId(id) && albumRepository.restoreById(id);
    }

    @Override
    public List<Album> searchAlbums(String keyword) {
        if (isBlank(keyword)) {
            fail("Search keyword cannot be blank.");
            return new ArrayList<>();
        }
        return albumRepository.searchByName(keyword.trim());
    }

    private boolean isValid(String name, int year, int artistId) {
        if (isBlank(name)) {
            return fail("Album name cannot be blank.");
        }
        if (year < 1900 || year > 2100) {
            return fail("Year must be from 1900 to 2100.");
        }
        if (artistId <= 0) {
            return fail("Artist ID must be greater than 0.");
        }
        if (artistRepository.findById(artistId) == null) {
            return fail("No active artist found with ID " + artistId + ".");
        }
        return true;
    }

    private boolean isValidId(int id) {
        return id > 0 || fail("Album ID must be greater than 0.");
    }

    private boolean isBlank(String text) {
        return text == null || text.trim().isEmpty();
    }

    private boolean fail(String message) {
        System.out.println("Validation Error: " + message);
        return false;
    }
}
