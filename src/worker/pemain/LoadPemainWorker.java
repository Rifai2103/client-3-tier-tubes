package worker.pemain;

import javax.swing.*;
import java.util.List;

import api.PemainApiClient;
import model.Pemain;
import view.PemainFrame;

public class LoadPemainWorker extends SwingWorker<List<Pemain>, Void> {

    private final PemainFrame frame;
    private final PemainApiClient api;

    public LoadPemainWorker(PemainFrame frame, PemainApiClient api) {
        this.frame = frame;
        this.api = api;
        frame.getProgressBar().setIndeterminate(true);
        frame.getProgressBar().setString("Loading pemain...");
    }

    @Override
    protected List<Pemain> doInBackground() throws Exception {
        return api.findAll();
    }

    @Override
    protected void done() {
        frame.getProgressBar().setIndeterminate(false);
    }
}
