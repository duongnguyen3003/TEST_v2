package controller;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.DateModel;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class DateController {
    @FXML private Label baseDateDisplay;
    @FXML private DatePicker baseDatePicker;
    @FXML private ComboBox<String> formatComboBox;
    @FXML private TextField xTextField;
    @FXML private ToggleGroup directionGroup;
    @FXML private RadioButton beforeRadio;
    @FXML private RadioButton afterRadio;
    @FXML private ComboBox<String> unitComboBox;
    @FXML private Button applyButton;
    @FXML private Label errorLabel;
    @FXML private Label resultLabel;

    private final DateModel model = new DateModel();
    private final Map<String, String> formatMap = new HashMap<>();

    @FXML
    public void initialize() {
        // Initialize Format Map
        formatMap.put("Vietnamese (dd/MM/yyyy)", "dd/MM/yyyy");
        formatMap.put("US (MM/dd/yyyy)", "MM/dd/yyyy");
        formatMap.put("European (dd.MM.yyyy)", "dd.MM.yyyy");
        formatMap.put("Vietnamese Text", "'Ngày' dd 'tháng' MM 'năm' yyyy");

        formatComboBox.setItems(FXCollections.observableArrayList(formatMap.keySet()));
        formatComboBox.setValue("Vietnamese (dd/MM/yyyy)");

        unitComboBox.setItems(FXCollections.observableArrayList("Days", "Months", "Years"));
        unitComboBox.setValue("Days");

        // Sync Model with UI
        baseDatePicker.valueProperty().bindBidirectional(model.baseDateProperty());
        
        formatComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                model.setFormatPattern(formatMap.get(newVal));
            }
        });

        // REactive binding for Base Date Display
        baseDateDisplay.textProperty().bind(Bindings.createStringBinding(() -> {
            if (model.getBaseDate() == null) {
                return "[No Date Selected]";
            }
            if (model.getFormatPattern() == null) {
                return "";
            }
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(model.getFormatPattern());
                return model.getBaseDate().format(formatter);
            } catch (Exception e) {
                return "Invalid Format";
            }
        }, model.baseDateProperty(), model.formatPatternProperty()));

        // Reactive binding for Result Date Display (shows nothing until calculated or also reactive?)
        // The requirement says "result date is the calculated date shown after the Apply button is clicked".
        resultLabel.textProperty().bind(Bindings.createStringBinding(() -> {
            if (model.getResultDate() == null) return "...";
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(model.getFormatPattern());
                return model.getResultDate().format(formatter);
            } catch (Exception e) {
                return "Invalid Format";
            }
        }, model.resultDateProperty(), model.formatPatternProperty()));

        // Validation logic for Apply button
        applyButton.disableProperty().bind(Bindings.createBooleanBinding(() -> {
            String text = xTextField.getText();
            if (text == null || text.trim().isEmpty()) return true;
            try {
                long val = Long.parseLong(text.trim());
                return val < 0; // Disable if negative
            } catch (NumberFormatException e) {
                return true; // Disable if not a number
            }
        }, xTextField.textProperty()));

        // Real-time error message
        errorLabel.textProperty().bind(Bindings.createStringBinding(() -> {
            String text = xTextField.getText();
            if (text == null || text.trim().isEmpty()) return "Input cannot be empty";
            try {
                long val = Long.parseLong(text.trim());
                if (val < 0) return "Input must be non-negative";
                return "";
            } catch (NumberFormatException e) {
                return "Invalid numeric input";
            }
        }, xTextField.textProperty()));
    }

    @FXML
    private void handleApply() {
        try {
            long x = Long.parseLong(xTextField.getText().trim());
            RadioButton selectedDirection = (RadioButton) directionGroup.getSelectedToggle();
            String direction = selectedDirection.getText();
            String unit = unitComboBox.getValue();

            model.calculateResultDate(x, direction, unit);
            errorLabel.setText(""); // Clear manual error if any
        } catch (NumberFormatException e) {
            errorLabel.setText("Invalid numeric input");
        } catch (Exception e) {
            errorLabel.setText("Error: " + e.getMessage());
        }
    }
}
