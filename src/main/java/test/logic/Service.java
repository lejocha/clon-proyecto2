package test.logic;

import test.data.Data;
import test.presentation.admin.ModelAdmin;

public class Service {

    private static Service theInstance;
    private static Data data;

    private AdminService adminService;
    private LogService logService;
    private DoctorService doctorService;
    private PharmacistService pharmacistService;
    private PatientService patientService;
    private MedicineService medicineService;

    public static Service instance() {
        if (theInstance == null) theInstance = new Service();
        return theInstance;
    }

    private Service() {
        data = new Data();
        adminService = new AdminService();
        logService = new LogService();
        doctorService = new DoctorService();
        pharmacistService = new PharmacistService();
        patientService = new PatientService();
        medicineService = new MedicineService();
    }

    public AdminService admin() { return adminService; }
    public DoctorService doctor() { return doctorService; }
    public LogService log() { return logService; }
    public PharmacistService pharmacist() { return pharmacistService; }
    public PatientService patient() { return patientService; }
    public MedicineService medicine() { return medicineService; } // ⭐ NUEVO MÉTODO
    public Data getData() { return data; }

    // ADMIN SERVICE
    public class AdminService {
        private AdminService() { }

        public Admin create(Admin admin) throws Exception {
            Admin result = data.getAdmins().stream()
                    .filter(i -> i.getId().equals(admin.getId()))
                    .findFirst()
                    .orElse(null);
            if(result == null) {
                data.getAdmins().add(admin);
                return result;
            } else {
                throw new Exception("Administrator already exists");
            }
        }

        public Admin read(Admin admin) throws Exception {
            Admin result = data.getAdmins().stream()
                    .filter(i -> i.getId().equals(admin.getId()))
                    .findFirst()
                    .orElse(null);
            if (result != null) {
                return result;
            } else {
                throw new Exception("Administrator not found");
            }
        }

        public Admin validateLogin(Admin admin) throws Exception {
            try {
                Admin found = read(admin);
                if (found != null && found.getPassword().equals(admin.getPassword())) {
                    return found;
                }
                return null;
            } catch (Exception e) {
                throw new Exception("error validating: " + e.getMessage());
            }
        }
    }

    // LOG SERVICE
    public class LogService {
        private ModelAdmin modelAdmin;

        private LogService() {
            modelAdmin = new ModelAdmin();
        }

        public String validateUserType(String id, String password) {

            Admin admin = data.findAdministratorById(id);
            if (admin != null && admin.getPassword().equals(password)) {
                return "ADMIN";
            }

            return null;
        }
    }

    // DOCTOR SERVICE
    public class DoctorService {
        private DoctorService() { }

        public Doctor create(Doctor doctor) throws Exception {
            Doctor result = data.getDoctors().stream()
                    .filter(i -> i.getId().equals(doctor.getId()))
                    .findFirst()
                    .orElse(null);
            if(result == null) {
                data.getDoctors().add(doctor);
                return result;
            } else {
                throw new Exception("Doctor already exists");
            }
        }

        public Doctor read(Doctor doctor) throws Exception {
            Doctor result = data.getDoctors().stream()
                    .filter(i -> i.getId().equals(doctor.getId()))
                    .findFirst()
                    .orElse(null);
            if (result != null) {
                return result;
            } else {
                throw new Exception("Doctor not found");
            }
        }

        public Doctor validateLogin(Doctor doctor) throws Exception {
            try {
                Doctor found = read(doctor);
                if (found != null && found.getPassword().equals(doctor.getPassword())) {
                    return found;
                }
                return null;
            } catch (Exception e) {
                throw new Exception("error validating: " + e.getMessage());
            }
        }

        public Doctor update(Doctor doctor) throws Exception {
            Doctor existing = read(doctor);
            if (existing != null) {

                existing.setName(doctor.getName());
                existing.setPassword(doctor.getPassword());
                existing.setSpecialty(doctor.getSpecialty());
                return existing;
            }
            throw new Exception("Doctor not found for update");
        }

        public void delete(Doctor doctor) throws Exception {
            if (data.getDoctors().removeIf(d -> d.getId().equals(doctor.getId()))) {
                return;
            }
            throw new Exception("Doctor not found for deletion");
        }
    }

    // PHARMACIST SERVICE
    public class PharmacistService {
        private PharmacistService() { }

        public Pharmacist create(Pharmacist pharmacist) throws Exception {
            Pharmacist result = data.getPharmacists().stream()
                    .filter(i -> i.getId().equals(pharmacist.getId()))
                    .findFirst()
                    .orElse(null);
            if(result == null) {
                data.getPharmacists().add(pharmacist);
                return result;
            } else {
                throw new Exception("Pharmacist already exists");
            }
        }

        public Pharmacist read(Pharmacist pharmacist) throws Exception {
            Pharmacist result = data.getPharmacists().stream()
                    .filter(i -> i.getId().equals(pharmacist.getId()))
                    .findFirst()
                    .orElse(null);
            if (result != null) {
                return result;
            } else {
                throw new Exception("Pharmacist not found");
            }
        }

        public Pharmacist validateLogin(Pharmacist pharmacist) throws Exception {
            try {
                Pharmacist found = read(pharmacist);
                if (found != null && found.getPassword().equals(pharmacist.getPassword())) {
                    return found;
                }
                return null;
            } catch (Exception e) {
                throw new Exception("error validating: " + e.getMessage());
            }
        }

        public Pharmacist update(Pharmacist pharmacist) throws Exception {
            Pharmacist existing = read(pharmacist);
            if (existing != null) {

                existing.setName(pharmacist.getName());
                existing.setPassword(pharmacist.getPassword());
                existing.setShift(pharmacist.getShift());
                return existing;
            }
            throw new Exception("Pharmacist not found for update");
        }

        public void delete(Pharmacist pharmacist) throws Exception {
            if (data.getPharmacists().removeIf(d -> d.getId().equals(pharmacist.getId()))) {
                return;
            }
            throw new Exception("Pharmacist not found for deletion");
        }
    }

    // PATIENT SERVICE
    public class PatientService {
        private PatientService() { }

        public Patient create(Patient patient) throws Exception {
            Patient result = data.getPatients().stream()
                    .filter(i -> i.getId().equals(patient.getId()))
                    .findFirst()
                    .orElse(null);
            if(result == null) {
                data.getPatients().add(patient);
                return patient;
            } else {
                throw new Exception("Patient already exists");
            }
        }

        public Patient read(Patient patient) throws Exception {
            Patient result = data.getPatients().stream()
                    .filter(i -> i.getId().equals(patient.getId()))
                    .findFirst()
                    .orElse(null);
            if (result != null) {
                return result;
            } else {
                throw new Exception("Patient not found");
            }
        }

        public Patient validateLogin(Patient patient) throws Exception {
            try {
                Patient found = read(patient);
                if (found != null && found.getPassword().equals(patient.getPassword())) {
                    return found;
                }
                return null;
            } catch (Exception e) {
                throw new Exception("error validating: " + e.getMessage());
            }
        }

        public Patient update(Patient patient) throws Exception {
            Patient existing = read(patient);
            if (existing != null) {
                existing.setName(patient.getName());
                existing.setBirthDate(patient.getBirthDate());
                existing.setPhoneNumber(patient.getPhoneNumber());
                return existing;
            }
            throw new Exception("Patient not found for update");
        }

        public void delete(Patient patient) throws Exception {
            if (data.getPatients().removeIf(p -> p.getId().equals(patient.getId()))) {
                return;
            }
            throw new Exception("Patient not found for deletion");
        }
    }

    //  MEDICINE SERVICE
    public class MedicineService {
        private MedicineService() { }

        public Medicine create(Medicine medicine) throws Exception {
            Medicine result = data.getMedicines().stream()
                    .filter(i -> i.getCode().equals(medicine.getCode()))
                    .findFirst()
                    .orElse(null);
            if(result == null) {
                data.getMedicines().add(medicine);
                return medicine;
            } else {
                throw new Exception("Medicine already exists");
            }
        }

        public Medicine read(Medicine medicine) throws Exception {
            Medicine result = data.getMedicines().stream()
                    .filter(i -> i.getCode().equals(medicine.getCode()))
                    .findFirst()
                    .orElse(null);
            if (result != null) {
                return result;
            } else {
                throw new Exception("Medicine not found");
            }
        }

        public Medicine update(Medicine medicine) throws Exception {
            Medicine existing = read(medicine);
            if (existing != null) {
                // Actualizar los campos necesarios
                existing.setName(medicine.getName());
                existing.setPresentation(medicine.getPresentation());
                return existing;
            }
            throw new Exception("Medicine not found for update");
        }

        public void delete(Medicine medicine) throws Exception {
            if (data.getMedicines().removeIf(m -> m.getCode().equals(medicine.getCode()))) {
                return;
            }
            throw new Exception("Medicine not found for deletion");
        }
    }
    //----------------------------------------
}