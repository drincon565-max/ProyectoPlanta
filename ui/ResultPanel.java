package ui;

import model.*;
import service.AnalysisResult;

import javax.swing.*;
import java.awt.*;

public class ResultPanel extends JPanel {

    private final JLabel    plantSpeciesValue;
    private final JLabel    plantFamilyValue;
    private final JLabel    plantOriginValue;
    private final JLabel    diseaseNameValue;
    private final JLabel    diseaseSeverityValue;
    private final JTextArea diseaseDescArea;
    private final JTextArea treatmentArea;

    public ResultPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);

        plantSpeciesValue    = UIComponentFactory.createValueLabel("—");
        plantFamilyValue     = UIComponentFactory.createValueLabel("—");
        plantOriginValue     = UIComponentFactory.createValueLabel("—");
        diseaseNameValue     = UIComponentFactory.createValueLabel("—");
        diseaseSeverityValue = UIComponentFactory.createValueLabel("—");
        diseaseDescArea      = UIComponentFactory.createTextArea();
        treatmentArea        = UIComponentFactory.createTextArea();
        treatmentArea.setForeground(new Color(200, 230, 200));

        add(buildPlantCard());
        add(Box.createVerticalStrut(14));
        add(buildDiseaseCard());
        add(Box.createVerticalStrut(14));
        add(buildTreatmentCard());
    }

    public void displayResult(AnalysisResult result) {
        if (!result.isSuccess()) {
            clearAll();
            plantSpeciesValue.setText("Error: " + result.getErrorMessage());
            return;
        }
        Plant plant = result.getPlant();
        plantSpeciesValue.setText(plant.getSpecies());
        plantFamilyValue.setText(plant.getFamily());
        plantOriginValue.setText(plant.getOrigin());

        if (plant instanceof DiseasedPlant) {
            showDiseaseInfo((DiseasedPlant) plant);
        } else if (plant instanceof HealthyPlant) {
            showHealthyInfo();
        }
    }

    public void clearAll() {
        plantSpeciesValue.setText("Analizando...");
        plantFamilyValue.setText("—");
        plantOriginValue.setText("—");
        diseaseNameValue.setText("Analizando...");
        diseaseSeverityValue.setText("—");
        diseaseSeverityValue.setForeground(UITheme.TEXT_MUTED);
        diseaseDescArea.setText("");
        treatmentArea.setText("");
    }

    private void showDiseaseInfo(DiseasedPlant plant) {
        Disease disease = plant.getDisease();
        diseaseNameValue.setText(disease.getName());
        diseaseSeverityValue.setText(disease.getSeverity().getLabel());
        switch (disease.getSeverity().getColorKey()) {
            case "red"    -> diseaseSeverityValue.setForeground(UITheme.ACCENT_RED);
            case "yellow" -> diseaseSeverityValue.setForeground(UITheme.ACCENT_YELLOW);
            default       -> diseaseSeverityValue.setForeground(UITheme.GREEN_PRIMARY);
        }
        diseaseDescArea.setText(disease.getDescription());
        treatmentArea.setText(plant.getTreatment().getFormattedSteps());
        diseaseDescArea.setCaretPosition(0);
        treatmentArea.setCaretPosition(0);
    }

    private void showHealthyInfo() {
        diseaseNameValue.setText("Ninguna detectada ✅");
        diseaseSeverityValue.setText("—");
        diseaseSeverityValue.setForeground(UITheme.GREEN_PRIMARY);
        diseaseDescArea.setText("La planta luce saludable. No se detectaron signos de enfermedad.");
        treatmentArea.setText("No se requiere tratamiento.\n\nConsejo: mantén el riego adecuado y " +
                              "realiza inspecciones periódicas para prevenir enfermedades futuras.");
    }

    private JPanel buildPlantCard() {
        JPanel content = new JPanel(new GridLayout(3, 2, 8, 6));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        content.add(UIComponentFactory.createKeyLabel("Especie:")); content.add(plantSpeciesValue);
        content.add(UIComponentFactory.createKeyLabel("Familia:")); content.add(plantFamilyValue);
        content.add(UIComponentFactory.createKeyLabel("Origen:"));  content.add(plantOriginValue);
        return wrapInCard("🌱  INFORMACIÓN DE LA PLANTA", UITheme.GREEN_LIGHT, content, UITheme.BG_CARD);
    }

    private JPanel buildDiseaseCard() {
        JPanel top = new JPanel(new GridLayout(2, 2, 8, 6));
        top.setOpaque(false);
        top.add(UIComponentFactory.createKeyLabel("Enfermedad:")); top.add(diseaseNameValue);
        top.add(UIComponentFactory.createKeyLabel("Severidad:"));  top.add(diseaseSeverityValue);

        JScrollPane scroll = UIComponentFactory.createScrollPane(diseaseDescArea);
        scroll.setPreferredSize(new Dimension(0, 70));

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        content.add(top, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        return wrapInCard("🦠  ENFERMEDAD DETECTADA", UITheme.GREEN_LIGHT, content, UITheme.BG_CARD);
    }

    private JPanel buildTreatmentCard() {
        JScrollPane scroll = UIComponentFactory.createScrollPane(treatmentArea);
        JPanel content = new JPanel(new BorderLayout());
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        content.add(scroll, BorderLayout.CENTER);
        return wrapInCard("💊  TRATAMIENTO RECOMENDADO", UITheme.ACCENT_YELLOW,
                          content, new Color(20, 35, 20));
    }

    private JPanel wrapInCard(String title, Color titleColor, JComponent content, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(bgColor);
        card.setBorder(UIComponentFactory.createCardBorder());
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(UIComponentFactory.createSectionTitle(title, titleColor), BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);
        return card;
    }
}
