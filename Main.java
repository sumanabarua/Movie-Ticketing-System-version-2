import java.util.*;
import java.io.*;

// ---------------- USER CLASS (Encapsulation) ----------------
class User {
    private String username;
    private String password;

    public User(String u, String p) {
        this.username = u;
        this.password = p;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

// ---------------- LOGIN SYSTEM ----------------
class AuthSystem {

    private static final String FILE_NAME = "users.txt";

    // Register user
    public static void register(String username, String password) {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(username + "," + password + "\n");
            fw.close();
            System.out.println(" Registration Successful!");
        } catch (IOException e) {
            System.out.println("Error saving user.");
        }
    }

    // Login user
    public static boolean login(String username, String password) {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return false;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                String[] parts = data.split(",");

                if (parts[0].equals(username) && parts[1].equals(password)) {
                    sc.close();
                    return true;
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
        return false;
    }
}

// ---------------- MOVIE CLASS (Inheritance) ----------------
class Movie {
    protected String name;
    protected int price;

    public Movie(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void showDetails() {
        System.out.println(name + " - Price: " + price);
    }
}

// Child class (Polymorphism)
class PremiumMovie extends Movie {

    public PremiumMovie(String name, int price) {
        super(name, price);
    }

    @Override
    public void showDetails() {
        System.out.println(" Premium: " + name + " - Price: " + price);
    }
}

// ---------------- BOOKING SYSTEM ----------------
class Booking {
    private String movieName;
    private int seats;
    private int total;

    public Booking(String movieName, int seats, int price) {
        this.movieName = movieName;
        this.seats = seats;
        this.total = seats * price;
    }

    public void printTicket() {
        System.out.println("\n -------- TICKET --------");
        System.out.println("Movie: " + movieName);
        System.out.println("Seats: " + seats);
        System.out.println("Total: " + total);
        System.out.println("--------------------------\n");
    }
}

// ---------------- MAIN CLASS ----------------
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== MOVIE TICKETING SYSTEM =====");

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                registerUser();
            } else if (choice == 2) {
                if (loginUser()) {
                    movieMenu();
                }
            } else {
                System.out.println("Goodbye!");
                break;
            }
        }
    }

    // Register
    static void registerUser() {
        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        AuthSystem.register(u, p);
    }

    // Login
    static boolean loginUser() {
        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        if (AuthSystem.login(u, p)) {
            System.out.println(" Login Successful!");
            return true;
        } else {
            System.out.println(" Invalid login!");
            return false;
        }
    }

    // Movie Menu
    static void movieMenu() {

        Movie m1 = new Movie("Avengers", 400);
        Movie m2 = new Movie("Batman", 350);
        Movie m3 = new PremiumMovie("Avatar 2", 500);

        while (true) {
            System.out.println(" Movies:");
            System.out.println("1. Avengers");
            System.out.println("2. Batman");
            System.out.println("3. Avatar 2 (Premium)");
            System.out.println("4. Logout");

            System.out.print("Choose movie: ");
            int ch = sc.nextInt();

            if (ch == 4) break;

            Movie selected = null;

            if (ch == 1) selected = m1;
            else if (ch == 2) selected = m2;
            else if (ch == 3) selected = m3;

            if (selected != null) {
                selected.showDetails();
                bookTicket(selected);
            }
        }
    }

    // Booking
    static void bookTicket(Movie m) {
        System.out.print("Enter seats: ");
        int seats = sc.nextInt();

        Booking b = new Booking(m.name, seats, m.price);
        b.printTicket();
    }
}