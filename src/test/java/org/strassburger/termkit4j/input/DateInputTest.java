package org.strassburger.termkit4j.input;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.strassburger.termkit4j.formatting.StyledText;
import org.strassburger.termkit4j.formatting.ansi.AnsiColor;
import org.strassburger.termkit4j.input.exceptions.InputValidationException;
import org.strassburger.termkit4j.input.validationrules.ValidationRule;
import org.strassburger.termkit4j.console.Console;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class DateInputTest {

    private DateInput dateInput;
    private Console console;

    @BeforeEach
    void setUp() {
        console = mock(Console.class);
        dateInput = new DateInput();
    }

    @Test
    void testValidDateInput() throws InputValidationException {
        when(console.readLine()).thenReturn("2023-12-31");

        dateInput.prompt("Enter a date (yyyy-MM-dd):");

        LocalDate result = dateInput.read(console);

        assertNotNull(result);
        verify(console, times(1)).readLine();
        assertEquals("2023-12-31", result.toString());
    }

    @Test
    void testInvalidDateFormat() {
        when(console.readLine()).thenReturn("31-12-2023");

        dateInput.prompt("Enter a date (yyyy-MM-dd):");
        dateInput.retryOnInvalid(false);

        InputValidationException exception = assertThrows(InputValidationException.class, () -> dateInput.read(console));
        assertEquals("Invalid date format. Expected format: yyyy-MM-dd", exception.getMessage());
        verify(console, times(1)).readLine();
    }

    @Test
    void testDateInputWithRetryOnInvalid() throws InputValidationException {
        when(console.readLine()).thenReturn("31-12-2023", "2023-12-31");

        dateInput.prompt("Enter a date (yyyy-MM-dd):");
        dateInput.retryOnInvalid(true);

        LocalDate result = dateInput.read(console);

        assertNotNull(result);
        verify(console, times(2)).readLine();
    }

    @Test
    void testDateInputWithCustomFormat() throws InputValidationException {
        when(console.readLine()).thenReturn("31/12/2023");

        dateInput.prompt("Enter a date (dd/MM/yyyy):");
        dateInput.dateFormat("dd/MM/yyyy");

        LocalDate result = dateInput.read(console);

        assertNotNull(result);
        verify(console, times(1)).readLine();
    }

    @Test
    void testDateInputWithValidationRule() {
        when(console.readLine()).thenReturn("2023-01-01");

        dateInput.prompt("Enter a date (yyyy-MM-dd):");
        dateInput.retryOnInvalid(false);
        dateInput.validationRule(new ValidationRule<>() {
            @Override
            public boolean validate(LocalDate input) {
                // Example validation: date must be after 2023-06-01
                return input.isAfter(LocalDate.of(2023, 6, 1)); // 2023-06-01
            }

            @Override
            public StyledText errorMessage() {
                return StyledText.text("Date must be after 2023-06-01.").fg(AnsiColor.RED);
            }
        });

        InputValidationException exception = assertThrows(InputValidationException.class, () -> dateInput.read(console));
        assertEquals("Date must be after 2023-06-01.", exception.getMessage());
        verify(console, times(1)).readLine();
    }
}
