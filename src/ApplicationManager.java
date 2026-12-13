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
            System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
            System.out.println("-------------------------------------------------------");
            for(int i=0; i<applicationList.size(); i++){
                current = applicationList.get(i);
                System.out.printf("%d. %-30s", (i+1), current.getCompany());
                System.out.printf("%-30s", current.getPosition());
                System.out.printf("%-30s %n", current.getStatus());
            }
        }
    }

    
    public void filterApplications(){
        Scanner console = new Scanner(System.in);
        if(applicationList.isEmpty()){
            System.out.println("No applications to filter.");
        }
        else{
            System.out.print("Please enter keyword to filter: ");
            String keyword = console.nextLine();
            keyword = keyword.toLowerCase();

            System.out.println("Filtering for " + keyword + "...\n");

            Application current = new Application();
            String currentCompany = "";
            String currentPosition = "";
            String currentStatus = "";

            System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
            System.out.println("-------------------------------------------------------");

            for(int i =0; i<applicationList.size(); i++){
                current = applicationList.get(i);

                currentCompany = current.getCompany().toLowerCase();
                currentPosition = current.getPosition().toLowerCase();
                currentStatus = current.getStatus().toLowerCase();

                if(currentCompany.contains(keyword)|| currentPosition.contains(keyword) || currentStatus.contains(keyword)){

                    System.out.printf("%d. %-30s", (i+1), current.getCompany());
                    System.out.printf("%-30s", current.getPosition());
                    System.out.printf("%-30s %n", current.getStatus());

                }
            }
        }
    }
    
}