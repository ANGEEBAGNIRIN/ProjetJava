package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import model.InterventionModel;
import service.SharedData;

import java.util.HashMap;
import java.util.Map;

public class DashboardController {

    @FXML private BarChart<String, Number> interventionBarChart;
    @FXML private CategoryAxis categoryAxis;
    @FXML private PieChart interventionPieChart;
    @FXML private Label totalInterventionsLabel;

    @FXML
    public void initialize() {
        refreshDashboard();

        // Rafraîchissement automatique lors de l'ajout d'une intervention
        SharedData.getInstance().getInterventions().addListener((javafx.collections.ListChangeListener<InterventionModel>) c -> refreshDashboard());
    }

    public void refreshDashboard() {
        ObservableList<InterventionModel> list = SharedData.getInstance().getInterventions();
        totalInterventionsLabel.setText("Total interventions : " + list.size());

        Map<String, Integer> interventionsParTechnicien = new HashMap<>();
        Map<String, Integer> statsParStatut = new HashMap<>();

        for (InterventionModel i : list) {
            interventionsParTechnicien.put(i.getTechnicienNom(),
                    interventionsParTechnicien.getOrDefault(i.getTechnicienNom(),0)+1);
            statsParStatut.put(i.getStatut(),
                    statsParStatut.getOrDefault(i.getStatut(),0)+1);
        }

        // BarChart
        interventionBarChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Interventions");
        interventionsParTechnicien.forEach((tech, nb) -> series.getData().add(new XYChart.Data<>(tech, nb)));
        interventionBarChart.getData().add(series);

        // PieChart
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        statsParStatut.forEach((statut, nb) -> pieData.add(new PieChart.Data(statut, nb)));
        interventionPieChart.setData(pieData);
    }
}