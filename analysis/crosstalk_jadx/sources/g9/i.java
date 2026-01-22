package g9;

import android.content.Context;
import java.util.Calendar;
import java.util.Map;
/* loaded from: classes.dex */
public class i extends m {

    /* renamed from: o  reason: collision with root package name */
    public Integer f9091o;

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.m, g9.a
    public Map<String, Object> P() {
        Map<String, Object> P = super.P();
        G("interval", P, this.f9091o);
        return P;
    }

    @Override // g9.a
    public void Q(Context context) {
        Integer num = this.f9091o;
        if (num == null || num.intValue() < 5) {
            throw b9.b.e().c("NotificationIntervalModel", "INVALID_ARGUMENTS", "Interval is required and must be greater than 5", "arguments.invalid.notificationInterval.interval");
        }
        if (this.f9111k.booleanValue() && this.f9091o.intValue() < 60) {
            throw b9.b.e().c("NotificationIntervalModel", "INVALID_ARGUMENTS", "time interval must be at least 60 if repeating", "arguments.invalid.notificationInterval.interval");
        }
    }

    @Override // g9.m
    public Calendar S(Calendar calendar) {
        Calendar calendar2;
        k9.d g10 = k9.d.g();
        k9.c a10 = k9.c.a();
        if (calendar == null) {
            calendar = g10.f(this.f9109i);
        }
        Calendar calendar3 = this.f9110j;
        if (calendar3 == null) {
            calendar3 = calendar;
        }
        if (a10.c(this.f9111k, Boolean.FALSE)) {
            Long valueOf = Long.valueOf((Math.abs(Long.valueOf(calendar.getTimeInMillis()).longValue() - Long.valueOf(calendar3.getTimeInMillis()).longValue()) / 1000) % this.f9091o.intValue());
            calendar2 = (Calendar) (calendar3.after(calendar) ? calendar3.clone() : calendar.clone());
            calendar2.add(13, this.f9091o.intValue() - valueOf.intValue());
        } else {
            calendar2 = (Calendar) calendar3.clone();
            calendar2.add(13, this.f9091o.intValue());
        }
        if (calendar2.after(calendar) || calendar2.equals(calendar)) {
            return calendar2;
        }
        return null;
    }

    @Override // g9.a
    /* renamed from: W */
    public i c(String str) {
        return (i) super.M(str);
    }

    @Override // g9.a
    /* renamed from: X */
    public i d(Map<String, Object> map) {
        super.R(map);
        this.f9091o = h(map, "interval", Integer.class, null);
        return this;
    }
}
