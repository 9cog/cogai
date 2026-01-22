package g9;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class h extends m {

    /* renamed from: o  reason: collision with root package name */
    public Calendar f9087o;

    /* renamed from: p  reason: collision with root package name */
    public Calendar f9088p;

    /* renamed from: q  reason: collision with root package name */
    public String f9089q;

    /* renamed from: r  reason: collision with root package name */
    public List<Calendar> f9090r;

    private Calendar Y(Calendar calendar) {
        Calendar calendar2 = (Calendar) calendar.clone();
        calendar2.add(13, 1);
        calendar2.set(14, 0);
        Calendar calendar3 = null;
        for (Calendar calendar4 : this.f9090r) {
            Calendar calendar5 = this.f9087o;
            if (calendar5 == null || !calendar4.before(calendar5)) {
                if (!calendar4.before(calendar2) && (calendar3 == null || calendar4.before(calendar3))) {
                    calendar3 = calendar4;
                }
            }
        }
        return calendar3;
    }

    @Override // g9.a
    public String O() {
        return N();
    }

    @Override // g9.m, g9.a
    public Map<String, Object> P() {
        Map<String, Object> P = super.P();
        H("initialDateTime", P, this.f9087o);
        H("expirationDateTime", P, this.f9088p);
        G("crontabExpression", P, this.f9089q);
        I("preciseSchedules", P, this.f9090r);
        return P;
    }

    @Override // g9.a
    public void Q(Context context) {
        Calendar calendar;
        if (this.f9014f.e(this.f9089q).booleanValue() && k9.k.a(this.f9090r)) {
            throw b9.b.e().c("NotificationCrontabModel", "INVALID_ARGUMENTS", "At least one schedule parameter is required", "arguments.required");
        }
        try {
            Calendar calendar2 = this.f9087o;
            if (calendar2 != null && (calendar = this.f9088p) != null && (calendar2.equals(calendar) || this.f9087o.after(this.f9088p))) {
                throw b9.b.e().c("NotificationCrontabModel", "INVALID_ARGUMENTS", "Expiration date must be greater than initial date", "arguments.invalid.periodOrder");
            }
            String str = this.f9089q;
            if (str != null && !c9.a.w(str)) {
                throw b9.b.e().c("NotificationCrontabModel", "INVALID_ARGUMENTS", "Schedule cron expression is invalid", "arguments.invalid.crontabExpression");
            }
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception unused) {
            throw b9.b.e().c("NotificationCrontabModel", "INVALID_ARGUMENTS", "Schedule time is invalid", "arguments.invalid.scheduleTime");
        }
    }

    @Override // g9.m
    public Calendar S(Calendar calendar) {
        try {
            k9.d g10 = k9.d.g();
            if (calendar == null) {
                calendar = g10.f(this.f9109i);
            }
            Calendar calendar2 = this.f9088p;
            Calendar calendar3 = null;
            if ((calendar2 == null || !calendar.after(calendar2)) && !calendar.equals(this.f9088p)) {
                Calendar Y = !k9.k.a(this.f9090r) ? Y(calendar) : null;
                if (!this.f9014f.e(this.f9089q).booleanValue()) {
                    Calendar calendar4 = this.f9087o;
                    if (calendar4 != null) {
                        calendar = calendar4;
                    }
                    calendar3 = k9.f.b(calendar, this.f9089q, this.f9109i);
                }
                return Y == null ? calendar3 : calendar3 == null ? Y : Y.before(calendar3) ? Y : calendar3;
            }
            return null;
        } catch (b9.a e10) {
            throw e10;
        } catch (Exception unused) {
            throw b9.b.e().c("NotificationCrontabModel", "INVALID_ARGUMENTS", "Schedule time is invalid", "arguments.invalid.notificationCrontab");
        }
    }

    @Override // g9.a
    /* renamed from: W */
    public d c(String str) {
        return (d) super.M(str);
    }

    @Override // g9.a
    /* renamed from: X */
    public h d(Map<String, Object> map) {
        super.R(map);
        this.f9087o = k(map, "initialDateTime", Calendar.class, null);
        this.f9088p = k(map, "expirationDateTime", Calendar.class, null);
        this.f9089q = j(map, "crontabExpression", String.class, null);
        this.f9090r = C(map, "preciseSchedules", null);
        return this;
    }
}
