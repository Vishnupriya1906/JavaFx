package report;

import java.io.File;
import java.io.FileOutputStream;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import report.service.ReportService;

public class MainApp extends Application {

	@Override
	public void start(Stage stage) throws Exception {

		Button btn = new Button("Generate");
		btn.setOnAction(e -> generateMethod(stage));

		StackPane pane = new StackPane(btn); // layout

		Scene scene = new Scene(pane, 300, 200); // container

		stage.setTitle("Generator App");
		stage.setScene(scene);
		stage.show();
	}

	private void generateMethod(Stage stage) {
		System.out.println("Button Clicked");
		try {
			ReportService service = new ReportService();

			byte[] report = service.generateWordReport();
			
			FileChooser fileChooser = new FileChooser();
			fileChooser.setInitialFileName("Report.docx");
			File file = fileChooser.showSaveDialog(stage);
			
			if(file!=null) {
				FileOutputStream fos = new FileOutputStream(file);
				fos.write(report);
				fos.close();
			}
			 System.out.println("Report Generated Successfully");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
