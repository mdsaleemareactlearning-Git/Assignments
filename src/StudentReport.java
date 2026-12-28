import java.util.Scanner;
//this comment added by jagadish
public class StudentReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students (S): ");
        int S = sc.nextInt();
        System.out.print("Enter number of subjects (M): ");
        int M = sc.nextInt();
        sc.nextLine();

        String[] names = new String[S];
        int[][] marks = new int[S][M];

        int highestTotal = -1;
        String topperName = "";

        for (int i = 0; i < S; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            System.out.println("Enter marks for " + M + " subjects:");
            for (int j = 0; j < M; j++) {
                System.out.print("  Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }

        System.out.println("\n--- STUDENT REPORT CARD ---");
        for (int i = 0; i < S; i++) {
            int total = 0;
            for (int j = 0; j < M; j++) {
                total += marks[i][j];
            }

            double average = (double) total / M;

            String grade;
            if (average >= 90) {
                grade = "A";
            } else if (average >= 75) {
                grade = "B";
            } else if (average >= 50) {
                grade = "C";
            } else {
                grade = "Fail";
            }

            if (total > highestTotal) {
                highestTotal = total;
                topperName = names[i];
            }

            System.out.println("Name:" +names[i]+ "  Total: " +total+ "  Average: "+average+ "  Grade: "+grade);
        }

        if (S > 0) {
            System.out.println("Class Topper: " + topperName + " (Total Score: " + highestTotal + ")");
        }

        sc.close();
    }
}
