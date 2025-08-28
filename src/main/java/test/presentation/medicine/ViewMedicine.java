package test.presentation.medicine;

import test.logic.Medicine;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ViewMedicine implements PropertyChangeListener {
    private JTextField codeFld;
    private JTextField nameFld;
    private JTextField presentationFld;
    private JButton searchButton;
    private JButton clearButton;
    private JPanel panel;

    public ViewMedicine() {
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controllerMedicine.read(codeFld.getText());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, ex.getMessage(),
                            "INFO", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                codeFld.setText("");
                nameFld.setText("");
                presentationFld.setText("");

                JOptionPane.showMessageDialog(panel, "Information cleared successfully", "CLEAR", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }

    ControllerMedicine controllerMedicine;
    ModelMedicine modelMedicine;

    public void setControllerMedicine(ControllerMedicine controllerMedicine) {
        this.controllerMedicine = controllerMedicine;
    }

    public void setModelMedicine(ModelMedicine modelMedicine) {
        this.modelMedicine = modelMedicine;
        modelMedicine.addPropertyChangeListener(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if(ModelMedicine.CURRENT.equals(evt.getPropertyName())) {
            Medicine current = (Medicine) evt.getNewValue();

            SwingUtilities.invokeLater(() -> {
                codeFld.setText(current.getCode());
                nameFld.setText(current.getName());
                presentationFld.setText(current.getPresentation());
            });
        }
    }
}