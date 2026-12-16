
public class Application{
    private String company;
    private String position;
    private String status;

    //Constructor
    public Application(){
        company = "";
        position = "";
        status = "";
    }

    public Application(String company, String position, String status){
        this.company = company;
        this.position = position;
        this.status = status;
    }

    // Getters
    public String getCompany(){
        return company;
    }

    public String getPosition(){
        return position;
    }

    public String getStatus(){
        return status;
    }

    //Setters
    public void setCompany(String company){
        this.company = company;
    }

    public void setPosition(String position){
        this.position = position;
    }

    public void setStatus(String status){
        this.status = status;
    }
}