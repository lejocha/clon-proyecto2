package test.presentation.medicine;

import test.logic.Medicine;
import java.beans.PropertyChangeListener;

public class ModelMedicine extends AbstractModelMedicine {
    Medicine current;
    public static final String CURRENT = "Current Medicine";

    public ModelMedicine() {
        current = new Medicine("", "", "");
    }

    @Override
    public void addPropertyChangeListener(PropertyChangeListener listener) {
        super.addPropertyChangeListener(listener);
        propertyChangeSupport.firePropertyChange(CURRENT, null, this.current);
    }

    public Medicine getCurrent() {
        return current;
    }

    public void setCurrent(Medicine current) {
        Medicine old = this.current;
        this.current = current;
        propertyChangeSupport.firePropertyChange(CURRENT, old, this.current);
    }
}