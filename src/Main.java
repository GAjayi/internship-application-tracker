import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        boolean isRunning = true;
        ApplicationManager applicationManager = new ApplicationManager(console);
        while(isRunning){
            System.out.println("\n\n");
            System.out.println("=========================================");
            System.out.println("     INTERNSHIP APPLICATION TRACKER     ");
            System.out.println("=========================================\n\n");

            System.out.println("1. Add a new application");
            System.out.println("2. View all applications");
            System.out.println("3. Filter applications");
            System.out.println("4. Edit application");
            System.out.println("5. Delete an application");
            System.out.println("6. Exit");

            System.out.print("\n\nPlease select an option (1-6): ");

            
            String input = console.nextLine();

            System.out.println();
            System.out.println("\nYou selected option: " + input);
            
            switch(input){
                case "1":
                    System.out.println("Adding an application...\n");
                    applicationManager.addApplication();
                    break;
                case "2":
                    System.out.println("Viewing all applications...\n");
                    applicationManager.displayApplications();
                    break;
                case "3":
                    System.out.println("Filtering applications...\n");
                    applicationManager.filterApplications();
                    break;
                case "4":
                    System.out.println("Editing an application...\n");
                    applicationManager.editApplication();
                    break;
                case "5":
                    System.out.println("Deleting an application...\n");
                    applicationManager.deleteApplication();
                    break;
                case "6":
                    System.out.println("Exiting the application tracker...\n");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please select a valid option (1-6).\n");
                    break;
            }
        }
        console.close();
    }


}
