package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.SongService;
import java.util.List;
import java.util.Scanner;

public class SongView {
    private final SongService songService;
    private final Scanner scanner;

    public SongView(SongService songService, Scanner scanner) {
        this.songService = songService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== SONG MANAGEMENT ===");
            System.out.println("1. View All Active Songs");
            System.out.println("2. Create Song");
            System.out.println("3. Update Song");
            System.out.println("4. Search Songs");
            System.out.println("5. Archive Song");
            System.out.println("6. Restore Song");
            System.out.println("7. Delete Song");
            System.out.println("0. Back");

            switch (promptForInt("Choose an option: ")) {
                case 1 -> displayAllSongs();
                case 2 -> promptCreateSong();
                case 3 -> promptUpdateSong();
                case 4 -> promptSearchSongs();
                case 5 -> promptArchiveSong();
                case 6 -> promptRestoreSong();
                case 7 -> promptDeleteSong();
                case 0 -> { return; }
                default -> System.out.println("Invalid option. Please try again.");
            }
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }

    public void displayAllSongs() {
        printTable("Active Songs", songService.getAllActiveSongs());
    }

    public void displayArchivedSongs() {
        printTable("Archived Songs", songService.getAllArchivedSongs());
    }

    public void promptCreateSong() {
        System.out.print("Enter song title: ");
        String title = scanner.nextLine();
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        System.out.print("Enter length (e.g. 3:45): ");
        String length = scanner.nextLine();
        int albumId = promptForInt("Enter album ID: ");
        System.out.println(songService.createSong(title, genre, length, albumId)
                ? "Song created successfully!"
                : "Failed to create song.");
    }

    public void promptUpdateSong() {
        displayAllSongs();
        Song current = songService.getSongById(promptForInt("Enter song ID to update: "));
        if (current == null) {
            System.out.println("Song not found.");
            return;
        }
        System.out.println("Press Enter to keep the current value.");
        String title = promptOrKeep("New song title", current.getTitle());
        String genre = promptOrKeep("New genre", current.getGenre());
        String length = promptOrKeep("New length (e.g. 3:45)", current.getLength());
        int albumId = promptForIntOrKeep("New album ID", current.getAlbumId());
        System.out.println(songService.updateSong(current.getId(), title, genre, length, albumId)
                ? "Song updated successfully!"
                : "No song updated.");
    }

    public void promptDeleteSong() {
        displayAllSongs();
        int id = promptForInt("Enter song ID to delete: ");
        System.out.println(songService.deleteSong(id)
                ? "Song deleted successfully!"
                : "No song deleted (check the ID).");
    }

    public void promptArchiveSong() {
        displayAllSongs();
        int id = promptForInt("Enter song ID to archive: ");
        System.out.println(songService.archiveSong(id)
                ? "Song archived successfully!"
                : "No song archived (check the ID).");
    }

    public void promptRestoreSong() {
        List<Song> archived = songService.getAllArchivedSongs();
        if (archived.isEmpty()) {
            System.out.println("There are no archived songs.");
            return;
        }
        printTable("Archived Songs", archived);
        int id = promptForInt("Enter song ID to restore: ");
        System.out.println(songService.restoreSong(id)
                ? "Song restored successfully!"
                : "No song restored (check the ID).");
    }

    public void promptSearchSongs() {
        System.out.print("Enter search keyword: ");
        printTable("Search Results", songService.searchSongs(scanner.nextLine()));
    }

    private void printTable(String title, List<Song> list) {
        System.out.println("\n----- " + title + " -----");
        if (list.isEmpty()) {
            System.out.println("No songs found.");
            return;
        }
        System.out.printf("%-5s %-30s %-15s %-8s %-25s%n", "ID", "Title", "Genre", "Length", "Album");
        for (Song song : list) {
            System.out.printf("%-5d %-30s %-15s %-8s %-25s%n",
                    song.getId(), song.getTitle(), song.getGenre(), song.getLength(), song.getAlbumName());
        }
    }

    private String promptOrKeep(String label, String current) {
        System.out.print(label + " [" + current + "]: ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? current : input;
    }

    private int promptForIntOrKeep(String label, int current) {
        while (true) {
            String input = promptOrKeep(label, String.valueOf(current));
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private int promptForInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
