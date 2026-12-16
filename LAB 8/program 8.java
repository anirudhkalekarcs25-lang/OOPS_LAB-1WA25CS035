import java.util.Scanner;

public class EmailStringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student's email address: ");
        String rawEmail = scanner.nextLine();
        String email = rawEmail.trim();
        System.out.println("\n1. Trimmed Email: '" + email + "'");

      
        System.out.println("2. Length of email: " + email.length());

        int atIndex = email.indexOf('@');
        if (atIndex != -1 && atIndex != 0 && atIndex != email.length() - 1) {
       
            String username = email.substring(0, atIndex);
            System.out.println("3. Username: " + username);
            String domain = email.substring(atIndex + 1);
            System.out.println("4. Domain: " + domain);
            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("   -> Verification: Valid BMSCE institutional domain.");
            } else {
                System.out.println("   -> Verification: Does NOT belong to bmsce.ac.in.");
            }
        } else {
            System.out.println("3 & 4. Invalid email format (missing or misplaced '@' symbol).");
        }

   
        String lowerEmail = email.toLowerCase();
        System.out.println("5. Lowercase Email: " + lowerEmail);

        System.out.print("\nEnter prefix to check (e.g., registration number): ");
        String prefix = scanner.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("6. Yes, the email starts with '" + prefix + "'.");
        } else {
            System.out.println("6. No, the email does not start with '" + prefix + "'.");
        }
        boolean endsWithValidDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("7. Ends with 'bmsce.ac.in': " + endsWithValidDomain);

        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("8. Updated Email (domain replaced): " + updatedEmail);

   
        System.out.print("\nEnter a character or sequence to search (e.g., 'cse' or '2025'): ");
        String sequence = scanner.nextLine();
        System.out.println("9. Contains '" + sequence + "': " + email.contains(sequence));

   
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (email.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. The email addresses are different.");
        }

        scanner.close();
      System.out.println("/nNAME:Anirudh Kalekar");
      System.out.println("USN :1WA25CS035");
      
    }
}
