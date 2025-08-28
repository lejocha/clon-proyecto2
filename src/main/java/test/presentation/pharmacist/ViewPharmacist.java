package test.presentation.pharmacist;

import test.logic.Pharmacist;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ViewPharmacist implements PropertyChangeListener {
    private JTextField iDFld;
    private JTextField nameFld;
    private JTextField shiftFld;
    private JButton searchButton;
    private JButton clearButton;
    private JPanel panel;

    public ViewPharmacist() {


        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controllerPharmacist.read(iDFld.getText());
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
                shiftFld.setText("");

                JOptionPane.showMessageDialog(panel, "Information cleared successfully", "CLEAR", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    public JPanel getPanel() {
        return panel;
    }

    ControllerPharmacist controllerPharmacist;
    ModelPharmacist modelPharmacist;

    public void setControllerPharm(ControllerPharmacist controllerPharmacist) {
        this.controllerPharmacist = controllerPharmacist;
    }

    public void setModelPharm(ModelPharmacist modelPharmacist) {
        this.modelPharmacist = modelPharmacist;
       modelPharmacist.addPropertyChangeListener(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if(ModelPharmacist.CURRENT.equals(evt.getPropertyName())) {
            Pharmacist current = (Pharmacist) evt.getNewValue();

            SwingUtilities.invokeLater(() -> {
                iDFld.setText(current.getId());
                nameFld.setText(current.getName());
                shiftFld.setText(current.getShift());
            });
        }
    }
}
