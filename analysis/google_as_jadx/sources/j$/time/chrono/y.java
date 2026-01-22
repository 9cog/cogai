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
/* loaded from: classes2.dex */
public final class y extends AbstractC0030c {
    static final LocalDate d = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private final transient LocalDate a;
    private transient z b;
    private transient int c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(LocalDate localDate) {
        if (!localDate.isBefore(d)) {
            z h = z.h(localDate);
            this.b = h;
            this.c = (localDate.getYear() - h.n().getYear()) + 1;
            this.a = localDate;
            return;
        }
        throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
    }

    private y l0(LocalDate localDate) {
        if (localDate.equals(this.a)) {
            return this;
        }
        return new y(localDate);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 4, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = x.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = this.c;
            z zVar = this.b;
            LocalDate localDate = this.a;
            switch (i) {
                case 2:
                    if (i2 == 1) {
                        return (localDate.i0() - zVar.n().i0()) + 1;
                    }
                    return localDate.i0();
                case 3:
                    return i2;
                case 4:
                case Barcode.PRODUCT /* 5 */:
                case Barcode.SMS /* 6 */:
                case Barcode.TEXT /* 7 */:
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                case 8:
                    return zVar.getValue();
                default:
                    return localDate.A(oVar);
            }
        }
        return oVar.v(this);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final long B() {
        return this.a.B();
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final InterfaceC0031d E(LocalTime localTime) {
        return C0033f.e0(this, localTime);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final n K() {
        return this.b;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate R(TemporalAmount temporalAmount) {
        return (y) super.R(temporalAmount);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate V(long j, TemporalUnit temporalUnit) {
        return (y) super.o(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final int X() {
        int X;
        z zVar = this.b;
        z p = zVar.p();
        LocalDate localDate = this.a;
        if (p != null && p.n().getYear() == localDate.getYear()) {
            X = p.n().i0() - 1;
        } else {
            X = localDate.X();
        }
        if (this.c == 1) {
            return X - (zVar.n().i0() - 1);
        }
        return X;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final m a() {
        return w.d;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate e(long j, TemporalUnit temporalUnit) {
        return (y) super.e(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.a.equals(((y) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate f0(long j) {
        return l0(this.a.plusDays(j));
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || oVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || oVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).J();
        }
        if (oVar == null || !oVar.w(this)) {
            return false;
        }
        return true;
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate g0(long j) {
        return l0(this.a.r0(j));
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate h0(long j) {
        return l0(this.a.t0(j));
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        w.d.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    public final z i0() {
        return this.b;
    }

    public final y j0(long j, ChronoUnit chronoUnit) {
        return (y) super.e(j, (TemporalUnit) chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    /* renamed from: k0 */
    public final y d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            if (A(aVar) == j) {
                return this;
            }
            int[] iArr = x.a;
            int i = iArr[aVar.ordinal()];
            LocalDate localDate = this.a;
            if (i == 3 || i == 8 || i == 9) {
                w wVar = w.d;
                int a = wVar.T(aVar).a(j, aVar);
                int i2 = iArr[aVar.ordinal()];
                if (i2 != 3) {
                    if (i2 != 8) {
                        if (i2 == 9) {
                            return l0(localDate.y0(a));
                        }
                    } else {
                        return l0(localDate.y0(wVar.h(z.s(a), this.c)));
                    }
                } else {
                    return l0(localDate.y0(wVar.h(this.b, a)));
                }
            }
            return l0(localDate.d(j, oVar));
        }
        return (y) super.d(j, oVar);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate l(j$.time.temporal.l lVar) {
        return (y) super.v(lVar);
    }

    public final y m0(j$.time.temporal.n nVar) {
        return (y) super.v(nVar);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        return (y) super.o(j, chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        return (y) super.v(localDate);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (g(oVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
                int i = x.a[aVar.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return w.d.T(aVar);
                        }
                        z zVar = this.b;
                        int year = zVar.n().getYear();
                        z p = zVar.p();
                        if (p != null) {
                            return j$.time.temporal.r.j(1L, (p.n().getYear() - year) + 1);
                        }
                        return j$.time.temporal.r.j(1L, 999999999 - year);
                    }
                    return j$.time.temporal.r.j(1L, X());
                }
                return j$.time.temporal.r.j(1L, this.a.k0());
            }
            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        return oVar.G(this);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal e(long j, TemporalUnit temporalUnit) {
        return (y) super.e(j, temporalUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(z zVar, int i, LocalDate localDate) {
        if (!localDate.isBefore(d)) {
            this.b = zVar;
            this.c = i;
            this.a = localDate;
            return;
        }
        throw new RuntimeException("JapaneseDate before Meiji 6 is not supported");
    }
}
