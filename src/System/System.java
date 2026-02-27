package System;
import java.util.*;

public class System {
    ArrayList<Movie> movies;
    HashMap<Integer, Movie> moviesTable;
    HashMap<String, Movie> moviesNames;
    Integer idCounter;

    public System() {
        idCounter = 0;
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

    public boolean addMovie(String name, int price) {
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

    private void removeMovie(Movie movie) {
        movies.remove(movie);
        moviesTable.remove(movie.getMovieId());
        moviesNames.remove(movie.getMovieName());
    }
}
