package org.strassburger.termkit4j.input;

import org.strassburger.termkit4j.input.exceptions.InputValidationException;
import org.strassburger.termkit4j.console.Console;
import org.strassburger.termkit4j.formatting.StyledText;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * A generic class for handling numeric user input with validation.
 *
 * @param <U> the type of number (Integer, Double, etc.)
 */
public class NumberInput<U extends Number> extends Input<U, NumberInput<U>> {

    /**
     * Create a new NumberInput with the given prompt
     * @param type the type of number to read (Integer, Double, etc.)
     * @param prompt the prompt to display
     * @param <U> the type of number
     * @return the new NumberInput
     */
    public static <U extends Number> NumberInput<U> withPrompt(Class<U> type, String prompt) {
        return new NumberInput<>(type).prompt(prompt);
    }

    /**
     * Create a new NumberInput with the given prompt
     * @param type the type of number to read (Integer, Double, etc.)
     * @param prompt the prompt to display
     * @param <U> the type of number
     * @return the new NumberInput
     */
    public static <U extends Number> NumberInput<U> withPrompt(Class<U> type, StyledText prompt) {
        return new NumberInput<>(type).prompt(prompt);
    }

    private static final Map<Class<? extends Number>, Function<String, ? extends Number>> PARSERS = new HashMap<>();
    private final Class<U> type;
    private boolean allowComma = true;
    private boolean inline = true;

    static {
        PARSERS.put(Double.class, Double::valueOf);
        PARSERS.put(Float.class, Float::valueOf);
        PARSERS.put(Integer.class, Integer::valueOf);
        PARSERS.put(Long.class, Long::valueOf);
        PARSERS.put(Short.class, Short::valueOf);
        PARSERS.put(Byte.class, Byte::valueOf);
    }

    /**
     * Create a new NumberInput object.
     * @param type The type of number to read (Integer, Double, etc.)
     *
     * <p>Example usage:</p>
     * <pre>
     * {@code
     * NumberInput<Integer> input = NumberInput.withPrompt(Integer.class, "Enter an integer:")
     *     .retryOnInvalid(true);
     *
     * int value = console.read(input);
     * System.out.println("You entered: " + value);
     * }
     * </pre>
     */
    public NumberInput(Class<U> type) {
        this.type = type;
    }

    @Override
    protected void printPrompt(Console console) {
        printPromptAndCursor(console, inline);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected U parse(String input) throws InputValidationException {
        Function<String, ? extends Number> parser = PARSERS.get(type());
        if (parser == null) {
            throw new UnsupportedOperationException("Unsupported number type: " + type().getName());
        }

        if (!allowComma) input = input.replace(",", "");
        try {
            return (U) parser.apply(input);
        } catch (NumberFormatException e) {
            throw invalidInput();
        }
    }

    /**
     * Set whether to allow commas as decimal separators.
     * @param allowComma Whether to allow commas as decimal separators.
     * @return The current NumberInput object.
     */
    public NumberInput<U> allowComma(boolean allowComma) {
        this.allowComma = allowComma;
        return this;
    }

    /**
     * Set whether to display the input prompt inline.
     * @param inline Whether to display the input prompt inline.
     * @return The current NumberInput object.
     */
    public NumberInput<U> inline(boolean inline) {
        this.inline = inline;
        return this;
    }

    public boolean allowComma() {
        return allowComma;
    }

    public boolean inline() {
        return inline;
    }

    public Class<U> type() {
        return type;
    }
}