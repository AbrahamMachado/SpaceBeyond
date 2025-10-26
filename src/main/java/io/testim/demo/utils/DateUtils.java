package io.testim.demo.utils;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class DateUtils {

    public static Map<String, String> optenerLaFechaPorPartes(String fecha) {

        LocalDate date = LocalDate.parse(fecha);

        Map<String, String> dateParts = new HashMap<>();
        dateParts.put("day", String.valueOf(date.getDayOfMonth()));
        dateParts.put("month", date.getMonth()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        dateParts.put("year", String.valueOf(date.getYear()));

        return dateParts;
    }

    public static boolean validarFechaSuperiorAlDiaActual(String fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate inputDate = LocalDate.parse(fecha, formatter);
        LocalDate today = LocalDate.now();

        return inputDate.isAfter(today) || inputDate.isEqual(today);
    }

    public static String compararMesConActual(String fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fechaIngresada = LocalDate.parse(fecha, formatter);
        LocalDate fechaActual = LocalDate.now();

        int mesIngresado = fechaIngresada.getMonthValue();
        int mesActual = fechaActual.getMonthValue();

        if (mesIngresado > mesActual) {
            return "mayor";
        } else if (mesIngresado < mesActual) {
            return "menor";
        } else {
            return "igual";
        }
    }

    public static String formatearRangoFechas(String fechaInicio, String fechaFin) {
        DateTimeFormatter formatoEntrada = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate inicio = LocalDate.parse(fechaInicio, formatoEntrada);
        LocalDate fin = LocalDate.parse(fechaFin, formatoEntrada);

        DateTimeFormatter mesFormatter = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH);

        String mesInicio = inicio.format(mesFormatter);
        String mesFin = fin.format(mesFormatter);

        int diaInicio = inicio.getDayOfMonth();
        int diaFin = fin.getDayOfMonth();

        if (inicio.getMonth() == fin.getMonth()) {
            return String.format("%s %d – %d", mesInicio, diaInicio, diaFin);
        } else {
            return String.format("%s %d – %s %d", mesInicio, diaInicio, mesFin, diaFin);
        }
    }

    public static String calcularPrecioTotal(int cantidadPasajeros, String precioDestino) {
        double precioUnitario = Double.parseDouble(precioDestino.replace("$", ""));
        double total = precioUnitario * cantidadPasajeros;

        NumberFormat formato = NumberFormat.getCurrencyInstance(Locale.US);

        return formato.format(total);
    }

}
