package controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import java.io.IOException;
import java.net.URL;

public class SceneLoader {

    public static Node loadNode(String fxmlPath) {
        try {
            URL resource = SceneLoader.class.getResource(fxmlPath);
            if (resource == null) {
                throw new IOException("FXML not found: " + fxmlPath);
            }
            return FXMLLoader.load(resource);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}