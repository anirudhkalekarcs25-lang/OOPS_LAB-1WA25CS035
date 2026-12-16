import java.util.LinkedList;

class BusRouteManager {

    private LinkedList<String> route;

    public BusRouteManager() {
        route = new LinkedList<>();
    }

    public void addStopAtBeginning(String stop) {
        route.addFirst(stop);
        System.out.println("Success: '" + stop + "' added at the beginning of the route.");
    }

    public void addStopAtEnd(String stop) {
        route.addLast(stop);
        System.out.println("Success: '" + stop + "' added at the end of the route.");
    }

    public void addStopAtPosition(int position, String stop) {
        if (position < 1 || position > route.size() + 1) {
            System.out.println("Error: Invalid position. Valid range is 1 to " + (route.size() + 1) + ".");
            return;
        }
        route.add(position - 1, stop);
        System.out.println("Success: '" + stop + "' added at position " + position + ".");
    }

    public void removeStopByName(String stopName) {
        int indexToRemove = -1;
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).equalsIgnoreCase(stopName)) {
                indexToRemove = i;
                break;
            }
        }

        if (indexToRemove != -1) {
            String removedStop = route.remove(indexToRemove);
            System.out.println("Success: Bus stop '" + removedStop + "' removed from the route.");
        } else {
            System.out.println("Not Found: Bus stop '" + stopName + "' does not exist in the route.");
        }
    }

    public void removeStopByPosition(int position) {
        if (route.isEmpty()) {
            System.out.println("Error: The route is currently empty.");
            return;
        }
        if (position < 1 || position > route.size()) {
            System.out.println("Error: Invalid position. Valid range is 1 to " + route.size() + ".");
            return;
        }
        String removedStop = route.remove(position - 1);
        System.out.println("Success: Bus stop '" + removedStop + "' at position " + position + " has been removed.");
    }

    public void searchStop(String stopName) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).equalsIgnoreCase(stopName)) {
                System.out.println("Found: '" + route.get(i) + "' is at stop number " + (i + 1) + " in the route.");
                return;
            }
        }
        System.out.println("Not Found: Bus stop '" + stopName + "' is not on this route.");
    }

    public void displayRoute() {
        if (route.isEmpty()) {
            System.out.println("The bus route currently has no stops.");
            return;
        }
        System.out.println("\n--- Current Bus Route ---");
        for (int i = 0; i < route.size(); i++) {
            System.out.print((i + 1) + ". " + route.get(i));
            if (i < route.size() - 1) {
                System.out.print("  -->  ");
            }
        }
        System.out.println("\n-------------------------\n");
    }

    public static void main(String[] args) {
        BusRouteManager manager = new BusRouteManager();

        manager.addStopAtEnd("Jayanagar");
        manager.addStopAtEnd("Majestic");
        manager.addStopAtBeginning("Banashankari");
        manager.displayRoute();

        manager.addStopAtPosition(2, "JP Nagar");
        manager.displayRoute();

        manager.searchStop("Jayanagar");
        manager.searchStop("Indiranagar");
        System.out.println();

        manager.removeStopByName("JP Nagar");
        manager.removeStopByPosition(3);
        manager.removeStopByName("Whitefield");
        manager.displayRoute();
        System.out.println("Name:Anirudh Kalekar");
        System.out.println("USN:1WA25CS035");
    }
}
