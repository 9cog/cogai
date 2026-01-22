package f2;

import java.util.Map;
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private final l f8795a;

    /* renamed from: b  reason: collision with root package name */
    private final long f8796b;

    /* renamed from: c  reason: collision with root package name */
    private final long f8797c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f8798d;

    private t(l lVar, long j10, long j11, boolean z9) {
        this.f8795a = lVar;
        this.f8796b = j10;
        this.f8797c = j11;
        this.f8798d = z9;
    }

    public static t e(Map<String, Object> map) {
        if (map == null) {
            return new t(l.best, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        l lVar = l.best;
        if (num != null) {
            int intValue = num.intValue();
            if (intValue == 0) {
                lVar = l.lowest;
            } else if (intValue == 1) {
                lVar = l.low;
            } else if (intValue == 2) {
                lVar = l.medium;
            } else if (intValue == 3) {
                lVar = l.high;
            } else if (intValue == 5) {
                lVar = l.bestForNavigation;
            }
        }
        return new t(lVar, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : 5000L, bool != null && bool.booleanValue());
    }

    public l a() {
        return this.f8795a;
    }

    public long b() {
        return this.f8796b;
    }

    public long c() {
        return this.f8797c;
    }

    public boolean d() {
        return this.f8798d;
    }
}
