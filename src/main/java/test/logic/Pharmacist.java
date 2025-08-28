package test.logic;

public class Pharmacist extends User {
    private String shift;

    public Pharmacist(String id, String name, String password, String shift) {
        super(id, name, password);
        this.shift = shift;
    }

    public Pharmacist() {
        this("","","","");
    }

    @Override
    public String getType(){return "Pharmacist";}

    public String getShift(){return shift;}
    public void setShift(String shift){this.shift = shift;}
}
