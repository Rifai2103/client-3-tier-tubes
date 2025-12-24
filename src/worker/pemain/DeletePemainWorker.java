package worker.pemain;

import javax.swing.*;
import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class DeletePemainWorker extends SwingWorker<Void, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;
    private final Pemain pemain;

    public DeletePemainWorker(PemainFrame frame, PemainApiClient api, Pemain pemain) {
        this.frame = frame;
        this.api = api;
        this.pemain = pemain;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Menghapus pemain...");
    }

    @Override
    protected Void doInBackground() throws Exception {
        api.delete(pemain.getIdPemain());
        return null;
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
        JOptionPane.showMessageDialog(frame, "Pemain berhasil dihapus");
    }
}
