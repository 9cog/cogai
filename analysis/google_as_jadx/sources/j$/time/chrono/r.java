package j$.time.chrono;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
/* loaded from: classes2.dex */
public final class r extends AbstractC0030c {
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient p a;
    private final transient int b;
    private final transient int c;
    private final transient int d;

    private r(p pVar, int i, int i2, int i3) {
        pVar.j0(i, i2, i3);
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    private int i0() {
        return this.a.i0(this.b, this.c) + this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r j0(p pVar, int i, int i2, int i3) {
        return new r(pVar, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r k0(p pVar, long j) {
        return new r(pVar, j);
    }

    private r n0(int i, int i2, int i3) {
        p pVar = this.a;
        int l0 = pVar.l0(i, i2);
        if (i3 > l0) {
            i3 = l0;
        }
        return new r(pVar, i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 6, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = q.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = this.c;
            int i3 = 1;
            int i4 = this.d;
            int i5 = this.b;
            switch (i) {
                case 1:
                    return i4;
                case 2:
                    return i0();
                case 3:
                    return ((i4 - 1) / 7) + 1;
                case 4:
                    return ((int) j$.nio.file.attribute.p.g(B() + 3, 7)) + 1;
                case Barcode.PRODUCT /* 5 */:
                    return ((i4 - 1) % 7) + 1;
                case Barcode.SMS /* 6 */:
                    return ((i0() - 1) % 7) + 1;
                case Barcode.TEXT /* 7 */:
                    return B();
                case 8:
                    return ((i0() - 1) / 7) + 1;
                case Barcode.WIFI /* 9 */:
                    return i2;
                case Barcode.GEO /* 10 */:
                    return ((i5 * 12) + i2) - 1;
                case Barcode.CALENDAR_EVENT /* 11 */:
                    return i5;
                case Barcode.DRIVER_LICENSE /* 12 */:
                    return i5;
                case Barcode.BOARDING_PASS /* 13 */:
                    if (i5 <= 1) {
                        i3 = 0;
                    }
                    return i3;
                default:
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
            }
        }
        return oVar.v(this);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final long B() {
        return this.a.j0(this.b, this.c, this.d);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final InterfaceC0031d E(LocalTime localTime) {
        return C0033f.e0(this, localTime);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final n K() {
        return s.AH;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final boolean Q() {
        return this.a.Z(this.b);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate R(TemporalAmount temporalAmount) {
        return (r) super.R(temporalAmount);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate V(long j, TemporalUnit temporalUnit) {
        return (r) super.o(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final int X() {
        return this.a.m0(this.b);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final m a() {
        return this.a;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate e(long j, TemporalUnit temporalUnit) {
        return (r) super.e(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.b == rVar.b && this.c == rVar.c && this.d == rVar.d && this.a.equals(rVar.a)) {
            return true;
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate h0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = this.b + ((int) j);
        int i = (int) j2;
        if (j2 == i) {
            return n0(i, this.c, this.d);
        }
        throw new ArithmeticException();
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        int hashCode = this.a.n().hashCode();
        int i = this.b;
        return (hashCode ^ (i & (-2048))) ^ (((i << 11) + (this.c << 6)) + this.d);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate l(j$.time.temporal.l lVar) {
        return (r) super.v(lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0030c
    /* renamed from: l0 */
    public final r f0(long j) {
        return new r(this.a, B() + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0030c
    /* renamed from: m0 */
    public final r g0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.b * 12) + (this.c - 1) + j;
        return n0(this.a.f0(j$.nio.file.attribute.p.f(j2, 12L)), ((int) j$.nio.file.attribute.p.g(j2, 12L)) + 1, this.d);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        return (r) super.o(j, chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    /* renamed from: o0 */
    public final r d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            p pVar = this.a;
            pVar.T(aVar).b(j, aVar);
            int i = (int) j;
            int i2 = q.a[aVar.ordinal()];
            int i3 = this.d;
            int i4 = this.c;
            int i5 = this.b;
            switch (i2) {
                case 1:
                    return n0(i5, i4, i);
                case 2:
                    return f0(Math.min(i, X()) - i0());
                case 3:
                    return f0((j - A(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
                case 4:
                    return f0(j - (((int) j$.nio.file.attribute.p.g(B() + 3, 7)) + 1));
                case Barcode.PRODUCT /* 5 */:
                    return f0(j - A(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                case Barcode.SMS /* 6 */:
                    return f0(j - A(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                case Barcode.TEXT /* 7 */:
                    return new r(pVar, j);
                case 8:
                    return f0((j - A(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
                case Barcode.WIFI /* 9 */:
                    return n0(i5, i, i3);
                case Barcode.GEO /* 10 */:
                    return g0(j - (((i5 * 12) + i4) - 1));
                case Barcode.CALENDAR_EVENT /* 11 */:
                    if (i5 < 1) {
                        i = 1 - i;
                    }
                    return n0(i, i4, i3);
                case Barcode.DRIVER_LICENSE /* 12 */:
                    return n0(i, i4, i3);
                case Barcode.BOARDING_PASS /* 13 */:
                    return n0(1 - i5, i4, i3);
                default:
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
            }
        }
        return (r) super.d(j, oVar);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        return (r) super.v(localDate);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (AbstractC0035h.h(this, oVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
                int i = q.a[aVar.ordinal()];
                p pVar = this.a;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return pVar.T(aVar);
                        }
                        return j$.time.temporal.r.j(1L, 5L);
                    }
                    return j$.time.temporal.r.j(1L, X());
                }
                return j$.time.temporal.r.j(1L, pVar.l0(this.b, this.c));
            }
            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        return oVar.G(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.a);
        objectOutput.writeInt(j$.time.temporal.k.a(this, j$.time.temporal.a.YEAR));
        objectOutput.writeByte(j$.time.temporal.k.a(this, j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(j$.time.temporal.k.a(this, j$.time.temporal.a.DAY_OF_MONTH));
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal e(long j, TemporalUnit temporalUnit) {
        return (r) super.e(j, temporalUnit);
    }

    private r(p pVar, long j) {
        int[] k0 = pVar.k0((int) j);
        this.a = pVar;
        this.b = k0[0];
        this.c = k0[1];
        this.d = k0[2];
    }
}
