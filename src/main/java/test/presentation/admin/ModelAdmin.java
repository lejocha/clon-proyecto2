package test.presentation.admin;

import test.data.Data;
import test.logic.*;

import java.beans.PropertyChangeListener;
import java.util.List;
import java.util.ArrayList;

public class ModelAdmin extends AbstractModelAdmin {

    Admin current;
    public static final String CURRENT = "Current Administrator";
    public static final String DOCTORS_LIST = "Doctors List";
    public static final String PHARMACISTS_LIST = "Pharmacists List";
    public static final String PATIENTS_LIST = "Patients List";
    public static final String MEDICINES_LIST = "medicinesList";

    private Data data;
    private List<Doctor> doctors;
    private List<Pharmacist> pharmacists;
    private List<Patient> patients;
    private List<Medicine> medicines;

    public ModelAdmin() {
        data = new Data();
        doctors = data.getDoctors();
        pharmacists = data.getPharmacists();
        patients = data.getPatients();
        this.current = new Admin("111","Admin","111","Administrative");
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        super.addPropertyChangeListener(listener);
        propertyChangeSupport.firePropertyChange(CURRENT,null,this.current);
    }

    public Admin getCurrent() {
        return current;
    }

    public void setCurrent(Admin current) {
        Admin old = this.current;
        this.current = current;
        propertyChangeSupport.firePropertyChange(CURRENT,old,this.current);
    }

    // ==================== DOCTOR METHODS ====================
    public void setDoctors(List<Doctor> doctors) {
        List<Doctor> oldDoctors = this.doctors;
        this.doctors = doctors;
        propertyChangeSupport.firePropertyChange(DOCTORS_LIST, oldDoctors, this.doctors);
    }

    public List<Doctor> getDoctors() {
        return new ArrayList<>(doctors);
    }

    // ==================== PHARMACIST METHODS ====================
    public List<Pharmacist> getPharmacists() {
        return new ArrayList<>(pharmacists);
    }

    public void setPharmacists(List<Pharmacist> pharmacists) {
        List<Pharmacist> oldPharmacists = this.pharmacists;
        this.pharmacists = new ArrayList<>(pharmacists);
        propertyChangeSupport.firePropertyChange(PHARMACISTS_LIST, oldPharmacists, this.pharmacists);
    }

    // ==================== PATIENTS METHODS ====================
    public List<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    public void setPatients(List<Patient> patients) {
        List<Patient> oldPatients = this.patients;
        this.patients = new ArrayList<>(patients);
        propertyChangeSupport.firePropertyChange(PATIENTS_LIST, oldPatients, this.patients);
    }

    // ==================== MEDICINE METHODS ====================
    public List<Medicine> getMedicines() {
        return new ArrayList<>(medicines);
    }

    public void setMedicines(List<Medicine> medicines) {
        List<Medicine> oldValue = this.medicines;
        this.medicines = medicines;
        propertyChangeSupport.firePropertyChange(MEDICINES_LIST, oldValue, this.medicines);
    }

}