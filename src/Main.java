import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Background;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
public class Main extends Application{
	Stage window;
	 private Color randomGreen = Color.TRANSPARENT;
	 
	public static void main(String[] args) {
		launch(args);
	}
	@Override
	public void start(Stage primaryStage) throws Exception{

		window = primaryStage;
		window.setTitle("GUI Widget Board"); 
		//setting grid
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(10, 10, 10, 10)); // 10 pixel pading between layout n window
		grid.setVgap(8);//sets vertical spacing
		grid.setHgap(10);// set horizontal spacing
		
		Label widgetLabel = new Label("GUI Widget Board");
		GridPane.setConstraints(widgetLabel, 0,0);
		
		//DATE AND TIME button and field box
		TextField nameInput = new TextField();
		GridPane.setConstraints(nameInput, 1,1);
		
		Button dateTimeButton = new Button("Click me for date and time");
		GridPane.setConstraints(dateTimeButton, 0,1);
		dateTimeButton.setOnAction(e -> {
			nameInput.setText(LocalDateTime.now().toString());
		});
		
		// SEND TO FILE button and label
		Label fileLabel = new Label();
		GridPane.setConstraints(fileLabel, 1,2);
		
		Button toFileButton = new Button("Send to File");
		GridPane.setConstraints(toFileButton, 0,2);
		toFileButton.setOnAction(e -> {
			fileLabel.setText("Success. Please find \"log.txt\" in your files.");
		    System.out.println(nameInput.getText());
		    String fileName = "log.txt";
		    try {
				PrintWriter outputStream = new PrintWriter(fileName);
				outputStream.println(nameInput.getText());
				outputStream.close();
			} catch (FileNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});
		
		//GREEN RANDOMIZER button and label
		Label greenLabel = new Label();
		grid.setConstraints(greenLabel, 1,3);
		// save previous green values and randomize green button
		Button greenButton = new Button("Change the Green Background!");
		GridPane.setConstraints(greenButton, 0, 3);
		greenButton.setOnAction(e -> {
			Color previousGreen = randomGreen;
			randomGreen = new Color(
				    Math.random() * 0.3,         
				    0.5 + Math.random() * 0.5,    
				    Math.random() * 0.3,          
				    1.0                         
				);
		    grid.setBackground(new Background(new BackgroundFill(randomGreen, null,null)));
		    greenLabel.setText(String.format("Previous Green : %.2f, %.2f, %.2f", previousGreen.getRed(),previousGreen.getGreen(), previousGreen.getBlue()));
		});
		
		//EXIT button
		Button exitButton = new Button("EXIT");
		exitButton.setOnAction(e -> window.close());
		GridPane.setConstraints(exitButton,0,4);
		grid.getChildren().addAll(widgetLabel, dateTimeButton, toFileButton, nameInput, fileLabel, greenButton, greenLabel, exitButton);

		Scene scene = new Scene(grid, 500, 500);
		window.setScene(scene);
		window.show();
		
		
	}

}