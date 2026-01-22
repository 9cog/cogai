package j$.time.chrono;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.LocalTime;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.time.chrono.c  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0030c implements ChronoLocalDate, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ChronoLocalDate d0(m mVar, Temporal temporal) {
        ChronoLocalDate chronoLocalDate = (ChronoLocalDate) temporal;
        if (mVar.equals(chronoLocalDate.a())) {
            return chronoLocalDate;
        }
        throw new ClassCastException(j$.time.f.d("Chronology mismatch, expected: ", mVar.n(), ", actual: ", chronoLocalDate.a().n()));
    }

    private long e0(ChronoLocalDate chronoLocalDate) {
        if (a().T(j$.time.temporal.a.MONTH_OF_YEAR).d() == 12) {
            j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
            j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
            return (((chronoLocalDate.A(aVar) * 32) + chronoLocalDate.r(aVar2)) - ((A(aVar) * 32) + j$.time.temporal.k.a(this, aVar2))) / 32;
        }
        throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public long B() {
        return A(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public InterfaceC0031d E(LocalTime localTime) {
        return C0033f.e0(this, localTime);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ Object G(j$.time.temporal.p pVar) {
        return AbstractC0035h.j(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final /* synthetic */ Temporal J(Temporal temporal) {
        return AbstractC0035h.a(this, temporal);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public n K() {
        return a().a0(j$.time.temporal.k.a(this, j$.time.temporal.a.ERA));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public boolean Q() {
        return a().Z(A(j$.time.temporal.a.YEAR));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public ChronoLocalDate R(TemporalAmount temporalAmount) {
        return d0(a(), temporalAmount.o(this));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: V */
    public ChronoLocalDate o(long j, TemporalUnit temporalUnit) {
        return d0(a(), j$.time.temporal.k.b(this, j, temporalUnit));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int X() {
        if (Q()) {
            return 366;
        }
        return 365;
    }

    @Override // java.lang.Comparable
    /* renamed from: Y */
    public final /* synthetic */ int compareTo(ChronoLocalDate chronoLocalDate) {
        return AbstractC0035h.b(this, chronoLocalDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ChronoLocalDate) && AbstractC0035h.b(this, (ChronoLocalDate) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public long f(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDate s = a().s(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            switch (AbstractC0029b.a[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return s.B() - B();
                case 2:
                    return (s.B() - B()) / 7;
                case 3:
                    return e0(s);
                case 4:
                    return e0(s) / 12;
                case Barcode.PRODUCT /* 5 */:
                    return e0(s) / 120;
                case Barcode.SMS /* 6 */:
                    return e0(s) / 1200;
                case Barcode.TEXT /* 7 */:
                    return e0(s) / 12000;
                case 8:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return s.A(aVar) - A(aVar);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        Objects.requireNonNull(temporalUnit, "unit");
        return temporalUnit.o(this, s);
    }

    abstract ChronoLocalDate f0(long j);

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.TemporalAccessor
    public /* synthetic */ boolean g(j$.time.temporal.o oVar) {
        return AbstractC0035h.h(this, oVar);
    }

    abstract ChronoLocalDate g0(long j);

    abstract ChronoLocalDate h0(long j);

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        long B = B();
        return a().hashCode() ^ ((int) (B ^ (B >>> 32)));
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: l */
    public ChronoLocalDate v(j$.time.temporal.l lVar) {
        return d0(a(), lVar.J(this));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ int r(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.a(this, oVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public String toString() {
        String str;
        long A = A(j$.time.temporal.a.YEAR_OF_ERA);
        long A2 = A(j$.time.temporal.a.MONTH_OF_YEAR);
        long A3 = A(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(a().toString());
        sb.append(" ");
        sb.append(K());
        sb.append(" ");
        sb.append(A);
        String str2 = "-";
        if (A2 >= 10) {
            str = "-";
        } else {
            str = "-0";
        }
        sb.append(str);
        sb.append(A2);
        if (A3 < 10) {
            str2 = "-0";
        }
        sb.append(str2);
        sb.append(A3);
        return sb.toString();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public /* synthetic */ j$.time.temporal.r w(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.d(this, oVar);
    }

    @Override // j$.time.temporal.Temporal
    public ChronoLocalDate d(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return d0(a(), oVar.A(this, j));
        }
        throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
    }

    @Override // j$.time.temporal.Temporal
    public ChronoLocalDate e(long j, TemporalUnit temporalUnit) {
        boolean z = temporalUnit instanceof ChronoUnit;
        if (!z) {
            if (!z) {
                return d0(a(), temporalUnit.r(this, j));
            }
            throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
        }
        switch (AbstractC0029b.a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return f0(j);
            case 2:
                return f0(j$.nio.channels.c.l(j, 7));
            case 3:
                return g0(j);
            case 4:
                return h0(j);
            case Barcode.PRODUCT /* 5 */:
                return h0(j$.nio.channels.c.l(j, 10));
            case Barcode.SMS /* 6 */:
                return h0(j$.nio.channels.c.l(j, 100));
            case Barcode.TEXT /* 7 */:
                return h0(j$.nio.channels.c.l(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return d(j$.nio.channels.c.h(A(aVar), j), (j$.time.temporal.o) aVar);
            default:
                throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
        }
    }
}
