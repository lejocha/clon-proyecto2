package test.presentation.doctors;

import test.logic.Doctor;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ViewDoctor implements PropertyChangeListener {
    private JTextField iDFld;
    private JTextField nameFld;
    private JTextField spFld;
    private JButton searchButton;
    private JButton clearButton;
    private JPanel panel;

    public ViewDoctor() {


        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controllerDoctor.read(iDFld.getText());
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
                spFld.setText("");

                JOptionPane.showMessageDialog(panel, "Information cleared successfully", "CLEAR", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
        public JPanel getPanel() {
            return panel;
        }

        ControllerDoctor controllerDoctor;
        ModelDoctor modelDoctor;

        public void setcontrollerDoc(ControllerDoctor controllerDoctor) {
            this.controllerDoctor = controllerDoctor;
        }

        public void setmodelDoc(ModelDoctor modelDoctor) {
            this.modelDoctor = modelDoctor;
            modelDoctor.addPropertyChangeListener(this);
        }

        @Override
        public void propertyChange(PropertyChangeEvent evt) {
            if(ModelDoctor.CURRENT.equals(evt.getPropertyName())) {
                Doctor current = (Doctor) evt.getNewValue();

                SwingUtilities.invokeLater(() -> {
                    iDFld.setText(current.getId());
                    nameFld.setText(current.getName());
                    spFld.setText(current.getSpecialty());
                });
            }
        }
}
