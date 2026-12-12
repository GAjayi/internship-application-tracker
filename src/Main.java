import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        boolean isRunning = true;
        while(isRunning){
            System.out.println("\n\n");
            System.out.println("=========================================");
            System.out.println("     INTERNSHIP APPLICATION TRACKER     ");
            System.out.println("=========================================\n\n");

            System.out.println("1. Add a new application");
            System.out.println("2. View all applications");
            System.out.println("3. Search applications");
            System.out.println("4. Update application status");
            System.out.println("5. Delete an application");
            System.out.println("6. Exit");

            System.out.print("\n\nPlease select an option (1-6): ");

            
            int input = console.nextInt();
            System.out.println();
            System.out.println("\nYou selected option: " + input);
            
            switch(input){
                case 1:
                    System.out.println("You selected option 1: Add a new application");
                    break;
                case 2:
                    System.out.println("You selected option 2: View all applications");
                    break;
                case 3:
                    System.out.println("You selected option 3: Search applications");
                    break;
                case 4:
                    System.out.println("You selected option 4: Update application status");
                    break;
                case 5:
                    System.out.println("You selected option 5: Delete an application");
                    break;
                case 6:
                    System.out.println("Exiting the application.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please select a valid option (1-6).");
                    break;
            }
        }
        console.close();
    }


}
