# Class Diagram (Mermaid Source)

You can use this source to recreate the diagram in **Astah** or any Mermaid-compatible viewer.

```mermaid
classDiagram
    class DateDisplay {
        +main(args: String[])
        +start(primaryStage: Stage)
    }

    class DateModel {
        -baseDate: ObjectProperty<LocalDate>
        -formatPattern: StringProperty
        -resultDate: ObjectProperty<LocalDate>
        +baseDateProperty() ObjectProperty
        +formatPatternProperty() StringProperty
        +resultDateProperty() ObjectProperty
        +calculateResultDate(x: long, direction: String, unit: String)
    }

    class DateController {
        -model: DateModel
        -baseDateDisplay: Label
        -baseDatePicker: DatePicker
        -formatComboBox: ComboBox
        -xTextField: TextField
        -applyButton: Button
        -resultLabel: Label
        +initialize()
        +handleApply()
    }

    DateDisplay ..> DateController : loads via FXML
    DateController --> DateModel : manages
    DateController ..> DateView_FXML : controls
    
    note for DateController "Uses JavaFX Bindings\nto link Model to UI"
```

## Recommended Screenshots
To fulfill the requirement, please capture the following states of the application:
1.  **Initial State:** App starts with the current date displayed.
2.  **Date Selection:** Choosing a date in the `DatePicker` and seeing the `Selected Date` label update.
3.  **Format Change:** Changing the format in the `ComboBox` and seeing both date labels change format instantly.
4.  **Calculation:** Entering `15`, selecting `Days` and `After`, then clicking `Apply` to see the `Result Date`.
5.  **Validation:** Entering a negative number or leaving the field empty to show the `Apply` button being disabled and the red error message.
