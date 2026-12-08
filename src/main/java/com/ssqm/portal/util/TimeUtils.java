package com.ssqm.portal.util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public final class TimeUtils {

    private static final ZoneOffset FUSO_UTC_MENOS_3 = ZoneOffset.ofHours(-3);
    private static final Clock CLOCK = Clock.system(FUSO_UTC_MENOS_3);

    private static final DateTimeFormatter FORMATO_DATA_BR = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_DATA_HORA_BR = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter FORMATO_HORA_CURTA = DateTimeFormatter.ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private TimeUtils() {}

    public static Clock getClock() {
        return CLOCK;
    }

    public static LocalDate hoje() {
        return LocalDate.now(CLOCK);
    }

    public static LocalDate hoje(Clock clock) {
        return LocalDate.now(clock);
    }

    public static LocalDateTime agora() {
        return LocalDateTime.now(CLOCK);
    }

    public static LocalDateTime agora(Clock clock) {
        return LocalDateTime.now(clock);
    }

    public static OffsetDateTime agoraComOffset() {
        return OffsetDateTime.now(CLOCK);
    }

    public static Instant instanteAtual() {
        return CLOCK.instant();
    }



    public static String formatarDataIso(LocalDate data) {
        return (data == null) ? "" : data.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static LocalDate parseDataIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return LocalDate.parse(texto.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
    }



    public static String formatarHoraIso(LocalTime hora) {
        return (hora == null) ? "" : hora.format(FORMATO_HORA_CURTA);
    }

    public static LocalTime parseHoraIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return LocalTime.parse(texto.trim(), DateTimeFormatter.ISO_LOCAL_TIME);
    }



    public static String formatarOffsetDateTimeIso(OffsetDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.withOffsetSameInstant(FUSO_UTC_MENOS_3).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    public static OffsetDateTime parseOffsetDateTimeIso(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return OffsetDateTime.parse(texto.trim(), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }



    public static String formatarDataBr(LocalDate data) {
        return (data == null) ? "" : data.format(FORMATO_DATA_BR);
    }

    public static LocalDate parseDataBr(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }

        return LocalDate.parse(texto.trim(), FORMATO_DATA_BR);
    }

    public static String formatarDataHoraBr(OffsetDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.withOffsetSameInstant(FUSO_UTC_MENOS_3).format(FORMATO_DATA_HORA_BR);
    }

    public static String formatarDataHoraBr(LocalDateTime dataHora) {
        return (dataHora == null) ? "" : dataHora.format(FORMATO_DATA_HORA_BR);
    }
}
