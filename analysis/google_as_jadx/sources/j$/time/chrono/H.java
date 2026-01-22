package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class H extends AbstractC0028a implements Serializable {
    public static final H d = new H();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap.put("en", new String[]{"BB", "BE"});
        hashMap.put("th", new String[]{"BB", "BE"});
        hashMap2.put("en", new String[]{"B.B.", "B.E."});
        hashMap2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        hashMap3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        hashMap3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private H() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate D(int i, int i2) {
        return new J(LocalDate.ofYearDay(i - 543, i2));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return new J(LocalDate.of(i - 543, i2, i3));
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final ChronoLocalDate S(Map map, j$.time.format.F f) {
        return (J) super.S(map, f);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.r T(j$.time.temporal.a aVar) {
        int i = G.a[aVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return aVar.o();
                }
                j$.time.temporal.r o = j$.time.temporal.a.YEAR.o();
                return j$.time.temporal.r.j(o.e() + 543, o.d() + 543);
            }
            j$.time.temporal.r o2 = j$.time.temporal.a.YEAR.o();
            return j$.time.temporal.r.k(1L, (-(o2.e() + 543)) + 1, o2.d() + 543);
        }
        j$.time.temporal.r o3 = j$.time.temporal.a.PROLEPTIC_MONTH.o();
        return j$.time.temporal.r.j(o3.e() + 6516, o3.d() + 6516);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0037j U(Instant instant, ZoneId zoneId) {
        return l.e0(this, instant, zoneId);
    }

    @Override // j$.time.chrono.m
    public final List W() {
        return j$.desugar.sun.nio.fs.g.b(K.values());
    }

    @Override // j$.time.chrono.m
    public final boolean Z(long j) {
        return t.d.Z(j - 543);
    }

    @Override // j$.time.chrono.m
    public final n a0(int i) {
        if (i != 0) {
            if (i == 1) {
                return K.BE;
            }
            throw new RuntimeException("Invalid era: " + i);
        }
        return K.BEFORE_BE;
    }

    @Override // j$.time.chrono.m
    public final int h(n nVar, int i) {
        if (nVar instanceof K) {
            if (nVar != K.BE) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate m(long j) {
        return new J(LocalDate.p0(j));
    }

    @Override // j$.time.chrono.m
    public final String n() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.AbstractC0028a
    public final ChronoLocalDate r() {
        return new J(LocalDate.f0(LocalDate.n0(j$.time.b.d())));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate s(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof J) {
            return (J) temporalAccessor;
        }
        return new J(LocalDate.f0(temporalAccessor));
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final String z() {
        return "buddhist";
    }
}
