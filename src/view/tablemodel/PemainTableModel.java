package view.tablemodel;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import model.Pemain;

public class PemainTableModel extends AbstractTableModel {

    private List<Pemain> data = new ArrayList<>();

    private final String[] column = {
        "ID", "Nama Pemain", "Posisi", "Nomor", "Usia", "Status"
    };

    public void setData(List<Pemain> data) {
        this.data = data;
        fireTableDataChanged();
    }

    public Pemain getAt(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return column.length;
    }

    @Override
    public String getColumnName(int c) {
        return column[c];
    }

    @Override
    public Object getValueAt(int r, int c) {
        Pemain p = data.get(r);
        return switch (c) {
            case 0 -> p.getIdPemain();
            case 1 -> p.getNamaPemain();
            case 2 -> p.getPosisi();
            case 3 -> p.getNomorPunggung();
            case 4 -> p.getUsia();
            case 5 -> p.getStatus();
            default -> null;
        };
    }
}
