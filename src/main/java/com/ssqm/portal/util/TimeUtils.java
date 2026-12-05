package com.ssqm.portal.util;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

public final class TimeUtils {

    private static final ZoneOffset FUSO_UTC_MENOS_3 = ZoneOffset.ofHours(-3);
    private static final Clock CLOCK = Clock.system(FUSO_UTC_MENOS_3);

    private TimeUtils() {
    }

    public static Clock getClock() {
        return CLOCK;
    }

    public static LocalDate hoje() {
        return LocalDate.now(CLOCK);
    }

    public static LocalDateTime agora() {
        return LocalDateTime.now(CLOCK);
    }

    public static Instant instanteAtual() {
        return CLOCK.instant();
    }
}
