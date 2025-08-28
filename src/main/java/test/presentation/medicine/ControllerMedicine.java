package test.presentation.medicine;

import test.logic.Medicine;
import test.logic.Service;

public class ControllerMedicine {
    ViewMedicine view;
    ModelMedicine model;
    Service services;

    public ControllerMedicine(ViewMedicine view, ModelMedicine model) {
        this.view = view;
        this.model = model;
        this.services = Service.instance();
        view.setControllerMedicine(this);
        view.setModelMedicine(model);
    }

    public void create(Medicine m) throws Exception {
        Medicine createdMedicine = services.medicine().create(m);
        model.setCurrent(createdMedicine);
    }

    public void read(String code) throws Exception {
        Medicine medicine = new Medicine(code, "", "");
        Medicine foundMedicine = services.medicine().read(medicine);
        model.setCurrent(foundMedicine);
    }

    public void update(Medicine m) throws Exception {
        Medicine updatedMedicine = services.medicine().update(m);
        model.setCurrent(updatedMedicine);
    }

    public void delete(String code) throws Exception {
        Medicine medicine = new Medicine(code, "", "");
        services.medicine().delete(medicine);
        model.setCurrent(null);
    }
}