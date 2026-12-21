package com.joysistvi.recordingapp;

import com.joysistvi.recordingapp.cliview.*;
import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.repository.*;
import com.joysistvi.recordingapp.service.*;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DbConnection db = new DbConnection();

        ArtistRepository artistRepository = new ArtistRepositoryImpl(db);
        AlbumRepository albumRepository = new AlbumRepositoryImpl(db);
        SongRepository songRepository = new SongRepositoryImpl(db);

        ArtistView artistView = new ArtistView(new ArtistServiceImpl(artistRepository), scanner);
        AlbumView albumView = new AlbumView(
                new AlbumServiceImpl(albumRepository, artistRepository), scanner);
        SongView songView = new SongView(
                new SongServiceImpl(songRepository, albumRepository), scanner);

        while (true) {
            System.out.println("\n=== RECORDING STUDIO ===");
            System.out.println("1. Artist Management");
            System.out.println("2. Album Management");
            System.out.println("3. Song Management");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> artistView.handleMenu();
                case "2" -> albumView.handleMenu();
                case "3" -> songView.handleMenu();
                case "0" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
