package test.presentation.patient;

import test.logic.Patient;
import test.logic.Service;

public class ControllerPatient {
    ViewPatient view;
    ModelPatient model;
    Service services;

    public ControllerPatient(ViewPatient view, ModelPatient model) {
        this.view = view;
        this.model = model;
        this.services = Service.instance();
        view.setControllerPatient(this);
        view.setModelPatient(model);
    }

    public void create(Patient p) throws Exception {
        Patient createdPatient = services.patient().create(p);
        model.setCurrent(createdPatient);
    }

    public void read(String id) throws Exception {
        Patient patient = new Patient(id, "", "", "");
        Patient foundPatient = services.patient().read(patient);
        model.setCurrent(foundPatient);
    }

    public void update(Patient p) throws Exception {
        Patient updatedPatient = services.patient().update(p);
        model.setCurrent(updatedPatient);
    }

    public void delete(String id) throws Exception {
        Patient patient = new Patient(id, "", "", "");
        services.patient().delete(patient);
        model.setCurrent(null);
    }
}