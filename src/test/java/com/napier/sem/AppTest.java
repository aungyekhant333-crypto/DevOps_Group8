
package com.napier.sem;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.assertFalse;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the interactive application menus.
 */
class AppTest {


    private String runApp(String input) throws Exception {
        return runApp(input, new String[0]);
    }

    private String runApp(String input, String[] args) throws Exception {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        PrintStream originalErr = System.err;

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream errors = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)));

            System.setOut(new PrintStream(output));
            System.setErr(new PrintStream(errors));

            App.main(args);

            return output.toString(StandardCharsets.UTF_8)
                    + errors.toString(StandardCharsets.UTF_8);

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
            System.setErr(originalErr);
        }
    }

    @Test
    void shouldDisplayMainMenuAndExit() throws Exception {
        String output = runApp("0\n");

        assertTrue(output.contains("DEVOPS GROUP 8: WORLD REPORTS"));
        assertTrue(output.contains("Countries Reports"));
        assertTrue(output.contains("City Reports"));
        assertTrue(output.contains("Capital Reports"));
        assertTrue(output.contains("Population Reports"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldHandleInvalidMainMenuChoice() throws Exception {
        String output = runApp("9\n\n0\n");

        assertTrue(output.contains("Invalid choice. Select 0–5."));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldOpenAndReturnFromCountriesMenu() throws Exception {
        String output = runApp("1\n0\n\n0\n");

        assertTrue(output.contains("--- Countries Reports ---"));
        assertTrue(output.contains("Language speakers"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldOpenAndReturnFromCityMenu() throws Exception {
        String output = runApp("2\n0\n\n0\n");

        assertTrue(output.contains("--- City Reports (Rosy) ---"));
        assertTrue(output.contains("All cities worldwide"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldOpenAndReturnFromCapitalMenu() throws Exception {
        String output = runApp("3\n0\n\n0\n");

        assertTrue(output.contains("--- Capital Reports (Oscar) ---"));
        assertTrue(output.contains("Top N capital cities worldwide"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldOpenAndReturnFromPopulationMenu() throws Exception {
        String output = runApp("4\n0\n\n0\n");

        assertTrue(output.contains("--- Population Reports (Khine) ---"));
        assertTrue(output.contains("World population"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldOpenAndReturnFromTopCitiesMenu() throws Exception {
        String output = runApp("5\n0\n\n0\n");

        assertTrue(output.contains("--- Cities Reports (Yoon) ---"));
        assertTrue(output.contains("Top N cities worldwide"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void shouldHandleInvalidCountriesReportChoice() throws Exception {
        String output = runApp("1\n99\n\n0\n\n0\n");

        assertTrue(output.contains("Invalid report choice."));
        assertTrue(output.contains("Goodbye!"));
    }


    @Test
    void shouldExecuteAll32ReportsInBatchMode() throws Exception {
        String output = runApp("", new String[]{"--batch"});

        for (int i = 1; i <= 32; i++) {
            assertTrue(
                    output.contains("Report " + i + ":"),
                    "Batch output should contain Report " + i
            );
        }

        assertTrue(output.contains("AUTOMATED REPORT EXECUTION"));
        assertTrue(output.contains("AUTOMATED REPORT EXECUTION FINISHED"));
    }


    @Test
    void shouldExecuteAllCountriesMenuReports() throws Exception {
        String input = String.join("\n",
                "1",
                "1", "",
                "2", "Asia", "",
                "3", "Southeast Asia", "",
                "4", "",
                "5", "10", "",
                "6", "Asia", "10", "",
                "7", "Southeast Asia", "10", "",
                "8", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("--- Countries Reports ---"));
        assertTrue(output.contains("Language speakers"));
        assertTrue(output.contains("Goodbye!"));
        assertFalse(output.contains("The report could not be completed."));
    }

    @Test
    void shouldExecuteAllCityMenuReports() throws Exception {
        String input = String.join("\n",
                "2",
                "9", "",
                "10", "Asia", "",
                "11", "Southeast Asia", "",
                "12", "Myanmar", "",
                "13", "Rangoon [Yangon]", "",
                "14", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("--- City Reports (Rosy) ---"));
        assertTrue(output.contains("Goodbye!"));
        assertFalse(output.contains("The report could not be completed."));
    }

    @Test
    void shouldExecuteAllCapitalMenuReports() throws Exception {
        String input = String.join("\n",
                "3",
                "15", "",
                "16", "Asia", "",
                "17", "Southeast Asia", "",
                "18", "10", "",
                "19", "Asia", "10", "",
                "20", "Southeast Asia", "10", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("--- Capital Reports (Oscar) ---"));
        assertTrue(output.contains("Goodbye!"));
        assertFalse(output.contains("The report could not be completed."));
    }

    @Test
    void shouldExecuteAllPopulationMenuReports() throws Exception {
        String input = String.join("\n",
                "4",
                "21", "",
                "22", "Asia", "",
                "23", "Southeast Asia", "",
                "24", "Myanmar", "",
                "25", "Rangoon [Yangon]", "",
                "26", "Rangoon (Yangon)", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("--- Population Reports (Khine) ---"));
        assertTrue(output.contains("Goodbye!"));
        assertFalse(output.contains("The report could not be completed."));
    }

    @Test
    void shouldExecuteAllTopCitiesMenuReports() throws Exception {
        String input = String.join("\n",
                "5",
                "27", "10", "",
                "28", "Asia", "10", "",
                "29", "Southeast Asia", "10", "",
                "30", "Myanmar", "10", "",
                "31", "Rangoon [Yangon]", "10", "",
                "32", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("--- Cities Reports (Yoon) ---"));
        assertTrue(output.contains("Goodbye!"));
        assertFalse(output.contains("The report could not be completed."));
    }


    @Test
    void shouldRejectInvalidAndNonPositiveNumbers() throws Exception {
        String input = String.join("\n",
                "1",
                "5", "abc", "",
                "5", "", "",
                "5", "0", "",
                "5", "-5", "",
                "0", "",
                "0"
        ) + "\n";

        String output = runApp(input);

        assertTrue(output.contains("Invalid input. Enter a whole number."));
        assertTrue(output.contains("Enter a whole number greater than zero."));
        assertTrue(output.contains("Goodbye!"));
    }
}
