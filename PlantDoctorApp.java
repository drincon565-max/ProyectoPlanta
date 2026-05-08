import service.DemoAnalyzerService;
import service.PlantAnalyzer;
import ui.MainWindow;
import ui.UITheme;

import javax.swing.*;

public class PlantDoctorApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        UIManager.put("Panel.background",             UITheme.BG_DARK);
        UIManager.put("OptionPane.background",        UITheme.BG_CARD);
        UIManager.put("OptionPane.messageForeground", UITheme.TEXT_PRIMARY);

        PlantAnalyzer analyzer = new DemoAnalyzerService();
        SwingUtilities.invokeLater(() -> new MainWindow(analyzer));
    }
}