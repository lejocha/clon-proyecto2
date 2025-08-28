package test.presentation.patient;

import test.logic.Patient;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ViewPatient implements PropertyChangeListener {
    private JTextField iDFld;
    private JTextField nameFld;
    private JTextField birthDateFld;
    private JTextField phoneNumberFld;
    private JButton searchButton;
    private JButton clearButton;
    private JPanel panel;

    public ViewPatient() {
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controllerPatient.read(iDFld.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, ex.getMessage(),
                            "INFO", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iDFld.setText("");
                nameFld.setText("");
                birthDateFld.setText("");
                phoneNumberFld.setText("");

                JOptionPane.showMessageDialog(panel, "Information cleared successfully", "CLEAR", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }

    ControllerPatient controllerPatient;
    ModelPatient modelPatient;

    public void setControllerPatient(ControllerPatient controllerPatient) {
        this.controllerPatient = controllerPatient;
    }

    public void setModelPatient(ModelPatient modelPatient) {
        this.modelPatient = modelPatient;
        modelPatient.addPropertyChangeListener(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if(ModelPatient.CURRENT.equals(evt.getPropertyName())) {
            Patient current = (Patient) evt.getNewValue();

            SwingUtilities.invokeLater(() -> {
                iDFld.setText(current.getId());
                nameFld.setText(current.getName());
                birthDateFld.setText(current.getBirthDate());
                phoneNumberFld.setText(current.getPhoneNumber());
            });
        }
    }
}