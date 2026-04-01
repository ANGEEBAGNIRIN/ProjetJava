package service;

import javafx.print.PrinterJob;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import model.InterventionModel;

public class PrintService {

    public static void printIntervention(InterventionModel inter) {
        VBox printContent = new VBox(12);
        printContent.setStyle("-fx-padding: 30; -fx-border-color: black; -fx-border-width: 2;");
        printContent.setAlignment(Pos.TOP_CENTER);

        Label companyName = new Label("🌟 AIGLE INTERNATIONAL - General activity 🌟");
        companyName.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label companyInfo = new Label("Adresse : Abidjan, Côte d'Ivoire | Tel : +225 00 00 00 00");
        companyInfo.setFont(Font.font("Arial", 14));

        Label title = new Label("Fiche d'intervention");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Label client = new Label("Client : " + inter.getClientNom() + " | Tel : " + inter.getClientTel());
        Label lieu = new Label("Lieu : " + inter.getLieu());
        Label probleme = new Label("Problème : " + inter.getProbleme());
        Label solution = new Label("Solution : " + inter.getSolution());
        Label technicien = new Label("Technicien : " + inter.getTechnicienNom());
        Label statut = new Label("Statut : " + inter.getStatut());

        Label footer = new Label("Merci de votre confiance !");
        footer.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        footer.setAlignment(Pos.CENTER);

        printContent.getChildren().addAll(companyName, companyInfo, title, client, lieu, probleme,
                solution, technicien, statut, footer);

        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && printContent.getScene() != null && job.showPrintDialog(printContent.getScene().getWindow())) {
            boolean success = job.printPage(printContent);
            if (success) job.endJob();
        }
    }
}