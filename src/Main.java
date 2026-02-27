import Users.*;
import System.*;
import java.util.Scanner;

class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void welcome() {
        System.out.println("Welcome to Lackluster");
        System.out.println("===============================================");
        System.out.println("1. Admin login");
        System.out.println("2. Customer login");
        System.out.println("3. Quit");
    }

    public static void adminMenu(Administrator admin, Rental lackluster) {
        while (true) {
            System.out.println("===============================================");
            System.out.println("1. Add Movie");
            System.out.println("2. Remove Movie by ID");
            System.out.println("3. Remove Movie by Name");
            System.out.println("4. Browse Movies");
            System.out.println("5. Logout");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Enter movie name:");
                String name = scanner.nextLine();
                System.out.println("Enter movie price:");
                float price = scanner.nextFloat();
                System.out.println(admin.addMovie(name, price) ? "Movie added." : "Movie already exists.");

            } else if (choice == 2) {
                System.out.println("Enter movie ID:");
                System.out.println(admin.removeMovieByID(scanner.nextInt()) ? "Movie removed." : "Movie not found.");

            } else if (choice == 3) {
                System.out.println("Enter movie name:");
                System.out.println(admin.removeMovieByName(scanner.nextLine()) ? "Movie removed." : "Movie not found.");

            } else if (choice == 4) {
                lackluster.printMovies();

            } else if (choice == 5) {
                return;
            }
        }
    }

    public static void customerMenu(Customer customer, Rental lackluster) {
        while (true) {
            System.out.println("===============================================");
            System.out.println("1. Rent Movie by ID");
            System.out.println("2. Rent Movie by Name");
            System.out.println("3. Return Movie by ID");
            System.out.println("4. Return Movie by Name");
            System.out.println("5. My Movies");
            System.out.println("6. Browse Movies");
            System.out.println("7. Logout");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Enter movie ID:");
                System.out.println(customer.rentMovie(scanner.nextInt()) ? "Movie rented." : "Failed to rent.");

            } else if (choice == 2) {
                System.out.println("Enter movie name:");
                System.out.println(customer.rentMovieName(scanner.nextLine()) ? "Movie rented." : "Failed to rent.");

            } else if (choice == 3) {
                System.out.println("Enter movie ID:");
                System.out.println(customer.returnMovieID(scanner.nextInt()) ? "Movie returned." : "Failed to return.");

            } else if (choice == 4) {
                System.out.println("Enter movie name:");
                System.out.println(customer.returnMovieName(scanner.nextLine()) ? "Movie returned." : "Failed to return.");

            } else if (choice == 5) {
                customer.printMovies();

            } else if (choice == 6) {
                lackluster.printMovies();

            } else if (choice == 7) {
                return;
            }
        }
    }

    public static void main(String[] args) {
        Rental lackluster = new Rental();
        while (true) {
            welcome();
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Enter your ID:");
                Administrator admin = lackluster.addAdministrator(scanner.nextInt());
                adminMenu(admin, lackluster);

            } else if (choice == 2) {
                System.out.println("Enter your ID:");
                Customer customer = lackluster.addCustomer(scanner.nextInt());
                customerMenu(customer, lackluster);

            } else if (choice == 3) {
                System.out.println("Goodbye!");
                return;
            }
        }
    }
}