import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class MyApp extends Application{
    @Override
    public void start(Stage stage){
        
        GridPane layout = new GridPane();
        layout.setPadding(new Insets(10));
        layout.setHgap(10);
        layout.setVgap(10);
        layout.add(new Label("Enter your Name"),0,0);
        layout.add(new TextField(),1,0);
        layout.add(new Button("Submit"), 0, 1);
        layout.add(new Button("Reset"),1,1);
        Scene scene = new Scene(layout, 400,500);
        stage.setScene(scene);
        stage.setTitle("My JavaFx Project");
        stage.show();
    }
    
    public static void main(String[] args){
        launch(args);
    }
}