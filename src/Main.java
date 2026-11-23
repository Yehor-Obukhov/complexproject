import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GameCollection collection = new GameCollection();
    public static void main(String[] args) {
        System.out.println("Welcome to the game database!");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    collection.printList();
                    break;
                case "2":
                    handleAddGame();
                    break;
                case "3":
                    handleRemoveGame();
                    break;
                case "4":
                    collection.sort();
                    break;
                case "5":
                    handleSearchByPhrase();
                    break;
                case "6":
                    handleSearchByYear();
                    break;
                case "7":
                    collection.printAll();
                    break;
                case "8":
                    handlePrintOne();
                    break;
                case "9":
                    collection.readFromFile();
                    break;
                case "10":
                    collection.saveToFile();
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    public static void printMenu() {
        System.out.println("\nChoose an option to proceed:");
        System.out.println("1 - print game list");
        System.out.println("2 - add new game");
        System.out.println("3 - remove game");
        System.out.println("4 - sort games by year");
        System.out.println("5 - search games by title or genre");
        System.out.println("6 - search games by year");
        System.out.println("7 - print detailed game list");
        System.out.println("8 - print details of one game");
        System.out.println("9 - read games from the file");
        System.out.println("10 - save games to the file");
        System.out.println("0 - exit the program");
        System.out.print("Your choice: ");
    }
    private static void handleAddGame() {
        System.out.print("Enter game title: ");
        String title = scanner.nextLine();

        System.out.print("Enter game genre: ");
        String genre = scanner.nextLine();

        int year = readInt("Enter release year: ");
        double rating = readDouble("Enter rating (0.0 - 10.0): ");

        Game game = new Game(title, genre, year, rating);
        collection.add(game);
        System.out.println("Game added successfully!");
    }
    private static void handleRemoveGame() {
        collection.printList();
        if (collection.getCount() == 0) {
            return;
        }
        int index = readInt("Enter the index of the game to delete: ");
        collection.remove(index);
    }
    private static void handlePrintOne() {
        int index = readInt("Enter the index of the game: ");
        collection.printOne(index);
    }
    private static void handleSearchByPhrase() {
        System.out.print("Enter search phrase (title or genre): ");
        String phrase = scanner.nextLine();
        collection.search(phrase);
    }
    private static void handleSearchByYear() {
        int year = readInt("Enter release year to search: ");
        collection.searchByYear(year);
    }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer number.");
            }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid decimal number (e.g. 9.5).");
            }
        }
    }
}