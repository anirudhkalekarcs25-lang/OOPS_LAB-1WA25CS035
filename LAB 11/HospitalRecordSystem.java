import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Map;

class PatientRecord<T1, T2> {
    private Map<T1, T2> records;

    public PatientRecord() {
        records = new LinkedHashMap<>();
    }

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        records.put(patientID, doctorAssigned);
    }

    public void displayRecord() {
        if (records.isEmpty()) {
            System.out.println("No records available.");
            return;
        }
        for (Map.Entry<T1, T2> entry : records.entrySet()) {
            System.out.println("Patient ID: " + entry.getKey() + " | Doctor Assigned: " + entry.getValue());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphanumericRecords = new PatientRecord<>();
        PatientRecord<String, String> numericStringRecords = new PatientRecord<>();

        System.out.println("=== Hospital Patient Record System ===");

        System.out.print("\nEnter number of patients with Alphanumeric IDs: ");
        int count1 = Integer.parseInt(reader.readLine().trim());

        for (int i = 1; i <= count1; i++) {
            System.out.print("Enter Alphanumeric Patient ID #" + i + " (e.g., P101A): ");
            String id = reader.readLine();
            System.out.print("Enter Assigned Doctor Name: ");
            String doctor = reader.readLine();

            alphanumericRecords.addRecord(id, doctor);
        }

        System.out.print("\nEnter number of patients with Numeric IDs: ");
        int count2 = Integer.parseInt(reader.readLine().trim());

        for (int i = 1; i <= count2; i++) {
            System.out.print("Enter Numeric Patient ID #" + i + " (e.g., 10045): ");
            String id = reader.readLine();
            System.out.print("Enter Assigned Doctor Name: ");
            String doctor = reader.readLine();

            numericStringRecords.addRecord(id, doctor);
        }

        System.out.println("\n--- Alphanumeric Patient Records ---");
        alphanumericRecords.displayRecord();

        System.out.println("\n--- Numeric Patient Records (Stored as String) ---");
        numericStringRecords.displayRecord();
        System.out.println("Name:Anirudh Kalekar");
        System.out.println("USN:1WA25CS035");
    }
}
