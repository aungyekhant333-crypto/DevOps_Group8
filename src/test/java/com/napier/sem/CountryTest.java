package com.napier.sem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the Country class.
 *
 * These tests verify that the Country object's getters return the correct
 * country code, name, continent, region, population and capital city name.
 */
class CountryTest {

    @Test
    void shouldReturnCountryCode() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals("MMR", country.getCode());
    }

    @Test
    void shouldReturnCountryName() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals("Myanmar", country.getName());
    }

    @Test
    void shouldReturnContinent() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals("Asia", country.getContinent());
    }

    @Test
    void shouldReturnRegion() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals("Southeast Asia", country.getRegion());
    }

    @Test
    void shouldReturnPopulation() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals(54500000, country.getPopulation());
    }

    @Test
    void shouldReturnCapitalName() {
        Country country = new Country(
                "MMR", "Myanmar", "Asia", "Southeast Asia",
                54500000, "Naypyidaw"
        );

        assertEquals("Naypyidaw", country.getCapital());
    }
}