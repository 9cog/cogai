package j$.time;

import j$.time.chrono.AbstractC0035h;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class o implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;
    private final LocalDateTime a;
    private final ZoneOffset b;

    static {
        LocalDateTime localDateTime = LocalDateTime.c;
        ZoneOffset zoneOffset = ZoneOffset.g;
        localDateTime.getClass();
        d0(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.d;
        ZoneOffset zoneOffset2 = ZoneOffset.f;
        localDateTime2.getClass();
        d0(localDateTime2, zoneOffset2);
    }

    private o(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        this.a = (LocalDateTime) Objects.requireNonNull(localDateTime, "dateTime");
        this.b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    public static o d0(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new o(localDateTime, zoneOffset);
    }

    public static o e0(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset d = zoneId.e0().d(instant);
        return new o(LocalDateTime.j0(instant.getEpochSecond(), instant.getNano(), d), d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o g0(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.c;
        LocalDate localDate = LocalDate.d;
        return new o(LocalDateTime.i0(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.t0(objectInput)), ZoneOffset.q0(objectInput));
    }

    private o i0(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        if (this.a == localDateTime && this.b.equals(zoneOffset)) {
            return this;
        }
        return new o(localDateTime, zoneOffset);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 10, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = n.a[((j$.time.temporal.a) oVar).ordinal()];
            ZoneOffset zoneOffset = this.b;
            LocalDateTime localDateTime = this.a;
            if (i != 1) {
                if (i != 2) {
                    return localDateTime.A(oVar);
                }
                return zoneOffset.l0();
            }
            localDateTime.getClass();
            return AbstractC0035h.n(localDateTime, zoneOffset);
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar != j$.time.temporal.k.i() && pVar != j$.time.temporal.k.k()) {
            if (pVar == j$.time.temporal.k.l()) {
                return null;
            }
            j$.time.temporal.p f = j$.time.temporal.k.f();
            LocalDateTime localDateTime = this.a;
            if (pVar == f) {
                return localDateTime.c();
            }
            if (pVar == j$.time.temporal.k.g()) {
                return localDateTime.b();
            }
            if (pVar == j$.time.temporal.k.e()) {
                return j$.time.chrono.t.d;
            }
            if (pVar == j$.time.temporal.k.j()) {
                return ChronoUnit.NANOS;
            }
            return pVar.h(this);
        }
        return this.b;
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        LocalDateTime localDateTime = this.a;
        return temporal.d(localDateTime.c().B(), aVar).d(localDateTime.b().u0(), j$.time.temporal.a.NANO_OF_DAY).d(this.b.l0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compare;
        o oVar = (o) obj;
        ZoneOffset zoneOffset = oVar.b;
        ZoneOffset zoneOffset2 = this.b;
        boolean equals = zoneOffset2.equals(zoneOffset);
        LocalDateTime localDateTime = oVar.a;
        LocalDateTime localDateTime2 = this.a;
        if (equals) {
            compare = localDateTime2.compareTo(localDateTime);
        } else {
            localDateTime2.getClass();
            long n = AbstractC0035h.n(localDateTime2, zoneOffset2);
            localDateTime.getClass();
            compare = Long.compare(n, AbstractC0035h.n(localDateTime, oVar.b));
            if (compare == 0) {
                compare = localDateTime2.b().i0() - localDateTime.b().i0();
            }
        }
        if (compare == 0) {
            return localDateTime2.compareTo(localDateTime);
        }
        return compare;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i = n.a[aVar.ordinal()];
            ZoneOffset zoneOffset = this.b;
            LocalDateTime localDateTime = this.a;
            if (i != 1) {
                if (i != 2) {
                    return i0(localDateTime.d(j, oVar), zoneOffset);
                }
                return i0(localDateTime, ZoneOffset.o0(aVar.d0(j)));
            }
            return e0(Instant.g0(j, localDateTime.getNano()), zoneOffset);
        }
        return (o) oVar.A(this, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.a.equals(oVar.a) && this.b.equals(oVar.b)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16, types: [j$.time.o] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        if (temporal instanceof o) {
            temporal = (o) temporal;
        } else {
            try {
                ZoneOffset k0 = ZoneOffset.k0(temporal);
                LocalDate localDate = (LocalDate) temporal.G(j$.time.temporal.k.f());
                LocalTime localTime = (LocalTime) temporal.G(j$.time.temporal.k.g());
                if (localDate != null && localTime != null) {
                    temporal = new o(LocalDateTime.i0(localDate, localTime), k0);
                } else {
                    temporal = e0(Instant.e0(temporal), k0);
                }
            } catch (c e) {
                throw new RuntimeException(f.d("Unable to obtain OffsetDateTime from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            ZoneOffset zoneOffset = temporal.b;
            ZoneOffset zoneOffset2 = this.b;
            o oVar = temporal;
            if (!zoneOffset2.equals(zoneOffset)) {
                oVar = new o(temporal.a.m0(zoneOffset2.l0() - zoneOffset.l0()), zoneOffset2);
            }
            return this.a.f(oVar.a, temporalUnit);
        }
        return temporalUnit.o(this, temporal);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: f0 */
    public final o e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return i0(this.a.e(j, temporalUnit), this.b);
        }
        return (o) temporalUnit.r(this, j);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a) && (oVar == null || !oVar.w(this))) {
            return false;
        }
        return true;
    }

    public final LocalDateTime h0() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final ZoneOffset i() {
        return this.b;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        if (j == Long.MIN_VALUE) {
            return e(Long.MAX_VALUE, chronoUnit).e(1L, chronoUnit);
        }
        return e(-j, chronoUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = n.a[((j$.time.temporal.a) oVar).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return this.a.r(oVar);
                }
                return this.b.l0();
            }
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return j$.time.temporal.k.a(this, oVar);
    }

    public final String toString() {
        String localDateTime = this.a.toString();
        String zoneOffset = this.b.toString();
        return localDateTime + zoneOffset;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        boolean z = localDate instanceof LocalDate;
        LocalDateTime localDateTime = this.a;
        ZoneOffset zoneOffset = this.b;
        if (!z) {
            localDate.getClass();
            return (o) AbstractC0035h.a(localDate, this);
        }
        return i0(localDateTime.v(localDate), zoneOffset);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        this.a.r0(objectOutput);
        this.b.r0(objectOutput);
    }
}
