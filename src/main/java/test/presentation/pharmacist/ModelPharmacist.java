package test.presentation.pharmacist;


import test.logic.Pharmacist;

import java.beans.PropertyChangeListener;


public class ModelPharmacist  extends AbstractModelPharmacist {

    Pharmacist current;

    public static final String CURRENT = "Current Pharmacist";

    public ModelPharmacist() {
        current = new Pharmacist();
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        super.addPropertyChangeListener(listener);
        propertyChangeSupport.firePropertyChange(CURRENT,null,this.current);
    }

    public Pharmacist getCurrent() {
        return current;
    }

    public void setCurrent(Pharmacist current) {
        Pharmacist old = this.current;
        this.current = current;
        propertyChangeSupport.firePropertyChange(CURRENT,old,this.current);
    }
}