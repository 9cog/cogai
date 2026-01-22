package j$.time;
/* loaded from: classes2.dex */
public class TimeConversions {
    public static java.time.ZonedDateTime convert(ZonedDateTime zonedDateTime) {
        java.time.ZonedDateTime of;
        if (zonedDateTime == null) {
            return null;
        }
        int i0 = zonedDateTime.i0();
        int f0 = zonedDateTime.f0();
        int e0 = zonedDateTime.e0();
        int hour = zonedDateTime.getHour();
        int minute = zonedDateTime.getMinute();
        int h0 = zonedDateTime.h0();
        int g0 = zonedDateTime.g0();
        ZoneId y = zonedDateTime.y();
        of = java.time.ZonedDateTime.of(i0, f0, e0, hour, minute, h0, g0, y != null ? java.time.ZoneId.of(y.n()) : null);
        return of;
    }

    public static ZonedDateTime convert(java.time.ZonedDateTime zonedDateTime) {
        int year;
        int monthValue;
        int dayOfMonth;
        int hour;
        int minute;
        int second;
        int nano;
        java.time.ZoneId zone;
        String id;
        ZoneId of;
        if (zonedDateTime == null) {
            return null;
        }
        year = zonedDateTime.getYear();
        monthValue = zonedDateTime.getMonthValue();
        dayOfMonth = zonedDateTime.getDayOfMonth();
        hour = zonedDateTime.getHour();
        minute = zonedDateTime.getMinute();
        second = zonedDateTime.getSecond();
        nano = zonedDateTime.getNano();
        zone = zonedDateTime.getZone();
        if (zone == null) {
            of = null;
        } else {
            id = zone.getId();
            of = ZoneId.of(id);
        }
        return ZonedDateTime.k0(LocalDateTime.of(year, monthValue, dayOfMonth, hour, minute, second, nano), of, null);
    }
}
