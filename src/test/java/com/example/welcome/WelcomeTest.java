package com.example.welcome;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.time.Month;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WelcomeTest {

    @Test
    public void testBonjour() {
        Welcome.LocalDateTimeProvider provider = () -> LocalDateTime.of(2026, Month.SEPTEMBER, 2, 10, 0); // Quarta 10h
        Welcome welcome = new Welcome(provider);
        assertEquals("Bonjour", welcome.getMessage());
    }

    @Test
    public void testBonApresMidi() {
        Welcome.LocalDateTimeProvider provider = () -> LocalDateTime.of(2026, Month.SEPTEMBER, 2, 14, 0); // Quarta 14h
        Welcome welcome = new Welcome(provider);
        assertEquals("Bon après-midi", welcome.getMessage());
    }

    @Test
    public void testBonsoir() {
        Welcome.LocalDateTimeProvider provider = () -> LocalDateTime.of(2026, Month.SEPTEMBER, 2, 20, 0); // Quarta 20h
        Welcome welcome = new Welcome(provider);
        assertEquals("Bonsoir", welcome.getMessage());
    }

    @Test
    public void testBonWeekEnd() {
        Welcome.LocalDateTimeProvider provider = () -> LocalDateTime.of(2026, Month.SEPTEMBER, 5, 19, 0); // Sábado 19h
        Welcome welcome = new Welcome(provider);
        assertEquals("Bon week-end", welcome.getMessage());
    }
}
