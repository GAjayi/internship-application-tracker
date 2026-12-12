import java.util.*;

public class Application{
    private String companyName;
    private String position;
    private String status;

    //Constructors
    public Application() {
        companyName = "";
        position = "";
        status = "";
    }

    public Application(String compName, String pos, String stat){
        companyName = compName;
        position = pos;
        status = stat;
    }

    // Getters
    public String getCompanyName(){
        return companyName;
    }

    public String getPosition(){
        return position;
    }

    public String getStatus(){
        return status;
    }

    //Setters
    public void setCompanyName(String compName){
        companyName = compName;
    }

    public void setPosition(String pos){
        position = pos;
    }

    public void setStatus(String stat){
        status = stat;
    }
}