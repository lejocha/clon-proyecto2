package test.presentation.admin;

import test.logic.*;
import test.presentation.HighLighter;
import test.presentation.doctors.TableModelDoctor;
import test.presentation.medicine.TableModelMedicine;
import test.presentation.patient.TableModelPatient;
import test.presentation.pharmacist.TableModelPharma;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;
import java.net.URL;

public class ViewAdmin implements PropertyChangeListener {

    // ==================== GUI COMPONENTS ====================
    private JPanel panel;
    private JTabbedPane tabbedPane1;
    private JScrollPane scrollPane;

    // Admin fields
    private JTextField idFld;
    private JTextField nameFld;
    private JTextField deptFld;

    // Doctor components
    private JTable doctorsTable;
    private JButton listButton;
    private JButton clearButton;
    private JTextField searchFld;
    private JButton searchButton;
    private JTextField docIDFld;
    private JTextField docNameFld;
    private JTextField docPwsFld;
    private JTextField docSpecFld;
    private JButton saveButton;
    private JButton deleteButton;
    private JButton updateButton;
    private JButton clearButton1;

    // Pharmacist components
    private JTable pharmacistsTable;
    private JButton listButtonPharm;
    private JButton clearButtonPharmTable;
    private JTextField searchIDPhFld;
    private JButton searchButton1;
    private JTextField pharmIDFld;
    private JTextField pharmNameFld;
    private JTextField shiftFld;
    private JPasswordField pharmPasswdFld;
    private JButton saveButtonPharm;
    private JButton deleteButtonPharm;
    private JButton updateButtonPharm;
    private JButton clearButtonPharmData;

    // Patient components
    private JTable patientsTable;
    private JButton listButtonPatient;
    private JButton clearButtonPatientTable;
    private JTextField searchPatientFld;
    private JButton searchButtonPatient;
    private JTextField patientIDFld;
    private JTextField patientNameFld;
    private JTextField patientBirthDateFld;
    private JTextField patientPhoneFld;
    private JButton saveButtonPatient;
    private JButton deleteButtonPatient;
    private JButton updateButtonPatient;
    private JButton clearButtonPatientData;

    //Medicine components
    private JTable medicinesTable;
    private JButton listButtonMedicine;
    private JButton clearButtonMedicineTable;
    private JTextField searchMedicineFld;
    private JButton searchButtonMedicine;
    private JTextField medicineCodeFld;
    private JTextField medicineNameFld;
    private JTextField medicinePresentationFld;
    private JButton saveButtonMedicine;
    private JButton deleteButtonMedicine;
    private JButton updateButtonMedicine;
    private JButton clearButtonMedicineData;


    // ==================== VARIABLES DE ESTADO ====================
    private String originalDoctorId;
    private String originalPharmID;
    private String originalPatientID;
    private String originalMedicineCode;
    private ControllerAdmin controllerAdmin;
    private ModelAdmin modelAdmin;

    // ==================== CONSTRUCTOR Y CONFIGURACIÓN INICIAL ====================
    public ViewAdmin() {
        configureDoctorComponents();
        configurePharmacistComponents();
        configurePatientComponents();
        configureMedicineComponents();
        setupTabIcons();
        initializeTables();

        HighLighter highlighter = new HighLighter(Color.GREEN);
        searchFld.addMouseListener(highlighter);
        docIDFld.addMouseListener(highlighter);
        docNameFld.addMouseListener(highlighter);
        docPwsFld.addMouseListener(highlighter);
        docSpecFld.addMouseListener(highlighter);

        searchIDPhFld.addMouseListener(highlighter);
        pharmIDFld.addMouseListener(highlighter);
        pharmNameFld.addMouseListener(highlighter);
        shiftFld.addMouseListener(highlighter);
        pharmPasswdFld.addMouseListener(highlighter);

        searchPatientFld.addMouseListener(highlighter);
        patientIDFld.addMouseListener(highlighter);
        patientNameFld.addMouseListener(highlighter);
        patientBirthDateFld.addMouseListener(highlighter);
        patientPhoneFld.addMouseListener(highlighter);

        searchMedicineFld.addMouseListener(highlighter);
        medicineCodeFld.addMouseListener(highlighter);
        medicineNameFld.addMouseListener(highlighter);
        medicinePresentationFld.addMouseListener(highlighter);
    }

    // ==================== INICIALIZACIÓN DE TABLAS ====================
    private void initializeTables() {
        initializeDoctorsTable();
        initializePharmacistsTable();
        initializePatientsTable();
        initializeMedicinesTable();

    }

    private void initializeDoctorsTable() {

        int[] columns = {TableModelDoctor.ID, TableModelDoctor.NAME, TableModelDoctor.SPECIALTY, TableModelDoctor.PASS};
        TableModelDoctor model = new TableModelDoctor(columns, null);
        doctorsTable.setModel(model);

        if (doctorsTable.getColumnModel().getColumnCount() > 0) {
            doctorsTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // ID
            doctorsTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            doctorsTable.getColumnModel().getColumn(2).setPreferredWidth(120);  // Specialty
            doctorsTable.getColumnModel().getColumn(3).setPreferredWidth(80);   // Password
        }
    }

    private void initializePharmacistsTable() {
        int[] columns = {TableModelPharma.ID, TableModelPharma.NAME, TableModelPharma.SHIFT, TableModelPharma.PASS};
        TableModelPharma model = new TableModelPharma(columns, null);
        pharmacistsTable.setModel(model);

        if (pharmacistsTable.getColumnModel().getColumnCount() > 0) {
            pharmacistsTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // ID
            pharmacistsTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            pharmacistsTable.getColumnModel().getColumn(2).setPreferredWidth(100);  // Shift
            pharmacistsTable.getColumnModel().getColumn(3).setPreferredWidth(80);   // Password
        }
    }

    private void initializePatientsTable() {
        int[] columns = {TableModelPatient.ID, TableModelPatient.NAME, TableModelPatient.BIRTH_DATE, TableModelPatient.PHONE_NUMBER};
        TableModelPatient model = new TableModelPatient(columns, null);
        patientsTable.setModel(model);

        if (patientsTable.getColumnModel().getColumnCount() > 0) {
            patientsTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // ID
            patientsTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            patientsTable.getColumnModel().getColumn(2).setPreferredWidth(100);  // Birth Date
            patientsTable.getColumnModel().getColumn(3).setPreferredWidth(120);  // Phone Number
        }
    }

    private void initializeMedicinesTable() {
        int[] columns = {TableModelMedicine.CODE, TableModelMedicine.NAME, TableModelMedicine.PRESENTATION};
        TableModelMedicine model = new TableModelMedicine(columns, null);
        medicinesTable.setModel(model);

        if (medicinesTable.getColumnModel().getColumnCount() > 0) {
            medicinesTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // Code
            medicinesTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
            medicinesTable.getColumnModel().getColumn(2).setPreferredWidth(120);  // Presentation
        }
    }



    // ==================== CONFIGURACIÓN DE DOCTORES ====================
    private void configureDoctorComponents() {
        doctorsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listButton.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.loadDoctors();
            }
        });

        clearButton.addActionListener(e -> clearDoctorsTable());

        searchButton.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.searchDoctor(searchFld.getText().trim());
            }
        });

        saveButton.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.addDoctor(
                        docIDFld.getText().trim(),
                        docNameFld.getText().trim(),
                        docPwsFld.getText().trim(),
                        docSpecFld.getText().trim()
                );
            }
        });

        updateButton.addActionListener(e -> {
            if (controllerAdmin != null && originalDoctorId != null) {
                controllerAdmin.updateDoctor(
                        originalDoctorId,
                        docIDFld.getText().trim(),
                        docNameFld.getText().trim(),
                        docPwsFld.getText().trim(),
                        docSpecFld.getText().trim()
                );
            } else if (controllerAdmin != null) {
                showWarning("Please select a doctor from the table first");
            }
        });

        deleteButton.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.deleteDoctor(docIDFld.getText().trim());
            }
        });

        clearButton1.addActionListener(e -> clearDoctorForm());

        doctorsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && controllerAdmin != null) {
                Doctor selectedDoctor = getSelectedDoctor();
                if (selectedDoctor != null) {
                    fillDoctorForm(selectedDoctor);
                }
            }
        });
    }

    // ==================== CONFIGURACIÓN DE PHARMACISTS ====================
    private void configurePharmacistComponents() {
        listButtonPharm.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.loadPharmacists();
            }
        });

        clearButtonPharmTable.addActionListener(e -> clearPharmacistsTable());

        clearButtonPharmData.addActionListener(e -> clearPharmacistForm());

        searchButton1.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.searchPharmacist(searchIDPhFld.getText().trim());
            }
        });

        saveButtonPharm.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.addPharmacist(
                        pharmIDFld.getText().trim(),
                        pharmNameFld.getText().trim(),
                        pharmPasswdFld.getText().trim(),
                        shiftFld.getText().trim()
                );
            }
        });

        updateButtonPharm.addActionListener(e -> {
            if (controllerAdmin != null && originalPharmID != null) {
                controllerAdmin.updatePharmacist(
                        originalPharmID,
                        pharmIDFld.getText().trim(),
                        pharmNameFld.getText().trim(),
                        pharmPasswdFld.getText().trim(),
                        shiftFld.getText().trim()
                );
            } else if (controllerAdmin != null) {
                showWarning("Please select a Pharmacist from the table first");
            }
        });

        deleteButtonPharm.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.deletePharmacist(pharmIDFld.getText().trim());
            }
        });

        pharmacistsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && controllerAdmin != null) {
                Pharmacist selectedPharmacist = getSelectedPharmacist();
                if (selectedPharmacist != null) {
                    fillPharmacistForm(selectedPharmacist);
                }
            }
        });
    }

    // ==================== CONFIGURACIÓN DE PATIENTS ====================
    private void configurePatientComponents() {
        listButtonPatient.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.loadPatients();
            }
        });

        clearButtonPatientTable.addActionListener(e -> clearPatientsTable());

        clearButtonPatientData.addActionListener(e -> clearPatientForm());

        searchButtonPatient.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.searchPatient(searchPatientFld.getText().trim());
            }
        });

        saveButtonPatient.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.addPatient(
                        patientIDFld.getText().trim(),
                        patientNameFld.getText().trim(),
                        patientBirthDateFld.getText().trim(),
                        patientPhoneFld.getText().trim()
                );
            }
        });

        updateButtonPatient.addActionListener(e -> {
            if (controllerAdmin != null && originalPatientID != null) {
                controllerAdmin.updatePatient(
                        originalPatientID,
                        patientIDFld.getText().trim(),
                        patientNameFld.getText().trim(),
                        patientBirthDateFld.getText().trim(),
                        patientPhoneFld.getText().trim()
                );
            } else if (controllerAdmin != null) {
                showWarning("Please select a Patient from the table first");
            }
        });

        deleteButtonPatient.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.deletePatient(patientIDFld.getText().trim());
            }
        });

        patientsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && controllerAdmin != null) {
                Patient selectedPatient = getSelectedPatient();
                if (selectedPatient != null) {
                    fillPatientForm(selectedPatient);
                }
            }
        });
    }

    // ==================== CONFIGURACIÓN DE MEDICINES ====================
    private void configureMedicineComponents() {
        listButtonMedicine.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.loadMedicines();
            }
        });

        clearButtonMedicineTable.addActionListener(e -> clearMedicinesTable());

        clearButtonMedicineData.addActionListener(e -> clearMedicineForm());

        searchButtonMedicine.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.searchMedicine(searchMedicineFld.getText().trim());
            }
        });

        saveButtonMedicine.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.addMedicine(
                        medicineCodeFld.getText().trim(),
                        medicineNameFld.getText().trim(),
                        medicinePresentationFld.getText().trim()
                );
            }
        });

        updateButtonMedicine.addActionListener(e -> {
            if (controllerAdmin != null && originalMedicineCode != null) {
                controllerAdmin.updateMedicine(
                        originalMedicineCode,
                        medicineCodeFld.getText().trim(),
                        medicineNameFld.getText().trim(),
                        medicinePresentationFld.getText().trim()
                );
            } else if (controllerAdmin != null) {
                showWarning("Please select a Medicine from the table first");
            }
        });

        deleteButtonMedicine.addActionListener(e -> {
            if (controllerAdmin != null) {
                controllerAdmin.deleteMedicine(medicineCodeFld.getText().trim());
            }
        });

        medicinesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && controllerAdmin != null) {
                Medicine selectedMedicine = getSelectedMedicine();
                if (selectedMedicine != null) {
                    fillMedicineForm(selectedMedicine);
                }
            }
        });
    }

    // ==================== MÉTODOS DE ICONOS ====================
    private void setupTabIcons() {
        addIconsToExistingTabs();
    }

    private void addIconsToExistingTabs() {
        if (tabbedPane1.getTabCount() >= 1) {
            tabbedPane1.setIconAt(0, loadTabIcon("/icons/doctor.png", 16, 16));
        }
        if (tabbedPane1.getTabCount() >= 2) {
            tabbedPane1.setIconAt(1, loadTabIcon("/icons/pharmacist.png", 16, 16));
        }
        if (tabbedPane1.getTabCount() >= 3) {
            tabbedPane1.setIconAt(2, loadTabIcon("/icons/patient.png", 16, 16));
        }
        if (tabbedPane1.getTabCount() >= 4) {
            tabbedPane1.setIconAt(3, loadTabIcon("/icons/meds1.png", 16, 16));
        }
    }

    private ImageIcon loadTabIcon(String iconPath, int width, int height) {
        try {
            URL iconUrl = getClass().getResource(iconPath);
            if (iconUrl != null) {
                ImageIcon originalIcon = new ImageIcon(iconUrl);
                Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(scaledImage);
            }
        } catch (Exception e) {
            System.out.println("Error cargando icono: " + iconPath);
        }
        return null;
    }

    // ==================== MÉTODOS DE FORMULARIOS - DOCTORES ====================
    private void fillDoctorForm(Doctor doctor) {
        this.originalDoctorId = doctor.getId();
        docIDFld.setText(doctor.getId());
        docNameFld.setText(doctor.getName());
        docSpecFld.setText(doctor.getSpecialty());
        docPwsFld.setText(doctor.getPassword());
    }

    private void clearDoctorForm() {
        this.originalDoctorId = null;
        searchFld.setText("");
        docIDFld.setText("");
        docNameFld.setText("");
        docPwsFld.setText("");
        docSpecFld.setText("");
    }

    // ==================== MÉTODOS DE FORMULARIOS - PHARMACISTS ====================
    private void fillPharmacistForm(Pharmacist pharmacist) {
        this.originalPharmID = pharmacist.getId();
        pharmIDFld.setText(pharmacist.getId());
        pharmNameFld.setText(pharmacist.getName());
        shiftFld.setText(pharmacist.getShift());
        pharmPasswdFld.setText(pharmacist.getPassword());
    }

    private void clearPharmacistForm() {
        this.originalPharmID = null;
        searchIDPhFld.setText("");
        pharmIDFld.setText("");
        pharmNameFld.setText("");
        pharmPasswdFld.setText("");
        shiftFld.setText("");
    }

    // ==================== MÉTODOS DE FORMULARIOS - PATIENTS ====================
    private void fillPatientForm(Patient patient) {
        this.originalPatientID = patient.getId();
        patientIDFld.setText(patient.getId());
        patientNameFld.setText(patient.getName());
        patientBirthDateFld.setText(patient.getBirthDate());
        patientPhoneFld.setText(patient.getPhoneNumber());
    }

    private void clearPatientForm() {
        this.originalPatientID = null;
        searchPatientFld.setText("");
        patientIDFld.setText("");
        patientNameFld.setText("");
        patientBirthDateFld.setText("");
        patientPhoneFld.setText("");
    }

    // ==================== MÉTODOS DE FORMULARIOS - MEDICINES ====================
    private void fillMedicineForm(Medicine medicine) {
        this.originalMedicineCode = medicine.getCode();
        medicineCodeFld.setText(medicine.getCode());
        medicineNameFld.setText(medicine.getName());
        medicinePresentationFld.setText(medicine.getPresentation());
    }

    private void clearMedicineForm() {
        this.originalMedicineCode = null;
        searchMedicineFld.setText("");
        medicineCodeFld.setText("");
        medicineNameFld.setText("");
        medicinePresentationFld.setText("");
    }

    // ==================== MÉTODOS PARA LIMPIAR TABLAS ====================
    private void clearDoctorsTable() {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelDoctor.ID, TableModelDoctor.NAME, TableModelDoctor.SPECIALTY, TableModelDoctor.PASS};
                TableModelDoctor newModel = new TableModelDoctor(columns, java.util.Collections.emptyList());
                doctorsTable.setModel(newModel);
                showInfo("Doctors table cleared successfully");
            } catch (Exception e) {
                showError("Error clearing doctors table: " + e.getMessage());
            }
        });
    }

    private void clearPharmacistsTable() {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelPharma.ID, TableModelPharma.NAME, TableModelPharma.SHIFT, TableModelPharma.PASS};
                TableModelPharma newModel = new TableModelPharma(columns, java.util.Collections.emptyList());
                pharmacistsTable.setModel(newModel);
                showInfo("Pharmacists table cleared successfully");
            } catch (Exception e) {
                showError("Error clearing pharmacists table: " + e.getMessage());
            }
        });
    }

    private void clearPatientsTable() {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelPatient.ID, TableModelPatient.NAME, TableModelPatient.BIRTH_DATE, TableModelPatient.PHONE_NUMBER};
                TableModelPatient newModel = new TableModelPatient(columns, java.util.Collections.emptyList());
                patientsTable.setModel(newModel);
                showInfo("Patients table cleared successfully");
            } catch (Exception e) {
                showError("Error clearing patients table: " + e.getMessage());
            }
        });
    }

    private void clearMedicinesTable() {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelMedicine.CODE, TableModelMedicine.NAME, TableModelMedicine.PRESENTATION};
                TableModelMedicine newModel = new TableModelMedicine(columns, java.util.Collections.emptyList());
                medicinesTable.setModel(newModel);
                showInfo("Medicines table cleared successfully");
            } catch (Exception e) {
                showError("Error clearing medicines table: " + e.getMessage());
            }
        });
    }

    // ==================== MÉTODOS DE UTILIDAD ====================
    private void showWarning(String message) {
        JOptionPane.showMessageDialog(panel, message, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    private void showInfo(String message) {
        JOptionPane.showMessageDialog(panel, message, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(panel, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ==================== MÉTODOS DE RECARGA ====================
    public void reloadDoctorsList() {
        if (modelAdmin != null && modelAdmin.getDoctors() != null) {
            loadDoctorsList(modelAdmin.getDoctors());
        }
    }

    public void reloadPharmacistsList() {
        if (modelAdmin != null && modelAdmin.getPharmacists() != null) {
            loadPharmacistsList(modelAdmin.getPharmacists());
        }
    }

    public void reloadPatientsList() {
        if (modelAdmin != null && modelAdmin.getPatients() != null) {
            loadPatientsList(modelAdmin.getPatients());
        }
    }

    public void reloadMedicinesList() {
        if (modelAdmin != null && modelAdmin.getMedicines() != null) {
            loadMedicinesList(modelAdmin.getMedicines());
        }
    }

    // ==================== GETTERS Y SETTERS ====================
    public JPanel getPanel() {
        return panel;
    }

    public void setController(ControllerAdmin controllerAdmin) {
        this.controllerAdmin = controllerAdmin;
    }

    public void setModel(ModelAdmin modelAdmin) {
        this.modelAdmin = modelAdmin;
        modelAdmin.addPropertyChangeListener(this);
    }

    // Doctor getters
    public JTable getDoctorsTable() {return doctorsTable;}
    public JButton getListButton() {return listButton;}
    public JButton getClearButton() {return clearButton;}
    public JTextField getSearchFld() {return searchFld;}
    public JButton getSearchButton() {return searchButton;}
    public JTextField getDocIDFld() {return docIDFld;}
    public JTextField getDocNameFld() {return docNameFld;}
    public JTextField getDocPwsFld() {return docPwsFld;}
    public JTextField getDocSpecFld() {return docSpecFld;}
    public JButton getSaveButton() {return saveButton;}
    public JButton getDeleteButton() {return deleteButton;}
    public JButton getUpdateButton() {return updateButton;}
    public JButton getClearButton1() {return clearButton1;}
    public String getOriginalDoctorId() {return originalDoctorId;}

    // Pharmacist getters
    public JTextField getPharmIDFld() {return pharmIDFld;}
    public JTextField getPharmNameFld() {return pharmNameFld;}
    public JTextField getPharmShiftFld() {return shiftFld;}
    public JTextField getPharmPassFld() {return pharmPasswdFld;}

    // Patient getters
    public JTable getPatientsTable() {return patientsTable;}
    public JButton getListButtonPatient() {return listButtonPatient;}
    public JButton getClearButtonPatientTable() {return clearButtonPatientTable;}
    public JTextField getSearchPatientFld() {return searchPatientFld;}
    public JButton getSearchButtonPatient() {return searchButtonPatient;}
    public JTextField getPatientIDFld() {return patientIDFld;}
    public JTextField getPatientNameFld() {return patientNameFld;}
    public JTextField getPatientBirthDateFld() {return patientBirthDateFld;}
    public JTextField getPatientPhoneFld() {return patientPhoneFld;}
    public JButton getSaveButtonPatient() {return saveButtonPatient;}
    public JButton getDeleteButtonPatient() {return deleteButtonPatient;}
    public JButton getUpdateButtonPatient() {return updateButtonPatient;}
    public JButton getClearButtonPatientData() {return clearButtonPatientData;}
    public String getOriginalPatientId() {return originalPatientID;}
    public JTabbedPane getTabbedPane1() {return tabbedPane1;}

    // Medicine getters
    public JTable getMedicinesTable() {return medicinesTable;}
    public JButton getListButtonMedicine() {return listButtonMedicine;}
    public JButton getClearButtonMedicineTable() {return clearButtonMedicineTable;}
    public JTextField getSearchMedicineFld() {return searchMedicineFld;}
    public JButton getSearchButtonMedicine() {return searchButtonMedicine;}
    public JTextField getMedicineCodeFld() {return medicineCodeFld;}
    public JTextField getMedicineNameFld() {return medicineNameFld;}
    public JTextField getMedicinePresentationFld() {return medicinePresentationFld;}
    public JButton getSaveButtonMedicine() {return saveButtonMedicine;}
    public JButton getDeleteButtonMedicine() {return deleteButtonMedicine;}
    public JButton getUpdateButtonMedicine() {return updateButtonMedicine;}
    public JButton getClearButtonMedicineData() {return clearButtonMedicineData;}
    public String getOriginalMedicineCode() {return originalMedicineCode;}

    // ==================== MÉTODOS DE SELECCIÓN ====================
    public Doctor getSelectedDoctor() {
        int selectedRow = doctorsTable.getSelectedRow();
        if (selectedRow != -1 && modelAdmin != null && modelAdmin.getDoctors() != null) {
            List<Doctor> doctors = modelAdmin.getDoctors();
            if (selectedRow < doctors.size()) {
                return doctors.get(selectedRow);
            }
        }
        return null;
    }

    public Pharmacist getSelectedPharmacist() {
        int selectedRow = pharmacistsTable.getSelectedRow();
        if (selectedRow != -1 && modelAdmin != null && modelAdmin.getPharmacists() != null) {
            List<Pharmacist> pharmacists = modelAdmin.getPharmacists();
            if (selectedRow < pharmacists.size()) {
                return pharmacists.get(selectedRow);
            }
        }
        return null;
    }

    public Patient getSelectedPatient() {
        int selectedRow = patientsTable.getSelectedRow();
        if (selectedRow != -1 && modelAdmin != null && modelAdmin.getPatients() != null) {
            List<Patient> patients = modelAdmin.getPatients();
            if (selectedRow < patients.size()) {
                return patients.get(selectedRow);
            }
        }
        return null;
    }

    public Medicine getSelectedMedicine() {
        int selectedRow = medicinesTable.getSelectedRow();
        if (selectedRow != -1 && modelAdmin != null && modelAdmin.getMedicines() != null) {
            List<Medicine> medicines = modelAdmin.getMedicines();
            if (selectedRow < medicines.size()) {
                return medicines.get(selectedRow);
            }
        }
        return null;
    }

    // ==================== MÉTODOS DE CARGA DE DATOS ====================
    private void loadDoctorsList(List<Doctor> doctors) {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelDoctor.ID, TableModelDoctor.NAME, TableModelDoctor.SPECIALTY, TableModelDoctor.PASS};
                TableModelDoctor newModel = new TableModelDoctor(columns, doctors);
                doctorsTable.setModel(newModel);
                showInfo("Doctors Loaded Successfully");
            } catch (Exception e) {
                showError("Error loading doctors: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    private void loadPharmacistsList(List<Pharmacist> pharmacists) {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelPharma.ID, TableModelPharma.NAME, TableModelPharma.SHIFT, TableModelPharma.PASS};
                TableModelPharma newModel = new TableModelPharma(columns, pharmacists);
                pharmacistsTable.setModel(newModel);
                showInfo("Pharmacists Loaded Successfully");
            } catch (Exception e) {
                showError("Error loading pharmacists: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    private void loadPatientsList(List<Patient> patients) {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelPatient.ID, TableModelPatient.NAME, TableModelPatient.BIRTH_DATE, TableModelPatient.PHONE_NUMBER};
                TableModelPatient newModel = new TableModelPatient(columns, patients);
                patientsTable.setModel(newModel);
                showInfo("Patients Loaded Successfully");
            } catch (Exception e) {
                showError("Error loading patients: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    private void loadMedicinesList(List<Medicine> medicines) {
        SwingUtilities.invokeLater(() -> {
            try {
                int[] columns = {TableModelMedicine.CODE, TableModelMedicine.NAME, TableModelMedicine.PRESENTATION};
                TableModelMedicine newModel = new TableModelMedicine(columns, medicines);
                medicinesTable.setModel(newModel);
                showInfo("Medicines Loaded Successfully");
            } catch (Exception e) {
                showError("Error loading medicines: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    // ==================== PROPERTY CHANGE LISTENER ====================
    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (ModelAdmin.CURRENT.equals(evt.getPropertyName())) {
            Admin current = (Admin) evt.getNewValue();
            SwingUtilities.invokeLater(() -> {
                idFld.setText(current.getId());
                nameFld.setText(current.getName());
                deptFld.setText(current.getDepartment());
            });
        } else if (ModelAdmin.DOCTORS_LIST.equals(evt.getPropertyName())) {
            @SuppressWarnings("unchecked")
            List<Doctor> doctors = (List<Doctor>) evt.getNewValue();
            loadDoctorsList(doctors);
        } else if (ModelAdmin.PHARMACISTS_LIST.equals(evt.getPropertyName())) {
            @SuppressWarnings("unchecked")
            List<Pharmacist> pharmacists = (List<Pharmacist>) evt.getNewValue();
            loadPharmacistsList(pharmacists);
        } else if (ModelAdmin.PATIENTS_LIST.equals(evt.getPropertyName())) {
            @SuppressWarnings("unchecked")
            List<Patient> patients = (List<Patient>) evt.getNewValue();
            loadPatientsList(patients);
        } else if (ModelAdmin.MEDICINES_LIST.equals(evt.getPropertyName())) {
            @SuppressWarnings("unchecked")
            List<Medicine> medicines = (List<Medicine>) evt.getNewValue();
            loadMedicinesList(medicines);
        }
    }
}