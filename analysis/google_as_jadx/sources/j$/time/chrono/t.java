package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class t extends AbstractC0028a implements Serializable {
    public static final t d = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    private t() {
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate D(int i, int i2) {
        return LocalDate.ofYearDay(i, i2);
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final InterfaceC0037j F(Temporal temporal) {
        return ZonedDateTime.d0(temporal);
    }

    @Override // j$.time.chrono.AbstractC0028a
    final void G(Map map, j$.time.format.F f) {
        long j;
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.e0(l.longValue());
            }
            AbstractC0028a.o(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) j$.nio.file.attribute.p.g(l.longValue(), j)) + 1);
            AbstractC0028a.o(map, j$.time.temporal.a.YEAR, j$.nio.file.attribute.p.f(l.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final InterfaceC0031d I(Temporal temporal) {
        return LocalDateTime.e0(temporal);
    }

    @Override // j$.time.chrono.AbstractC0028a
    final ChronoLocalDate J(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int d0 = aVar.d0(((Long) map.remove(aVar)).longValue());
        boolean z = true;
        if (f == j$.time.format.F.LENIENT) {
            return LocalDate.of(d0, 1, 1).r0(j$.nio.channels.c.m(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).plusDays(j$.nio.channels.c.m(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int d02 = aVar2.d0(((Long) map.remove(aVar2)).longValue());
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int d03 = aVar3.d0(((Long) map.remove(aVar3)).longValue());
        if (f == j$.time.format.F.SMART) {
            if (d02 != 4 && d02 != 6 && d02 != 9 && d02 != 11) {
                if (d02 == 2) {
                    j$.time.k kVar = j$.time.k.FEBRUARY;
                    long j = d0;
                    int i = j$.time.v.b;
                    if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                        z = false;
                    }
                    d03 = Math.min(d03, kVar.e0(z));
                }
            } else {
                d03 = Math.min(d03, 30);
            }
        }
        return LocalDate.of(d0, d02, d03);
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate P(int i, int i2, int i3) {
        return LocalDate.of(i, i2, i3);
    }

    @Override // j$.time.chrono.AbstractC0028a, j$.time.chrono.m
    public final ChronoLocalDate S(Map map, j$.time.format.F f) {
        return (LocalDate) super.S(map, f);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.r T(j$.time.temporal.a aVar) {
        return aVar.o();
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0037j U(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.j0(instant, zoneId);
    }

    @Override // j$.time.chrono.m
    public final List W() {
        return j$.desugar.sun.nio.fs.g.b(u.values());
    }

    @Override // j$.time.chrono.m
    public final boolean Z(long j) {
        if ((3 & j) == 0 && (j % 100 != 0 || j % 400 == 0)) {
            return true;
        }
        return false;
    }

    @Override // j$.time.chrono.m
    public final n a0(int i) {
        if (i != 0) {
            if (i == 1) {
                return u.CE;
            }
            throw new RuntimeException("Invalid era: " + i);
        }
        return u.BCE;
    }

    @Override // j$.time.chrono.AbstractC0028a
    final ChronoLocalDate d0(Map map, j$.time.format.F f) {
        long longValue;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.e0(l.longValue());
            }
            Long l2 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l2 == null) {
                j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
                Long l3 = (Long) map.get(aVar2);
                if (f == j$.time.format.F.STRICT) {
                    if (l3 != null) {
                        int i = (l3.longValue() > 0L ? 1 : (l3.longValue() == 0L ? 0 : -1));
                        long longValue2 = l.longValue();
                        if (i <= 0) {
                            longValue2 = j$.nio.channels.c.m(1L, longValue2);
                        }
                        AbstractC0028a.o(map, aVar2, longValue2);
                        return null;
                    }
                    map.put(aVar, l);
                    return null;
                }
                if (l3 != null && l3.longValue() <= 0) {
                    longValue = j$.nio.channels.c.m(1L, l.longValue());
                } else {
                    longValue = l.longValue();
                }
                AbstractC0028a.o(map, aVar2, longValue);
                return null;
            } else if (l2.longValue() == 1) {
                AbstractC0028a.o(map, j$.time.temporal.a.YEAR, l.longValue());
                return null;
            } else if (l2.longValue() == 0) {
                AbstractC0028a.o(map, j$.time.temporal.a.YEAR, j$.nio.channels.c.m(1L, l.longValue()));
                return null;
            } else {
                throw new RuntimeException("Invalid value for era: " + l2);
            }
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (map.containsKey(aVar3)) {
            aVar3.e0(((Long) map.get(aVar3)).longValue());
            return null;
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final int h(n nVar, int i) {
        if (nVar instanceof u) {
            if (nVar != u.CE) {
                return 1 - i;
            }
            return i;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate m(long j) {
        return LocalDate.p0(j);
    }

    @Override // j$.time.chrono.m
    public final String n() {
        return "ISO";
    }

    @Override // j$.time.chrono.AbstractC0028a
    public final ChronoLocalDate r() {
        j$.time.b d2 = j$.time.b.d();
        Objects.requireNonNull(d2, "clock");
        return LocalDate.f0(LocalDate.n0(d2));
    }

    @Override // j$.time.chrono.m
    public final ChronoLocalDate s(TemporalAccessor temporalAccessor) {
        return LocalDate.f0(temporalAccessor);
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }

    @Override // j$.time.chrono.m
    public final String z() {
        return "iso8601";
    }
}
