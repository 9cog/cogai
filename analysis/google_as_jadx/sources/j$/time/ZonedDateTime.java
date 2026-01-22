package j$.time;

import j$.time.chrono.AbstractC0035h;
import j$.time.chrono.InterfaceC0037j;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
/* loaded from: classes2.dex */
public final class ZonedDateTime implements Temporal, InterfaceC0037j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;
    private final LocalDateTime a;
    private final ZoneOffset b;
    private final ZoneId c;

    private ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.a = localDateTime;
        this.b = zoneOffset;
        this.c = zoneId;
    }

    private static ZonedDateTime J(long j, int i, ZoneId zoneId) {
        ZoneOffset d = zoneId.e0().d(Instant.g0(j, i));
        return new ZonedDateTime(LocalDateTime.j0(j, i, d), zoneId, d);
    }

    public static ZonedDateTime d0(Temporal temporal) {
        if (temporal instanceof ZonedDateTime) {
            return (ZonedDateTime) temporal;
        }
        try {
            ZoneId d0 = ZoneId.d0(temporal);
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            if (temporal.g(aVar)) {
                return J(temporal.A(aVar), temporal.r(j$.time.temporal.a.NANO_OF_SECOND), d0);
            }
            return k0(LocalDateTime.i0(LocalDate.f0(temporal), LocalTime.f0(temporal)), d0, null);
        } catch (c e) {
            throw new RuntimeException(f.d("Unable to obtain ZonedDateTime from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
        }
    }

    public static ZonedDateTime j0(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return J(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    public static ZonedDateTime k0(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.e e0 = zoneId.e0();
        List g = e0.g(localDateTime);
        if (g.size() == 1) {
            zoneOffset = (ZoneOffset) g.get(0);
        } else if (g.size() == 0) {
            j$.time.zone.b f = e0.f(localDateTime);
            localDateTime = localDateTime.m0(f.v().getSeconds());
            zoneOffset = f.w();
        } else if (zoneOffset == null || !g.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) Objects.requireNonNull((ZoneOffset) g.get(0), "offset");
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ZonedDateTime m0(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.c;
        LocalDate localDate = LocalDate.d;
        LocalDateTime i0 = LocalDateTime.i0(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.t0(objectInput));
        ZoneOffset q0 = ZoneOffset.q0(objectInput);
        ZoneId zoneId = (ZoneId) s.a(objectInput);
        Objects.requireNonNull(i0, "localDateTime");
        Objects.requireNonNull(q0, "offset");
        Objects.requireNonNull(zoneId, "zone");
        if ((zoneId instanceof ZoneOffset) && !q0.equals(zoneId)) {
            throw new IllegalArgumentException("ZoneId must match ZoneOffset");
        }
        return new ZonedDateTime(i0, zoneId, q0);
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        b c = b.c(zoneId);
        Objects.requireNonNull(c, "clock");
        ((a) c).getClass();
        return j0(Instant.ofEpochMilli(System.currentTimeMillis()), c.a());
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 6, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = z.a[((j$.time.temporal.a) oVar).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.a.A(oVar);
                }
                return this.b.l0();
            }
            return AbstractC0035h.o(this);
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.f()) {
            return c();
        }
        return AbstractC0035h.l(this, pVar);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final j$.time.chrono.m a() {
        return ((LocalDate) c()).a();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final LocalTime b() {
        return this.a.b();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final /* synthetic */ long c0() {
        return AbstractC0035h.o(this);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC0035h.d(this, (InterfaceC0037j) obj);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i = z.a[aVar.ordinal()];
            LocalDateTime localDateTime = this.a;
            ZoneId zoneId = this.c;
            if (i != 1) {
                ZoneOffset zoneOffset = this.b;
                if (i != 2) {
                    return k0(localDateTime.d(j, oVar), zoneId, zoneOffset);
                }
                ZoneOffset o0 = ZoneOffset.o0(aVar.d0(j));
                if (!o0.equals(zoneOffset) && zoneId.e0().g(localDateTime).contains(o0)) {
                    return new ZonedDateTime(localDateTime, zoneId, o0);
                }
                return this;
            }
            return J(j, localDateTime.getNano(), zoneId);
        }
        return (ZonedDateTime) oVar.A(this, j);
    }

    public final int e0() {
        return this.a.getDayOfMonth();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedDateTime)) {
            return false;
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        if (this.a.equals(zonedDateTime.a) && this.b.equals(zonedDateTime.b) && this.c.equals(zonedDateTime.c)) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        ZonedDateTime d0 = d0(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            ZonedDateTime j = d0.j(this.c);
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            int compareTo = chronoUnit.compareTo(ChronoUnit.DAYS);
            LocalDateTime localDateTime = this.a;
            LocalDateTime localDateTime2 = j.a;
            if (compareTo >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return localDateTime.f(localDateTime2, temporalUnit);
            }
            return o.d0(localDateTime, this.b).f(o.d0(localDateTime2, j.b), temporalUnit);
        }
        return temporalUnit.o(this, d0);
    }

    public final int f0() {
        return this.a.getMonthValue();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a) && (oVar == null || !oVar.w(this))) {
            return false;
        }
        return true;
    }

    public final int g0() {
        return this.a.getNano();
    }

    public int getHour() {
        return this.a.getHour();
    }

    public int getMinute() {
        return this.a.getMinute();
    }

    public final int h0() {
        return this.a.getSecond();
    }

    public int hashCode() {
        return (this.a.hashCode() ^ this.b.hashCode()) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final ZoneOffset i() {
        return this.b;
    }

    public final int i0() {
        return this.a.getYear();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final InterfaceC0037j k(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.c.equals(zoneId)) {
            return this;
        }
        return k0(this.a, zoneId, this.b);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: l0 */
    public final ZonedDateTime e(long j, TemporalUnit temporalUnit) {
        boolean z;
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
            if (chronoUnit.compareTo(ChronoUnit.DAYS) >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                z = true;
            } else {
                z = false;
            }
            ZoneOffset zoneOffset = this.b;
            ZoneId zoneId = this.c;
            LocalDateTime localDateTime = this.a;
            if (z) {
                return k0(localDateTime.e(j, temporalUnit), zoneId, zoneOffset);
            }
            LocalDateTime e = localDateTime.e(j, temporalUnit);
            Objects.requireNonNull(e, "localDateTime");
            Objects.requireNonNull(zoneOffset, "offset");
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.e0().g(e).contains(zoneOffset)) {
                return new ZonedDateTime(e, zoneId, zoneOffset);
            }
            e.getClass();
            return J(AbstractC0035h.n(e, zoneOffset), e.getNano(), zoneId);
        }
        return (ZonedDateTime) temporalUnit.r(this, j);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    /* renamed from: n0 */
    public final ZonedDateTime j(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.c.equals(zoneId)) {
            return this;
        }
        LocalDateTime localDateTime = this.a;
        localDateTime.getClass();
        return J(AbstractC0035h.n(localDateTime, this.b), localDateTime.getNano(), zoneId);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        if (j == Long.MIN_VALUE) {
            return e(Long.MAX_VALUE, chronoUnit).e(1L, chronoUnit);
        }
        return e(-j, chronoUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o0(DataOutput dataOutput) {
        this.a.r0(dataOutput);
        this.b.r0(dataOutput);
        this.c.i0((ObjectOutput) dataOutput);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = z.a[((j$.time.temporal.a) oVar).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.a.r(oVar);
                }
                return this.b.l0();
            }
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return AbstractC0035h.e(this, oVar);
    }

    public Instant toInstant() {
        return Instant.g0(c0(), b().i0());
    }

    @Override // j$.time.chrono.InterfaceC0037j
    /* renamed from: toLocalDate */
    public LocalDate c() {
        return this.a.c();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    /* renamed from: toLocalDateTime */
    public LocalDateTime O() {
        return this.a;
    }

    public final String toString() {
        String localDateTime = this.a.toString();
        ZoneOffset zoneOffset = this.b;
        String str = localDateTime + zoneOffset.toString();
        ZoneId zoneId = this.c;
        if (zoneOffset != zoneId) {
            return str + "[" + zoneId.toString() + "]";
        }
        return str;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        boolean z = localDate instanceof LocalDate;
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.c;
        LocalDateTime localDateTime = this.a;
        if (z) {
            return k0(LocalDateTime.i0(localDate, localDateTime.b()), zoneId, zoneOffset);
        }
        localDate.getClass();
        return (ZonedDateTime) AbstractC0035h.a(localDate, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.INSTANT_SECONDS && oVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return this.a.w(oVar);
            }
            return ((j$.time.temporal.a) oVar).o();
        }
        return oVar.G(this);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final ZoneId y() {
        return this.c;
    }
}
