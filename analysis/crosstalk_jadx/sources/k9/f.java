package k9;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
/* loaded from: classes.dex */
public final class f {
    public static Calendar a(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.set(14, 0);
        return calendar2;
    }

    public static Calendar b(Calendar calendar, String str, TimeZone timeZone) {
        if (calendar != null && timeZone != null && !o.c().e(str).booleanValue() && c9.a.w(str)) {
            try {
                c9.a aVar = new c9.a(str);
                aVar.y(timeZone);
                Date n10 = aVar.n(calendar.getTime());
                Calendar a10 = a(calendar);
                if (n10 == null || n10.compareTo(a10.getTime()) < 0) {
                    return null;
                }
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeZone(timeZone);
                calendar2.setTime(n10);
                return calendar2;
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }
}
