
package utils;

import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.control.TableView;

public class PrintUtils {

    /**
     * Imprime n'importe quel TableView
     */
    public static <T> void printTable(TableView<T> table) {
        if (table == null || table.getItems().isEmpty()) return;

        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(table.getScene().getWindow())) {
            boolean success = job.printPage(table);
            if (success) job.endJob();
        }
    }

    /**
     * Imprime un Node générique (utile pour imprimer un seul item ou un formulaire)
     */
    public static void printNode(Node node) {
        if (node == null) return;

        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(node.getScene().getWindow())) {
            boolean success = job.printPage(node);
            if (success) job.endJob();
        }
    }
}