package lotto;

import java.sql.SQLException;
import java.util.Hashtable;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LottoApp extends Application {
    private final Hashtable<Integer, String> runResults = new Hashtable<>();
    private final Label status = new Label("Ready for draw 1 of 5.");
    private final TextArea latest = output(2);
    private final TextArea history = output(6);
    private final Button generate = new Button("Generate Lotto Numbers");

    private static TextArea output(int rows) {
        TextArea area = new TextArea();
        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefRowCount(rows);
        return area;
    }

    @Override public void start(Stage stage) {
        TextField low = new TextField("1");
        TextField high = new TextField("42");
        TextField count = new TextField("6");
        GridPane inputs = new GridPane();
        inputs.setHgap(16);
        inputs.setVgap(8);
        inputs.addRow(0, new Label("Minimum Number"), low);
        inputs.addRow(1, new Label("Maximum Number"), high);
        inputs.addRow(2, new Label("Quantity of Balls"), count);
        generate.setDefaultButton(true);
        generate.setOnAction(event -> {
            try {
                startDraw(Draw.parse(low.getText(), high.getText(), count.getText()));
            } catch (IllegalArgumentException error) {
                status.setText(error.getMessage());
            }
        });
        status.setWrapText(true);
        VBox panel = new VBox(10, inputs, generate, new Label("Latest Result"), latest,
                new Label("Run History"), history, new Label("Status Message"), status);
        panel.setPadding(new Insets(20));
        VBox.setVgrow(history, Priority.ALWAYS);
        stage.setTitle("Lotto Number Generator");
        stage.setScene(new Scene(panel, 550, 520));
        stage.show();
    }

    private void startDraw(Draw draw) {
        generate.setDisable(true);
        status.setText("Generating and saving draw " + (runResults.size() + 1) + "...");
        Thread worker = new Thread(() -> {
            try {
                String numbers = draw.generate();
                LottoDatabase.save(draw, numbers);
                Platform.runLater(() -> saved(numbers));
            } catch (SQLException | RuntimeException error) {
                Platform.runLater(() -> {
                    status.setText("Draw failed. Check database access and try again. " + error.getMessage());
                    generate.setDisable(false);
                });
            }
        }, "lotto-draw");
        worker.start();
    }

    private void saved(String numbers) {
        int run = runResults.size() + 1;
        runResults.put(run, numbers);
        latest.setText(numbers);
        history.appendText("Run " + run + ": " + runResults.get(run) + System.lineSeparator());
        status.setText("Draw " + run + " saved to lotto_db." +
                (run == 5 ? " Five-run session limit reached." : ""));
        generate.setDisable(run == 5);
    }

    public static void main(String[] args) { launch(args); }
}
