package System;
public class Movie {
    int movieId;
    String movieName;
    boolean rented;
    float price;

    public Movie(int movieId, String movieName, float price) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.rented = false;
        this.price = price;
    }

    public boolean rent() {
        if(isRented())
            return false;
        rented = true;
        return true;
    }

    public boolean returnMovie() {
        if(isRented()) {
            rented = false;
            return true;
        }
        return false;
    }

    public boolean isRented() {
        return rented;
    }

    public String getMovieName() {
        return movieName;
    }

    public float getPrice() {
        return price;
    }

    public int getMovieId() {
        return movieId;
    }

    public void printMovie() {
        System.out.printf("%-5d | %-20s | %-6b | $%.2f%n",
                movieId, movieName, rented, price);
    }
}
