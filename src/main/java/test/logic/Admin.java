package test.logic;

public class Admin extends User{
    private String department;

    public Admin(String id, String name, String password, String department) {
        super(id, name, password);
        this.department = department;
    }

    public Admin() {
        this("","","",null);
    }


    @Override
    public String getType(){return "ADMIN";}

    public String getDepartment(){return department;}
    public void setDepartment(String department){this.department = department;}

}
