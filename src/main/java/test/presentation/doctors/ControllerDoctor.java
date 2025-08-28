package test.presentation.doctors;

import test.logic.Doctor;
import test.logic.Service;

public class ControllerDoctor {
    ViewDoctor view;
    ModelDoctor model;
    Service services;

    public ControllerDoctor(ViewDoctor view, ModelDoctor model) {
        this.view = view;
        this.model = model;
        this.services = Service.instance();
        view.setcontrollerDoc(this);
        view.setmodelDoc(model);
    }

    public void create(Doctor p) throws Exception {
        Doctor createdDoctor = services.doctor().create(p);
        model.setCurrent(createdDoctor);
    }

    public void read(String id) throws Exception {
        Doctor doc = new Doctor();
        doc.setId(id);
        Doctor foundDoctor = services.doctor().read(doc);
        model.setCurrent(foundDoctor);
    }

    public void validateLogin(String id, String password) throws Exception {
        Doctor doctor = new Doctor();
        doctor.setId(id);
        doctor.setPassword(password);

        Doctor validatedDoctor = services.doctor().validateLogin(doctor);
        if (validatedDoctor != null) {
            model.setCurrent(validatedDoctor);
        } else {
            throw new Exception("Invalid doctor credentials");
        }
    }

    public void update(Doctor p) throws Exception {
        Doctor updatedDoctor = services.doctor().update(p);
        model.setCurrent(updatedDoctor);
    }

    public void delete(String id) throws Exception {
        Doctor doc = new Doctor();
        doc.setId(id);
        services.doctor().delete(doc);
        model.setCurrent(null);
    }

   // public String getUserType(String username, String password) {
      // return services.log().validateUserType(username, password);
    //}
}
