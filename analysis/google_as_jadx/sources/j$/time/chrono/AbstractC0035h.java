package j$.time.chrono;

import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
/* renamed from: j$.time.chrono.h  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0035h {
    public static Temporal a(ChronoLocalDate chronoLocalDate, Temporal temporal) {
        return temporal.d(chronoLocalDate.B(), j$.time.temporal.a.EPOCH_DAY);
    }

    public static int b(ChronoLocalDate chronoLocalDate, ChronoLocalDate chronoLocalDate2) {
        int compare = Long.compare(chronoLocalDate.B(), chronoLocalDate2.B());
        if (compare == 0) {
            return ((AbstractC0028a) chronoLocalDate.a()).n().compareTo(chronoLocalDate2.a().n());
        }
        return compare;
    }

    public static int c(InterfaceC0031d interfaceC0031d, InterfaceC0031d interfaceC0031d2) {
        int Y = interfaceC0031d.c().Y(interfaceC0031d2.c());
        if (Y == 0) {
            int compareTo = interfaceC0031d.b().compareTo(interfaceC0031d2.b());
            if (compareTo == 0) {
                return ((AbstractC0028a) interfaceC0031d.a()).n().compareTo(interfaceC0031d2.a().n());
            }
            return compareTo;
        }
        return Y;
    }

    public static int d(InterfaceC0037j interfaceC0037j, InterfaceC0037j interfaceC0037j2) {
        int compare = Long.compare(interfaceC0037j.c0(), interfaceC0037j2.c0());
        if (compare == 0) {
            int i0 = interfaceC0037j.b().i0() - interfaceC0037j2.b().i0();
            if (i0 == 0) {
                int N = interfaceC0037j.O().N(interfaceC0037j2.O());
                if (N == 0) {
                    int compareTo = interfaceC0037j.y().n().compareTo(interfaceC0037j2.y().n());
                    if (compareTo == 0) {
                        return ((AbstractC0028a) interfaceC0037j.a()).n().compareTo(interfaceC0037j2.a().n());
                    }
                    return compareTo;
                }
                return N;
            }
            return i0;
        }
        return compare;
    }

    public static int e(InterfaceC0037j interfaceC0037j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = AbstractC0036i.a[((j$.time.temporal.a) oVar).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return interfaceC0037j.O().r(oVar);
                }
                return interfaceC0037j.i().l0();
            }
            throw new RuntimeException("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
        }
        return j$.time.temporal.k.a(interfaceC0037j, oVar);
    }

    public static int f(n nVar, j$.time.temporal.a aVar) {
        if (aVar == j$.time.temporal.a.ERA) {
            return nVar.getValue();
        }
        return j$.time.temporal.k.a(nVar, aVar);
    }

    public static long g(n nVar, j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.ERA) {
            return nVar.getValue();
        }
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.v(nVar);
        }
        throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
    }

    public static boolean h(ChronoLocalDate chronoLocalDate, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).J();
        }
        if (oVar != null && oVar.w(chronoLocalDate)) {
            return true;
        }
        return false;
    }

    public static boolean i(n nVar, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar != j$.time.temporal.a.ERA) {
                return false;
            }
            return true;
        } else if (oVar == null || !oVar.w(nVar)) {
            return false;
        } else {
            return true;
        }
    }

    public static Object j(ChronoLocalDate chronoLocalDate, j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.l() || pVar == j$.time.temporal.k.k() || pVar == j$.time.temporal.k.i() || pVar == j$.time.temporal.k.g()) {
            return null;
        }
        if (pVar == j$.time.temporal.k.e()) {
            return chronoLocalDate.a();
        }
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.DAYS;
        }
        return pVar.h(chronoLocalDate);
    }

    public static Object k(InterfaceC0031d interfaceC0031d, j$.time.temporal.p pVar) {
        if (pVar != j$.time.temporal.k.l() && pVar != j$.time.temporal.k.k() && pVar != j$.time.temporal.k.i()) {
            if (pVar == j$.time.temporal.k.g()) {
                return interfaceC0031d.b();
            }
            if (pVar == j$.time.temporal.k.e()) {
                return interfaceC0031d.a();
            }
            if (pVar == j$.time.temporal.k.j()) {
                return ChronoUnit.NANOS;
            }
            return pVar.h(interfaceC0031d);
        }
        return null;
    }

    public static Object l(InterfaceC0037j interfaceC0037j, j$.time.temporal.p pVar) {
        if (pVar != j$.time.temporal.k.k() && pVar != j$.time.temporal.k.l()) {
            if (pVar == j$.time.temporal.k.i()) {
                return interfaceC0037j.i();
            }
            if (pVar == j$.time.temporal.k.g()) {
                return interfaceC0037j.b();
            }
            if (pVar == j$.time.temporal.k.e()) {
                return interfaceC0037j.a();
            }
            if (pVar == j$.time.temporal.k.j()) {
                return ChronoUnit.NANOS;
            }
            return pVar.h(interfaceC0037j);
        }
        return interfaceC0037j.y();
    }

    public static Object m(n nVar, j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.ERAS;
        }
        return j$.time.temporal.k.c(nVar, pVar);
    }

    public static long n(InterfaceC0031d interfaceC0031d, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((interfaceC0031d.c().B() * 86400) + interfaceC0031d.b().v0()) - zoneOffset.l0();
    }

    public static long o(InterfaceC0037j interfaceC0037j) {
        return ((interfaceC0037j.c().B() * 86400) + interfaceC0037j.b().v0()) - interfaceC0037j.i().l0();
    }

    public static m p(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        Object obj = (m) temporalAccessor.G(j$.time.temporal.k.e());
        t tVar = t.d;
        if (obj == null) {
            obj = Objects.requireNonNull(tVar, "defaultObj");
        }
        return (m) obj;
    }
}
