package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
/* loaded from: classes2.dex */
public final class J extends AbstractC0030c {
    private static final long serialVersionUID = -8722293800195731463L;
    private final transient LocalDate a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public J(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.a = localDate;
    }

    private int i0() {
        return this.a.getYear() + 543;
    }

    private J k0(LocalDate localDate) {
        if (localDate.equals(this.a)) {
            return this;
        }
        return new J(localDate);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 8, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = I.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = 1;
            if (i != 4) {
                LocalDate localDate = this.a;
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            return localDate.A(oVar);
                        }
                        if (i0() < 1) {
                            i2 = 0;
                        }
                        return i2;
                    }
                    return i0();
                }
                return ((i0() * 12) + localDate.getMonthValue()) - 1;
            }
            int i0 = i0();
            if (i0 < 1) {
                i0 = 1 - i0;
            }
            return i0;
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
        if (i0() >= 1) {
            return K.BE;
        }
        return K.BEFORE_BE;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate R(TemporalAmount temporalAmount) {
        return (J) super.R(temporalAmount);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate V(long j, TemporalUnit temporalUnit) {
        return (J) super.o(j, temporalUnit);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final m a() {
        return H.d;
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate e(long j, TemporalUnit temporalUnit) {
        return (J) super.e(j, temporalUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.a.equals(((J) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate f0(long j) {
        return k0(this.a.plusDays(j));
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate g0(long j) {
        return k0(this.a.r0(j));
    }

    @Override // j$.time.chrono.AbstractC0030c
    final ChronoLocalDate h0(long j) {
        return k0(this.a.t0(j));
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        H.d.getClass();
        return this.a.hashCode() ^ 146118545;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        if (r2 != 7) goto L13;
     */
    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            if (A(aVar) == j) {
                return this;
            }
            int[] iArr = I.a;
            int i = iArr[aVar.ordinal()];
            LocalDate localDate = this.a;
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                    }
                } else {
                    H.d.T(aVar).b(j, aVar);
                    return k0(localDate.r0(j - (((i0() * 12) + localDate.getMonthValue()) - 1)));
                }
            }
            int a = H.d.T(aVar).a(j, aVar);
            int i2 = iArr[aVar.ordinal()];
            if (i2 != 4) {
                if (i2 != 6) {
                    if (i2 == 7) {
                        return k0(localDate.y0((-542) - i0()));
                    }
                    return k0(localDate.d(j, oVar));
                }
                return k0(localDate.y0(a - 543));
            }
            if (i0() < 1) {
                a = 1 - a;
            }
            return k0(localDate.y0(a - 543));
        }
        return (J) super.d(j, oVar);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate l(j$.time.temporal.l lVar) {
        return (J) super.v(lVar);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        return (J) super.o(j, chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        return (J) super.v(localDate);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        long d;
        if (oVar instanceof j$.time.temporal.a) {
            if (AbstractC0035h.h(this, oVar)) {
                j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
                int i = I.a[aVar.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    if (i != 4) {
                        return H.d.T(aVar);
                    }
                    j$.time.temporal.r o = j$.time.temporal.a.YEAR.o();
                    if (i0() <= 0) {
                        d = (-(o.e() + 543)) + 1;
                    } else {
                        d = 543 + o.d();
                    }
                    return j$.time.temporal.r.j(1L, d);
                }
                return this.a.w(oVar);
            }
            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
        }
        return oVar.G(this);
    }

    @Override // j$.time.chrono.AbstractC0030c, j$.time.temporal.Temporal
    public final Temporal e(long j, TemporalUnit temporalUnit) {
        return (J) super.e(j, temporalUnit);
    }
}
