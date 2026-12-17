import java.util.*;

public class ApplicationManager{
    private List<Application> applicationList;
    private Scanner console;

    public ApplicationManager(Scanner console) {
        applicationList = new ArrayList<>();
        this.console = console;
    }

    public String getValidatedEntry(String prompt){
        
        boolean confirmed = false;
        String entry = "";
        while(!confirmed){
            entry = "";

            while(entry.equals("")){
                System.out.print(prompt);
                entry = console.nextLine();
                entry = entry.trim();
                if(entry.equals("")){
                    System.out.println("Your entry was blank. Please try again.");
                }
                System.out.println();
            }
            if(!prompt.contains("(Y/N)")){
                if(confirmEntry(entry)){
                    confirmed = true;
                }
            }
            else{
                confirmed = true;
            }
        }
        
        
        return entry;
    }

    public boolean confirmEntry(String entry){
        boolean confirmed = false;
        while(!confirmed){
            String confirmation = getValidatedEntry("You entered " + entry + ". Is this correct?(Y/N): ");
            confirmation = confirmation.toLowerCase(Locale.ROOT);
            if(confirmation.equals("y") || confirmation.equals("yes")){
                confirmed = true;
                break;
            }
            else if(confirmation.equals("n") || confirmation.equals("no")){
                confirmed = false;
                break;
            }
            else{
                System.out.println("Entry invalid. Please try again.\n");
            }
        }
        return confirmed;
    }

    public int selectApplication(){
        int selection = -1;
        if(applicationList.isEmpty()){
            System.out.println("No applications to select.");
        }
        else{
            displayApplications();
            
            

            boolean withinRange = false;

            while(!withinRange){
                String selectionString = getValidatedEntry("Please select the application number: ");
                selection = Integer.parseInt(selectionString);

                for(int i=0; i<applicationList.size(); i++){
                
                    if(i==(selection-1)){
                        Application currentApplication = applicationList.get(i);
                        System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
                        System.out.println("---------------------------------------------------------------------------");
                        System.out.printf("%d. %-30s", (selection), currentApplication.getCompany());
                        System.out.printf("%-30s", currentApplication.getPosition());
                        System.out.printf("%-30s %n%n", currentApplication.getStatus());
                        withinRange = true;
                    }
                }

                if(!withinRange){
                    System.out.println("There is no application " + selection + ". Please enter again.");
                }
            }

            
        }
        return (selection-1);

    }

    public void addApplication(){
        String company = getValidatedEntry("Please enter company name: ");

        String position = getValidatedEntry("Please enter position title: ");

        String status = getValidatedEntry("Please enter application status: ");

        Application app = new Application(company, position, status);
        applicationList.add(app);

    }

    public void displayApplications(){
        if(applicationList.isEmpty()){
            System.out.println("No applications to display.");
        }
        else{
            System.out.println("Current Applications:\n");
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
            String keyword = getValidatedEntry("Please enter keyword to filter: ");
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
        int applicationNumber = selectApplication();
        if(applicationNumber > -1){
            Application currentApplication = applicationList.get(applicationNumber);
            String field = getValidatedEntry("Which field would you like to edit?: ");
            field = field.toLowerCase(Locale.ROOT);
            System.out.println();

            if(field.equals("company")){
                System.out.println("Editing Company...");
                System.out.println("Current Company: " + currentApplication.getCompany());
                String company = getValidatedEntry("Enter New Company: ");
                currentApplication.setCompany(company);
                applicationList.set(applicationNumber, currentApplication);
            }
            else if(field.equals("position")){
                System.out.println("Editing Position...");
                System.out.println("Current Position: " + currentApplication.getPosition());
                String position = getValidatedEntry("Enter New Position: ");
                currentApplication.setPosition(position);
                applicationList.set(applicationNumber, currentApplication);
            }
            else if(field.equals("status")){
                System.out.println("Editing Status...");
                System.out.println("Current Status: " + currentApplication.getStatus());
                String status = getValidatedEntry("Enter New Status: ");
                currentApplication.setStatus(status);
                applicationList.set(applicationNumber, currentApplication);
            }
            else{
                System.out.println("field not found.");
            }

            System.out.println("\nEdited Application.\n");
            System.out.printf("   %-30s%-30s%-30s%n", "Company", "Position", "Status");
            System.out.println("---------------------------------------------------------------------------");
            System.out.printf("%d. %-30s", (applicationNumber+1), currentApplication.getCompany());
            System.out.printf("%-30s", currentApplication.getPosition());
            System.out.printf("%-30s %n", currentApplication.getStatus());
        }
            
    }

    public void deleteApplication(){
        int applicationNumber = selectApplication();
        if(applicationNumber > -1){
            System.out.println("Deleting application " + (applicationNumber+1) + ".");
            applicationList.remove(applicationNumber);
        }
    }
    
}