
public class Application{
    private String company;
    private String position;
    private String status;

    //Constructors
    public Application() {
        company = "";
        position = "";
        status = "";
    }

    public Application(String comp, String pos, String stat){
        company = comp;
        position = pos;
        status = stat;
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
    public void setCompanyName(String comp){
        company = comp;
    }

    public void setPosition(String pos){
        position = pos;
    }

    public void setStatus(String stat){
        status = stat;
    }
}