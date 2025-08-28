package test.presentation.patient;

import test.logic.Patient;
import java.beans.PropertyChangeListener;

public class ModelPatient extends AbstractModelPatient {
    Patient current;
    public static final String CURRENT = "Current Patient";

    public ModelPatient() {
        current = new Patient();
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        super.addPropertyChangeListener(listener);
        propertyChangeSupport.firePropertyChange(CURRENT, null, this.current);
    }

    public Patient getCurrent() {
        return current;
    }

    public void setCurrent(Patient current) {
        Patient old = this.current;
        this.current = current;
        propertyChangeSupport.firePropertyChange(CURRENT, old, this.current);
    }
}