package Users;
import System.Rental;
import java.util.ArrayList;

public class Customer {
    int id;
    Rental system;
    ArrayList<Integer> moviesID;
    ArrayList<String> moviesName;

    public Customer(int i ,Rental r) {
        id = i;
        system = r;
        moviesID = new ArrayList<>();
        moviesName = new ArrayList<>();
    }

    public boolean rentMovie(Integer id) {
        return system.rentMovieID(id);
    }

    public boolean rentMovieName(String n) {
        return system.rentMovieName(n);
    }

    public boolean returnMovieID(int id) {
        return system.returnMovieID(id);
    }

    public boolean returnMovieName(String n) {
        return system.returnMovieName(n);
    }

    public void printMovies() {
        System.out.printf("%-5s | %-20s | %-5s | %.2s%n",
                "ID", "Name", "Rented", "Price");
        System.out.println("-----------------------------------------------");
        for(int i: moviesID) {
            system.getMovieByID(i).printMovie();
        }
        System.out.println("-----------------------------------------------");
    }
}
