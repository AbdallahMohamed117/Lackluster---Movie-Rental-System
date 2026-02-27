package Users;
import System.Rental;

public class Administrator {
    int id;
    Rental system;

    public Administrator(int i, Rental r) {
        id = i;
        system = r;
    }

    public boolean addMovie(String name, float price) {
        return system.addMovie(name, price);
    }

    public boolean removeMovieByID(int id) {
        return system.removeMovieID(id);
    }

    public boolean removeMovieByName(String name) {
        return system.removeMovieName(name);
    }
}