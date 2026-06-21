package com.greensqa.latam.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Lee el archivo .csv generado por el desarrollo de la Parte 1 y permite
 * recuperar, por número de documento, los datos a usar como entrada en las
 * pruebas de automatización (en este caso, la ciudad de residencia).
 *
 * Ruta configurable vía propiedad del sistema:
 *   mvn test -Ddatos.generados.path=/ruta/al/archivo.csv
 *
 * Si no se especifica, se usa el CSV de ejemplo en
 * src/test/resources/testdata/datos_generados.csv (debes reemplazarlo por
 * el archivo real que produce tu generador de datos de la Parte 1, o ajustar
 * la ruta con la propiedad anterior).
 *
 * Nota: se asume que el CSV tiene encabezado y que las columnas se llaman
 * exactamente "Documento" y "CiudadResidencia". Ajusta los nombres si tu
 * generador usa encabezados distintos.
 */
public class TestDataReader {

    private static final String DEFAULT_CSV_PATH =
            "src/test/resources/testdata/datos_generados.csv";

    private final Map<String, GeneratedRecord> recordsByDocumento = new HashMap<>();

    public TestDataReader() {
        this(System.getProperty("datos.generados.path", DEFAULT_CSV_PATH));
    }

    public TestDataReader(String csvPath) {
        loadFrom(csvPath);
    }

    private void loadFrom(String csvPath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(csvPath))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                return;
            }

            String[] headers = headerLine.split(",");
            int documentoIndex = indexOf(headers, "Documento");
            int ciudadIndex = indexOf(headers, "CiudadResidencia");

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] values = line.split(",");
                String documento = values[documentoIndex].trim();
                String ciudad = values[ciudadIndex].trim();
                recordsByDocumento.put(documento, new GeneratedRecord(documento, ciudad));
            }
        } catch (IOException e) {
            throw new RuntimeException(
                    "No se pudo leer el archivo de datos generados en la ruta: " + csvPath
                            + ". Genera el archivo con el desarrollo de la Parte 1 o ajusta la "
                            + "propiedad -Ddatos.generados.path", e);
        }
    }

    private int indexOf(String[] headers, String columnName) {
        for (int i = 0; i < headers.length; i++) {
            if (headers[i].trim().equalsIgnoreCase(columnName)) {
                return i;
            }
        }
        throw new IllegalArgumentException(
                "No se encontró la columna '" + columnName + "' en el CSV de datos generados");
    }

    public GeneratedRecord findByDocumento(String documento) {
        GeneratedRecord record = recordsByDocumento.get(documento);
        if (record == null) {
            throw new IllegalArgumentException(
                    "No existe un registro con documento " + documento
                            + " en el archivo de datos generados. Verifica el CSV de la Parte 1.");
        }
        return record;
    }

    public static class GeneratedRecord {
        public final String documento;
        public final String ciudadResidencia;

        public GeneratedRecord(String documento, String ciudadResidencia) {
            this.documento = documento;
            this.ciudadResidencia = ciudadResidencia;
        }
    }
}
