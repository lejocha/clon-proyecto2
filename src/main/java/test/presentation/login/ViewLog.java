package test.presentation.login;

import test.presentation.HighLighter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class ViewLog extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPanel panel;
    private JButton validateButton;

    private ControllerLog controllerLog;
    private ModelLog modelLog;

    public ViewLog(JFrame parent) {
        super(parent, "Login", true); //
        //Highlighter highlighter = new Highlighter(Color.GREEN);
        //usernameField.addMouseListener(highlighter);
        //passwordField.addMouseListener(highlighter);

        setWindowIcon();
        initComponents();
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(250, 150);
        setLocationRelativeTo(parent); // Centrar respecto al parent
        setResizable(false);

        HighLighter highlighter = new HighLighter(Color.GREEN);
        usernameField.addMouseListener(highlighter);
        passwordField.addMouseListener(highlighter);
    }

    private void setWindowIcon() {
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/icons/log.png"));
            if (icon != null) {
                // Escalar a diferentes tamaños según lo necesites
                Image scaledImage = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
                setIconImage(scaledImage);
            }
        } catch (Exception e) {
            System.out.println("No se pudo cargar el icono: " + e.getMessage());
        }
    }

    private void initComponents() {
        add(panel);

        validateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controllerLog != null) {
                    controllerLog.login(
                            usernameField.getText(),
                            new String(passwordField.getPassword())
                    );
                }
            }
        });

        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    validateButton.doClick();
                }
            }
        });
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            clearFields();
            usernameField.requestFocusInWindow();
        }
        super.setVisible(visible);
    }

    public void setControllerLog(ControllerLog controllerLog) {
        this.controllerLog = controllerLog;
    }

    public void setModelLog(ModelLog modelLog) {
        if (this.modelLog != null) {
            this.modelLog.removePropertyChangeListener(propertyChangeListener);
        }

        this.modelLog = modelLog;

        if (modelLog != null) {
            modelLog.addPropertyChangeListener(propertyChangeListener);
            usernameField.setText(modelLog.getUsername());
            passwordField.setText(modelLog.getPassword());
        }
    }

    private PropertyChangeListener propertyChangeListener = new PropertyChangeListener() {
        @Override
        public void propertyChange(PropertyChangeEvent evt) {
            if (ModelLog.USERNAME.equals(evt.getPropertyName())) {
                usernameField.setText((String) evt.getNewValue());
            }
            if (ModelLog.PASSWORD.equals(evt.getPropertyName())) {
                passwordField.setText((String) evt.getNewValue());
            }
        }
    };

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Authentication error", JOptionPane.ERROR_MESSAGE);
    }

    public void clearFields() {
        if (usernameField != null) usernameField.setText("");
        if (passwordField != null) passwordField.setText("");
    }

    public void disposeView() {
        dispose();
    }

    public Component getPanel() {
        return panel;
    }
}