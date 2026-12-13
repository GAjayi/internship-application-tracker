import java.util.*;

public class ApplicationManager{
    private ArrayList<Application> applicationList;

    public ApplicationManager() {
        applicationList = new ArrayList<Application>();
    }

    public void addApplication(){
        Scanner console = new Scanner(System.in);

        System.out.print("Please enter company name: ");
        String company = console.nextLine();

        System.out.print("Please enter position title: ");
        String position = console.nextLine();

        System.out.print("Please enter application status: ");
        String status = console.nextLine();

        Application app = new Application(company, position, status);
        applicationList.add(app);

    }

    public void displayApplications(){
        if(applicationList.isEmpty()){
            System.out.println("No applications to display.");
        }
        else{
            System.out.println("Current Applications:");
            Application current = new Application();
            System.out.printf("   %-20s%-20s%-20s%n", "Company", "Position", "Status");
            System.out.println("-------------------------------------------------------");
            for(int i=0; i<applicationList.size(); i++){
                current = applicationList.get(i);
                System.out.printf("%d. %-20s", (i+1), current.getCompany());
                System.out.printf("%-20s", current.getPosition());
                System.out.printf("%-20s %n", current.getStatus());
            }
        }
    }

    /* 
    public void searchApplications(){
        Scanner console = new Scanner(System.in);
        if(applicationList.isEmpty()){
            System.out.println("No applications to search.");
        }
        else{
            System.out.print("Please enter keyword to search: ");
            String keyword = console.nextLine();

        }
    }
        */
}