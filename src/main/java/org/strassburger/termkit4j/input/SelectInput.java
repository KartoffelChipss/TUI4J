package org.strassburger.termkit4j.input;

import org.strassburger.termkit4j.console.Console;
import org.strassburger.termkit4j.formatting.StyledText;
import org.strassburger.termkit4j.formatting.ansi.AnsiColor;
import org.strassburger.termkit4j.input.exceptions.InputValidationException;

import java.util.ArrayList;
import java.util.List;

/**
 * @param <T> The type of the value that will be returned when the user selects an option
 */
public class SelectInput<T> extends Input<T, SelectInput<T>> {

    /**
     * Create a new SelectInput with the given prompt
     * @param prompt the prompt to display
     * @param <T> the type of the option values
     * @return the new SelectInput
     */
    public static <T> SelectInput<T> withPrompt(String prompt) {
        return new SelectInput<T>().prompt(prompt);
    }

    /**
     * Create a new SelectInput with the given prompt
     * @param prompt the prompt to display
     * @param <T> the type of the option values
     * @return the new SelectInput
     */
    public static <T> SelectInput<T> withPrompt(StyledText prompt) {
        return new SelectInput<T>().prompt(prompt);
    }

    private final List<Option<T>> options;
    private StyledText optionsStyle = StyledText.text(" %num%. ").fg(AnsiColor.BRIGHT_WHITE).append(StyledText.text("%label%"));

    public SelectInput() {
        options = new ArrayList<>();
    }

    public SelectInput(List<Option<T>> options) {
        this.options = options;
    }

    @Override
    protected void printPrompt(Console console) {
        if (prompt() != null) console.println(prompt());
        for (int i = 0; i < options.size(); i++) {
            StyledText message = optionsStyle
                    .replace("%num%", String.valueOf(i + 1))
                    .replace("%label%", options.get(i).label());
            console.println(message);
        }
        console.print(cursor());
    }

    @Override
    protected T parse(String input) throws InputValidationException {
        input = input.trim();
        if (input.contains(".")) {
            input = input.substring(0, input.indexOf("."));
        }

        try {
            int selectedIndex = Integer.parseInt(input) - 1;
            if (selectedIndex >= 0 && selectedIndex < options.size()) {
                return options.get(selectedIndex).value();
            }
        } catch (NumberFormatException ignored) {
            // handled below
        }
        throw invalidInput();
    }

    /**
     * Adds an option to the select input
     * @param label The label that will be displayed to the user
     * @param value The value that will be returned when the user selects this option
     * @return The select input object
     */
    public SelectInput<T> option(String label, T value) {
        this.options.add(new Option<>(label, value));
        return this;
    }

    /**
     * Adds multiple options to the select input
     * @param options The options to add
     * @return The select input object
     */
    public SelectInput<T> options(List<Option<T>> options) {
        this.options.addAll(options);
        return this;
    }

    /**
     * Sets the style of the options
     * @param optionsStyle The style of the options (%num% will be replaced with the number of the option, %label% will be replaced with the label of the option)
     * @return The select input object
     */
    public SelectInput<T> optionsStyle(StyledText optionsStyle) {
        this.optionsStyle = optionsStyle;
        return this;
    }

    /**
     * Sets the style of the options
     * @param optionsStyle The style of the options (%num% will be replaced with the number of the option, %label% will be replaced with the label of the option)
     * @return The select input object
     */
    public SelectInput<T> optionsStyle(String optionsStyle) {
        this.optionsStyle = StyledText.text(optionsStyle);
        return this;
    }

    public List<Option<T>> options() {
        return options;
    }

    public StyledText optionsStyle() {
        return optionsStyle;
    }

    /**
     * Represents a select option that can be selected by the user
     */
    public static class Option<T> {
        private final String label;
        private final T value;

        /**
         * Creates a new select option
         * @param label The label that will be displayed to the user
         * @param value The value that will be returned when the user selects this option
         */
        public Option(String label, T value) {
            this.label = label;
            this.value = value;
        }

        public String label() {
            return label;
        }

        public T value() {
            return value;
        }
    }
}