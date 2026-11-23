public class Game {
    private String title;
    private String genre;
    private int releaseYear;
    private double rating;

    public Game(String title, String genre, int releaseYear, double rating) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }
    public String getTitleName() {
        return title;
    }
    public void setTitleName(String title) {
        this.title = title;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }
    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        this.rating = rating;
    }
    public String getTitle() {
        return title + " (" + releaseYear + ") - " + genre + " [Rating: " + rating + "/10]";
    }
    public String getDescription() {
        return "Title: " + title + "\n"
                + "Genre: " + genre + "\n"
                + "Release Year: " + releaseYear + "\n"
                + "Rating: " + rating + "/10" + "\n"
                + "Top Rated: " + (isTopRated() ? "Yes" : "No");
    }
    public boolean isTopRated() {
        return rating >= 8.5;
    }
    public int getYearsSinceRelease(int currentYear) {
        return currentYear - releaseYear;
    }
    public String toFileFormat() {
        String safeTitle = title.replace(";", ",");
        String safeGenre = genre.replace(";", ",");
        return safeTitle + ";" + safeGenre + ";" + releaseYear + ";" + rating;
    }
    public static Game fromFileFormat(String line) {
        String[] parts = line.split(";");
        if (parts.length != 4) {
            return null;
        }
        String title = parts[0];
        String genre = parts[1];
        int year = Integer.parseInt(parts[2]);
        double rating = Double.parseDouble(parts[3]);
        return new Game(title, genre, year, rating);
    }
}