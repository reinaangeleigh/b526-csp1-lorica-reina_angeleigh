package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.service.AlbumService;
import java.util.List;
import java.util.Scanner;

public class AlbumView {
    private final AlbumService albumService;
    private final Scanner scanner;

    public AlbumView(AlbumService albumService, Scanner scanner) {
        this.albumService = albumService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== ALBUM MANAGEMENT ===");
            System.out.println("1. View All Active Albums");
            System.out.println("2. Create Album");
            System.out.println("3. Update Album");
            System.out.println("4. Search Albums");
            System.out.println("5. Archive Album");
            System.out.println("6. Restore Album");
            System.out.println("7. Delete Album");
            System.out.println("0. Back");

            switch (promptForInt("Choose an option: ")) {
                case 1 -> displayAllAlbums();
                case 2 -> promptCreateAlbum();
                case 3 -> promptUpdateAlbum();
                case 4 -> promptSearchAlbums();
                case 5 -> promptArchiveAlbum();
                case 6 -> promptRestoreAlbum();
                case 7 -> promptDeleteAlbum();
                case 0 -> { return; }
                default -> System.out.println("Invalid option. Please try again.");
            }
            System.out.print("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }

    public void displayAllAlbums() {
        printTable("Active Albums", albumService.getAllActiveAlbums());
    }

    public void displayArchivedAlbums() {
        printTable("Archived Albums", albumService.getAllArchivedAlbums());
    }

    public void promptCreateAlbum() {
        System.out.print("Enter album name: ");
        String name = scanner.nextLine();
        int year = promptForInt("Enter release year: ");
        int artistId = promptForInt("Enter artist ID: ");
        System.out.println(albumService.createAlbum(name, year, artistId)
                ? "Album created successfully!"
                : "Failed to create album.");
    }

    public void promptUpdateAlbum() {
        displayAllAlbums();
        Album current = albumService.getAlbumById(promptForInt("Enter album ID to update: "));
        if (current == null) {
            System.out.println("Album not found.");
            return;
        }
        System.out.println("Press Enter to keep the current value.");
        String name = promptOrKeep("New album name", current.getName());
        int year = promptForIntOrKeep("New release year", current.getYear());
        int artistId = promptForIntOrKeep("New artist ID", current.getArtistId());
        System.out.println(albumService.updateAlbum(current.getId(), name, year, artistId)
                ? "Album updated successfully!"
                : "No album updated.");
    }

    public void promptDeleteAlbum() {
        displayAllAlbums();
        int id = promptForInt("Enter album ID to delete: ");
        System.out.println(albumService.deleteAlbum(id)
                ? "Album deleted successfully!"
                : "No album deleted (check the ID).");
    }

    public void promptArchiveAlbum() {
        displayAllAlbums();
        int id = promptForInt("Enter album ID to archive: ");
        System.out.println(albumService.archiveAlbum(id)
                ? "Album archived successfully!"
                : "No album archived (check the ID).");
    }

    public void promptRestoreAlbum() {
        List<Album> archived = albumService.getAllArchivedAlbums();
        if (archived.isEmpty()) {
            System.out.println("There are no archived albums.");
            return;
        }
        printTable("Archived Albums", archived);
        int id = promptForInt("Enter album ID to restore: ");
        System.out.println(albumService.restoreAlbum(id)
                ? "Album restored successfully!"
                : "No album restored (check the ID).");
    }

    public void promptSearchAlbums() {
        System.out.print("Enter search keyword: ");
        printTable("Search Results", albumService.searchAlbums(scanner.nextLine()));
    }

    private void printTable(String title, List<Album> list) {
        System.out.println("\n----- " + title + " -----");
        if (list.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        System.out.printf("%-5s %-30s %-6s %-25s%n", "ID", "Album Name", "Year", "Artist");
        for (Album album : list) {
            System.out.printf("%-5d %-30s %-6d %-25s%n",
                    album.getId(), album.getName(), album.getYear(), album.getArtistName());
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
