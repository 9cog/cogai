package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.chrono.AbstractC0035h;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.InterfaceC0031d;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class LocalDateTime implements Temporal, j$.time.temporal.l, InterfaceC0031d, Serializable {
    public static final LocalDateTime c = i0(LocalDate.d, LocalTime.e);
    public static final LocalDateTime d = i0(LocalDate.e, LocalTime.f);
    private static final long serialVersionUID = 6207766400415563566L;
    private final LocalDate a;
    private final LocalTime b;

    private LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.a = localDate;
        this.b = localTime;
    }

    private int d0(LocalDateTime localDateTime) {
        int d0 = this.a.d0(localDateTime.c());
        if (d0 == 0) {
            return this.b.compareTo(localDateTime.b);
        }
        return d0;
    }

    public static LocalDateTime e0(Temporal temporal) {
        if (temporal instanceof LocalDateTime) {
            return (LocalDateTime) temporal;
        }
        if (temporal instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporal).O();
        }
        if (temporal instanceof o) {
            return ((o) temporal).h0();
        }
        try {
            return new LocalDateTime(LocalDate.f0(temporal), LocalTime.f0(temporal));
        } catch (c e) {
            throw new RuntimeException(f.d("Unable to obtain LocalDateTime from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
        }
    }

    public static LocalDateTime h0(int i) {
        return new LocalDateTime(LocalDate.of(i, 12, 31), LocalTime.k0(0));
    }

    public static LocalDateTime i0(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    public static LocalDateTime j0(long j, int i, ZoneOffset zoneOffset) {
        long l0;
        long j2;
        Objects.requireNonNull(zoneOffset, "offset");
        long j3 = i;
        j$.time.temporal.a.NANO_OF_SECOND.e0(j3);
        return new LocalDateTime(LocalDate.p0(j$.nio.file.attribute.p.f(j + zoneOffset.l0(), 86400)), LocalTime.m0((((int) j$.nio.file.attribute.p.g(l0, j2)) * 1000000000) + j3));
    }

    private LocalDateTime n0(LocalDate localDate, long j, long j2, long j3, long j4) {
        LocalTime localTime = this.b;
        if ((j | j2 | j3 | j4) == 0) {
            return q0(localDate, localTime);
        }
        long j5 = j / 24;
        long j6 = j5 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long j7 = 1;
        long j8 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
        long u0 = localTime.u0();
        long j9 = (j8 * j7) + u0;
        long f = j$.nio.file.attribute.p.f(j9, 86400000000000L) + (j6 * j7);
        long g = j$.nio.file.attribute.p.g(j9, 86400000000000L);
        if (g != u0) {
            localTime = LocalTime.m0(g);
        }
        return q0(localDate.plusDays(f), localTime);
    }

    public static LocalDateTime now(ZoneId zoneId) {
        b c2 = b.c(zoneId);
        Objects.requireNonNull(c2, "clock");
        ((a) c2).getClass();
        Instant ofEpochMilli = Instant.ofEpochMilli(System.currentTimeMillis());
        return j0(ofEpochMilli.getEpochSecond(), ofEpochMilli.getNano(), c2.a().e0().d(ofEpochMilli));
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.l0(i4, i5, i6, i7));
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return j0(instant.getEpochSecond(), instant.getNano(), zoneId.e0().d(instant));
    }

    private LocalDateTime q0(LocalDate localDate, LocalTime localTime) {
        if (this.a == localDate && this.b == localTime) {
            return this;
        }
        return new LocalDateTime(localDate, localTime);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 5, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).f0()) {
                return this.b.A(oVar);
            }
            return this.a.A(oVar);
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.f()) {
            return this.a;
        }
        return AbstractC0035h.k(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(((LocalDate) c()).B(), j$.time.temporal.a.EPOCH_DAY).d(b().u0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: N */
    public final int compareTo(InterfaceC0031d interfaceC0031d) {
        if (interfaceC0031d instanceof LocalDateTime) {
            return d0((LocalDateTime) interfaceC0031d);
        }
        return AbstractC0035h.c(this, interfaceC0031d);
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final j$.time.chrono.m a() {
        return ((LocalDate) c()).a();
    }

    @Override // j$.time.chrono.InterfaceC0031d
    /* renamed from: atZone */
    public ZonedDateTime q(ZoneId zoneId) {
        return ZonedDateTime.k0(this, zoneId, null);
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final LocalTime b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDateTime)) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        if (this.a.equals(localDateTime.a) && this.b.equals(localDateTime.b)) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        boolean z;
        long j;
        long j2;
        LocalDateTime e0 = e0(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            if (((ChronoUnit) temporalUnit).compareTo(ChronoUnit.DAYS) < 0) {
                z = true;
            } else {
                z = false;
            }
            LocalTime localTime = this.b;
            ChronoLocalDate chronoLocalDate = this.a;
            if (z) {
                LocalDate localDate = e0.a;
                chronoLocalDate.getClass();
                long B = localDate.B() - chronoLocalDate.B();
                LocalTime localTime2 = e0.b;
                int i = (B > 0L ? 1 : (B == 0L ? 0 : -1));
                if (i == 0) {
                    return localTime.f(localTime2, temporalUnit);
                }
                long u0 = localTime2.u0() - localTime.u0();
                if (i > 0) {
                    j = B - 1;
                    j2 = u0 + 86400000000000L;
                } else {
                    j = B + 1;
                    j2 = u0 - 86400000000000L;
                }
                switch (i.a[((ChronoUnit) temporalUnit).ordinal()]) {
                    case 1:
                        j = j$.nio.channels.c.l(j, 86400000000000L);
                        break;
                    case 2:
                        j = j$.nio.channels.c.l(j, 86400000000L);
                        j2 /= 1000;
                        break;
                    case 3:
                        j = j$.nio.channels.c.l(j, 86400000L);
                        j2 /= 1000000;
                        break;
                    case 4:
                        j = j$.nio.channels.c.l(j, 86400);
                        j2 /= 1000000000;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        j = j$.nio.channels.c.l(j, 1440);
                        j2 /= 60000000000L;
                        break;
                    case Barcode.SMS /* 6 */:
                        j = j$.nio.channels.c.l(j, 24);
                        j2 /= 3600000000000L;
                        break;
                    case Barcode.TEXT /* 7 */:
                        j = j$.nio.channels.c.l(j, 2);
                        j2 /= 43200000000000L;
                        break;
                }
                return j$.nio.channels.c.h(j, j2);
            }
            LocalDate localDate2 = e0.a;
            boolean isAfter = localDate2.isAfter(chronoLocalDate);
            LocalTime localTime3 = e0.b;
            if (isAfter && localTime3.compareTo(localTime) < 0) {
                localDate2 = localDate2.minusDays(1L);
            } else if (localDate2.isBefore(chronoLocalDate) && localTime3.compareTo(localTime) > 0) {
                localDate2 = localDate2.plusDays(1L);
            }
            return chronoLocalDate.f(localDate2, temporalUnit);
        }
        return temporalUnit.o(this, e0);
    }

    public final boolean f0(LocalDateTime localDateTime) {
        if (localDateTime instanceof LocalDateTime) {
            if (d0(localDateTime) <= 0) {
                return false;
            }
            return true;
        }
        int i = (c().B() > localDateTime.c().B() ? 1 : (c().B() == localDateTime.c().B() ? 0 : -1));
        if (i <= 0 && (i != 0 || this.b.u0() <= localDateTime.b.u0())) {
            return false;
        }
        return true;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            if (aVar.J() || aVar.f0()) {
                return true;
            }
            return false;
        } else if (oVar != null && oVar.w(this)) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean g0(LocalDateTime localDateTime) {
        if (localDateTime instanceof LocalDateTime) {
            if (d0(localDateTime) >= 0) {
                return false;
            }
            return true;
        }
        int i = (c().B() > localDateTime.c().B() ? 1 : (c().B() == localDateTime.c().B() ? 0 : -1));
        if (i >= 0 && (i != 0 || this.b.u0() >= localDateTime.b.u0())) {
            return false;
        }
        return true;
    }

    public int getDayOfMonth() {
        return this.a.getDayOfMonth();
    }

    public int getHour() {
        return this.b.getHour();
    }

    public int getMinute() {
        return this.b.h0();
    }

    public int getMonthValue() {
        return this.a.getMonthValue();
    }

    public int getNano() {
        return this.b.i0();
    }

    public int getSecond() {
        return this.b.j0();
    }

    public int getYear() {
        return this.a.getYear();
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: k0 */
    public final LocalDateTime e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (i.a[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return n0(this.a, 0L, 0L, 0L, j);
                case 2:
                    LocalDateTime l0 = l0(j / 86400000000L);
                    return l0.n0(l0.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
                case 3:
                    LocalDateTime l02 = l0(j / 86400000);
                    return l02.n0(l02.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
                case 4:
                    return m0(j);
                case Barcode.PRODUCT /* 5 */:
                    return n0(this.a, 0L, j, 0L, 0L);
                case Barcode.SMS /* 6 */:
                    return n0(this.a, j, 0L, 0L, 0L);
                case Barcode.TEXT /* 7 */:
                    LocalDateTime l03 = l0(j / 256);
                    return l03.n0(l03.a, (j % 256) * 12, 0L, 0L, 0L);
                default:
                    return q0(this.a.e(j, temporalUnit), this.b);
            }
        }
        return (LocalDateTime) temporalUnit.r(this, j);
    }

    public final LocalDateTime l0(long j) {
        return q0(this.a.plusDays(j), this.b);
    }

    public final LocalDateTime m0(long j) {
        return n0(this.a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        if (j == Long.MIN_VALUE) {
            return e(Long.MAX_VALUE, chronoUnit).e(1L, chronoUnit);
        }
        return e(-j, chronoUnit);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: o0 */
    public final LocalDateTime d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            boolean f0 = ((j$.time.temporal.a) oVar).f0();
            LocalTime localTime = this.b;
            LocalDate localDate = this.a;
            if (f0) {
                return q0(localDate, localTime.d(j, oVar));
            }
            return q0(localDate.d(j, oVar), localTime);
        }
        return (LocalDateTime) oVar.A(this, j);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: p0 */
    public final LocalDateTime v(LocalDate localDate) {
        if (localDate instanceof LocalDate) {
            return q0(localDate, this.b);
        }
        localDate.getClass();
        return (LocalDateTime) AbstractC0035h.a(localDate, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).f0()) {
                return this.b.r(oVar);
            }
            return this.a.r(oVar);
        }
        return j$.time.temporal.k.a(this, oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r0(DataOutput dataOutput) {
        this.a.z0(dataOutput);
        this.b.y0(dataOutput);
    }

    @Override // j$.time.chrono.InterfaceC0031d
    /* renamed from: toLocalDate */
    public LocalDate c() {
        return this.a;
    }

    public final String toString() {
        String localDate = this.a.toString();
        String localTime = this.b.toString();
        return localDate + "T" + localTime;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).f0()) {
                LocalTime localTime = this.b;
                localTime.getClass();
                return j$.time.temporal.k.d(localTime, oVar);
            }
            return this.a.w(oVar);
        }
        return oVar.G(this);
    }
}
