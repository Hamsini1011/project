import java.util.*;

class Movie {
    String name;
    String genre;
    int priority;

    Movie(String name, String genre, int priority) {
        this.name = name;
        this.genre = genre;
        this.priority = priority;
    }
}

public class MovieJobScheduling {
    public static void main(String[] args) {

        Movie[] movies = {
            new Movie("Inception", "SciFi", 9),
            new Movie("Avatar", "Action", 7),
            new Movie("Interstellar", "SciFi", 10),
            new Movie("Frozen", "Animation", 6)
        };

        // Sort movies by priority (highest first)
        for (int i = 0; i < movies.length - 1; i++) {
            for (int j = i + 1; j < movies.length; j++) {
                if (movies[i].priority < movies[j].priority) {
                    Movie temp = movies[i];
                    movies[i] = movies[j];
                    movies[j] = temp;
                }
            }
        }

        System.out.println("Movie Watchlist Schedule\n");

        for (Movie m : movies) {
            System.out.println(
                "Movie: " + m.name +
                " | Genre: " + m.genre +
                " | Priority: " + m.priority
            );
        }
    }
}