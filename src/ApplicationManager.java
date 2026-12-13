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
            System.out.println("---------------------------------------------------------------------------");
            for(int i=0; i<applicationList.size(); i++){
                Application currentApplication = applicationList.get(i);
                System.out.printf("%d. %-30s", (i+1), currentApplication.getCompany());
                System.out.printf("%-30s", currentApplication.getPosition());
                System.out.printf("%-30s %n", currentApplication.getStatus());
            }
            System.out.println();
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
            System.out.println("---------------------------------------------------------------------------");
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
    
    public void editApplication(){
        if(applicationList.isEmpty()){
            System.out.println("No applications to edit.");
        }
        else{
            displayApplications();
            System.out.print("Please select the application number you would like to edit: ");
            
            int selection = console.nextInt();
            console.nextLine();
            System.out.println();

            for(int i=0; i<applicationList.size(); i++){
                
                if(i==(selection-1)){
                    Application currentApplication = applicationList.get(i);
                    System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
                    System.out.println("---------------------------------------------------------------------------");
                    System.out.printf("%d. %-30s", (selection), currentApplication.getCompany());
                    System.out.printf("%-30s", currentApplication.getPosition());
                    System.out.printf("%-30s %n%n", currentApplication.getStatus());

                    String confirmation = "";
                    while(confirmation.equals("")){
                        
                        System.out.print("You selected application " + selection + ". Is this correct?(Y/N): ");
                        confirmation = console.nextLine();
                        confirmation = confirmation.trim();
                    }
                    confirmation = confirmation.toLowerCase(Locale.ROOT);

                    if(confirmation.equals("y") || confirmation.equals("yes")){
                        System.out.print("\nWhich field would you like to edit?: ");
                        String field = console.nextLine();
                        field = field.toLowerCase(Locale.ROOT);
                        System.out.println();

                        if(field.equals("company")){
                            System.out.println("Editing Company...");
                            System.out.println("Current Company: " + currentApplication.getCompany());
                            System.out.print("Enter New Company: ");
                            String company = console.nextLine();
                            currentApplication.setCompany(company);
                            applicationList.set(i, currentApplication);
                        }
                        else if(field.equals("position")){
                            System.out.println("Editing Position...");
                            System.out.println("Current Position: " + currentApplication.getPosition());
                            System.out.print("Enter New Position: ");
                            String position = console.nextLine();
                            currentApplication.setPosition(position);
                            applicationList.set(i, currentApplication);
                        }
                        else if(field.equals("status")){
                            System.out.println("Editing Status...");
                            System.out.println("Current Status: " + currentApplication.getStatus());
                            System.out.print("Enter New Status: ");
                            String status = console.nextLine();
                            currentApplication.setStatus(status);
                            applicationList.set(i, currentApplication);
                        }
                        else{
                            System.out.println(field + " field not found.");
                        }
                    }
                    System.out.println("\nEdited Application.\n");
                    System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
                    System.out.println("---------------------------------------------------------------------------");
                    System.out.printf("%d. %-30s", (selection), currentApplication.getCompany());
                    System.out.printf("%-30s", currentApplication.getPosition());
                    System.out.printf("%-30s %n", currentApplication.getStatus());
                }
            } 


        }
    }
    
}