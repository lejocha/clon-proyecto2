package test.presentation.doctors;

import test.logic.Doctor;
import java.beans.PropertyChangeListener;

public class ModelDoctor extends AbstractModelDoctor{

    Doctor current;

    public static final String CURRENT = "Current Doctor";

    public ModelDoctor() {
        //this.current = new Doctor("222","ZEUS","222","GENERAL_DOCTOR");
        current = new Doctor();
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        super.addPropertyChangeListener(listener);
        propertyChangeSupport.firePropertyChange(CURRENT,null,this.current);
    }

    public Doctor getCurrent() {
        return current;
    }

    public void setCurrent(Doctor current) {
        Doctor old = this.current;
        this.current = current;
        propertyChangeSupport.firePropertyChange(CURRENT,old,this.current);
    }
}