class BusReservation {
    private int availableSeats = 1;

    public void bookSeatUnsynchronized(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (availableSeats >= seatsRequested) {
            System.out.println(customerName + " sees " + availableSeats + " seat(s) available. Proceeding to book...");
                        try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", no seats available.");
        }
    }
    public synchronized void bookSeatSynchronized(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (availableSeats >= seatsRequested) {
            System.out.println(customerName + " sees " + availableSeats + " seat(s) available. Proceeding to book...");
                        try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", no seats available.");
        }
    }
}

class CustomerThread extends Thread {
    private BusReservation bus;
    private String customerName;
    private int seatsRequested;
    private boolean useSynchronization;

    public CustomerThread(BusReservation bus, String customerName, int seatsRequested, boolean useSynchronization) {
        this.bus = bus;
        this.customerName = customerName;
        this.seatsRequested = seatsRequested;
        this.useSynchronization = useSynchronization;
    }

    @Override
    public void run() {
        if (useSynchronization) {
            bus.bookSeatSynchronized(customerName, seatsRequested);
        } else {
            bus.bookSeatUnsynchronized(customerName, seatsRequested);
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== SCENARIO 1: WITHOUT SYNCHRONIZATION (RACE CONDITION) ===");
        BusReservation unsafeBus = new BusReservation();
        CustomerThread c1 = new CustomerThread(unsafeBus, "Customer A", 1, false);
        CustomerThread c2 = new CustomerThread(unsafeBus, "Customer B", 1, false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\n=== SCENARIO 2: WITH SYNCHRONIZATION (THREAD-SAFE) ===");
        BusReservation safeBus = new BusReservation();
        CustomerThread c3 = new CustomerThread(safeBus, "Customer C", 1, true);
        CustomerThread c4 = new CustomerThread(safeBus, "Customer D", 1, true);

        c3.start();
        c4.start();
        
        c3.join();
        c4.join();
        System.out.println("Name:Ananya J Bhat");
        System.out.println("USN:1WA25CS034");
    }
}
