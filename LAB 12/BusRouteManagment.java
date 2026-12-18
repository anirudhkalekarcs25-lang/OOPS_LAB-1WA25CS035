import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    private final LinkedList<String> stops = new LinkedList<>();

    public void addAtBeginning(String stop) {
        stops.addFirst(stop);
        System.out.println("Added '" + stop + "' at the beginning of the route.");
    }

    public void addAtEnd(String stop) {
        stops.addLast(stop);
        System.out.println("Added '" + stop + "' at the end of the route.");
    }

    public void addAtPosition(int index, String stop) {
        if (index < 0 || index > stops.size()) {
            System.out.println("Invalid position! Valid range is 0 to " + stops.size() + ".");
            return;
        }
        stops.add(index, stop);
        System.out.println("Added '" + stop + "' at position " + index + ".");
    }

    public void removeByName(String stop) {
        if (stops.remove(stop)) {
            System.out.println("Removed bus stop '" + stop + "' from the route.");
        } else {
            System.out.println("Bus stop '" + stop + "' not found.");
        }
    }

    public void removeByPosition(int index) {
        if (index < 0 || index >= stops.size()) {
            System.out.println("Invalid position! No bus stop removed.");
            return;
        }
        String removed = stops.remove(index);
        System.out.println("Removed bus stop '" + removed + "' from position " + index + ".");
    }

    public void searchStop(String stop) {
        int index = stops.indexOf(stop);
        if (index != -1) {
            System.out.println("Bus stop '" + stop + "' found at position " + index + ".");
        } else {
            System.out.println("Bus stop '" + stop + "' not found in the route.");
        }
    }

    public void displayRoute() {
        if (stops.isEmpty()) {
            System.out.println("Bus route is currently empty.");
            return;
        }
        System.out.println("\n--- Bus Route Stops (Order of Travel) ---");
        for (int i = 0; i < stops.size(); i++) {
            System.out.println(i + ". " + stops.get(i));
        }
    }

    public static void main(String[] args) {
        Main route = new Main();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add at Beginning  2. Add at End  3. Add at Position");
            System.out.println("4. Remove by Name    5. Remove by Pos 6. Search Stop");
            System.out.println("7. Display Route     8. Exit");
            System.out.print("Choice: ");

            if (!sc.hasNextInt()) break;
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter stop name: ");
                    route.addAtBeginning(sc.nextLine().trim());
                }
                case 2 -> {
                    System.out.print("Enter stop name: ");
                    route.addAtEnd(sc.nextLine().trim());
                }
                case 3 -> {
                    System.out.print("Enter position (0-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter stop name: ");
                    route.addAtPosition(pos, sc.nextLine().trim());
                }
                case 4 -> {
                    System.out.print("Enter stop name to remove: ");
                    route.removeByName(sc.nextLine().trim());
                }
                case 5 -> {
                    System.out.print("Enter position to remove (0-based): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    route.removeByPosition(pos);
                }
                case 6 -> {
                    System.out.print("Enter stop name to search: ");
                    route.searchStop(sc.nextLine().trim());
                }
                case 7 -> route.displayRoute();
                case 8 -> {
                    sc.close();
                    System.out.println("Name:Anirudh Kalekar");
                    System.out.println("USN:1WA25CS035");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
        System.out.println("Name:Anirudh Kalekar");
        System.out.println("USN:1WA25CS035");
    }
}
