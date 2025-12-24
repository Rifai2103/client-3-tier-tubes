package worker.pemain;

import javax.swing.*;
import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class SavePemainWorker extends SwingWorker<Void, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;
    private final Pemain pemain;

    public SavePemainWorker(PemainFrame frame, PemainApiClient api, Pemain pemain) {
        this.frame = frame;
        this.api = api;
        this.pemain = pemain;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Menyimpan pemain...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        api.create(pemain);
        return null;
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
        JOptionPane.showMessageDialog(frame, "Pemain berhasil disimpan");
    }
}
