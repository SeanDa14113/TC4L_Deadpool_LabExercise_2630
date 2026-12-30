package view;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

// Small helper: a read-only table
class Tables {
    static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
    }
}
