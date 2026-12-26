import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        boolean hasMinLength = password.length() >= 8;
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                hasUpper = true;
            } else if (ch >= 'a' && ch <= 'z') {
                hasLower = true;
            } else if (ch >= '0' && ch <= '9') {
                hasDigit = true;
            }
        }

        int passedCount = 0;
        if (hasMinLength) passedCount++;
        if (hasUpper) passedCount++;
        if (hasLower) passedCount++;
        if (hasDigit) passedCount++;

        System.out.println("\n--- VALIDATION RESULTS ---");
        System.out.println("1. At least 8 characters : " + (hasMinLength ? "PASS" : "FAIL"));
        System.out.println("2. At least 1 uppercase  : " + (hasUpper ? "PASS" : "FAIL"));
        System.out.println("3. At least 1 lowercase  : " + (hasLower ? "PASS" : "FAIL"));
        System.out.println("4. At least 1 digit      : " + (hasDigit ? "PASS" : "FAIL"));

        String rating;
        if (passedCount == 4) {
            rating = "Strong";
        } else if (passedCount == 3) {
            rating = "Medium";
        } else {
            rating = "Weak";
        }

        System.out.println("Overall Strength: " + rating + " (" + passedCount + "/4 rules passed)");

        sc.close();
    }
}
