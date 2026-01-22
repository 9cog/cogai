package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.chrono.AbstractC0035h;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class Instant implements Temporal, j$.time.temporal.l, Comparable<Instant>, Serializable {
    private static final long serialVersionUID = -665713676816604388L;
    private final long a;
    private final int b;
    public static final Instant EPOCH = new Instant(0, 0);
    public static final Instant c = g0(-31557014167219200L, 0);
    public static final Instant MAX = g0(31556889864403199L, 999999999);

    private Instant(long j, int i) {
        this.a = j;
        this.b = i;
    }

    private static Instant d0(long j, int i) {
        if ((i | j) == 0) {
            return EPOCH;
        }
        if (j >= -31557014167219200L && j <= 31556889864403199L) {
            return new Instant(j, i);
        }
        throw new RuntimeException("Instant exceeds minimum or maximum instant");
    }

    public static Instant e0(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return g0(temporalAccessor.A(j$.time.temporal.a.INSTANT_SECONDS), temporalAccessor.r(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (c e) {
            throw new RuntimeException(f.d("Unable to obtain Instant from TemporalAccessor: ", String.valueOf(temporalAccessor), " of type ", temporalAccessor.getClass().getName()), e);
        }
    }

    public static Instant f0(long j) {
        return d0(j, 0);
    }

    public static Instant g0(long j, long j2) {
        return d0(j$.nio.channels.c.h(j, j$.nio.file.attribute.p.f(j2, 1000000000L)), (int) j$.nio.file.attribute.p.g(j2, 1000000000L));
    }

    private Instant h0(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return g0(j$.nio.channels.c.h(j$.nio.channels.c.h(this.a, j), j2 / 1000000000), this.b + (j2 % 1000000000));
    }

    private long j0(Instant instant) {
        long m = j$.nio.channels.c.m(instant.a, this.a);
        long j = instant.b - this.b;
        int i = (m > 0L ? 1 : (m == 0L ? 0 : -1));
        if (i > 0 && j < 0) {
            return m - 1;
        }
        if (i < 0 && j > 0) {
            return m + 1;
        }
        return m;
    }

    public static Instant now() {
        a.b.getClass();
        return ofEpochMilli(System.currentTimeMillis());
    }

    public static Instant ofEpochMilli(long j) {
        long j2 = 1000;
        return d0(j$.nio.file.attribute.p.f(j, j2), ((int) j$.nio.file.attribute.p.g(j, j2)) * 1000000);
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) DateTimeFormatter.i.e(charSequence, new j$.desugar.sun.nio.fs.n(1));
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 2, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        int i;
        if (oVar instanceof j$.time.temporal.a) {
            int i2 = g.a[((j$.time.temporal.a) oVar).ordinal()];
            int i3 = this.b;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return this.a;
                        }
                        throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                    }
                    i = i3 / 1000000;
                } else {
                    i = i3 / 1000;
                }
                return i;
            }
            return i3;
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.NANOS;
        }
        if (pVar != j$.time.temporal.k.e() && pVar != j$.time.temporal.k.l() && pVar != j$.time.temporal.k.k() && pVar != j$.time.temporal.k.i() && pVar != j$.time.temporal.k.f() && pVar != j$.time.temporal.k.g()) {
            return pVar.h(this);
        }
        return null;
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(this.a, j$.time.temporal.a.INSTANT_SECONDS).d(this.b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.j0(this, zoneId);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            aVar.e0(j);
            int i = g.a[aVar.ordinal()];
            int i2 = this.b;
            long j2 = this.a;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (j != j2) {
                                return d0(j, i2);
                            }
                        } else {
                            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                        }
                    } else {
                        int i3 = ((int) j) * 1000000;
                        if (i3 != i2) {
                            return d0(j2, i3);
                        }
                    }
                } else {
                    int i4 = ((int) j) * 1000;
                    if (i4 != i2) {
                        return d0(j2, i4);
                    }
                }
            } else if (j != i2) {
                return d0(j2, (int) j);
            }
            return this;
        }
        return (Instant) oVar.A(this, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        if (this.a == instant.a && this.b == instant.b) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        Instant e0 = e0(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            int i = g.b[((ChronoUnit) temporalUnit).ordinal()];
            int i2 = this.b;
            long j = this.a;
            switch (i) {
                case 1:
                    return j$.nio.channels.c.h(j$.nio.channels.c.l(j$.nio.channels.c.m(e0.a, j), 1000000000L), e0.b - i2);
                case 2:
                    return j$.nio.channels.c.h(j$.nio.channels.c.l(j$.nio.channels.c.m(e0.a, j), 1000000000L), e0.b - i2) / 1000;
                case 3:
                    return j$.nio.channels.c.m(e0.toEpochMilli(), toEpochMilli());
                case 4:
                    return j0(e0);
                case Barcode.PRODUCT /* 5 */:
                    return j0(e0) / 60;
                case Barcode.SMS /* 6 */:
                    return j0(e0) / 3600;
                case Barcode.TEXT /* 7 */:
                    return j0(e0) / 43200;
                case 8:
                    return j0(e0) / 86400;
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return temporalUnit.o(this, e0);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.INSTANT_SECONDS || oVar == j$.time.temporal.a.NANO_OF_SECOND || oVar == j$.time.temporal.a.MICRO_OF_SECOND || oVar == j$.time.temporal.a.MILLI_OF_SECOND) {
                return true;
            }
            return false;
        } else if (oVar != null && oVar.w(this)) {
            return true;
        } else {
            return false;
        }
    }

    public long getEpochSecond() {
        return this.a;
    }

    public int getNano() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        return (this.b * 51) + ((int) (j ^ (j >>> 32)));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: i0 */
    public final Instant e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (g.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return h0(0L, j);
                case 2:
                    return h0(j / 1000000, (j % 1000000) * 1000);
                case 3:
                    return plusMillis(j);
                case 4:
                    return h0(j, 0L);
                case Barcode.PRODUCT /* 5 */:
                    return h0(j$.nio.channels.c.l(j, 60), 0L);
                case Barcode.SMS /* 6 */:
                    return h0(j$.nio.channels.c.l(j, 3600), 0L);
                case Barcode.TEXT /* 7 */:
                    return h0(j$.nio.channels.c.l(j, 43200), 0L);
                case 8:
                    return h0(j$.nio.channels.c.l(j, 86400), 0L);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return (Instant) temporalUnit.r(this, j);
    }

    public boolean isAfter(Instant instant) {
        if (compareTo(instant) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(Instant instant) {
        if (compareTo(instant) < 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k0(DataOutput dataOutput) {
        dataOutput.writeLong(this.a);
        dataOutput.writeInt(this.b);
    }

    public Instant minus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.r(this);
    }

    public Instant minusMillis(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMillis(Long.MAX_VALUE).plusMillis(1L);
        }
        return plusMillis(-j);
    }

    public Instant minusSeconds(long j) {
        if (j == Long.MIN_VALUE) {
            return h0(Long.MAX_VALUE, 0L).h0(1L, 0L);
        }
        return h0(-j, 0L);
    }

    public Instant plus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.o(this);
    }

    public Instant plusMillis(long j) {
        return h0(j / 1000, (j % 1000) * 1000000);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = g.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = this.b;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            j$.time.temporal.a.INSTANT_SECONDS.d0(this.a);
                        }
                        throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                    }
                    return i2 / 1000000;
                }
                return i2 / 1000;
            }
            return i2;
        }
        return j$.time.temporal.k.d(this, oVar).a(oVar.v(this), oVar);
    }

    public long toEpochMilli() {
        int i = this.b;
        long j = this.a;
        if (j < 0 && i > 0) {
            return j$.nio.channels.c.h(j$.nio.channels.c.l(j + 1, 1000), (i / 1000000) - 1000);
        }
        return j$.nio.channels.c.h(j$.nio.channels.c.l(j, 1000), i / 1000000);
    }

    public String toString() {
        return DateTimeFormatter.i.format(this);
    }

    public Instant truncatedTo(TemporalUnit temporalUnit) {
        if (temporalUnit == ChronoUnit.NANOS) {
            return this;
        }
        Duration w = temporalUnit.w();
        if (w.getSeconds() <= 86400) {
            long nanos = w.toNanos();
            if (86400000000000L % nanos == 0) {
                long j = ((this.a % 86400) * 1000000000) + this.b;
                return h0(0L, (j$.nio.file.attribute.p.f(j, nanos) * nanos) - j);
            }
            throw new RuntimeException("Unit must divide into a standard day without remainder");
        }
        throw new RuntimeException("Unit is too large to be used for truncation");
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        localDate.getClass();
        return (Instant) AbstractC0035h.a(localDate, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.d(this, oVar);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int compare = Long.compare(this.a, instant.a);
        return compare != 0 ? compare : this.b - instant.b;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: minus */
    public Instant o(long j, TemporalUnit temporalUnit) {
        return j == Long.MIN_VALUE ? e(Long.MAX_VALUE, temporalUnit).e(1L, temporalUnit) : e(-j, temporalUnit);
    }
}
