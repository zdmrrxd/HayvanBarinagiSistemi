package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    // Static alan
    public static final String DATE_PATTERN = "dd/MM/yyyy";

    public static String getCurrentDateFormatted() {
        LocalDate now = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
        return now.format(formatter);
    }
    }