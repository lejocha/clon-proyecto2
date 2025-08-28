package test.data;

import test.logic.*;
import java.util.ArrayList;
import java.util.List;

public class Data {

    private List<Admin> admins;
    private List<Log> pswd;
    private List<Doctor> doctors;
    private List<Pharmacist> pharmacists;
    private List<Patient> patients;
    private List<Medicine> medicines;

    public Data() {
        admins = new ArrayList<>();
        admins.add(new Admin("111","admin","111","PrincipalAdmin"));
        pswd = new ArrayList<>();
        pswd.add(new Log("111"));

        doctors = new ArrayList<>();
        doctors.add(new Doctor("222", "Dr. Juan Pérez", "222", "GeneralDoctor"));
        doctors.add(new Doctor("456", "Dr. Michael D", "111", "SurgeonDoctor"));
        doctors.add(new Doctor("333", "Dr. John R", "333", "SurgeonDoctor"));
        doctors.add(new Doctor("555", "Dr. Johana R", "555", "SurgeonDoctor"));

        pharmacists = new ArrayList<>();
        pharmacists.add(new Pharmacist("888","Pharm Jose RR","888","Morning"));
        pharmacists.add(new Pharmacist("999","Pharm Marie C","888","Afternoon"));
        pharmacists.add(new Pharmacist("111","Pharm Rose M","888","Night"));

        patients = new ArrayList<>();
        patients.add(new Patient("475","Mario T","2/8/1999","555-555-555"));
        patients.add(new Patient("467","Maria T","7/10/1995","888-888-888"));

        medicines = new ArrayList<>();
        medicines.add(new Medicine("MED001","PARECETAMOL","10 units table"));
        medicines.add(new Medicine("MED002","FLU VACCINE","1 SHOT"));
    }


    //----------------- ADMIN Methods
    public List<Admin> getAdmins() {
        return admins;
    }

    public Admin findAdministratorById(String id) {
        for (Admin admin : admins) {
            if (admin.getId().equals(id)) {
                return admin;
            }
        }
        return null;
    }

    public List<Log> getPswd() {
        return pswd;
    }

    //----------------- Doctor Methods
    public List<Doctor> getDoctors() {
        return doctors;
    }

    //----------------- Pharmacist Methods
    public List<Pharmacist> getPharmacists() {
        return pharmacists;
    }

    //----------------- PATIENT Methods
    public List<Patient> getPatients() {
        return patients;
    }

    //----------------- MEDICINE Methods (Added)
    public List<Medicine> getMedicines() {
        return medicines;
    }
}