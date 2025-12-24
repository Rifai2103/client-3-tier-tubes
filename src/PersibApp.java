import javax.swing.SwingUtilities;
import com.formdev.flatlaf.intellijthemes.FlatLightFlatIJTheme;
import controller.PemainController;
import view.PemainFrame;

public class PersibApp {
    public static void main(String[] args) {
        FlatLightFlatIJTheme.setup();
        SwingUtilities.invokeLater(() -> {
            PemainFrame frame = new PemainFrame();
            new PemainController(frame);
            frame.setVisible(true);
        });
    }
}
