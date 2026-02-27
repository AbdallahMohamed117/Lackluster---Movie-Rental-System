package System;
import java.util.*;
import Users.*;
public class Rental {
    ArrayList<Movie> movies;
    HashMap<Integer, Movie> moviesTable;
    HashMap<String, Movie> moviesNames;
    HashMap<Integer,Customer> customerTable;
    HashMap<Integer, Administrator> adminTable;
    Integer idCounter;

    public Rental() {
        idCounter = 0;
        moviesNames = new HashMap<>();
        movies = new ArrayList<>();
        moviesTable = new HashMap<>();
        customerTable = new HashMap<>();
        adminTable = new HashMap<>();
    }

    public boolean rentMovieID(Integer id) {
        return moviesTable.get(id).rent();
    }
    public boolean returnMovieID(Integer id) {
        return moviesTable.get(id).returnMovie();
    }

    public boolean rentMovieName(String name) {
        return moviesNames.get(name).rent();
    }
    public boolean returnMovieName(String name) {
        return moviesNames.get(name).returnMovie();
    }

    public boolean addMovie(String name, float price) {
        if(moviesNames.containsKey(name))
            return false;
        Movie movie = new Movie(idCounter,name,price);
        movies.add(movie);
        moviesTable.put(idCounter,movie);
        moviesNames.put(name,movie);
        idCounter++;
        return true;
    }

    public boolean removeMovieID(Integer id) {
        if(moviesTable.containsKey(id)) {
            Movie movie = moviesTable.get(id);
            removeMovie(movie);
            return true;
        }
        return false;
    }
    public boolean removeMovieName(String name) {
        if(moviesNames.containsKey(name)) {
            Movie movie = moviesNames.get(name);
            removeMovie(movie);
            return true;
        }
        return false;
    }

    public void printMovies() {
        System.out.printf("%-5s | %-20s | %-5s | %.2s%n",
                "ID", "Name", "Rented", "Price");
        System.out.println("-----------------------------------------------");
        for (Movie m : movies) {
            m.printMovie();
        }
        System.out.println("-----------------------------------------------");
    }

    public Customer addCustomer(int id) {
        if(!customerTable.containsKey(id)) {
            Customer curr = new Customer(id, this);
            customerTable.put(id, curr);
            return curr;
        }
        return customerTable.get(id);
    }

    public Administrator addAdministrator(int id) {
        if(!adminTable.containsKey(id)) {
            Administrator admin = new Administrator(id,this);
            adminTable.put(id,admin);
            return admin;
        }
        return adminTable.get(id);
    }

    public Movie getMovieByID(int id) {
        return moviesTable.get(id);
    }

    public Movie getMovieByName(String n) {
        return moviesNames.get(n);
    }

    private void removeMovie(Movie movie) {
        movies.remove(movie);
        moviesTable.remove(movie.getMovieId());
        moviesNames.remove(movie.getMovieName());
    }
}
