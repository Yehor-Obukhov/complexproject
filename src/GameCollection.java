import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameCollection {
    private Game[] items;
    private int count;
    private final Path filePath = Path.of("games_database.txt");

    public GameCollection() {
        this.items = new Game[0];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }
    public void add(Game item) {
        items = Arrays.copyOf(items, count + 1);
        items[count] = item;
        count++;
    }
    public void remove(int i) {
        if (i < 0 || i >= count) {
            System.out.println("Error: invalid index.");
            return;
        }
        Game[] newItems = new Game[count - 1];
        int newIndex = 0;

        for (int j = 0; j < count; j++) {
            if (j != i) {
                newItems[newIndex] = items[j];
                newIndex++;
            }
        }
        items = newItems;
        count--;
        System.out.println("Item at index " + i + " has been removed.");
    }
    public void printOne(int i) {
        if (i < 0 || i >= count) {
            System.out.println("Error: invalid index.");
            return;
        }
        System.out.println("--- Item [" + i + "] ---");
        System.out.println(items[i].getDescription());
    }
    public void printAll() {
        if (count == 0) {
            System.out.println("The collection is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("=== Item [" + i + "] ===");
            System.out.println(items[i].getDescription());
        }
    }
    public void printList() {
        if (count == 0) {
            System.out.println("The collection is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(i + ". " + items[i].getTitle());
        }
    }
    public void sort() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1 - i; j++) {
                if (items[j].getReleaseYear() > items[j + 1].getReleaseYear()) {
                    Game temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
        System.out.println("Collection sorted by release year.");
    }
    public void search(String phrase) {
        String lowerPhrase = phrase.toLowerCase();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            boolean matchesTitle = items[i].getTitleName().toLowerCase().contains(lowerPhrase);
            boolean matchesGenre = items[i].getGenre().toLowerCase().contains(lowerPhrase);

            if (matchesTitle || matchesGenre) {
                System.out.println(i + ". " + items[i].getTitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items found matching: " + phrase);
        }
    }
    public void searchByYear(int year) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (items[i].getReleaseYear() == year) {
                System.out.println(i + ". " + items[i].getTitle());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items found for year: " + year);
        }
    }
    public void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lines.add(items[i].toFileFormat());
        }
        try {
            Files.write(filePath, lines, StandardCharsets.UTF_8);
            System.out.println("Saved " + count + " items to " + filePath);
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
    public void readFromFile() {
        if (!Files.exists(filePath)) {
            System.out.println("File " + filePath + " does not exist yet.");
            return;
        }
        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            this.items = new Game[0];
            this.count = 0;

            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    Game game = Game.fromFileFormat(line);
                    if (game != null) {
                        add(game);
                    }
                }
            }
            System.out.println("Loaded " + count + " items from " + filePath);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}