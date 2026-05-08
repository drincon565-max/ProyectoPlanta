package ui;

import service.AnalysisResult;
import service.PlantAnalyzer;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MainWindow extends JFrame {

    private final PlantAnalyzer analyzer;
    private final ImagePanel    imagePanel;
    private final ResultPanel   resultPanel;
    private final JLabel        statusLabel;
    private final JProgressBar  progressBar;

    public MainWindow(PlantAnalyzer analyzer) {
        this.analyzer = analyzer;

        setTitle("PlantDoctor — Detección de Enfermedades en Plantas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 800);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_DARK);

        imagePanel  = new ImagePanel(this::onImageSelected, this::onAnalyzeRequested);
        resultPanel = new ResultPanel();
        statusLabel = buildStatusLabel();
        progressBar = buildProgressBar();

        buildLayout();
        setVisible(true);
    }

    private void onImageSelected(File file) {
        setStatus("Imagen cargada: " + file.getName() + " — Presione 'Analizar' para continuar.",
                  UITheme.GREEN_PRIMARY);
    }

    private void onAnalyzeRequested() {
        File file = imagePanel.getSelectedFile();
        if (file == null) return;

        imagePanel.setControlsEnabled(false);
        resultPanel.clearAll();

        SwingWorker<AnalysisResult, Integer> worker = new SwingWorker<>() {
            private final String[] steps = {
                "Preprocesando imagen...",
                "Extrayendo características visuales...",
                "Clasificando especie vegetal...",
                "Detectando patógenos...",
                "Generando diagnóstico..."
            };

            @Override
            protected AnalysisResult doInBackground() throws Exception {
                for (int i = 0; i <= 100; i++) {
                    Thread.sleep(28);
                    publish(i);
                    final String msg = steps[Math.min(i / 20, steps.length - 1)];
                    SwingUtilities.invokeLater(() -> setStatus(msg, UITheme.TEXT_MUTED));
                }
                return analyzer.analyze(file);
            }

            @Override
            protected void process(java.util.List<Integer> chunks) {
                progressBar.setValue(chunks.get(chunks.size() - 1));
            }

            @Override
            protected void done() {
                try {
                    AnalysisResult result = get();
                    resultPanel.displayResult(result);
                    progressBar.setValue(100);
                    setStatus("✔  Análisis completado con éxito.", UITheme.GREEN_LIGHT);
                } catch (Exception ex) {
                    setStatus("❌ Error: " + ex.getMessage(), UITheme.ACCENT_RED);
                } finally {
                    imagePanel.setControlsEnabled(true);
                }
            }
        };
        worker.execute();
    }

    private void buildLayout() {
        setLayout(new BorderLayout());
        add(buildHeader(),    BorderLayout.NORTH);
        add(buildContent(),   BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.BG_CARD);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR),
            BorderFactory.createEmptyBorder(16, 28, 16, 28)
        ));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        left.setOpaque(false);

        JLabel icon = new JLabel("🌿");
        icon.setFont(UITheme.FONT_ICON);

        JPanel titleStack = new JPanel();
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));
        titleStack.setOpaque(false);

        JLabel title = new JLabel("PlantDoctor");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.GREEN_LIGHT);

        JLabel subtitle = new JLabel("Diagnóstico inteligente · " + analyzer.getServiceName());
        subtitle.setFont(UITheme.FONT_SUBTITLE);
        subtitle.setForeground(UITheme.TEXT_MUTED);

        titleStack.add(title);
        titleStack.add(subtitle);
        left.add(icon);
        left.add(titleStack);

        JLabel badge = new JLabel(" POO v2.0 ");
        badge.setFont(new Font("Dialog", Font.BOLD, 10));
        badge.setForeground(UITheme.BG_DARK);
        badge.setBackground(UITheme.GREEN_MUTED);
        badge.setOpaque(true);
        badge.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));

        header.add(left,  BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    private JPanel buildContent() {
        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(UITheme.BG_DARK);
        main.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        gbc.gridx = 0; gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 14);
        main.add(imagePanel, gbc);

        gbc.gridx = 1; gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 0, 0);
        main.add(resultPanel, gbc);

        return main;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout(14, 0));
        bar.setBackground(UITheme.BG_CARD);
        bar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_COLOR),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        bar.add(statusLabel, BorderLayout.WEST);
        bar.add(progressBar, BorderLayout.EAST);
        return bar;
    }

    private JLabel buildStatusLabel() {
        JLabel l = new JLabel("Listo. Seleccione una imagen para comenzar.");
        l.setFont(UITheme.FONT_BODY);
        l.setForeground(UITheme.TEXT_MUTED);
        return l;
    }

    private JProgressBar buildProgressBar() {
        JProgressBar pb = new JProgressBar(0, 100);
        pb.setStringPainted(false);
        pb.setBackground(UITheme.BG_CARD2);
        pb.setForeground(UITheme.GREEN_PRIMARY);
        pb.setBorderPainted(false);
        pb.setPreferredSize(new Dimension(180, 6));
        return pb;
    }

    private void setStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
    }
}
