package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.chrono.AbstractC0035h;
import j$.time.chrono.ChronoLocalDate;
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
public final class LocalDate implements Temporal, j$.time.temporal.l, ChronoLocalDate, Serializable {
    public static final LocalDate d = of(-999999999, 1, 1);
    public static final LocalDate e = of(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    private final int a;
    private final short b;
    private final short c;

    static {
        of(1970, 1, 1);
    }

    private LocalDate(int i, int i2, int i3) {
        this.a = i;
        this.b = (short) i2;
        this.c = (short) i3;
    }

    private static LocalDate e0(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                if (i2 != 4 && i2 != 6 && i2 != 9 && i2 != 11) {
                    i4 = 31;
                } else {
                    i4 = 30;
                }
            } else if (j$.time.chrono.t.d.Z(i)) {
                i4 = 29;
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    throw new RuntimeException("Invalid date 'February 29' as '" + i + "' is not a leap year");
                }
                String name = k.g0(i2).name();
                throw new RuntimeException("Invalid date '" + name + " " + i3 + "'");
            }
        }
        return new LocalDate(i, i2, i3);
    }

    public static LocalDate f0(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.G(j$.time.temporal.k.f());
        if (localDate != null) {
            return localDate;
        }
        throw new RuntimeException(f.d("Unable to obtain LocalDate from TemporalAccessor: ", String.valueOf(temporalAccessor), " of type ", temporalAccessor.getClass().getName()));
    }

    private int g0(j$.time.temporal.o oVar) {
        int i;
        int i2 = h.a[((j$.time.temporal.a) oVar).ordinal()];
        short s = this.c;
        int i3 = this.a;
        switch (i2) {
            case 1:
                return s;
            case 2:
                return i0();
            case 3:
                i = (s - 1) / 7;
                break;
            case 4:
                if (i3 < 1) {
                    return 1 - i3;
                }
                return i3;
            case Barcode.PRODUCT /* 5 */:
                return h0().getValue();
            case Barcode.SMS /* 6 */:
                i = (s - 1) % 7;
                break;
            case Barcode.TEXT /* 7 */:
                return ((i0() - 1) % 7) + 1;
            case 8:
                throw new RuntimeException("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case Barcode.WIFI /* 9 */:
                return ((i0() - 1) / 7) + 1;
            case Barcode.GEO /* 10 */:
                return this.b;
            case Barcode.CALENDAR_EVENT /* 11 */:
                throw new RuntimeException("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case Barcode.DRIVER_LICENSE /* 12 */:
                return i3;
            case Barcode.BOARDING_PASS /* 13 */:
                if (i3 >= 1) {
                    return 1;
                }
                return 0;
            default:
                throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        return i + 1;
    }

    private long j0() {
        return ((this.a * 12) + this.b) - 1;
    }

    private long m0(LocalDate localDate) {
        return (((localDate.j0() * 32) + localDate.getDayOfMonth()) - ((j0() * 32) + getDayOfMonth())) / 32;
    }

    public static LocalDate n0(b bVar) {
        Objects.requireNonNull(bVar, "clock");
        ((a) bVar).getClass();
        Instant ofEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        ZoneId a = bVar.a();
        Objects.requireNonNull(ofEpochMilli, "instant");
        Objects.requireNonNull(a, "zone");
        return p0(j$.nio.file.attribute.p.f(ofEpochMilli.getEpochSecond() + a.e0().d(ofEpochMilli).l0(), 86400));
    }

    public static LocalDate now(ZoneId zoneId) {
        return n0(b.c(zoneId));
    }

    public static LocalDate o0(int i, k kVar, int i2) {
        j$.time.temporal.a.YEAR.e0(i);
        Objects.requireNonNull(kVar, "month");
        j$.time.temporal.a.DAY_OF_MONTH.e0(i2);
        return e0(i, kVar.getValue(), i2);
    }

    public static LocalDate of(int i, int i2, int i3) {
        j$.time.temporal.a.YEAR.e0(i);
        j$.time.temporal.a.MONTH_OF_YEAR.e0(i2);
        j$.time.temporal.a.DAY_OF_MONTH.e0(i3);
        return e0(i, i2, i3);
    }

    public static LocalDate ofYearDay(int i, int i2) {
        long j = i;
        j$.time.temporal.a.YEAR.e0(j);
        j$.time.temporal.a.DAY_OF_YEAR.e0(i2);
        boolean Z = j$.time.chrono.t.d.Z(j);
        if (i2 == 366 && !Z) {
            throw new RuntimeException("Invalid date 'DayOfYear 366' as '" + i + "' is not a leap year");
        }
        k g0 = k.g0(((i2 - 1) / 31) + 1);
        if (i2 > (g0.e0(Z) + g0.d0(Z)) - 1) {
            g0 = g0.h0();
        }
        return new LocalDate(i, g0.getValue(), (i2 - g0.d0(Z)) + 1);
    }

    public static LocalDate p0(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.e0(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        return new LocalDate(j$.time.temporal.a.YEAR.d0(j5 + j2 + (i2 / 10)), ((i2 + 2) % 12) + 1, (i - (((i2 * 306) + 5) / 10)) + 1);
    }

    public static LocalDate parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.g;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.e(charSequence, new j$.desugar.sun.nio.fs.n(2));
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static LocalDate u0(int i, int i2, int i3) {
        int i4;
        if (i2 != 2) {
            if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
                i3 = Math.min(i3, 30);
            }
        } else {
            if (j$.time.chrono.t.d.Z(i)) {
                i4 = 29;
            } else {
                i4 = 28;
            }
            i3 = Math.min(i3, i4);
        }
        return new LocalDate(i, i2, i3);
    }

    private Object writeReplace() {
        return new s((byte) 3, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.EPOCH_DAY) {
                return B();
            }
            if (oVar == j$.time.temporal.a.PROLEPTIC_MONTH) {
                return j0();
            }
            return g0(oVar);
        }
        return oVar.v(this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long B() {
        long j;
        long j2 = this.a;
        long j3 = this.b;
        long j4 = 365 * j2;
        if (j2 >= 0) {
            j = ((j2 + 399) / 400) + (((3 + j2) / 4) - ((99 + j2) / 100)) + j4;
        } else {
            j = j4 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))));
        }
        long j5 = (((367 * j3) - 362) / 12) + j + (this.c - 1);
        if (j3 > 2) {
            long j6 = j5 - 1;
            if (!Q()) {
                j5 -= 2;
            } else {
                j5 = j6;
            }
        }
        return j5 - 719528;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.f()) {
            return this;
        }
        return AbstractC0035h.j(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return AbstractC0035h.a(this, temporal);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.n K() {
        if (getYear() >= 1) {
            return j$.time.chrono.u.CE;
        }
        return j$.time.chrono.u.BCE;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean Q() {
        return j$.time.chrono.t.d.Z(this.a);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate R(TemporalAmount temporalAmount) {
        if (temporalAmount instanceof r) {
            r rVar = (r) temporalAmount;
            return r0(rVar.d()).plusDays(rVar.a());
        }
        Objects.requireNonNull(temporalAmount, "amountToAdd");
        return (LocalDate) temporalAmount.o(this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int X() {
        if (Q()) {
            return 366;
        }
        return 365;
    }

    @Override // java.lang.Comparable
    /* renamed from: Y */
    public final int compareTo(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return d0((LocalDate) chronoLocalDate);
        }
        return AbstractC0035h.b(this, chronoLocalDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.m a() {
        return j$.time.chrono.t.d;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    /* renamed from: atTime */
    public LocalDateTime E(LocalTime localTime) {
        return LocalDateTime.i0(this, localTime);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int d0(LocalDate localDate) {
        int i = this.a - localDate.a;
        if (i == 0) {
            int i2 = this.b - localDate.b;
            if (i2 == 0) {
                return this.c - localDate.c;
            }
            return i2;
        }
        return i;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof LocalDate) && d0((LocalDate) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        LocalDate f0 = f0(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            switch (h.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return f0.B() - B();
                case 2:
                    return (f0.B() - B()) / 7;
                case 3:
                    return m0(f0);
                case 4:
                    return m0(f0) / 12;
                case Barcode.PRODUCT /* 5 */:
                    return m0(f0) / 120;
                case Barcode.SMS /* 6 */:
                    return m0(f0) / 1200;
                case Barcode.TEXT /* 7 */:
                    return m0(f0) / 12000;
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return f0.A(aVar) - A(aVar);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return temporalUnit.o(this, f0);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        return AbstractC0035h.h(this, oVar);
    }

    public int getDayOfMonth() {
        return this.c;
    }

    public int getMonthValue() {
        return this.b;
    }

    public int getYear() {
        return this.a;
    }

    public final d h0() {
        return d.d0(((int) j$.nio.file.attribute.p.g(B() + 3, 7)) + 1);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i = this.a;
        return (((i << 11) + (this.b << 6)) + this.c) ^ (i & (-2048));
    }

    public final int i0() {
        return (k.g0(this.b).d0(Q()) + this.c) - 1;
    }

    public boolean isAfter(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            if (d0((LocalDate) chronoLocalDate) <= 0) {
                return false;
            }
            return true;
        } else if (B() <= chronoLocalDate.B()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isBefore(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            if (d0((LocalDate) chronoLocalDate) >= 0) {
                return false;
            }
            return true;
        } else if (B() >= chronoLocalDate.B()) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isEqual(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            if (d0((LocalDate) chronoLocalDate) != 0) {
                return false;
            }
            return true;
        } else if (B() != chronoLocalDate.B()) {
            return false;
        } else {
            return true;
        }
    }

    public final int k0() {
        short s = this.b;
        if (s != 2) {
            if (s != 4 && s != 6 && s != 9 && s != 11) {
                return 31;
            }
            return 30;
        } else if (Q()) {
            return 29;
        } else {
            return 28;
        }
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: l0 */
    public final LocalDate o(long j, ChronoUnit chronoUnit) {
        if (j == Long.MIN_VALUE) {
            return e(Long.MAX_VALUE, chronoUnit).e(1L, chronoUnit);
        }
        return e(-j, chronoUnit);
    }

    public LocalDate minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public LocalDate plusDays(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = this.c + j;
        if (j2 > 0) {
            short s = this.b;
            int i = this.a;
            if (j2 <= 28) {
                return new LocalDate(i, s, (int) j2);
            }
            if (j2 <= 59) {
                long k0 = k0();
                if (j2 <= k0) {
                    return new LocalDate(i, s, (int) j2);
                }
                if (s < 12) {
                    return new LocalDate(i, s + 1, (int) (j2 - k0));
                }
                int i2 = i + 1;
                j$.time.temporal.a.YEAR.e0(i2);
                return new LocalDate(i2, 1, (int) (j2 - k0));
            }
        }
        return p0(j$.nio.channels.c.h(B(), j));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: q0 */
    public final LocalDate e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (h.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return plusDays(j);
                case 2:
                    return s0(j);
                case 3:
                    return r0(j);
                case 4:
                    return t0(j);
                case Barcode.PRODUCT /* 5 */:
                    return t0(j$.nio.channels.c.l(j, 10));
                case Barcode.SMS /* 6 */:
                    return t0(j$.nio.channels.c.l(j, 100));
                case Barcode.TEXT /* 7 */:
                    return t0(j$.nio.channels.c.l(j, 1000));
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return d(j$.nio.channels.c.h(A(aVar), j), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return (LocalDate) temporalUnit.r(this, j);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return g0(oVar);
        }
        return j$.time.temporal.k.a(this, oVar);
    }

    public final LocalDate r0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        long j3 = 12;
        return u0(j$.time.temporal.a.YEAR.d0(j$.nio.file.attribute.p.f(j2, j3)), ((int) j$.nio.file.attribute.p.g(j2, j3)) + 1, this.c);
    }

    public final LocalDate s0(long j) {
        return plusDays(j$.nio.channels.c.l(j, 7));
    }

    public final LocalDate t0(long j) {
        if (j == 0) {
            return this;
        }
        return u0(j$.time.temporal.a.YEAR.d0(this.a + j), this.b, this.c);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public String toString() {
        String str;
        int i = this.a;
        int abs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (abs < 1000) {
            if (i < 0) {
                sb.append(i - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        }
        String str2 = "-";
        short s = this.b;
        if (s >= 10) {
            str = "-";
        } else {
            str = "-0";
        }
        sb.append(str);
        sb.append((int) s);
        short s2 = this.c;
        if (s2 < 10) {
            str2 = "-0";
        }
        sb.append(str2);
        sb.append((int) s2);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: v0 */
    public final LocalDate d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            aVar.e0(j);
            int i = h.a[aVar.ordinal()];
            short s = this.c;
            short s2 = this.b;
            int i2 = this.a;
            switch (i) {
                case 1:
                    int i3 = (int) j;
                    if (s == i3) {
                        return this;
                    }
                    return of(i2, s2, i3);
                case 2:
                    return x0((int) j);
                case 3:
                    return s0(j - A(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
                case 4:
                    if (i2 < 1) {
                        j = 1 - j;
                    }
                    return y0((int) j);
                case Barcode.PRODUCT /* 5 */:
                    return plusDays(j - h0().getValue());
                case Barcode.SMS /* 6 */:
                    return plusDays(j - A(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case Barcode.TEXT /* 7 */:
                    return plusDays(j - A(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case 8:
                    return p0(j);
                case Barcode.WIFI /* 9 */:
                    return s0(j - A(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
                case Barcode.GEO /* 10 */:
                    int i4 = (int) j;
                    if (s2 == i4) {
                        return this;
                    }
                    j$.time.temporal.a.MONTH_OF_YEAR.e0(i4);
                    return u0(i2, i4, s);
                case Barcode.CALENDAR_EVENT /* 11 */:
                    return r0(j - j0());
                case Barcode.DRIVER_LICENSE /* 12 */:
                    return y0((int) j);
                case Barcode.BOARDING_PASS /* 13 */:
                    if (A(j$.time.temporal.a.ERA) == j) {
                        return this;
                    }
                    return y0(1 - i2);
                default:
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
            }
        }
        return (LocalDate) oVar.A(this, j);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        long j;
        long j2;
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            if (aVar.J()) {
                int i = h.a[aVar.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return ((j$.time.temporal.a) oVar).o();
                            }
                            if (getYear() <= 0) {
                                j2 = 1000000000;
                            } else {
                                j2 = 999999999;
                            }
                            return j$.time.temporal.r.j(1L, j2);
                        }
                        if (k.g0(this.b) == k.FEBRUARY && !Q()) {
                            j = 4;
                        } else {
                            j = 5;
                        }
                        return j$.time.temporal.r.j(1L, j);
                    }
                    return j$.time.temporal.r.j(1L, X());
                }
                return j$.time.temporal.r.j(1L, k0());
            }
            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        return oVar.G(this);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: w0 */
    public final LocalDate v(j$.time.temporal.l lVar) {
        if (lVar instanceof LocalDate) {
            return (LocalDate) lVar;
        }
        return (LocalDate) lVar.J(this);
    }

    public final LocalDate x0(int i) {
        if (i0() == i) {
            return this;
        }
        return ofYearDay(this.a, i);
    }

    public final LocalDate y0(int i) {
        if (this.a == i) {
            return this;
        }
        j$.time.temporal.a.YEAR.e0(i);
        return u0(i, this.b, this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z0(DataOutput dataOutput) {
        dataOutput.writeInt(this.a);
        dataOutput.writeByte(this.b);
        dataOutput.writeByte(this.c);
    }
}
