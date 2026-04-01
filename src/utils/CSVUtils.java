package utils;

import javafx.stage.FileChooser;
import model.TechnicienModel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.ObservableList;

public class CSVUtils {

    // Méthode pour choisir un fichier à exporter
    public static File chooseFileToExport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        return fileChooser.showSaveDialog(null);  // Retourne le fichier choisi
    }

    // Méthode pour exporter les techniciens en fichier CSV
    public static void exportTechniciens(ObservableList<TechnicienModel> techniciens, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write("Nom,Téléphone\n");
            for (TechnicienModel technicien : techniciens) {
                writer.write(String.format("%s,%s\n", technicien.getNom().trim(), technicien.getTelephone().trim()));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Méthode pour choisir un fichier à importer
    public static File chooseFileToImport() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        return fileChooser.showOpenDialog(null);  // Retourne le fichier choisi
    }

    // Méthode pour importer les techniciens depuis un fichier CSV
    public static List<TechnicienModel> importTechniciens(String filePath) {
        List<TechnicienModel> techniciens = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine(); // Ignore the header line
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {  // Vérifie si le format est correct
                    TechnicienModel technicien = new TechnicienModel(
                            0, // ID à générer
                            data[0].trim(), // Nom
                            data[1].trim()  // Téléphone
                    );
                    techniciens.add(technicien);
                } else {
                    System.err.println("Ligne invalide : " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return techniciens;
    }
}