package j$.time.chrono;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class w extends AbstractC0028a implements Serializable {
    public static final w d = new w();
    private static final long serialVersionUID = 459996390165777884L;

    private w() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate D(int i, int i2) {
        return new y(LocalDate.ofYearDay(i, i2));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return new y(LocalDate.of(i, i2, i3));
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final ChronoLocalDate S(Map map, j$.time.format.F f) {
        return (y) super.S(map, f);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.r T(j$.time.temporal.a aVar) {
        switch (v.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new RuntimeException("Unsupported field: ".concat(String.valueOf(aVar)));
            case Barcode.PRODUCT /* 5 */:
                return j$.time.temporal.r.k(1L, z.u(), 999999999 - z.m().n().getYear());
            case Barcode.SMS /* 6 */:
                return j$.time.temporal.r.k(1L, z.t(), j$.time.temporal.a.DAY_OF_YEAR.o().d());
            case Barcode.TEXT /* 7 */:
                return j$.time.temporal.r.j(y.d.getYear(), 999999999L);
            case 8:
                return j$.time.temporal.r.j(z.d.getValue(), z.m().getValue());
            default:
                return aVar.o();
        }
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0037j U(Instant instant, ZoneId zoneId) {
        return l.e0(this, instant, zoneId);
    }

    @Override // j$.time.chrono.m
    public final List W() {
        return j$.desugar.sun.nio.fs.g.b(z.x());
    }

    @Override // j$.time.chrono.m
    public final boolean Z(long j) {
        return t.d.Z(j);
    }

    @Override // j$.time.chrono.m
    public final n a0(int i) {
        return z.s(i);
    }

    @Override // j$.time.chrono.AbstractC0028a
    final ChronoLocalDate d0(Map map, j$.time.format.F f) {
        LocalDate ofYearDay;
        y m0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l = (Long) map.get(aVar);
        z s = l != null ? z.s(T(aVar).a(l.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l2 = (Long) map.get(aVar2);
        int a = l2 != null ? T(aVar2).a(l2.longValue(), aVar2) : 0;
        if (s == null && l2 != null && !map.containsKey(j$.time.temporal.a.YEAR) && f != j$.time.format.F.STRICT) {
            s = z.x()[z.x().length - 1];
        }
        if (l2 != null && s != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return new y(LocalDate.of((s.n().getYear() + a) - 1, 1, 1)).j0(j$.nio.channels.c.m(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).j0(j$.nio.channels.c.m(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int a2 = T(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int a3 = T(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (f != j$.time.format.F.SMART) {
                        LocalDate localDate = y.d;
                        Objects.requireNonNull(s, "era");
                        LocalDate of = LocalDate.of((s.n().getYear() + a) - 1, a2, a3);
                        if (!of.isBefore(s.n()) && s == z.h(of)) {
                            return new y(s, a, of);
                        }
                        throw new RuntimeException("year, month, and day not valid for Era");
                    } else if (a >= 1) {
                        int year = (s.n().getYear() + a) - 1;
                        try {
                            m0 = new y(LocalDate.of(year, a2, a3));
                        } catch (j$.time.c unused) {
                            m0 = new y(LocalDate.of(year, a2, 1)).m0(new j$.time.temporal.n(0));
                        }
                        if (m0.i0() == s || j$.time.temporal.k.a(m0, j$.time.temporal.a.YEAR_OF_ERA) <= 1 || a <= 1) {
                            return m0;
                        }
                        String valueOf = String.valueOf(s);
                        throw new RuntimeException("Invalid YearOfEra for Era: " + valueOf + " " + a);
                    } else {
                        throw new RuntimeException("Invalid YearOfEra: " + a);
                    }
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (f == j$.time.format.F.LENIENT) {
                    return new y(LocalDate.ofYearDay((s.n().getYear() + a) - 1, 1)).j0(j$.nio.channels.c.m(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int a4 = T(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                LocalDate localDate2 = y.d;
                Objects.requireNonNull(s, "era");
                if (a == 1) {
                    ofYearDay = LocalDate.ofYearDay(s.n().getYear(), (s.n().i0() + a4) - 1);
                } else {
                    ofYearDay = LocalDate.ofYearDay((s.n().getYear() + a) - 1, a4);
                }
                if (!ofYearDay.isBefore(s.n()) && s == z.h(ofYearDay)) {
                    return new y(s, a, ofYearDay);
                }
                throw new RuntimeException("Invalid parameters");
            }
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final int h(n nVar, int i) {
        if (nVar instanceof z) {
            z zVar = (z) nVar;
            int year = (zVar.n().getYear() + i) - 1;
            if (i == 1) {
                return year;
            }
            if (year >= -999999999 && year <= 999999999 && year >= zVar.n().getYear() && nVar == z.h(LocalDate.of(year, 1, 1))) {
                return year;
            }
            throw new RuntimeException("Invalid yearOfEra value");
        }
        throw new ClassCastException("Era must be JapaneseEra");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate m(long j) {
        return new y(LocalDate.p0(j));
    }

    @Override // j$.time.chrono.m
    public final String n() {
        return "Japanese";
    }

    @Override // j$.time.chrono.AbstractC0028a
    public final ChronoLocalDate r() {
        return new y(LocalDate.f0(LocalDate.n0(j$.time.b.d())));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate s(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof y) {
            return (y) temporalAccessor;
        }
        return new y(LocalDate.f0(temporalAccessor));
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final String z() {
        return "japanese";
    }
}
