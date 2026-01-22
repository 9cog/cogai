package g9;

import android.content.Context;
import java.util.Calendar;
import java.util.Map;
/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: o  reason: collision with root package name */
    public Integer f9033o;

    /* renamed from: p  reason: collision with root package name */
    public Integer f9034p;

    /* renamed from: q  reason: collision with root package name */
    public Integer f9035q;

    /* renamed from: r  reason: collision with root package name */
    public Integer f9036r;

    /* renamed from: s  reason: collision with root package name */
    public Integer f9037s;

    /* renamed from: t  reason: collision with root package name */
    public Integer f9038t;

    /* renamed from: u  reason: collision with root package name */
    public Integer f9039u;

    /* renamed from: v  reason: collision with root package name */
    public Integer f9040v;

    /* renamed from: w  reason: collision with root package name */
    public Integer f9041w;

    /* renamed from: x  reason: collision with root package name */
    public Integer f9042x;

    /* renamed from: y  reason: collision with root package name */
    public Integer f9043y;

    static Integer Y(Integer num) {
        if (num == null) {
            return null;
        }
        if (num.intValue() > 0 && num.intValue() <= 7) {
            if (num.intValue() == 7) {
                return 1;
            }
            return Integer.valueOf(num.intValue() + 1);
        }
        return num;
    }

    static Integer Z(Integer num) {
        if (num == null) {
            return null;
        }
        if (num.intValue() > 0 && num.intValue() <= 7) {
            if (num.intValue() == 1) {
                return 7;
            }
            return Integer.valueOf(num.intValue() - 1);
        }
        return num;
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.m, g9.a
    public Map<String, Object> P() {
        Map<String, Object> P = super.P();
        G("era", P, this.f9033o);
        G("year", P, this.f9034p);
        G("month", P, this.f9035q);
        G("day", P, this.f9036r);
        G("hour", P, this.f9037s);
        G("minute", P, this.f9038t);
        G("second", P, this.f9039u);
        G("millisecond", P, this.f9040v);
        G("weekOfMonth", P, this.f9042x);
        G("weekOfYear", P, this.f9043y);
        G("weekday", P, Z(this.f9041w));
        return P;
    }

    @Override // g9.a
    public void Q(Context context) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11 = this.f9033o;
        if (num11 == null && this.f9034p == null && this.f9035q == null && this.f9036r == null && this.f9037s == null && this.f9038t == null && this.f9039u == null && this.f9040v == null && this.f9041w == null && this.f9042x == null && this.f9043y == null) {
            throw b9.b.e().c("NotificationCalendarModel", "INVALID_ARGUMENTS", "At least one time condition is required", "arguments.invalid.notificationCalendar");
        }
        if ((num11 != null && !k9.i.d(num11, 0, Integer.MAX_VALUE).booleanValue()) || (((num = this.f9034p) != null && !k9.i.d(num, 0, Integer.MAX_VALUE).booleanValue()) || (((num2 = this.f9035q) != null && !k9.i.d(num2, 1, 12).booleanValue()) || (((num3 = this.f9036r) != null && !k9.i.d(num3, 1, 31).booleanValue()) || (((num4 = this.f9037s) != null && !k9.i.d(num4, 0, 23).booleanValue()) || (((num5 = this.f9038t) != null && !k9.i.d(num5, 0, 59).booleanValue()) || (((num6 = this.f9039u) != null && !k9.i.d(num6, 0, 59).booleanValue()) || (((num7 = this.f9040v) != null && !k9.i.d(num7, 0, 999).booleanValue()) || (((num8 = this.f9041w) != null && !k9.i.d(num8, 1, 7).booleanValue()) || (((num9 = this.f9042x) != null && !k9.i.d(num9, 1, 6).booleanValue()) || ((num10 = this.f9043y) != null && !k9.i.d(num10, 1, 53).booleanValue()))))))))))) {
            throw b9.b.e().c("NotificationCalendarModel", "INVALID_ARGUMENTS", "The time conditions are invalid", "arguments.invalid.notificationCalendar");
        }
    }

    @Override // g9.m
    public Calendar S(Calendar calendar) {
        String num;
        if (this.f9109i != null) {
            StringBuilder sb = new StringBuilder();
            Integer num2 = this.f9039u;
            sb.append(num2 == null ? "*" : num2.toString());
            sb.append(" ");
            Integer num3 = this.f9038t;
            sb.append(num3 == null ? "*" : num3.toString());
            sb.append(" ");
            Integer num4 = this.f9037s;
            sb.append(num4 == null ? "*" : num4.toString());
            sb.append(" ");
            if (this.f9041w != null) {
                num = "?";
            } else {
                Integer num5 = this.f9036r;
                num = num5 == null ? "*" : num5.toString();
            }
            sb.append(num);
            sb.append(" ");
            Integer num6 = this.f9035q;
            sb.append(num6 == null ? "*" : num6.toString());
            sb.append(" ");
            Integer num7 = this.f9041w;
            sb.append(num7 != null ? num7.toString() : "?");
            sb.append(" ");
            Integer num8 = this.f9034p;
            sb.append(num8 != null ? num8.toString() : "*");
            return k9.f.b(calendar, sb.toString(), this.f9109i);
        }
        throw b9.b.e().c("NotificationCalendarModel", "INVALID_ARGUMENTS", "Invalid time zone", "arguments.invalid.notificationCalendar.timeZone");
    }

    @Override // g9.a
    /* renamed from: W */
    public d c(String str) {
        return (d) super.M(str);
    }

    @Override // g9.a
    /* renamed from: X */
    public d d(Map<String, Object> map) {
        super.R(map);
        this.f9033o = h(map, "era", Integer.class, null);
        this.f9034p = h(map, "year", Integer.class, null);
        this.f9035q = h(map, "month", Integer.class, null);
        this.f9036r = h(map, "day", Integer.class, null);
        this.f9037s = h(map, "hour", Integer.class, null);
        this.f9038t = h(map, "minute", Integer.class, null);
        this.f9039u = h(map, "second", Integer.class, null);
        this.f9040v = h(map, "millisecond", Integer.class, null);
        this.f9041w = h(map, "weekday", Integer.class, null);
        this.f9042x = h(map, "weekOfMonth", Integer.class, null);
        this.f9043y = h(map, "weekOfYear", Integer.class, null);
        this.f9041w = Y(this.f9041w);
        return this;
    }
}
