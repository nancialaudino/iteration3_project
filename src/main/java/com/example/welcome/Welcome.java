package com.example.welcome;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class Welcome {

    // Dependência injetável para testes
    private final LocalDateTimeProvider dateTimeProvider;

    // Construtor padrão para uso "normal"
    public Welcome() {
        this.dateTimeProvider = LocalDateTime::now;
    }

    // Construtor para injeção de dependência nos testes
    public Welcome(LocalDateTimeProvider dateTimeProvider) {
        this.dateTimeProvider = dateTimeProvider;
    }

    public String getMessage() {
        LocalDateTime now = dateTimeProvider.getNow();
        DayOfWeek day = now.getDayOfWeek();
        int hour = now.getHour();

        // Condições do exercício
        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            return "Bon week-end";
        }

        if (day == DayOfWeek.FRIDAY && hour >= 18 || day == DayOfWeek.MONDAY && hour < 9) {
            return "Bon week-end";
        }

        if (hour >= 9 && hour < 13) {
            return "Bonjour";
        } else if (hour >= 13 && hour < 18) {
            return "Bon après-midi";
        } else {
            return "Bonsoir";
        }
    }

    // Interface para injeção de dependência
    public interface LocalDateTimeProvider {
        LocalDateTime getNow();
    }
}