package model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import java.time.LocalDate;

public class DateModel {
    private final ObjectProperty<LocalDate> baseDate = new SimpleObjectProperty<>(LocalDate.now());
    private final StringProperty formatPattern = new SimpleStringProperty("dd/MM/yyyy");
    private final ObjectProperty<LocalDate> resultDate = new SimpleObjectProperty<>();

    public ObjectProperty<LocalDate> baseDateProperty() {
        return baseDate;
    }

    public LocalDate getBaseDate() {
        return baseDate.get();
    }

    public void setBaseDate(LocalDate date) {
        this.baseDate.set(date);
    }

    public StringProperty formatPatternProperty() {
        return formatPattern;
    }

    public String getFormatPattern() {
        return formatPattern.get();
    }

    public void setFormatPattern(String pattern) {
        this.formatPattern.set(pattern);
    }

    public ObjectProperty<LocalDate> resultDateProperty() {
        return resultDate;
    }

    public LocalDate getResultDate() {
        return resultDate.get();
    }

    public void setResultDate(LocalDate date) {
        this.resultDate.set(date);
    }

    public void calculateResultDate(long x, String direction, String unit) {
        LocalDate start = getBaseDate();
        if (start == null) return;

        LocalDate result = start;
        long amount = direction.equals("Before") ? -x : x;

        switch (unit) {
            case "Days":
                result = start.plusDays(amount);
                break;
            case "Months":
                result = start.plusMonths(amount);
                break;
            case "Years":
                result = start.plusYears(amount);
                break;
        }
        setResultDate(result);
    }
}
