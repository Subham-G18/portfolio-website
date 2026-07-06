import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Engineering Core Logic Suite Loaded ===");
        System.out.println("1. Advanced Mathematical Recursion (Towers of Hanoi)");
        System.out.println("2. Structural Array Data Engineering");
        System.out.print("Select a logic system to execute (1-2): ");
        
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter number of disks for mathematical induction: ");
                int disks = scanner.nextInt();
                System.out.println("Executing recursive sequence:");
                computeHanoi(disks, 'A', 'C', 'B');
                break;
            case 2:
                int[] dataArray = {12, 5, 7, 19, 23, 42, 11, 8};
                processDataArray(dataArray);
                break;
            default:
                System.out.println("Invalid selection. Terminating process safely.");
        }
        scanner.close();
    }

 
    public static void computeHanoi(int n, char source, char destination, char auxiliary) {
        if (n == 1) {
            System.out.println("Move disk 1 from rod " + source + " to rod " + destination);
            return;
        }
        computeHanoi(n - 1, source, auxiliary, destination);
        System.out.println("Move disk " + n + " from rod " + source + " to rod " + destination);
        computeHanoi(n - 1, auxiliary, destination, source);
    }
    public static void processDataArray(int[] arr) {
        System.out.println("\n--- Processing Structural Data Array ---");
        System.out.print("Source Elements: ");
        for (int val : arr) System.out.print(val + " ");
        System.out.println();

        int oddCount = 0, evenCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) evenCount++;
            else oddCount++;
        }
        System.out.println("Metrics Found -> Even Elements: " + evenCount + " | Odd Elements: " + oddCount);
    }
}
