import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class SeriesManager implements ISeries {
    private final List<Series> seriesList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    // -------- ISeries methods --------
    @Override
    public void captureSeries() {
        System.out.print("Enter series ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter series name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter age restriction: ");
        int age = readInt();

        System.out.print("Enter number of episodes: ");
        int episodes = readInt();

        seriesList.add(new Series(id, name, age, episodes));
        System.out.println("Series added successfully!\n");
    }

    @Override
    public void searchSeries() {
        System.out.print("Enter series ID to search: ");
        String id = scanner.nextLine().trim();

        Series s = findById(id);
        if (s == null) {
            System.out.println("Series not found.\n");
        } else {
            System.out.println("Series Found!");
            System.out.println(s);
        }
    }

    @Override
    public void updateSeriesAge() {
        System.out.print("Enter series ID to update age restriction: ");
        String id = scanner.nextLine().trim();

        Series s = findById(id);
        if (s == null) {
            System.out.println("Series not found.\n");
            return;
        }

        System.out.print("Enter new age restriction: ");
        int newAge = readInt();
        s.setSeriesAge(newAge);
        System.out.println("Age restriction updated!\n");
    }

    @Override
    public void deleteSeries() {
        System.out.print("Enter series ID to delete: ");
        String id = scanner.nextLine().trim();

        boolean removed = seriesList.removeIf(s -> s.getSeriesId().equalsIgnoreCase(id));
        if (removed) {
            System.out.println("Series deleted successfully!\n");
        } else {
            System.out.println("Series not found.\n");
        }
    }

    @Override
    public void printSeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available.\n");
            return;
        }
        int i = 1;
        for (Series s : seriesList) {
            System.out.println("Series " + (i++));
            System.out.println("-------------------------------------");
            System.out.print(s);
            System.out.println("-------------------------------------\n");
        }
    }

    // -------- Small console app (menu) --------
    public void runApp() {
        int choice;
        do {
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            choice = readInt();

            switch (choice) {
                case 1 -> captureSeries();
                case 2 -> searchSeries();
                case 3 -> updateSeriesAge();
                case 4 -> deleteSeries();
                case 5 -> printSeriesReport();
                case 6 -> System.out.println("Exiting application...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    // -------- Helpers --------
    private Series findById(String id) {
        for (Series s : seriesList) {
            if (s.getSeriesId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    private int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
