package j$.time;

import j$.util.Objects;
/* loaded from: classes2.dex */
public abstract class b {
    public static b c(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId == ZoneOffset.UTC) {
            return a.b;
        }
        return new a(zoneId);
    }

    public static b d() {
        return new a(ZoneId.systemDefault());
    }

    public static b e() {
        return a.b;
    }

    public abstract ZoneId a();

    public abstract long b();
}
