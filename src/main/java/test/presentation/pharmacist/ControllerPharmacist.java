package test.presentation.pharmacist;

import test.logic.Pharmacist;
import test.logic.Service;


public class ControllerPharmacist {
    ViewPharmacist view;
    ModelPharmacist model;
    Service services;

    public ControllerPharmacist(ViewPharmacist view, ModelPharmacist model) {
        this.view = view;
        this.model = model;
        this.services = Service.instance();
        view.setControllerPharm(this);
        view.setModelPharm(model);
    }

        public void create(Pharmacist p) throws Exception {
        Pharmacist createdPharmacist = services.pharmacist().create(p);
        model.setCurrent(createdPharmacist);
    }

    public void read(String id) throws Exception {
        Pharmacist phar = new  Pharmacist();
        phar.setId(id);
        Pharmacist foundPharmacist = services.pharmacist().read(phar);
        model.setCurrent(foundPharmacist);
    }

    public void validateLogin(String id, String password) throws Exception {
        Pharmacist pharmacist = new Pharmacist();
        pharmacist.setId(id);
        pharmacist.setPassword(password);

       Pharmacist validatedPharmacist = services.pharmacist().validateLogin(pharmacist);
        if (validatedPharmacist != null) {
            model.setCurrent(validatedPharmacist);
        } else {
            throw new Exception("Invalid doctor credentials");
        }
    }

    public void update(Pharmacist p) throws Exception {
        Pharmacist updatedPharmacist = services.pharmacist().update(p);
        model.setCurrent(updatedPharmacist);
    }

    public void delete(String id) throws Exception {
        Pharmacist phar = new Pharmacist();
        phar.setId(id);
        services.pharmacist().delete(phar);
        model.setCurrent(null);
    }

    // public String getUserType(String username, String password) {
    // return services.log().validateUserType(username, password);
    //}
}
