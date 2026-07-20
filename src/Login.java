public class Login {
    private String username="";
    private String password;

    public void setUsername(String username)
    {
        this.username=username;
    }

    public void setPassword(String username)
    {
        this.password=password;
    }
    public String getUsername()
    {
        return username;
    }
    public String getPassword()
    {
        return password;
    }
}
class CEO extends Login {
    private String companyName;

    public void setCompanyName( String companyName){
        this.companyName=companyName;

    }
    public String getCompanyName(){
        return companyName;
    }
    public boolean Verify()
    {     boolean status=false;
        if ((getCompanyName().equals("Shoprite") || getCompanyName().equals("Pick and Pay"))  && getUsername().equals("CEO"))
        {
            status=true;
        }
        return status;
    }

}
class MiddleManager extends Login {
    private String companyName="";

    public void setCompanyName( String companyName){
        this.companyName=companyName;

    }
    public String getCompanyName(){
        return companyName;
    }
    public boolean Verify()
    {     boolean status=false;
        if ((getCompanyName().equals("Shoprite") || getCompanyName().equals("Pick and Pay")) && getUsername().equals("Middle Manager"))
        {
            status=true;
        }
        return status;
    }

}
class LowerManager extends  Login{
    private String companyName;

    public void setCompanyName( String companyName){
        this.companyName=companyName;

    }
    public String getCompanyName(){
        return companyName;
    }
    public boolean Verify()
    {     boolean status=false;
        if ((getCompanyName().equals("Shoprite") || getCompanyName().equals("Pick and Pay")) && getUsername().equals("Lower Manager"))
        {
           status=true;
        }
        return status;
    }
}
