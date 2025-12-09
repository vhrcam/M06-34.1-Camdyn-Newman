import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class tictac extends Application {

    @Override
    public void start(Stage primaryStage) {
        Pane pane = new Pane();

        Line v1 = new Line();
        Line v2 = new Line();

        Line h1 = new Line();
        Line h2 = new Line();

        v1.startXProperty().bind(pane.widthProperty().divide(3));
        v1.endXProperty().bind(pane.widthProperty().divide(3));
        v1.startYProperty().set(0);
        v1.endYProperty().bind(pane.heightProperty());

        v2.startXProperty().bind(pane.widthProperty().divide(3).multiply(2));
        v2.endXProperty().bind(pane.widthProperty().divide(3).multiply(2));
        v2.startYProperty().set(0);
        v2.endYProperty().bind(pane.heightProperty());

        h1.startYProperty().bind(pane.heightProperty().divide(3));
        h1.endYProperty().bind(pane.heightProperty().divide(3));
        h1.startXProperty().set(0);
        h1.endXProperty().bind(pane.widthProperty());

        h2.startYProperty().bind(pane.heightProperty().divide(3).multiply(2));
        h2.endYProperty().bind(pane.heightProperty().divide(3).multiply(2));
        h2.startXProperty().set(0);
        h2.endXProperty().bind(pane.widthProperty());

        pane.getChildren().addAll(v1, v2, h1, h2);

        Scene scene = new Scene(pane, 300, 300);
        primaryStage.setTitle("Exercise 34.1 - Tic Tac Toe Board");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
