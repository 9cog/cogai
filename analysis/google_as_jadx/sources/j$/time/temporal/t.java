package j$.time.temporal;

import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class t implements Serializable {
    private static final ConcurrentHashMap g = new ConcurrentHashMap(4, 0.75f, 2);
    public static final TemporalUnit h;
    private static final long serialVersionUID = -1177360819670808121L;
    private final j$.time.d a;
    private final int b;
    private final transient o c = s.e(this);
    private final transient o d = s.h(this);
    private final transient o e;
    private final transient o f;

    static {
        new t(j$.time.d.MONDAY, 4);
        g(j$.time.d.SUNDAY, 1);
        h = h.d;
    }

    private t(j$.time.d dVar, int i) {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
        this.e = s.i(this);
        this.f = s.g(this);
        Objects.requireNonNull(dVar, "firstDayOfWeek");
        if (i >= 1 && i <= 7) {
            this.a = dVar;
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("Minimal number of days is invalid");
    }

    public static t g(j$.time.d dVar, int i) {
        String str = dVar.toString() + i;
        ConcurrentHashMap concurrentHashMap = g;
        t tVar = (t) concurrentHashMap.get(str);
        if (tVar == null) {
            concurrentHashMap.putIfAbsent(str, new t(dVar, i));
            return (t) concurrentHashMap.get(str);
        }
        return tVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        if (this.a != null) {
            int i = this.b;
            if (i >= 1 && i <= 7) {
                return;
            }
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
        throw new InvalidObjectException("firstDayOfWeek is null");
    }

    private Object readResolve() {
        try {
            return g(this.a, this.b);
        } catch (IllegalArgumentException e) {
            String message = e.getMessage();
            throw new InvalidObjectException("Invalid serialized WeekFields: " + message);
        }
    }

    public final o d() {
        return this.c;
    }

    public final j$.time.d e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof t) && hashCode() == obj.hashCode()) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.b;
    }

    public final o h() {
        return this.f;
    }

    public final int hashCode() {
        return (this.a.ordinal() * 7) + this.b;
    }

    public final o i() {
        return this.d;
    }

    public final o j() {
        return this.e;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "WeekFields[" + valueOf + "," + this.b + "]";
    }
}
