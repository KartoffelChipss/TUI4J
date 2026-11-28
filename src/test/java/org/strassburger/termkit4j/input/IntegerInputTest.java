package org.strassburger.termkit4j.input;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.strassburger.termkit4j.input.exceptions.InputValidationException;
import org.strassburger.termkit4j.input.validationrules.NumberValidationRules;
import org.strassburger.termkit4j.console.Console;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class IntegerInputTest {

    private IntegerInput input;
    private Console console;

    @BeforeEach
    void setUp() {
        console = mock(Console.class);
        input = new IntegerInput();
    }

    @Test
    void testValidInput() {
        when(console.readLine()).thenReturn("100");

        input.prompt("What is your age?");

        int result = input.read(console);

        assertEquals(100, result);
        verify(console, times(1)).readLine();
    }

    @Test
    void testInvalidInput() {
        when(console.readLine()).thenReturn("abc");

        input.retryOnInvalid(false);
        input.prompt("What is your age?");

        assertThrows(InputValidationException.class, () -> input.read(console));
        verify(console, times(1)).readLine();
    }

    @Test
    void testRetryOnInvalid() {
        when(console.readLine()).thenReturn("abc").thenReturn("100");

        input.retryOnInvalid(true);
        input.prompt("What is your age?");

        int result = input.read(console);

        assertEquals(100, result);
        verify(console, times(2)).readLine();
    }

    @Test
    void testValidationRules() {
        when(console.readLine()).thenReturn("0").thenReturn("100");

        input.prompt("What is your age?");
        input.validationRule(NumberValidationRules.greaterThan(0));

        int result = input.read(console);

        assertEquals(100, result);
        verify(console, times(2)).readLine();
    }

    @Test
    void testDefaultValueOnEmptyInput() throws InputValidationException {
        when(console.readLine()).thenReturn("");

        input.defaultValue(42);

        assertEquals(42, input.read(console));
        verify(console, times(1)).readLine();
    }
}
