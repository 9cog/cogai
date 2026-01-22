package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class B extends AbstractC0028a implements Serializable {
    public static final B d = new B();
    private static final long serialVersionUID = 1039765215346859963L;

    private B() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate D(int i, int i2) {
        return new D(LocalDate.ofYearDay(i + 1911, i2));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return new D(LocalDate.of(i + 1911, i2, i3));
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final ChronoLocalDate S(Map map, j$.time.format.F f) {
        return (D) super.S(map, f);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.r T(j$.time.temporal.a aVar) {
        int i = A.a[aVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return aVar.o();
                }
                j$.time.temporal.r o = j$.time.temporal.a.YEAR.o();
                return j$.time.temporal.r.j(o.e() - 1911, o.d() - 1911);
            }
            j$.time.temporal.r o2 = j$.time.temporal.a.YEAR.o();
            return j$.time.temporal.r.k(1L, o2.d() - 1911, (-o2.e()) + 1912);
        }
        j$.time.temporal.r o3 = j$.time.temporal.a.PROLEPTIC_MONTH.o();
        return j$.time.temporal.r.j(o3.e() - 22932, o3.d() - 22932);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0037j U(Instant instant, ZoneId zoneId) {
        return l.e0(this, instant, zoneId);
    }

    @Override // j$.time.chrono.m
    public final List W() {
        return j$.desugar.sun.nio.fs.g.b(E.values());
    }

    @Override // j$.time.chrono.m
    public final boolean Z(long j) {
        return t.d.Z(j + 1911);
    }

    @Override // j$.time.chrono.m
    public final n a0(int i) {
        if (i != 0) {
            if (i == 1) {
                return E.ROC;
            }
            throw new RuntimeException("Invalid era: " + i);
        }
        return E.BEFORE_ROC;
    }

    @Override // j$.time.chrono.m
    public final int h(n nVar, int i) {
        if (nVar instanceof E) {
            if (nVar != E.ROC) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate m(long j) {
        return new D(LocalDate.p0(j));
    }

    @Override // j$.time.chrono.m
    public final String n() {
        return "Minguo";
    }

    @Override // j$.time.chrono.AbstractC0028a
    public final ChronoLocalDate r() {
        return new D(LocalDate.f0(LocalDate.n0(j$.time.b.d())));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate s(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof D) {
            return (D) temporalAccessor;
        }
        return new D(LocalDate.f0(temporalAccessor));
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final String z() {
        return "roc";
    }
}
