package test;

import test.presentation.admin.ControllerAdmin;
import test.presentation.admin.ModelAdmin;
import test.presentation.admin.ViewAdmin;
import test.presentation.doctors.ControllerDoctor;
import test.presentation.doctors.ModelDoctor;
import test.presentation.doctors.ViewDoctor;
import test.presentation.login.ControllerLog;
import test.presentation.login.ModelLog;
import test.presentation.login.ViewLog;
import test.presentation.medicine.ControllerMedicine;
import test.presentation.medicine.ModelMedicine;
import test.presentation.medicine.ViewMedicine;
import test.presentation.patient.ControllerPatient;
import test.presentation.patient.ModelPatient;
import test.presentation.patient.ViewPatient;
import test.presentation.pharmacist.ControllerPharmacist;
import test.presentation.pharmacist.ModelPharmacist;
import test.presentation.pharmacist.ViewPharmacist;

import javax.swing.*;
import java.awt.*;

public class App {
    private static JTabbedPane tabbedPane;
    private static boolean adminAuthenticated = false;
    private static JFrame mainFrame;
    private static ViewAdmin viewAdmin;
    private static ControllerAdmin ctrlAdmin;
    private static ModelAdmin modelAdmin;
    private static JPanel adminPlaceholder;

    private static ViewLog viewLog;
    private static ControllerLog controllerLog;
    private static ModelLog modelLog;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        SwingUtilities.invokeLater(() -> showApp());
    }

    public static void showApp() {
        mainFrame = new JFrame("Hospital System");
        tabbedPane = new JTabbedPane();

        // Inicializar componentes de admin
        modelAdmin = new ModelAdmin();
        viewAdmin = new ViewAdmin();
        ctrlAdmin = new ControllerAdmin(viewAdmin, modelAdmin);

        ModelDoctor modelDoctor = new ModelDoctor();
        ViewDoctor viewDoctor = new ViewDoctor();
        ControllerDoctor ctrlDoctor = new ControllerDoctor(viewDoctor, modelDoctor);

        ModelPharmacist modelPharmacist = new ModelPharmacist();
        ViewPharmacist viewPharmacist = new ViewPharmacist();
        ControllerPharmacist ctrlPharmacist = new ControllerPharmacist(viewPharmacist, modelPharmacist);

        ModelPatient modelPatient = new ModelPatient();
        ViewPatient viewPatient = new ViewPatient();
        ControllerPatient ctrlPatient = new ControllerPatient(viewPatient, modelPatient);

       //// ModelMedicine modelMedicine = new ModelMedicine();
        //ViewMedicine viewMedicine = new ViewMedicine();
        //ControllerMedicine ctrlMedicine = new ControllerMedicine(viewMedicine, modelMedicine);

        // Placeholder para admin
        adminPlaceholder = new JPanel();
        JLabel label = new JLabel("Insert Admin Credentials");
        label.setFont(new Font("Helvetica", Font.BOLD, 16));
        adminPlaceholder.add(label);

        // Agregar tabs con iconos
        Icon hospitalIcon = new ImageIcon(App.class.getResource("/icons/hospital.png"));
        tabbedPane.addTab(" Begin ", hospitalIcon, new JPanel());

        Icon adminIcon = new ImageIcon(App.class.getResource("/icons/admin.png"));
        tabbedPane.addTab(" Admin ", adminIcon, adminPlaceholder);

        Icon doctorIcon = new ImageIcon(App.class.getResource("/icons/doctor.png"));
        tabbedPane.addTab(" Doctors ", doctorIcon, viewDoctor.getPanel());

        Icon pharmIcon = new ImageIcon(App.class.getResource("/icons/pharmacist.png"));
        tabbedPane.addTab(" Pharmacists ", pharmIcon, viewPharmacist.getPanel());

        Icon patientIcon = new ImageIcon(App.class.getResource("/icons/patient.png"));
        tabbedPane.addTab(" Patients ", patientIcon, viewPatient.getPanel());

        Icon datatIcon = new ImageIcon(App.class.getResource("/icons/data.png"));
        tabbedPane.addTab(" Dashboard ", datatIcon, new JPanel());

        Icon historytIcon = new ImageIcon(App.class.getResource("/icons/history.png"));
        tabbedPane.addTab(" History ", historytIcon, new JPanel());

        Icon aboutIcon = new ImageIcon(App.class.getResource("/icons/about.png"));
        tabbedPane.addTab(" About ", aboutIcon, new JPanel());


        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setContentPane(tabbedPane);
        mainFrame.setSize(800, 550);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);


        viewLog = new ViewLog(mainFrame);
        controllerLog = new ControllerLog(viewLog, modelLog);

        tabbedPane.addChangeListener(e -> {
            int selectedIndex = tabbedPane.getSelectedIndex();
            if (selectedIndex == 1) { 
                if (!adminAuthenticated) {
                    authenticateAdmin();
                }
            } else if (adminAuthenticated) {
                revokeAdminAccess();
                JOptionPane.showMessageDialog(mainFrame,
                        "Admin session closed for security",
                        "Info",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    private static void authenticateAdmin() {
        viewLog.setLocationRelativeTo(mainFrame);
        viewLog.setVisible(true);
    }

    public static void grantAdminAccess() {
        adminAuthenticated = true;


        JOptionPane.showMessageDialog(mainFrame,
                "Access granted",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
        tabbedPane.setSelectedIndex(1);

        tabbedPane.setComponentAt(1, viewAdmin.getPanel());

        viewLog.setVisible(false);
    }

    public static void revokeAdminAccess() {
        adminAuthenticated = false;
        tabbedPane.setComponentAt(1, adminPlaceholder);
    }

    public static void loginFailed() {
        JOptionPane.showMessageDialog(mainFrame,
                "Invalid credentials",
                "Access Denied",
                JOptionPane.ERROR_MESSAGE);
        tabbedPane.setComponentAt(1, adminPlaceholder);
        tabbedPane.setSelectedIndex(0);
    }
}

//Sin LOG
/*package test;

import test.presentation.admin.ControllerAdmin;
import test.presentation.admin.ModelAdmin;
import test.presentation.admin.ViewAdmin;
import test.presentation.doctors.ControllerDoctor;
import test.presentation.doctors.ModelDoctor;
import test.presentation.doctors.ViewDoctor;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        SwingUtilities.invokeLater(() -> showApp());
    }

    public static void showApp(){

        JFrame frame = new JFrame("Hospital System");
        JTabbedPane tabbedPane = new JTabbedPane();

        ModelAdmin modelAdmin = new ModelAdmin();
        ViewAdmin viewAdmin = new ViewAdmin();
        ControllerAdmin ctrlAdmin = new ControllerAdmin(viewAdmin, modelAdmin);

        ModelDoctor modelDoctor = new ModelDoctor();
        ViewDoctor viewDoctor = new ViewDoctor();
        ControllerDoctor ctrlDoctor = new ControllerDoctor(viewDoctor, modelDoctor);


        JPanel emptyPanel = new JPanel();
        tabbedPane.addTab("Inicio", emptyPanel);  // Pestaña vacía

        tabbedPane.addTab("Admin", viewAdmin.getPanel());
        tabbedPane.addTab("Doctors", viewDoctor.getPanel());


        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setContentPane(tabbedPane);
        frame.setSize(550, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}*/