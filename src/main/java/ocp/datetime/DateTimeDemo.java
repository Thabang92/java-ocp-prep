package ocp.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/** Topic: java.time (immutable), Period vs Duration, daylight saving, formatting. */
public class DateTimeDemo {
    public static void main(String[] args) {
        LocalDate d = LocalDate.of(2026, 1, 31);
        d.plusDays(1);                                  // result ignored: d is immutable
        System.out.println(d);                          // 2026-01-31
        System.out.println(d.plusMonths(1));            // 2026-02-28 (clamped to month end)

        System.out.println(Period.between(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 3, 15))); // P2M14D
        System.out.println(Duration.ofMinutes(90));     // PT1H30M
        System.out.println(ChronoUnit.DAYS.between(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 3, 1))); // 59

        // Daylight saving: US clocks jump forward on 8 March 2026
        ZonedDateTime z = ZonedDateTime.of(2026, 3, 8, 1, 30, 0, 0, ZoneId.of("America/New_York"));
        System.out.println(z.plusHours(1));             // 03:30 (a real hour passed)
        System.out.println(z.plusDays(1));              // next day 01:30 (same wall-clock time)

        System.out.println(LocalDate.of(2026, 1, 31).format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH))); // 31 Jan 2026
        System.out.println(LocalDate.parse("2026-12-25").getDayOfWeek());   // FRIDAY
        System.out.println(Instant.EPOCH);              // 1970-01-01T00:00:00Z
        System.out.println(LocalTime.of(23, 30).plusHours(2));              // 01:30 (wraps, date not tracked)
        System.out.println(Year.isLeap(2028));          // true
        try { LocalDate.of(2026, 2, 30); } catch (DateTimeException e) { System.out.println("invalid date"); }
    }
}
