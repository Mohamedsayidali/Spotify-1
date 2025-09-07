//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Return the song at a given index
    // Use conditions to return "Invalid index" if the index is greater than 4
    public static String getSong(String[] songs, int index) {
        if (index >= 0 && index < songs.length) {
            return songs[index];
        } else {
            return "Invalid index";
        }
    }

    // Increment the play count for a song
    public static int incrementPlayCount(int playCount) {
        return ++playCount; // unary operator ++
    }

    public static void main(String[] args) {
        // Create an array of 5 song names
        String[] songs = {"Blinding Lights", "Shape of You", "Levitating", "Peaches", "Stay"};

        // Print the first song using getSong()
        System.out.println("Song at index 0: " + getSong(songs, 0));

        // Example of handling bad input
        System.out.println("Song at index 7: " + getSong(songs, 7));

        // Start with a play count of 0
        int playCount = 0;

        // Call incrementPlayCount() twice
        playCount = incrementPlayCount(playCount);
        playCount = incrementPlayCount(playCount);

        // Print the final value
        System.out.println("Play count for Song 1: " + playCount);
    }
}
