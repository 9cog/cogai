package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.chrono.AbstractC0035h;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class LocalTime implements Temporal, j$.time.temporal.l, Comparable<LocalTime>, Serializable {
    public static final LocalTime NOON;
    public static final LocalTime e;
    public static final LocalTime f;
    public static final LocalTime g;
    private static final LocalTime[] h = new LocalTime[24];
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte a;
    private final byte b;
    private final byte c;
    private final int d;

    static {
        int i = 0;
        while (true) {
            LocalTime[] localTimeArr = h;
            if (i < localTimeArr.length) {
                localTimeArr[i] = new LocalTime(i, 0, 0, 0);
                i++;
            } else {
                LocalTime localTime = localTimeArr[0];
                g = localTime;
                NOON = localTimeArr[12];
                e = localTime;
                f = new LocalTime(23, 59, 59, 999999999);
                return;
            }
        }
    }

    private LocalTime(int i, int i2, int i3, int i4) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = (byte) i3;
        this.d = i4;
    }

    private static LocalTime e0(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return h[i];
        }
        return new LocalTime(i, i2, i3, i4);
    }

    public static LocalTime f0(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalTime localTime = (LocalTime) temporalAccessor.G(j$.time.temporal.k.g());
        if (localTime != null) {
            return localTime;
        }
        throw new RuntimeException(f.d("Unable to obtain LocalTime from TemporalAccessor: ", String.valueOf(temporalAccessor), " of type ", temporalAccessor.getClass().getName()));
    }

    private int g0(j$.time.temporal.o oVar) {
        int i = j.a[((j$.time.temporal.a) oVar).ordinal()];
        byte b = this.b;
        int i2 = this.d;
        byte b2 = this.a;
        switch (i) {
            case 1:
                return i2;
            case 2:
                throw new RuntimeException("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i2 / 1000;
            case 4:
                throw new RuntimeException("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case Barcode.PRODUCT /* 5 */:
                return i2 / 1000000;
            case Barcode.SMS /* 6 */:
                return (int) (u0() / 1000000);
            case Barcode.TEXT /* 7 */:
                return this.c;
            case 8:
                return v0();
            case Barcode.WIFI /* 9 */:
                return b;
            case Barcode.GEO /* 10 */:
                return (b2 * 60) + b;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return b2 % 12;
            case Barcode.DRIVER_LICENSE /* 12 */:
                int i3 = b2 % 12;
                if (i3 % 12 == 0) {
                    return 12;
                }
                return i3;
            case Barcode.BOARDING_PASS /* 13 */:
                return b2;
            case 14:
                if (b2 == 0) {
                    return 24;
                }
                return b2;
            case 15:
                return b2 / 12;
            default:
                throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
    }

    public static LocalTime k0(int i) {
        j$.time.temporal.a.HOUR_OF_DAY.e0(i);
        return h[i];
    }

    public static LocalTime l0(int i, int i2, int i3, int i4) {
        j$.time.temporal.a.HOUR_OF_DAY.e0(i);
        j$.time.temporal.a.MINUTE_OF_HOUR.e0(i2);
        j$.time.temporal.a.SECOND_OF_MINUTE.e0(i3);
        j$.time.temporal.a.NANO_OF_SECOND.e0(i4);
        return e0(i, i2, i3, i4);
    }

    public static LocalTime m0(long j) {
        j$.time.temporal.a.NANO_OF_DAY.e0(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (i * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (i2 * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return e0(i, i2, i3, (int) (j3 - (i3 * 1000000000)));
    }

    public static LocalTime n0(long j) {
        j$.time.temporal.a.SECOND_OF_DAY.e0(j);
        int i = (int) (j / 3600);
        long j2 = j - (i * 3600);
        int i2 = (int) (j2 / 60);
        return e0(i, i2, (int) (j2 - (i2 * 60)), 0);
    }

    public static LocalTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.h;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalTime) dateTimeFormatter.e(charSequence, new j$.desugar.sun.nio.fs.n(3));
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public static LocalTime t0(ObjectInput objectInput) {
        byte b;
        int i;
        byte b2;
        int readByte = objectInput.readByte();
        byte b3 = 0;
        if (readByte < 0) {
            readByte = ~readByte;
            b2 = 0;
        } else {
            byte readByte2 = objectInput.readByte();
            if (readByte2 < 0) {
                ?? r5 = ~readByte2;
                i = 0;
                b3 = r5;
                b = 0;
            } else {
                byte readByte3 = objectInput.readByte();
                if (readByte3 < 0) {
                    b3 = readByte2;
                    b2 = ~readByte3;
                } else {
                    int readInt = objectInput.readInt();
                    b = readByte3;
                    i = readInt;
                    b3 = readByte2;
                }
            }
            return l0(readByte, b3, b, i);
        }
        i = 0;
        b = b2;
        return l0(readByte, b3, b, i);
    }

    private Object writeReplace() {
        return new s((byte) 4, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.NANO_OF_DAY) {
                return u0();
            }
            if (oVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return u0() / 1000;
            }
            return g0(oVar);
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.e() || pVar == j$.time.temporal.k.l() || pVar == j$.time.temporal.k.k() || pVar == j$.time.temporal.k.i()) {
            return null;
        }
        if (pVar == j$.time.temporal.k.g()) {
            return this;
        }
        if (pVar == j$.time.temporal.k.f()) {
            return null;
        }
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.NANOS;
        }
        return pVar.h(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(u0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: d0 */
    public final int compareTo(LocalTime localTime) {
        int compare = Integer.compare(this.a, localTime.a);
        if (compare == 0) {
            int compare2 = Integer.compare(this.b, localTime.b);
            if (compare2 == 0) {
                int compare3 = Integer.compare(this.c, localTime.c);
                if (compare3 == 0) {
                    return Integer.compare(this.d, localTime.d);
                }
                return compare3;
            }
            return compare2;
        }
        return compare;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalTime)) {
            return false;
        }
        LocalTime localTime = (LocalTime) obj;
        if (this.a == localTime.a && this.b == localTime.b && this.c == localTime.c && this.d == localTime.d) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        LocalTime f0 = f0(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long u0 = f0.u0() - u0();
            switch (j.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return u0;
                case 2:
                    return u0 / 1000;
                case 3:
                    return u0 / 1000000;
                case 4:
                    return u0 / 1000000000;
                case Barcode.PRODUCT /* 5 */:
                    return u0 / 60000000000L;
                case Barcode.SMS /* 6 */:
                    return u0 / 3600000000000L;
                case Barcode.TEXT /* 7 */:
                    return u0 / 43200000000000L;
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return temporalUnit.o(this, f0);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).f0();
        }
        if (oVar != null && oVar.w(this)) {
            return true;
        }
        return false;
    }

    public int getHour() {
        return this.a;
    }

    public final int h0() {
        return this.b;
    }

    public final int hashCode() {
        long u0 = u0();
        return (int) (u0 ^ (u0 >>> 32));
    }

    public final int i0() {
        return this.d;
    }

    public final int j0() {
        return this.c;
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
    public final LocalTime e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (j.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return r0(j);
                case 2:
                    return r0((j % 86400000000L) * 1000);
                case 3:
                    return r0((j % 86400000) * 1000000);
                case 4:
                    return s0(j);
                case Barcode.PRODUCT /* 5 */:
                    return q0(j);
                case Barcode.SMS /* 6 */:
                    return p0(j);
                case Barcode.TEXT /* 7 */:
                    return p0((j % 2) * 12);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return (LocalTime) temporalUnit.r(this, j);
    }

    public final LocalTime p0(long j) {
        if (j == 0) {
            return this;
        }
        return e0(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    public final LocalTime q0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.a * 60) + this.b;
        int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
        if (i == i2) {
            return this;
        }
        return e0(i2 / 60, i2 % 60, this.c, this.d);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return g0(oVar);
        }
        return j$.time.temporal.k.a(this, oVar);
    }

    public final LocalTime r0(long j) {
        if (j == 0) {
            return this;
        }
        long u0 = u0();
        long j2 = (((j % 86400000000000L) + u0) + 86400000000000L) % 86400000000000L;
        if (u0 == j2) {
            return this;
        }
        return e0((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
    }

    public final LocalTime s0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.b * 60) + (this.a * 3600) + this.c;
        int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
        if (i == i2) {
            return this;
        }
        return e0(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.d);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        if (b < 10) {
            str = "0";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append((int) b);
        String str3 = ":";
        byte b2 = this.b;
        if (b2 >= 10) {
            str2 = ":";
        } else {
            str2 = ":0";
        }
        sb.append(str2);
        sb.append((int) b2);
        byte b3 = this.c;
        int i = this.d;
        if (b3 > 0 || i > 0) {
            if (b3 < 10) {
                str3 = ":0";
            }
            sb.append(str3);
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % 1000000 == 0) {
                    sb.append(Integer.toString((i / 1000000) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    public final long u0() {
        return (this.c * 1000000000) + (this.b * 60000000000L) + (this.a * 3600000000000L) + this.d;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        localDate.getClass();
        return (LocalTime) AbstractC0035h.a(localDate, this);
    }

    public final int v0() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.d(this, oVar);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: w0 */
    public final LocalTime d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            aVar.e0(j);
            int i = j.a[aVar.ordinal()];
            byte b = this.b;
            byte b2 = this.c;
            int i2 = this.d;
            byte b3 = this.a;
            switch (i) {
                case 1:
                    return x0((int) j);
                case 2:
                    return m0(j);
                case 3:
                    return x0(((int) j) * 1000);
                case 4:
                    return m0(j * 1000);
                case Barcode.PRODUCT /* 5 */:
                    return x0(((int) j) * 1000000);
                case Barcode.SMS /* 6 */:
                    return m0(j * 1000000);
                case Barcode.TEXT /* 7 */:
                    int i3 = (int) j;
                    if (b2 == i3) {
                        return this;
                    }
                    j$.time.temporal.a.SECOND_OF_MINUTE.e0(i3);
                    return e0(b3, b, i3, i2);
                case 8:
                    return s0(j - v0());
                case Barcode.WIFI /* 9 */:
                    int i4 = (int) j;
                    if (b == i4) {
                        return this;
                    }
                    j$.time.temporal.a.MINUTE_OF_HOUR.e0(i4);
                    return e0(b3, i4, b2, i2);
                case Barcode.GEO /* 10 */:
                    return q0(j - ((b3 * 60) + b));
                case Barcode.CALENDAR_EVENT /* 11 */:
                    return p0(j - (b3 % 12));
                case Barcode.DRIVER_LICENSE /* 12 */:
                    if (j == 12) {
                        j = 0;
                    }
                    return p0(j - (b3 % 12));
                case Barcode.BOARDING_PASS /* 13 */:
                    int i5 = (int) j;
                    if (b3 == i5) {
                        return this;
                    }
                    j$.time.temporal.a.HOUR_OF_DAY.e0(i5);
                    return e0(i5, b, b2, i2);
                case 14:
                    if (j == 24) {
                        j = 0;
                    }
                    int i6 = (int) j;
                    if (b3 == i6) {
                        return this;
                    }
                    j$.time.temporal.a.HOUR_OF_DAY.e0(i6);
                    return e0(i6, b, b2, i2);
                case 15:
                    return p0((j - (b3 / 12)) * 12);
                default:
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
            }
        }
        return (LocalTime) oVar.A(this, j);
    }

    public final LocalTime x0(int i) {
        if (this.d == i) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.e0(i);
        return e0(this.a, this.b, this.c, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y0(DataOutput dataOutput) {
        byte b = this.c;
        byte b2 = this.a;
        byte b3 = this.b;
        int i = this.d;
        if (i == 0) {
            if (b == 0) {
                if (b3 == 0) {
                    dataOutput.writeByte(~b2);
                    return;
                }
                dataOutput.writeByte(b2);
                dataOutput.writeByte(~b3);
                return;
            }
            dataOutput.writeByte(b2);
            dataOutput.writeByte(b3);
            dataOutput.writeByte(~b);
            return;
        }
        dataOutput.writeByte(b2);
        dataOutput.writeByte(b3);
        dataOutput.writeByte(b);
        dataOutput.writeInt(i);
    }
}
