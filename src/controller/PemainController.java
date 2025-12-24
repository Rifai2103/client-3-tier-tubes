package controller;

import api.PemainApiClient;
import model.Pemain;
import view.PemainDialog;
import view.PemainFrame;
import worker.pemain.*;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.ArrayList;
import java.util.List;

public class PemainController {

    private final PemainFrame frame;
    private final PemainApiClient api = new PemainApiClient();

    private List<Pemain> allPemain = new ArrayList<>();
    private List<Pemain> displayedPemain = new ArrayList<>();

    public PemainController(PemainFrame frame) {
        this.frame = frame;
        setupListener();
        loadAllPemain();
    }

    private void setupListener() {

        frame.getAddButton().addActionListener(e -> openDialog(null));
        frame.getRefreshButton().addActionListener(e -> loadAllPemain());
        frame.getDeleteButton().addActionListener(e -> deleteSelected());

        // 🔍 SEARCH
        frame.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applySearch(); }
            public void removeUpdate(DocumentEvent e) { applySearch(); }
            public void changedUpdate(DocumentEvent e) { applySearch(); }
        });
    }

    private void applySearch() {
        String keyword = frame.getSearchField().getText().toLowerCase().trim();
        displayedPemain.clear();

        for (Pemain p : allPemain) {
            if (p.getNamaPemain().toLowerCase().contains(keyword)
                    || p.getPosisi().toLowerCase().contains(keyword)
                    || p.getStatus().toLowerCase().contains(keyword)) {
                displayedPemain.add(p);
            }
        }

        frame.getPemainTableModel().setData(displayedPemain);
        frame.getTotalRecordsLabel().setText(displayedPemain.size() + " pemain");
    }

    private void openDialog(Pemain pemain) {
        PemainDialog dialog = pemain == null
                ? new PemainDialog(frame)
                : new PemainDialog(frame, pemain);

        dialog.getSaveButton().addActionListener(e -> {
            SwingWorker<Void, Void> worker = (pemain == null)
                    ? new SavePemainWorker(frame, api, dialog.getPemain())
                    : new UpdatePemainWorker(frame, api, dialog.getPemain());

            worker.addPropertyChangeListener(evt -> {
                if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                    dialog.dispose();
                    loadAllPemain();
                }
            });

            worker.execute();
        });

        dialog.setVisible(true);
    }

    private void deleteSelected() {
        int row = frame.getPemainTable().getSelectedRow();
        if (row < 0) return;

        Pemain p = displayedPemain.get(row);

        if (JOptionPane.showConfirmDialog(
                frame,
                "Hapus pemain " + p.getNamaPemain() + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION) {

            new DeletePemainWorker(frame, api, p).execute();
        }
    }

    private void loadAllPemain() {
        LoadPemainWorker worker = new LoadPemainWorker(frame, api);

        worker.addPropertyChangeListener(evt -> {
            if (SwingWorker.StateValue.DONE.equals(evt.getNewValue())) {
                try {
                    allPemain = worker.get();
                    displayedPemain = new ArrayList<>(allPemain);

                    frame.getPemainTableModel().setData(displayedPemain);
                    frame.getTotalRecordsLabel().setText(displayedPemain.size() + " pemain");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(frame, "Gagal memuat data");
                }
            }
        });

        worker.execute();
    }
}
