package test.presentation.medicine;

import test.logic.Medicine;
import test.presentation.AbstractTableModel;
import java.util.List;

public class TableModelMedicine extends AbstractTableModel<Medicine> implements javax.swing.table.TableModel {
    public TableModelMedicine(int[] cols, List<Medicine> rows) {
        super(cols, rows);
    }

    public static final int CODE = 0;
    public static final int NAME = 1;
    public static final int PRESENTATION = 2;

    @Override
    protected void initColNames() {
        colNames = new String[3];
        colNames[CODE] = "Code";
        colNames[NAME] = "Name";
        colNames[PRESENTATION] = "Presentation";
    }

    @Override
    protected Object getPropetyAt(Medicine e, int col) {
        switch (cols[col]) {
            case CODE:
                return e.getCode();
            case NAME:
                return e.getName();
            case PRESENTATION:
                return e.getPresentation();
            default:
                return "";
        }
    }
}