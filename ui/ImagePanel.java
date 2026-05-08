package ui;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.function.Consumer;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ImagePanel extends JPanel {

    private final JLabel         previewLabel;
    private final JButton        uploadButton;
    private final JButton        analyzeButton;
    private final Consumer<File> onImageSelected;
    private final Runnable       onAnalyzeRequested;
    private File selectedFile;

    public ImagePanel(Consumer<File> onImageSelected, Runnable onAnalyzeRequested) {
        this.onImageSelected    = onImageSelected;
        this.onAnalyzeRequested = onAnalyzeRequested;

        setLayout(new BorderLayout(0, 12));
        setOpaque(false);

        JPanel dropZone = new JPanel(new BorderLayout());
        dropZone.setBackground(UITheme.BG_CARD);
        dropZone.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        previewLabel = new JLabel();
        previewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        previewLabel.setVerticalAlignment(SwingConstants.CENTER);
        previewLabel.setBackground(UITheme.BG_CARD2);
        previewLabel.setOpaque(true);
        showPlaceholder();
        dropZone.add(previewLabel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        btnPanel.setOpaque(false);
        uploadButton  = UIComponentFactory.createButton("📁  Seleccionar Imagen", UITheme.GREEN_PRIMARY);
        analyzeButton = UIComponentFactory.createButton("🔬  Analizar Planta",    UITheme.ACCENT_YELLOW);
        analyzeButton.setEnabled(false);
        uploadButton.addActionListener(e  -> openFileChooser());
        analyzeButton.addActionListener(e -> onAnalyzeRequested.run());
        btnPanel.add(uploadButton);
        btnPanel.add(analyzeButton);

        JLabel tip = new JLabel(
            "<html><center><font color='#6a9a6a'>Formatos: JPG, PNG, BMP, GIF<br>" +
            "Recomendado: imagen clara de la hoja afectada</font></center></html>");
        tip.setFont(UITheme.FONT_SUBTITLE);
        tip.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout(0, 8));
        wrapper.setOpaque(false);
        wrapper.add(dropZone, BorderLayout.CENTER);
        wrapper.add(btnPanel, BorderLayout.SOUTH);

        add(wrapper, BorderLayout.CENTER);
        add(tip,     BorderLayout.SOUTH);
    }

    public void setControlsEnabled(boolean enabled) {
        uploadButton.setEnabled(enabled);
        analyzeButton.setEnabled(enabled && selectedFile != null);
    }

    public File getSelectedFile() { return selectedFile; }

    private void openFileChooser() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar imagen de la planta");
        chooser.setFileFilter(new FileNameExtensionFilter(
            "Imágenes (JPG, PNG, BMP, GIF)", "jpg", "jpeg", "png", "bmp", "gif"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            loadPreview(selectedFile);
            analyzeButton.setEnabled(true);
            onImageSelected.accept(selectedFile);
        }
    }

    private void loadPreview(File file) {
        try {
            BufferedImage img = ImageIO.read(file);
            if (img != null) {
                int w = previewLabel.getWidth()  > 0 ? previewLabel.getWidth()  - 20 : 340;
                int h = previewLabel.getHeight() > 0 ? previewLabel.getHeight() - 20 : 290;
                previewLabel.setIcon(new ImageIcon(img.getScaledInstance(w, h, Image.SCALE_SMOOTH)));
                previewLabel.setText("");
            }
        } catch (Exception ex) {
            previewLabel.setText("<html><center>No se pudo cargar la imagen</center></html>");
        }
    }

    private void showPlaceholder() {
        previewLabel.setText(
            "<html><center>" +
            "<font style='font-size:48px'>🌿</font><br><br>" +
            "<font color='#4ABB62' style='font-size:14px'><b>Selecciona una imagen</b></font><br>" +
            "<font color='#4a724a' style='font-size:11px'>o usa el botón de abajo</font>" +
            "</center></html>");
        previewLabel.setIcon(null);
    }
}
