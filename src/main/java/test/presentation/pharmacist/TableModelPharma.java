package test.presentation.pharmacist;

import test.logic.Pharmacist;
import test.presentation.AbstractTableModel;

import java.util.List;

public class TableModelPharma extends AbstractTableModel<Pharmacist> implements javax.swing.table.TableModel{
    public TableModelPharma(int[] cols, List<Pharmacist> rows) {
        super(cols, rows);
    }
    public static final int ID = 0;
    public static final int NAME = 1;
    public static final int PASS= 2;
    public static final int SHIFT = 3;

    @Override
    protected void initColNames() {
        colNames = new String[4];
        colNames[ID] = "ID";
        colNames[NAME] = "Name";
        colNames[PASS] = "Password";
        colNames[SHIFT] = "Shift";
    }
    @Override
    protected Object getPropetyAt(Pharmacist e, int col) {
        switch (cols[col]) {
            case ID:
                return e.getId();
            case NAME:
                return e.getName();
            case PASS:
                return "•••";
            case SHIFT:
                return e.getShift();
            default:
                return "";
        }
    }

}
