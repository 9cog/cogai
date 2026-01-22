package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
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
import java.util.List;
/* loaded from: classes2.dex */
final class l implements InterfaceC0037j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    private final transient C0033f a;
    private final transient ZoneOffset b;
    private final transient ZoneId c;

    private l(ZoneId zoneId, ZoneOffset zoneOffset, C0033f c0033f) {
        this.a = (C0033f) Objects.requireNonNull(c0033f, "dateTime");
        this.b = (ZoneOffset) Objects.requireNonNull(zoneOffset, "offset");
        this.c = (ZoneId) Objects.requireNonNull(zoneId, "zone");
    }

    static l J(m mVar, Temporal temporal) {
        l lVar = (l) temporal;
        if (mVar.equals(lVar.a())) {
            return lVar;
        }
        throw new ClassCastException(j$.time.f.d("Chronology mismatch, required: ", mVar.n(), ", actual: ", lVar.a().n()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InterfaceC0037j d0(ZoneId zoneId, ZoneOffset zoneOffset, C0033f c0033f) {
        Objects.requireNonNull(c0033f, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new l(zoneId, (ZoneOffset) zoneId, c0033f);
        }
        j$.time.zone.e e0 = zoneId.e0();
        LocalDateTime e02 = LocalDateTime.e0(c0033f);
        List g = e0.g(e02);
        if (g.size() == 1) {
            zoneOffset = (ZoneOffset) g.get(0);
        } else if (g.size() == 0) {
            j$.time.zone.b f = e0.f(e02);
            c0033f = c0033f.g0(f.v().getSeconds());
            zoneOffset = f.w();
        } else if (zoneOffset == null || !g.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) g.get(0);
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new l(zoneId, zoneOffset, c0033f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l e0(m mVar, Instant instant, ZoneId zoneId) {
        ZoneOffset d = zoneId.e0().d(instant);
        Objects.requireNonNull(d, "offset");
        return new l(zoneId, d, (C0033f) mVar.I(LocalDateTime.j0(instant.getEpochSecond(), instant.getNano(), d)));
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 3, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = AbstractC0036i.a[((j$.time.temporal.a) oVar).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return ((C0033f) O()).A(oVar);
                }
                return i().l0();
            }
            return c0();
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ Object G(j$.time.temporal.p pVar) {
        return AbstractC0035h.l(this, pVar);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final InterfaceC0031d O() {
        return this.a;
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final m a() {
        return c().a();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final LocalTime b() {
        return ((C0033f) O()).b();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final ChronoLocalDate c() {
        return ((C0033f) O()).c();
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final /* synthetic */ long c0() {
        return AbstractC0035h.o(this);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC0035h.d(this, (InterfaceC0037j) obj);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            int i = AbstractC0038k.a[aVar.ordinal()];
            if (i != 1) {
                ZoneId zoneId = this.c;
                C0033f c0033f = this.a;
                if (i != 2) {
                    return d0(zoneId, this.b, c0033f.d(j, oVar));
                }
                return e0(a(), c0033f.i0(ZoneOffset.o0(aVar.d0(j))), zoneId);
            }
            return e(j - AbstractC0035h.o(this), ChronoUnit.SECONDS);
        }
        return J(a(), oVar.A(this, j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC0037j) && AbstractC0035h.d(this, (InterfaceC0037j) obj) == 0) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        InterfaceC0037j F = a().F(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            return this.a.f(F.j(this.b).O(), temporalUnit);
        }
        Objects.requireNonNull(temporalUnit, "unit");
        return temporalUnit.o(this, F);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: f0 */
    public final InterfaceC0037j e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            return J(a(), this.a.e(j, temporalUnit).J(this));
        }
        return J(a(), temporalUnit.r(this, j));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a) && (oVar == null || !oVar.w(this))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.hashCode()) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final ZoneOffset i() {
        return this.b;
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final InterfaceC0037j j(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.c.equals(zoneId)) {
            return this;
        }
        return e0(a(), this.a.i0(this.b), zoneId);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final InterfaceC0037j k(ZoneId zoneId) {
        return d0(zoneId, this.b, this.a);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        return J(a(), j$.time.temporal.k.b(this, j, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ int r(j$.time.temporal.o oVar) {
        return AbstractC0035h.e(this, oVar);
    }

    public final String toString() {
        String c0033f = this.a.toString();
        ZoneOffset zoneOffset = this.b;
        String str = c0033f + zoneOffset.toString();
        ZoneId zoneId = this.c;
        if (zoneOffset != zoneId) {
            return str + "[" + zoneId.toString() + "]";
        }
        return str;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        return J(a(), localDate.J(this));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.INSTANT_SECONDS && oVar != j$.time.temporal.a.OFFSET_SECONDS) {
                return ((C0033f) O()).w(oVar);
            }
            return ((j$.time.temporal.a) oVar).o();
        }
        return oVar.G(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
        objectOutput.writeObject(this.c);
    }

    @Override // j$.time.chrono.InterfaceC0037j
    public final ZoneId y() {
        return this.c;
    }
}
