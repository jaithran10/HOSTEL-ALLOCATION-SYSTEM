public class adminaccess {
   
    private String adminusername;
    private String adminpassword;
    public adminaccess(String adminusername,String adminpassword)
    {

    this.adminusername=adminusername;
    this.adminpassword=adminpassword;

    }
    public boolean iscredentials()
    {
        if(adminusername.equals("admin") && adminpassword.equals("password"))
        return true;
        else
        return false;
    }
}
