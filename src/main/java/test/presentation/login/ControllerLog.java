package test.presentation.login;

import test.logic.Service;
import test.App; // Importar tu App

import javax.swing.*;

public class ControllerLog {
    ViewLog viewLog;
    ModelLog modelLog;
    Service services;

    public ControllerLog(ViewLog viewLog, ModelLog modelLog) {
        this.viewLog = viewLog;
        this.modelLog = modelLog;
        this.services = Service.instance();
        viewLog.setControllerLog(this);
        viewLog.setModelLog(modelLog);
    }

    public void login(String username, String password) {
        try {
            if (username.isEmpty() || password.isEmpty()) {
                viewLog.showError("Fill the form");
                return;
            }

            String userType = services.log().validateUserType(username, password);

            if (userType != null && "ADMIN".equals(userType)) {
                viewLog.dispose();
                App.grantAdminAccess();

            } else {
                viewLog.showError("Invalid Credentials");
            }

        } catch (Exception e) {
            viewLog.showError("System failed: " + e.getMessage());
        }
    }

    public void exit() {
        System.exit(0);
    }
}