package test.presentation.patient;

import test.logic.Patient;
import test.presentation.AbstractTableModel;
import java.util.List;

public class TableModelPatient extends AbstractTableModel<Patient> implements javax.swing.table.TableModel {
    public TableModelPatient(int[] cols, List<Patient> rows) {
        super(cols, rows);
    }

    public static final int ID = 0;
    public static final int NAME = 1;
    public static final int BIRTH_DATE = 2;
    public static final int PHONE_NUMBER = 3;

    @Override
    protected void initColNames() {
        colNames = new String[4];
        colNames[ID] = "ID";
        colNames[NAME] = "Name";
        colNames[BIRTH_DATE] = "Birth Date";
        colNames[PHONE_NUMBER] = "Phone Number";
    }

    @Override
    protected Object getPropetyAt(Patient e, int col) {
        switch (cols[col]) {
            case ID:
                return e.getId();
            case NAME:
                return e.getName();
            case BIRTH_DATE:
                return e.getBirthDate();
            case PHONE_NUMBER:
                return e.getPhoneNumber();
            default:
                return "";
        }
    }
}