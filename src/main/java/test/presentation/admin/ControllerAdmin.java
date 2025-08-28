package test.presentation.admin;

import test.logic.*;

import javax.swing.*;

public class ControllerAdmin {
    ViewAdmin view;
    ModelAdmin model;
    Service services;

    public ControllerAdmin(ViewAdmin view, ModelAdmin model) {
        this.view = view;
        this.model = model;
        this.services = Service.instance();
        view.setController(this);
        view.setModel(model);
    }

    public void create(Admin p) throws Exception {
        services.admin().create(p);
        model.setCurrent(p);
    }

    public void read(String id) throws Exception {
        Admin admin = new Admin();
        admin.setId(id);
        Admin foundAdmin = services.admin().read(admin);
        model.setCurrent(foundAdmin);
    }

    public void validateLogin(String id, String password) throws Exception {
        Admin admin = new Admin();
        admin.setId(id);
        admin.setPassword(password);

        Admin validatedAdmin = services.admin().validateLogin(admin);
        if (validatedAdmin != null) {
            model.setCurrent(validatedAdmin);
        } else {
            throw new Exception("Invalid credentials");
        }
    }

    // ==================== DOCTOR METHODS ====================
    public void searchDoctor(String searchTerm) {
        try {
            if (searchTerm.isEmpty()) {
                loadDoctors();
                return;
            }

            java.util.List<Doctor> allDoctors = services.getData().getDoctors();
            java.util.List<Doctor> filteredDoctors = new java.util.ArrayList<>();
            boolean found = false;

            for (Doctor doctor : allDoctors) {
                if (doctor.getId().equalsIgnoreCase(searchTerm)) {
                    filteredDoctors.add(doctor);
                    found = true;
                    break;
                }
                else if (doctor.getName().toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredDoctors.add(doctor);
                    found = true;
                }
            }

            if (!found) {
                showError("Invalid search: No doctor found with: " + searchTerm);
                return;
            }

            model.setDoctors(filteredDoctors);
            view.reloadDoctorsList();

        } catch (Exception e) {
            showError("Error searching doctors: " + e.getMessage());
        }
    }

    public void loadDoctors() {
        try {
            java.util.List<Doctor> doctors = services.getData().getDoctors();
            model.setDoctors(doctors);
            view.reloadDoctorsList();
        } catch (Exception e) {
            showError("Error loading list: " + e.getMessage());
        }
    }

    public void addDoctor(String id, String name, String password, String specialty) {
        try {
            if (id.isEmpty() || name.isEmpty() || specialty.isEmpty()) {
                showError("ID, Name and Specialty are required");
                return;
            }

            Doctor newDoctor = new Doctor(id, name, password.isEmpty() ? id : password, specialty);
            services.doctor().create(newDoctor);

            JOptionPane.showMessageDialog(view.getPanel(),
                    "Doctor added successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadDoctors();
            clearDoctorForm();

        } catch (Exception e) {
            showError("Error adding doctor: " + e.getMessage());
        }
    }

    public void updateDoctor(String currentId, String newId, String name, String password, String specialty) {
        try {
            if (currentId.isEmpty()) {
                showError("Current Doctor ID is required");
                return;
            }

            Doctor tempDoctor = new Doctor();
            tempDoctor.setId(currentId);
            Doctor existingDoctor = services.doctor().read(tempDoctor);

            if (existingDoctor == null) {
                showError("Doctor not found with ID: " + currentId);
                return;
            }

            if (!newId.isEmpty() && !newId.equals(currentId)) {
                Doctor checkDoctor = new Doctor();
                checkDoctor.setId(newId);
                try {
                    if (services.doctor().read(checkDoctor) != null) {
                        showError("New Doctor ID '" + newId + "' already exists");
                        return;
                    }
                } catch (Exception e) {}
            }

            String finalId = newId.isEmpty() ? currentId : newId;
            Doctor updatedDoctor = new Doctor(
                    finalId,
                    name.isEmpty() ? existingDoctor.getName() : name,
                    password.isEmpty() ? existingDoctor.getPassword() : password,
                    specialty.isEmpty() ? existingDoctor.getSpecialty() : specialty
            );

            if (!finalId.equals(currentId)) {
                services.doctor().delete(tempDoctor);
                services.doctor().create(updatedDoctor);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Doctor ID changed from " + currentId + " to " + finalId,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                services.doctor().update(updatedDoctor);
                JOptionPane.showMessageDialog(view.getPanel(),
                        "Doctor updated successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            loadDoctors();

        } catch (Exception e) {
            showError("Error updating doctor: " + e.getMessage());
        }
    }

    public void deleteDoctor(String id) {
        try {
            if (id.isEmpty()) {
                showError("Doctor ID is required");
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(view.getPanel(),
                    "Are you sure you want to delete doctor " + id + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                Doctor doctorToDelete = new Doctor();
                doctorToDelete.setId(id);
                services.doctor().delete(doctorToDelete);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Doctor deleted successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadDoctors();
                clearDoctorForm();
            }

        } catch (Exception e) {
            showError("Error deleting doctor: " + e.getMessage());
        }
    }

    private void clearDoctorForm() {
        view.getDocIDFld().setText("");
        view.getDocNameFld().setText("");
        view.getDocSpecFld().setText("");
        view.getDocPwsFld().setText("");
    }

    // ==================== PHARMACIST METHODS ====================
    public void searchPharmacist(String searchTerm) {
        try {
            if (searchTerm.isEmpty()) {
                loadPharmacists();
                return;
            }

            java.util.List<Pharmacist> allPharmacists = services.getData().getPharmacists();
            java.util.List<Pharmacist> filteredPharmacists = new java.util.ArrayList<>();
            boolean found = false;

            for (Pharmacist pharmacist : allPharmacists) {
                if (pharmacist.getId().equalsIgnoreCase(searchTerm)) {
                    filteredPharmacists.add(pharmacist);
                    found = true;
                    break;
                }
                else if (pharmacist.getName().toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredPharmacists.add(pharmacist);
                    found = true;
                }
            }

            if (!found) {
                showError("Invalid search: No pharmacist found with: " + searchTerm);
                return;
            }

            model.setPharmacists(filteredPharmacists);
            view.reloadPharmacistsList();

        } catch (Exception e) {
            showError("Error searching pharmacists: " + e.getMessage());
        }
    }

    public void loadPharmacists() {
        try {
            java.util.List<Pharmacist> pharmacists = services.getData().getPharmacists();
            model.setPharmacists(pharmacists);
            view.reloadPharmacistsList();
        } catch (Exception e) {
            showError("Error loading list: " + e.getMessage());
        }
    }

    public void addPharmacist(String id, String name, String password, String shift) {
        try {
            if (id.isEmpty() || name.isEmpty() || shift.isEmpty()) {
                showError("ID, Name and Shift are required");
                return;
            }

            Pharmacist newPharmacist = new Pharmacist(id, name, password.isEmpty() ? id : password, shift);
            services.pharmacist().create(newPharmacist);

            JOptionPane.showMessageDialog(view.getPanel(),
                    "Pharmacist added successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadPharmacists();
            clearPharmacistForm();

        } catch (Exception e) {
            showError("Error adding pharmacist: " + e.getMessage());
        }
    }

    public void updatePharmacist(String currentId, String newId, String name, String password, String shift) {
        try {
            if (currentId.isEmpty()) {
                showError("Current Pharmacist ID is required");
                return;
            }

            Pharmacist tempPharmacist = new Pharmacist();
            tempPharmacist.setId(currentId);
            Pharmacist existingPharmacist = services.pharmacist().read(tempPharmacist);

            if (existingPharmacist == null) {
                showError("Pharmacist not found with ID: " + currentId);
                return;
            }

            if (!newId.isEmpty() && !newId.equals(currentId)) {
                Pharmacist checkPharmacist = new Pharmacist();
                checkPharmacist.setId(newId);
                try {
                    if (services.pharmacist().read(checkPharmacist) != null) {
                        showError("New Pharmacist ID '" + newId + "' already exists");
                        return;
                    }
                } catch (Exception e) {}
            }

            String finalId = newId.isEmpty() ? currentId : newId;
            Pharmacist updatedPharmacist = new Pharmacist(
                    finalId,
                    name.isEmpty() ? existingPharmacist.getName() : name,
                    password.isEmpty() ? existingPharmacist.getPassword() : password,
                    shift.isEmpty() ? existingPharmacist.getShift() : shift
            );

            if (!finalId.equals(currentId)) {
                services.pharmacist().delete(tempPharmacist);
                services.pharmacist().create(updatedPharmacist);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Pharmacist ID changed from " + currentId + " to " + finalId,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                services.pharmacist().update(updatedPharmacist);
                JOptionPane.showMessageDialog(view.getPanel(),
                        "Pharmacist updated successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            loadPharmacists();

        } catch (Exception e) {
            showError("Error updating pharmacist: " + e.getMessage());
        }
    }

    public void deletePharmacist(String id) {
        try {
            if (id.isEmpty()) {
                showError("Pharmacist ID is required");
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(view.getPanel(),
                    "Are you sure you want to delete pharmacist " + id + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                Pharmacist pharmacistToDelete = new Pharmacist();
                pharmacistToDelete.setId(id);
                services.pharmacist().delete(pharmacistToDelete);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Pharmacist deleted successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadPharmacists();
                clearPharmacistForm();
            }

        } catch (Exception e) {
            showError("Error deleting pharmacist: " + e.getMessage());
        }
    }

    private void clearPharmacistForm() {
        view.getPharmIDFld().setText("");
        view.getPharmNameFld().setText("");
        view.getPharmPassFld().setText("");
        view.getPharmShiftFld().setText("");
    }

    // ⭐⭐⭐ PATIENT METHODS ====================
    public void searchPatient(String searchTerm) {
        try {
            if (searchTerm.isEmpty()) {
                loadPatients();
                return;
            }

            java.util.List<Patient> allPatients = services.getData().getPatients();
            java.util.List<Patient> filteredPatients = new java.util.ArrayList<>();
            boolean found = false;

            for (Patient patient : allPatients) {
                if (patient.getId().equalsIgnoreCase(searchTerm)) {
                    filteredPatients.add(patient);
                    found = true;
                    break;
                }
                else if (patient.getName().toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredPatients.add(patient);
                    found = true;
                }
            }

            if (!found) {
                showError("Invalid search: No patient found with: " + searchTerm);
                return;
            }

            model.setPatients(filteredPatients);
            view.reloadPatientsList();

        } catch (Exception e) {
            showError("Error searching patients: " + e.getMessage());
        }
    }

    public void loadPatients() {
        try {
            java.util.List<Patient> patients = services.getData().getPatients();
            model.setPatients(patients);
            view.reloadPatientsList();
        } catch (Exception e) {
            showError("Error loading list: " + e.getMessage());
        }
    }

    public void addPatient(String id, String name, String birthDate, String phoneNumber) {
        try {
            if (id.isEmpty() || name.isEmpty() || birthDate.isEmpty() || phoneNumber.isEmpty()) {
                showError("ID, Name, Birth Date and Phone Number are required");
                return;
            }

            Patient newPatient = new Patient(id, name, birthDate, phoneNumber);
            services.patient().create(newPatient);

            JOptionPane.showMessageDialog(view.getPanel(),
                    "Patient added successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadPatients();
            clearPatientForm();

        } catch (Exception e) {
            showError("Error adding patient: " + e.getMessage());
        }
    }

    public void updatePatient(String currentId, String newId, String name, String birthDate, String phoneNumber) {
        try {
            if (currentId.isEmpty()) {
                showError("Current Patient ID is required");
                return;
            }

            Patient tempPatient = new Patient(currentId, "", "", "");
            Patient existingPatient = services.patient().read(tempPatient);

            if (existingPatient == null) {
                showError("Patient not found with ID: " + currentId);
                return;
            }

            if (!newId.isEmpty() && !newId.equals(currentId)) {
                Patient checkPatient = new Patient(newId, "", "", "");
                try {
                    if (services.patient().read(checkPatient) != null) {
                        showError("New Patient ID '" + newId + "' already exists");
                        return;
                    }
                } catch (Exception e) {}
            }

            String finalId = newId.isEmpty() ? currentId : newId;
            Patient updatedPatient = new Patient(
                    finalId,
                    name.isEmpty() ? existingPatient.getName() : name,
                    birthDate.isEmpty() ? existingPatient.getBirthDate() : birthDate,
                    phoneNumber.isEmpty() ? existingPatient.getPhoneNumber() : phoneNumber
            );

            if (!finalId.equals(currentId)) {
                services.patient().delete(tempPatient);
                services.patient().create(updatedPatient);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Patient ID changed from " + currentId + " to " + finalId,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                services.patient().update(updatedPatient);
                JOptionPane.showMessageDialog(view.getPanel(),
                        "Patient updated successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            loadPatients();

        } catch (Exception e) {
            showError("Error updating patient: " + e.getMessage());
        }
    }

    public void deletePatient(String id) {
        try {
            if (id.isEmpty()) {
                showError("Patient ID is required");
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(view.getPanel(),
                    "Are you sure you want to delete patient " + id + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                Patient patientToDelete = new Patient(id, "", "", "");
                services.patient().delete(patientToDelete);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Patient deleted successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadPatients();
                clearPatientForm();
            }

        } catch (Exception e) {
            showError("Error deleting patient: " + e.getMessage());
        }
    }

    private void clearPatientForm() {
        view.getPatientIDFld().setText("");
        view.getPatientNameFld().setText("");
        view.getPatientBirthDateFld().setText("");
        view.getPatientPhoneFld().setText("");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(view.getPanel(),
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    // ==================== MEDICINE METHODS ====================
    public void searchMedicine(String searchTerm) {
        try {
            if (searchTerm.isEmpty()) {
                loadMedicines();
                return;
            }

            java.util.List<Medicine> allMedicines = services.getData().getMedicines();
            java.util.List<Medicine> filteredMedicines = new java.util.ArrayList<>();
            boolean found = false;

            for (Medicine medicine : allMedicines) {
                if (medicine.getCode().equalsIgnoreCase(searchTerm)) {
                    filteredMedicines.add(medicine);
                    found = true;
                    break;
                }
                else if (medicine.getName().toLowerCase().contains(searchTerm.toLowerCase())) {
                    filteredMedicines.add(medicine);
                    found = true;
                }
            }

            if (!found) {
                showError("Invalid search: No medicine found with: " + searchTerm);
                return;
            }

            model.setMedicines(filteredMedicines);
            view.reloadMedicinesList();

        } catch (Exception e) {
            showError("Error searching medicines: " + e.getMessage());
        }
    }

    public void loadMedicines() {
        try {
            java.util.List<Medicine> medicines = services.getData().getMedicines();
            model.setMedicines(medicines);
            view.reloadMedicinesList();
        } catch (Exception e) {
            showError("Error loading list: " + e.getMessage());
        }
    }

    public void addMedicine(String code, String name, String presentation) {
        try {
            if (code.isEmpty() || name.isEmpty() || presentation.isEmpty()) {
                showError("Code, Name and Presentation are required");
                return;
            }

            Medicine newMedicine = new Medicine(code, name, presentation);
            services.medicine().create(newMedicine);

            JOptionPane.showMessageDialog(view.getPanel(),
                    "Medicine added successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            loadMedicines();
            clearMedicineForm();

        } catch (Exception e) {
            showError("Error adding medicine: " + e.getMessage());
        }
    }

    public void updateMedicine(String currentCode, String newCode, String name, String presentation) {
        try {
            if (currentCode.isEmpty()) {
                showError("Current Medicine Code is required");
                return;
            }

            Medicine tempMedicine = new Medicine();
            tempMedicine.setCode(currentCode);
            Medicine existingMedicine = services.medicine().read(tempMedicine);

            if (existingMedicine == null) {
                showError("Medicine not found with Code: " + currentCode);
                return;
            }

            if (!newCode.isEmpty() && !newCode.equals(currentCode)) {
                Medicine checkMedicine = new Medicine();
                checkMedicine.setCode(newCode);
                try {
                    if (services.medicine().read(checkMedicine) != null) {
                        showError("New Medicine Code '" + newCode + "' already exists");
                        return;
                    }
                } catch (Exception e) {}
            }

            String finalCode = newCode.isEmpty() ? currentCode : newCode;
            Medicine updatedMedicine = new Medicine(
                    finalCode,
                    name.isEmpty() ? existingMedicine.getName() : name,
                    presentation.isEmpty() ? existingMedicine.getPresentation() : presentation
            );

            if (!finalCode.equals(currentCode)) {
                services.medicine().delete(tempMedicine);
                services.medicine().create(updatedMedicine);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Medicine Code changed from " + currentCode + " to " + finalCode,
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                services.medicine().update(updatedMedicine);
                JOptionPane.showMessageDialog(view.getPanel(),
                        "Medicine updated successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            loadMedicines();

        } catch (Exception e) {
            showError("Error updating medicine: " + e.getMessage());
        }
    }

    public void deleteMedicine(String code) {
        try {
            if (code.isEmpty()) {
                showError("Medicine Code is required");
                return;
            }

            int confirmation = JOptionPane.showConfirmDialog(view.getPanel(),
                    "Are you sure you want to delete medicine " + code + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                Medicine medicineToDelete = new Medicine();
                medicineToDelete.setCode(code);
                services.medicine().delete(medicineToDelete);

                JOptionPane.showMessageDialog(view.getPanel(),
                        "Medicine deleted successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                loadMedicines();
                clearMedicineForm();
            }

        } catch (Exception e) {
            showError("Error deleting medicine: " + e.getMessage());
        }
    }

    private void clearMedicineForm() {
        view.getMedicineCodeFld().setText("");
        view.getMedicineNameFld().setText("");
        view.getMedicinePresentationFld().setText("");
    }
}