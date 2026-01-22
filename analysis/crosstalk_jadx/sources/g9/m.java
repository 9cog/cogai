package g9;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
/* loaded from: classes.dex */
public abstract class m extends a {

    /* renamed from: i  reason: collision with root package name */
    public TimeZone f9109i;

    /* renamed from: j  reason: collision with root package name */
    public Calendar f9110j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f9111k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f9112l;

    /* renamed from: m  reason: collision with root package name */
    public Boolean f9113m;

    /* renamed from: n  reason: collision with root package name */
    public Integer f9114n;

    public static m T(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        if (map.containsKey("crontabExpression") || map.containsKey("preciseSchedules") || map.containsKey("expirationDateTime")) {
            return new h().d(map);
        }
        if (map.containsKey("second") || map.containsKey("minute") || map.containsKey("hour") || map.containsKey("day") || map.containsKey("month") || map.containsKey("year") || map.containsKey("era") || map.containsKey("millisecond") || map.containsKey("weekday") || map.containsKey("weekOfMonth") || map.containsKey("weekOfYear")) {
            return new d().d(map);
        }
        if (map.containsKey("interval")) {
            return new i().d(map);
        }
        return null;
    }

    @Override // g9.a
    public Map<String, Object> P() {
        HashMap hashMap = new HashMap();
        K("timeZone", hashMap, this.f9109i);
        H("createdDate", hashMap, this.f9110j);
        G("repeats", hashMap, this.f9111k);
        G("allowWhileIdle", hashMap, this.f9112l);
        G("preciseAlarm", hashMap, this.f9113m);
        G("delayTolerance", hashMap, this.f9114n);
        return hashMap;
    }

    public m R(Map<String, Object> map) {
        this.f9109i = l(map, "timeZone", TimeZone.class, TimeZone.getDefault());
        this.f9110j = k(map, "createdDate", Calendar.class, null);
        Boolean bool = Boolean.FALSE;
        this.f9111k = e(map, "repeats", Boolean.class, bool);
        this.f9112l = e(map, "allowWhileIdle", Boolean.class, bool);
        this.f9113m = e(map, "preciseAlarm", Boolean.class, bool);
        this.f9114n = h(map, "delayTolerance", Integer.class, 0);
        return this;
    }

    public abstract Calendar S(Calendar calendar);

    public Boolean U() {
        k9.d g10 = k9.d.g();
        Boolean valueOf = Boolean.valueOf(k9.c.a().b(this.f9111k));
        this.f9111k = valueOf;
        return (this.f9110j != null || valueOf.booleanValue()) ? V(g10.e()) : Boolean.FALSE;
    }

    public Boolean V(Calendar calendar) {
        Calendar S = S(calendar);
        return Boolean.valueOf(S != null && (S.after(calendar) || S.equals(calendar)));
    }
}
