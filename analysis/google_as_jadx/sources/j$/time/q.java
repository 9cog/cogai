package j$.time;

import com.google.android.libraries.barhopper.Barcode;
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
public final class q implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    private static final long serialVersionUID = 7264499704384272492L;
    private final LocalTime a;
    private final ZoneOffset b;

    static {
        LocalTime localTime = LocalTime.e;
        ZoneOffset zoneOffset = ZoneOffset.g;
        localTime.getClass();
        d0(localTime, zoneOffset);
        LocalTime localTime2 = LocalTime.f;
        ZoneOffset zoneOffset2 = ZoneOffset.f;
        localTime2.getClass();
        d0(localTime2, zoneOffset2);
    }

    private q(LocalTime localTime, ZoneOffset zoneOffset) {
        this.a = (LocalTime) Objects.requireNonNull(localTime, "time");
        this.b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
    }

    public static q d0(LocalTime localTime, ZoneOffset zoneOffset) {
        return new q(localTime, zoneOffset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q f0(ObjectInput objectInput) {
        return new q(LocalTime.t0(objectInput), ZoneOffset.q0(objectInput));
    }

    private long g0() {
        return this.a.u0() - (this.b.l0() * 1000000000);
    }

    private q h0(LocalTime localTime, ZoneOffset zoneOffset) {
        if (this.a == localTime && this.b.equals(zoneOffset)) {
            return this;
        }
        return new q(localTime, zoneOffset);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 9, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.b.l0();
            }
            return this.a.A(oVar);
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        boolean z;
        if (pVar != j$.time.temporal.k.i() && pVar != j$.time.temporal.k.k()) {
            boolean z2 = false;
            if (pVar == j$.time.temporal.k.l()) {
                z = true;
            } else {
                z = false;
            }
            if (pVar == j$.time.temporal.k.e()) {
                z2 = true;
            }
            if (!(z | z2) && pVar != j$.time.temporal.k.f()) {
                if (pVar == j$.time.temporal.k.g()) {
                    return this.a;
                }
                if (pVar == j$.time.temporal.k.j()) {
                    return ChronoUnit.NANOS;
                }
                return pVar.h(this);
            }
            return null;
        }
        return this.b;
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(this.a.u0(), j$.time.temporal.a.NANO_OF_DAY).d(this.b.l0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        q qVar = (q) obj;
        boolean equals = this.b.equals(qVar.b);
        LocalTime localTime = this.a;
        LocalTime localTime2 = qVar.a;
        if (equals) {
            return localTime.compareTo(localTime2);
        }
        int compare = Long.compare(g0(), qVar.g0());
        if (compare == 0) {
            return localTime.compareTo(localTime2);
        }
        return compare;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
            LocalTime localTime = this.a;
            if (oVar == aVar) {
                return h0(localTime, ZoneOffset.o0(((j$.time.temporal.a) oVar).d0(j)));
            }
            return h0(localTime.d(j, oVar), this.b);
        }
        return (q) oVar.A(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: e0 */
    public final q e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return h0(this.a.e(j, temporalUnit), this.b);
        }
        return (q) temporalUnit.r(this, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.a.equals(qVar.a) && this.b.equals(qVar.b)) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        q qVar;
        if (temporal instanceof q) {
            qVar = (q) temporal;
        } else {
            try {
                qVar = new q(LocalTime.f0(temporal), ZoneOffset.k0(temporal));
            } catch (c e) {
                throw new RuntimeException(f.d("Unable to obtain OffsetTime from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long g0 = qVar.g0() - g0();
            switch (p.a[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return g0;
                case 2:
                    return g0 / 1000;
                case 3:
                    return g0 / 1000000;
                case 4:
                    return g0 / 1000000000;
                case Barcode.PRODUCT /* 5 */:
                    return g0 / 60000000000L;
                case Barcode.SMS /* 6 */:
                    return g0 / 3600000000000L;
                case Barcode.TEXT /* 7 */:
                    return g0 / 43200000000000L;
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return temporalUnit.o(this, qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).f0() || oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return true;
            }
            return false;
        } else if (oVar != null && oVar.w(this)) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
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
        return j$.time.temporal.k.a(this, oVar);
    }

    public final String toString() {
        String localTime = this.a.toString();
        String zoneOffset = this.b.toString();
        return localTime + zoneOffset;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        localDate.getClass();
        return (q) AbstractC0035h.a(localDate, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) oVar).o();
            }
            LocalTime localTime = this.a;
            localTime.getClass();
            return j$.time.temporal.k.d(localTime, oVar);
        }
        return oVar.G(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        this.a.y0(objectOutput);
        this.b.r0(objectOutput);
    }
}
