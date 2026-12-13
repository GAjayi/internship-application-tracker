import java.util.*;

public class ApplicationManager{
    private List<Application> applicationList;
    private Scanner console;

    public ApplicationManager(Scanner console) {
        applicationList = new ArrayList<>();
        this.console = console;
    }

    public void addApplication(){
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
            System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
            System.out.println("-------------------------------------------------------");
            for(int i=0; i<applicationList.size(); i++){
                Application currentApplication = applicationList.get(i);
                System.out.printf("%d. %-30s", (i+1), currentApplication.getCompany());
                System.out.printf("%-30s", currentApplication.getPosition());
                System.out.printf("%-30s %n", currentApplication.getStatus());
            }
        }
    }

    
    public void filterApplications(){
        if(applicationList.isEmpty()){
            System.out.println("No applications to filter.");
        }
        else{
            String keyword = "";
            while(keyword.equals("")){
                System.out.print("Please enter keyword to filter: ");
                keyword = console.nextLine();
                keyword = keyword.trim();
            }
            keyword = keyword.toLowerCase(Locale.ROOT);
            

            System.out.println("Filtering for " + keyword + "...\n");

            System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
            System.out.println("-------------------------------------------------------");
            boolean hasMatches = false;
            for(int i =0; i<applicationList.size(); i++){
                Application currentApplication = applicationList.get(i);

                String currentCompany = currentApplication.getCompany().toLowerCase(Locale.ROOT);
                String currentPosition = currentApplication.getPosition().toLowerCase(Locale.ROOT);
                String currentStatus = currentApplication.getStatus().toLowerCase(Locale.ROOT);

                if(currentCompany.contains(keyword)|| currentPosition.contains(keyword) || currentStatus.contains(keyword)){

                    System.out.printf("%d. %-30s", (i+1), currentApplication.getCompany());
                    System.out.printf("%-30s", currentApplication.getPosition());
                    System.out.printf("%-30s %n", currentApplication.getStatus());

                    hasMatches = true;
                }
            }
            if(!hasMatches){
                System.out.println("No entries match.");
            }
        }
    }
    
    
}