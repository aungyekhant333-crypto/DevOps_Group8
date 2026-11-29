package com.napier.sem;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for CityPopulationReport.
 *
 * These tests verify that the report displays the correct population details
 * for Rangoon (Yangon), including its country code and district. They also
 * check that an appropriate message is displayed when a requested city
 * cannot be found.
 */
class CityPopulationReportIntegrationTest {

    @Test
    void shouldDisplayCorrectRangoonCityPopulation() throws Exception {

        List<String> expectedRecords = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(
                     "SELECT Name, CountryCode, District, Population " +
                             "FROM city WHERE Name = 'Rangoon (Yangon)' " +
                             "ORDER BY Name, CountryCode")) {

            while (resultSet.next()) {
                expectedRecords.add(
                        "City: " + resultSet.getString("Name") + System.lineSeparator() +
                                "Country code: " + resultSet.getString("CountryCode") + System.lineSeparator() +
                                "District: " + resultSet.getString("District") + System.lineSeparator() +
                                String.format(
                                        "Population: %,d",
                                        resultSet.getLong("Population")
                                )
                );
            }
        }

        assertFalse(expectedRecords.isEmpty(),
                "Rangoon (Yangon) should exist in the city table");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream capturedOut =
                     new PrintStream(output, true, StandardCharsets.UTF_8)) {

            System.setOut(capturedOut);
            CityPopulationReport.showPopulation("Rangoon (Yangon)");

        } finally {
            System.setOut(originalOut);
        }

        String reportOutput = output.toString(StandardCharsets.UTF_8);

        assertTrue(reportOutput.contains("--- City Population Report ---"));

        for (String expectedRecord : expectedRecords) {
            assertTrue(
                    reportOutput.contains(expectedRecord),
                    "Report should contain the expected city record:\n" + expectedRecord
            );
        }
    }

    @Test
    void shouldDisplayMessageWhenCityDoesNotExist() {

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream capturedOut =
                     new PrintStream(output, true, StandardCharsets.UTF_8)) {

            System.setOut(capturedOut);
            CityPopulationReport.showPopulation("__NO_SUCH_CITY__");

        } finally {
            System.setOut(originalOut);
        }

        String reportOutput = output.toString(StandardCharsets.UTF_8);

        assertTrue(reportOutput.contains(
                "City not found: __NO_SUCH_CITY__"
        ));
        assertTrue(reportOutput.contains(
                "Please check the name and try again."
        ));
    }
}