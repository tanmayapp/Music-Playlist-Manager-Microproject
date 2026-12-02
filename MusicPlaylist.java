import java.util.Scanner;

class Song {
    String title;
    String artist;
    Song prev;
    Song next;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.prev = null;
        this.next = null;
    }
}

class MusicPlaylist {
    Song head = null;
    Song tail = null;
    Song current = null;

    // Add a song
    void addSong(String title, String artist) {
        Song newSong = new Song(title, artist);

        if (head == null) {
            head = tail = current = newSong;
        } else {
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }

        System.out.println("Song added successfully!");
    }

    // Remove a song
    void removeSong(String title) {
        Song temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title.trim())) {

                if (temp == head) {
                    head = temp.next;
                }

                if (temp == tail) {
                    tail = temp.prev;
                }

                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                }

                if (current == temp) {
                    current = (temp.next != null) ? temp.next : temp.prev;
                }

                temp.prev = null;
                temp.next = null;

                System.out.println("Song removed successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Song not found!");
    }

    // Play current song
    void playCurrentSong() {
        if (current == null) {
            System.out.println("Playlist is empty!");
        } else {
            System.out.println("Now Playing: " + current.title + " - " + current.artist);
        }
    }

    // Play next song
    void playNextSong() {
        if (current == null) {
            System.out.println("Playlist is empty!");
        } else if (current.next == null) {
            System.out.println("No next song available!");
        } else {
            current = current.next;
            playCurrentSong();
        }
    }

    // Play previous song
    void playPreviousSong() {
        if (current == null) {
            System.out.println("Playlist is empty!");
        } else if (current.prev == null) {
            System.out.println("No previous song available!");
        } else {
            current = current.prev;
            playCurrentSong();
        }
    }

    // Display playlist
    void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist is empty!");
            return;
        }

        Song temp = head;

        System.out.println("\n----- MUSIC PLAYLIST -----");

        while (temp != null) {
            System.out.print(temp.title + " - " + temp.artist);

            if (temp == current) {
                System.out.print(" <-- CURRENT SONG");
            }

            System.out.println();
            temp = temp.next;
        }
    }

    // Search song
    void searchSong(String title) {
        Song temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title.trim())) {
                System.out.println("Song Found!");
                System.out.println("Title: " + temp.title);
                System.out.println("Artist: " + temp.artist);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Song not found!");
    }

    // Count total songs
    void countSongs() {
        int count = 0;
        Song temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total songs in playlist: " + count);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MusicPlaylist playlist = new MusicPlaylist();

        int choice = 0;

        do {
            System.out.println("\n===== MUSIC PLAYLIST MANAGER =====");
            System.out.println("1. Add Song");
            System.out.println("2. Remove Song");
            System.out.println("3. Play Current Song");
            System.out.println("4. Play Next Song");
            System.out.println("5. Play Previous Song");
            System.out.println("6. Display Playlist");
            System.out.println("7. Search Song");
            System.out.println("8. Count Total Songs");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter song title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter artist name: ");
                    String artist = sc.nextLine();

                    if (title.trim().isEmpty() || artist.trim().isEmpty()) {
                        System.out.println("Title and artist cannot be empty!");
                    } else {
                        playlist.addSong(title.trim(), artist.trim());
                    }
                    break;

                case 2:
                    System.out.print("Enter song title to remove: ");
                    String removeTitle = sc.nextLine();
                    playlist.removeSong(removeTitle);
                    break;

                case 3:
                    playlist.playCurrentSong();
                    break;

                case 4:
                    playlist.playNextSong();
                    break;

                case 5:
                    playlist.playPreviousSong();
                    break;

                case 6:
                    playlist.displayPlaylist();
                    break;

                case 7:
                    System.out.print("Enter song title to search: ");
                    String searchTitle = sc.nextLine();
                    playlist.searchSong(searchTitle);
                    break;

                case 8:
                    playlist.countSongs();
                    break;

                case 9:
                    System.out.println("Thank you for using Music Playlist Manager!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }
}