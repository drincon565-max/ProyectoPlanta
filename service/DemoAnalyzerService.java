package service;

import model.*;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class DemoAnalyzerService implements PlantAnalyzer {

    private final List<AnalysisResult> samples;
    private final Random               random = new Random();

    public DemoAnalyzerService() {
        this.samples = buildSamples();
    }

    @Override
    public AnalysisResult analyze(File imageFile) {
        if (imageFile == null || !imageFile.exists())
            return AnalysisResult.failure("El archivo de imagen no existe.");
        return samples.get(random.nextInt(samples.size()));
    }

    @Override
    public String getServiceName() {
        return "Demo Analyzer (datos de muestra)";
    }

    private List<AnalysisResult> buildSamples() {

        // Tomate — tizón tardío (HIGH)
        Disease d1 = new Disease(
            "Tizón tardío (Phytophthora infestans)",
            "Enfermedad fúngica que provoca manchas pardas en hojas y frutos. " +
            "Se desarrolla rápidamente en ambientes húmedos y fríos. " +
            "Las lesiones tienen bordes irregulares con halo amarillo.",
            Disease.SeverityLevel.HIGH
        );
        Treatment t1 = new Treatment("Aplicar fungicida cúprico y mejorar ventilación.", Arrays.asList(
            "Retirar inmediatamente las hojas afectadas.",
            "Aplicar fungicida a base de cobre (caldo bordelés) cada 7–10 días.",
            "Mejorar la ventilación entre plantas.",
            "Evitar el riego por aspersión; preferir riego por goteo.",
            "Aplicar fungicidas sistémicos (metalaxil) en casos severos.",
            "Rotar cultivos la próxima temporada."
        ));
        DiseasedPlant tomate = new DiseasedPlant(
            "Tomate (Solanum lycopersicum)", "Solanaceae", "América del Sur", d1, t1);

        // Rosa — mancha negra (MEDIUM)
        Disease d2 = new Disease(
            "Mancha negra (Diplocarpon rosae)",
            "Infección fúngica con manchas negras circulares en el haz de las hojas, " +
            "rodeadas de un halo amarillo. Provoca defoliación prematura y debilita la planta.",
            Disease.SeverityLevel.MEDIUM
        );
        Treatment t2 = new Treatment("Eliminar hojas infectadas y aplicar fungicida de contacto.", Arrays.asList(
            "Eliminar y destruir las hojas infectadas (no compostar).",
            "Aplicar fungicida de contacto (mancozeb o captan) preventivamente.",
            "Regar en la base de la planta para mantener el follaje seco.",
            "Asegurar buena circulación de aire podando el centro de la planta.",
            "Repetir tratamiento cada 5–7 días durante períodos lluviosos."
        ));
        DiseasedPlant rosa = new DiseasedPlant(
            "Rosa (Rosa sp.)", "Rosaceae", "Asia y Europa", d2, t2);

        // Maíz — roya (LOW)
        Disease d3 = new Disease(
            "Roya común (Puccinia sorghi)",
            "Causada por hongos del género Puccinia. Se presentan pústulas canela-marrón " +
            "sobre las hojas. En infecciones leves el impacto en el rendimiento es bajo.",
            Disease.SeverityLevel.LOW
        );
        Treatment t3 = new Treatment("Monitoreo y fungicidas triazoles si supera el umbral.", Arrays.asList(
            "Monitorear el cultivo semanalmente.",
            "Aplicar fungicidas triazoles (propiconazol) si más del 5% del follaje está afectado.",
            "Seleccionar variedades resistentes para próximas siembras.",
            "Evitar exceso de nitrógeno que favorece el hongo.",
            "Aplicar fertilización equilibrada para fortalecer la planta."
        ));
        DiseasedPlant maiz = new DiseasedPlant(
            "Maíz (Zea mays)", "Poaceae", "México / Mesoamérica", d3, t3);

        // Albahaca — sana
        HealthyPlant sana = new HealthyPlant(
            "Albahaca (Ocimum basilicum)", "Lamiaceae", "India / Asia tropical");

        return Arrays.asList(
            AnalysisResult.success(tomate),
            AnalysisResult.success(rosa),
            AnalysisResult.success(maiz),
            AnalysisResult.success(sana)
        );
    }
}
