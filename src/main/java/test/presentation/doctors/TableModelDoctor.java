package test.presentation.doctors;

import test.logic.Doctor;
import test.presentation.AbstractTableModel;

import java.util.List;

public class TableModelDoctor extends AbstractTableModel<Doctor> implements javax.swing.table.TableModel {
    public TableModelDoctor(int[] cols, List<Doctor> rows) {
        super(cols, rows);
    }

    public static final int ID = 0;
    public static final int NAME = 1;
    public static final int SPECIALTY = 2;
    public static final int PASS = 3;

    @Override
    protected void initColNames() {
        colNames = new String[4];
        colNames[ID] = "ID";
        colNames[NAME] = "Name";
        colNames[SPECIALTY] = "Specialty";
        colNames[PASS] = "Password";
    }

    @Override
    protected Object getPropetyAt(Doctor doctor, int col) {
        switch (cols[col]) {
            case ID:
                return doctor.getId();
            case NAME:
                return doctor.getName();
            case SPECIALTY:
                return doctor.getSpecialty();
            case PASS:
                return "•••"; // Ocultar password
            default:
                return "";
        }
    }
}