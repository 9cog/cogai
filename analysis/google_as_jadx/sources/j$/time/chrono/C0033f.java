package j$.time.chrono;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.time.chrono.f  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0033f implements InterfaceC0031d, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    private final transient ChronoLocalDate a;
    private final transient LocalTime b;

    private C0033f(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(chronoLocalDate, "date");
        Objects.requireNonNull(localTime, "time");
        this.a = chronoLocalDate;
        this.b = localTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C0033f d0(m mVar, Temporal temporal) {
        C0033f c0033f = (C0033f) temporal;
        if (mVar.equals(c0033f.a.a())) {
            return c0033f;
        }
        throw new ClassCastException(j$.time.f.d("Chronology mismatch, required: ", mVar.n(), ", actual: ", c0033f.a.a().n()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C0033f e0(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        return new C0033f(chronoLocalDate, localTime);
    }

    private C0033f h0(ChronoLocalDate chronoLocalDate, long j, long j2, long j3, long j4) {
        LocalTime localTime = this.b;
        if ((j | j2 | j3 | j4) == 0) {
            return k0(chronoLocalDate, localTime);
        }
        long j5 = j2 / 1440;
        long j6 = j / 24;
        long j7 = (j2 % 1440) * 60000000000L;
        long j8 = ((j % 24) * 3600000000000L) + j7 + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
        long u0 = localTime.u0();
        long j9 = j8 + u0;
        long f = j$.nio.file.attribute.p.f(j9, 86400000000000L) + j6 + j5 + (j3 / 86400) + (j4 / 86400000000000L);
        long g = j$.nio.file.attribute.p.g(j9, 86400000000000L);
        if (g != u0) {
            localTime = LocalTime.m0(g);
        }
        return k0(chronoLocalDate.e(f, (TemporalUnit) ChronoUnit.DAYS), localTime);
    }

    private C0033f k0(Temporal temporal, LocalTime localTime) {
        ChronoLocalDate chronoLocalDate = this.a;
        if (chronoLocalDate == temporal && this.b == localTime) {
            return this;
        }
        return new C0033f(AbstractC0030c.d0(chronoLocalDate.a(), temporal), localTime);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 2, this);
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
    public final /* synthetic */ Object G(j$.time.temporal.p pVar) {
        return AbstractC0035h.k(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(c().B(), j$.time.temporal.a.EPOCH_DAY).d(b().u0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // java.lang.Comparable
    /* renamed from: N */
    public final /* synthetic */ int compareTo(InterfaceC0031d interfaceC0031d) {
        return AbstractC0035h.c(this, interfaceC0031d);
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final m a() {
        return this.a.a();
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final LocalTime b() {
        return this.b;
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final ChronoLocalDate c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC0031d) && AbstractC0035h.c(this, (InterfaceC0031d) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        boolean z;
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDate chronoLocalDate = this.a;
        InterfaceC0031d I = chronoLocalDate.a().I(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            ChronoUnit chronoUnit = ChronoUnit.DAYS;
            if (((ChronoUnit) temporalUnit).compareTo(chronoUnit) < 0) {
                z = true;
            } else {
                z = false;
            }
            LocalTime localTime = this.b;
            if (z) {
                j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
                long A = I.A(aVar) - chronoLocalDate.A(aVar);
                switch (AbstractC0032e.a[((ChronoUnit) temporalUnit).ordinal()]) {
                    case 1:
                        A = j$.nio.channels.c.l(A, 86400000000000L);
                        break;
                    case 2:
                        A = j$.nio.channels.c.l(A, 86400000000L);
                        break;
                    case 3:
                        A = j$.nio.channels.c.l(A, 86400000L);
                        break;
                    case 4:
                        A = j$.nio.channels.c.l(A, 86400);
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        A = j$.nio.channels.c.l(A, 1440);
                        break;
                    case Barcode.SMS /* 6 */:
                        A = j$.nio.channels.c.l(A, 24);
                        break;
                    case Barcode.TEXT /* 7 */:
                        A = j$.nio.channels.c.l(A, 2);
                        break;
                }
                return j$.nio.channels.c.h(A, localTime.f(I.b(), temporalUnit));
            }
            ChronoLocalDate c = I.c();
            if (I.b().compareTo(localTime) < 0) {
                c = c.V(1L, chronoUnit);
            }
            return chronoLocalDate.f(c, temporalUnit);
        }
        Objects.requireNonNull(temporalUnit, "unit");
        return temporalUnit.o(this, I);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: f0 */
    public final C0033f e(long j, TemporalUnit temporalUnit) {
        boolean z = temporalUnit instanceof ChronoUnit;
        ChronoLocalDate chronoLocalDate = this.a;
        if (z) {
            int i = AbstractC0032e.a[((ChronoUnit) temporalUnit).ordinal()];
            LocalTime localTime = this.b;
            switch (i) {
                case 1:
                    return h0(this.a, 0L, 0L, 0L, j);
                case 2:
                    C0033f k0 = k0(chronoLocalDate.e(j / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), localTime);
                    return k0.h0(k0.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
                case 3:
                    C0033f k02 = k0(chronoLocalDate.e(j / 86400000, (TemporalUnit) ChronoUnit.DAYS), localTime);
                    return k02.h0(k02.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
                case 4:
                    return g0(j);
                case Barcode.PRODUCT /* 5 */:
                    return h0(this.a, 0L, j, 0L, 0L);
                case Barcode.SMS /* 6 */:
                    return h0(this.a, j, 0L, 0L, 0L);
                case Barcode.TEXT /* 7 */:
                    C0033f k03 = k0(chronoLocalDate.e(j / 256, (TemporalUnit) ChronoUnit.DAYS), localTime);
                    return k03.h0(k03.a, (j % 256) * 12, 0L, 0L, 0L);
                default:
                    return k0(chronoLocalDate.e(j, temporalUnit), localTime);
            }
        }
        return d0(chronoLocalDate.a(), temporalUnit.r(this, j));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C0033f g0(long j) {
        return h0(this.a, 0L, 0L, j, 0L);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final Instant i0(ZoneOffset zoneOffset) {
        return Instant.g0(AbstractC0035h.n(this, zoneOffset), this.b.i0());
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j0 */
    public final C0033f d(long j, j$.time.temporal.o oVar) {
        boolean z = oVar instanceof j$.time.temporal.a;
        ChronoLocalDate chronoLocalDate = this.a;
        if (z) {
            boolean f0 = ((j$.time.temporal.a) oVar).f0();
            LocalTime localTime = this.b;
            if (f0) {
                return k0(chronoLocalDate, localTime.d(j, oVar));
            }
            return k0(chronoLocalDate.d(j, oVar), localTime);
        }
        return d0(chronoLocalDate.a(), oVar.A(this, j));
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        return d0(this.a.a(), j$.time.temporal.k.b(this, j, chronoUnit));
    }

    @Override // j$.time.chrono.InterfaceC0031d
    public final InterfaceC0037j q(ZoneId zoneId) {
        return l.d0(zoneId, null, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (((j$.time.temporal.a) oVar).f0()) {
                return this.b.r(oVar);
            }
            return this.a.r(oVar);
        }
        return w(oVar).a(A(oVar), oVar);
    }

    public final String toString() {
        String chronoLocalDate = this.a.toString();
        String localTime = this.b.toString();
        return chronoLocalDate + "T" + localTime;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        if (localDate instanceof ChronoLocalDate) {
            return k0(localDate, this.b);
        }
        m a = this.a.a();
        localDate.getClass();
        return d0(a, (C0033f) AbstractC0035h.a(localDate, this));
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
    }
}
