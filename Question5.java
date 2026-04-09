
import java.util.*;

class Movie {

    private String movieName;
    private String company;
    private String genre;
    private int budget;

    // Constructor
    public Movie(String movieName, String company, String genre, int budget) {
        this.movieName = movieName;
        this.company = company;
        this.genre = genre;
        this.budget = budget;
    }

    // Getters
    public String getMovieName() {
        return movieName;
    }

    public String getCompany() {
        return company;
    }

    public String getGenre() {
        return genre;
    }

    public int getBudget() {
        return budget;
    }

    // Setters
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }
}

class Solution {

    public static Movie[] getMovieByGenre(Movie[] movies, String searchGenre) {
        List<Movie> result = new ArrayList<>();

        for (Movie m : movies) {
            if (m.getGenre().equalsIgnoreCase(searchGenre)) {
                result.add(m);
            }
        }

        return result.toArray(new Movie[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Movie[] movies = new Movie[4];

        for (int i = 0; i < 4; i++) {
            String name = sc.nextLine();
            String company = sc.nextLine();
            String genre = sc.nextLine();
            int budget = sc.nextInt();
            sc.nextLine(); // consume newline

            movies[i] = new Movie(name, company, genre, budget);
        }

        String searchGenre = sc.nextLine();

        Movie[] result = getMovieByGenre(movies, searchGenre);

        for (Movie m : result) {
            if (m.getBudget() > 80000000) {
                System.out.println("High Budget Movie");
            } else {
                System.out.println("Low Budget Movie");
            }
        }
    }
}
