package view;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.*;

import model.Pemain;
import net.miginfocom.swing.MigLayout;

public class PemainDialog extends JDialog {

    private final JTextField namaField = new JTextField(25);
    private final JTextField posisiField = new JTextField(25);
    private final JTextField nomorField = new JTextField(10);
    private final JTextField usiaField = new JTextField(10);
    private final JTextField statusField = new JTextField(15);

    private final JButton saveButton = new JButton("Save");
    private final JButton cancelButton = new JButton("Cancel");

    private Pemain pemain;

    public PemainDialog(JFrame owner) {
        super(owner, "Tambah Pemain Persib", true);
        this.pemain = new Pemain();
        setupUI();
    }

    public PemainDialog(JFrame owner, Pemain pemain) {
        super(owner, "Edit Pemain Persib", true);
        this.pemain = pemain;
        setupUI();

        namaField.setText(pemain.getNamaPemain());
        posisiField.setText(pemain.getPosisi());
        nomorField.setText(String.valueOf(pemain.getNomorPunggung()));
        usiaField.setText(String.valueOf(pemain.getUsia()));
        statusField.setText(pemain.getStatus());
    }

    private void setupUI() {
        setLayout(new MigLayout("fill, insets 30", "[right]20[grow]"));

        add(new JLabel("Nama Pemain"));
        add(namaField, "growx, wrap");

        add(new JLabel("Posisi"));
        add(posisiField, "growx, wrap");

        add(new JLabel("Nomor Punggung"));
        add(nomorField, "growx, wrap");

        add(new JLabel("Usia"));
        add(usiaField, "growx, wrap");

        add(new JLabel("Status"));
        add(statusField, "growx, wrap");

        saveButton.setFont(saveButton.getFont().deriveFont(Font.BOLD));

        JPanel buttonPanel = new JPanel(new MigLayout("", "[]10[]"));
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);

        add(buttonPanel, "span, right");

        pack();
        setMinimumSize(new Dimension(500, 450));
        setLocationRelativeTo(getOwner());
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public Pemain getPemain() {
        pemain.setNamaPemain(namaField.getText().trim());
        pemain.setPosisi(posisiField.getText().trim());
        pemain.setNomorPunggung(Integer.parseInt(nomorField.getText().trim()));
        pemain.setUsia(Integer.parseInt(usiaField.getText().trim()));
        pemain.setStatus(statusField.getText().trim());
        return pemain;
    }
}
