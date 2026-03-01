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
        if (system.rentMovieID(id)) {
            moviesID.add(id);
            moviesName.add(system.getMovieByID(id).getMovieName());
            return true;
        }
        return false;
    }

    public boolean rentMovieName(String n) {
        if (system.rentMovieName(n)) {
            moviesName.add(n);
            moviesID.add(system.getMovieByName(n).getMovieId());
            return true;
        }
        return false;
    }

    public boolean returnMovieID(Integer id) {
        if(system.returnMovieID(id)) {
            moviesID.remove(id);
            moviesName.remove(system.getMovieByID(id).getMovieName());
            return true;
        }
        return false;
    }

    public boolean returnMovieName(String n) {
        if(system.returnMovieName(n)) {
            moviesName.remove(n);
            moviesID.remove(system.getMovieByName(n).getMovieId());
            return true;
        }
        return false;    }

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
