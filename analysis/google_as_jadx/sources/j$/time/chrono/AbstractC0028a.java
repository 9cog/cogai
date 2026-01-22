package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
/* renamed from: j$.time.chrono.a  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0028a implements m {
    private static final ConcurrentHashMap a = new ConcurrentHashMap();
    private static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final /* synthetic */ int c = 0;

    static {
        new Locale("ja", "JP", "JP");
    }

    static ChronoLocalDate A(ChronoLocalDate chronoLocalDate, long j, long j2, long j3) {
        long j4;
        ChronoLocalDate e = chronoLocalDate.e(j, (TemporalUnit) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        ChronoLocalDate e2 = e.e(j2, (TemporalUnit) chronoUnit);
        if (j3 > 7) {
            long j5 = j3 - 1;
            e2 = e2.e(j5 / 7, (TemporalUnit) chronoUnit);
            j4 = j5 % 7;
        } else {
            if (j3 < 1) {
                e2 = e2.e(j$.nio.channels.c.m(j3, 7L) / 7, (TemporalUnit) chronoUnit);
                j4 = (j3 + 6) % 7;
            }
            return e2.l(new j$.time.temporal.m(j$.time.d.d0((int) j3).getValue(), 0));
        }
        j3 = j4 + 1;
        return e2.l(new j$.time.temporal.m(j$.time.d.d0((int) j3).getValue(), 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o(Map map, j$.time.temporal.a aVar, long j) {
        Long l = (Long) map.get(aVar);
        if (l != null && l.longValue() != j) {
            String valueOf = String.valueOf(aVar);
            String valueOf2 = String.valueOf(aVar);
            throw new RuntimeException("Conflict found: " + valueOf + " " + l + " differs from " + valueOf2 + " " + j);
        }
        map.put(aVar, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m v(String str) {
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap = a;
            m mVar = (m) concurrentHashMap.get(str);
            if (mVar == null) {
                mVar = (m) b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap.get("ISO") == null) {
                p pVar = p.o;
                w(pVar, pVar.n());
                w wVar = w.d;
                w(wVar, wVar.n());
                B b2 = B.d;
                w(b2, b2.n());
                H h = H.d;
                w(h, h.n());
                try {
                    for (AbstractC0028a abstractC0028a : Arrays.asList(new AbstractC0028a[0])) {
                        if (!abstractC0028a.n().equals("ISO")) {
                            w(abstractC0028a, abstractC0028a.n());
                        }
                    }
                    t tVar = t.d;
                    w(tVar, tVar.n());
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            } else {
                Iterator it = ServiceLoader.load(m.class).iterator();
                while (it.hasNext()) {
                    m mVar2 = (m) it.next();
                    if (str.equals(mVar2.n()) || str.equals(mVar2.z())) {
                        return mVar2;
                    }
                    while (it.hasNext()) {
                    }
                }
                throw new RuntimeException("Unknown chronology: " + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m w(AbstractC0028a abstractC0028a, String str) {
        String z;
        m mVar = (m) a.putIfAbsent(str, abstractC0028a);
        if (mVar == null && (z = abstractC0028a.z()) != null) {
            b.putIfAbsent(z, abstractC0028a);
        }
        return mVar;
    }

    @Override // j$.time.chrono.m
    public InterfaceC0037j F(Temporal temporal) {
        try {
            ZoneId d0 = ZoneId.d0(temporal);
            try {
                return U(Instant.e0(temporal), d0);
            } catch (j$.time.c unused) {
                return l.d0(d0, null, C0033f.d0(this, I(temporal)));
            }
        } catch (j$.time.c e) {
            throw new RuntimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: ".concat(String.valueOf(temporal.getClass())), e);
        }
    }

    void G(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.e0(l.longValue());
            }
            ChronoLocalDate d = r().d(1L, (j$.time.temporal.o) j$.time.temporal.a.DAY_OF_MONTH).d(l.longValue(), (j$.time.temporal.o) aVar);
            j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
            o(map, aVar2, d.r(aVar2));
            j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
            o(map, aVar3, d.r(aVar3));
        }
    }

    @Override // j$.time.chrono.m
    public InterfaceC0031d I(Temporal temporal) {
        try {
            return s(temporal).E(LocalTime.f0(temporal));
        } catch (j$.time.c e) {
            throw new RuntimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: ".concat(String.valueOf(temporal.getClass())), e);
        }
    }

    ChronoLocalDate J(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int a2 = T(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (f == j$.time.format.F.LENIENT) {
            long m = j$.nio.channels.c.m(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return P(a2, 1, 1).e(m, (TemporalUnit) ChronoUnit.MONTHS).e(j$.nio.channels.c.m(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int a3 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int a4 = T(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (f == j$.time.format.F.SMART) {
            try {
                return P(a2, a3, a4);
            } catch (j$.time.c unused) {
                return P(a2, a3, 1).l(new j$.time.temporal.n(0));
            }
        }
        return P(a2, a3, a4);
    }

    @Override // j$.time.chrono.m
    public ChronoLocalDate S(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return m(((Long) map.remove(aVar)).longValue());
        }
        G(map, f);
        ChronoLocalDate d0 = d0(map, f);
        if (d0 != null) {
            return d0;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (map.containsKey(aVar2)) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                    return J(map, f);
                }
                j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if (map.containsKey(aVar5)) {
                        int a2 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                        if (f == j$.time.format.F.LENIENT) {
                            long m = j$.nio.channels.c.m(((Long) map.remove(aVar3)).longValue(), 1L);
                            long m2 = j$.nio.channels.c.m(((Long) map.remove(aVar4)).longValue(), 1L);
                            return P(a2, 1, 1).e(m, (TemporalUnit) ChronoUnit.MONTHS).e(m2, (TemporalUnit) ChronoUnit.WEEKS).e(j$.nio.channels.c.m(((Long) map.remove(aVar5)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                        }
                        int a3 = T(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                        int a4 = T(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                        ChronoLocalDate e = P(a2, a3, 1).e((T(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((a4 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                        if (f != j$.time.format.F.STRICT || e.r(aVar3) == a3) {
                            return e;
                        }
                        throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                    }
                    j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                    if (map.containsKey(aVar6)) {
                        int a5 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                        if (f == j$.time.format.F.LENIENT) {
                            return A(P(a5, 1, 1), j$.nio.channels.c.m(((Long) map.remove(aVar3)).longValue(), 1L), j$.nio.channels.c.m(((Long) map.remove(aVar4)).longValue(), 1L), j$.nio.channels.c.m(((Long) map.remove(aVar6)).longValue(), 1L));
                        }
                        int a6 = T(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                        ChronoLocalDate l = P(a5, a6, 1).e((T(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).l(new j$.time.temporal.m(j$.time.d.d0(T(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).getValue(), 0));
                        if (f != j$.time.format.F.STRICT || l.r(aVar3) == a6) {
                            return l;
                        }
                        throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                    }
                }
            }
            j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar7)) {
                int a7 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                if (f == j$.time.format.F.LENIENT) {
                    return D(a7, 1).e(j$.nio.channels.c.m(((Long) map.remove(aVar7)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                }
                return D(a7, T(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
            if (map.containsKey(aVar8)) {
                j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if (map.containsKey(aVar9)) {
                    int a8 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        long m3 = j$.nio.channels.c.m(((Long) map.remove(aVar8)).longValue(), 1L);
                        return D(a8, 1).e(m3, (TemporalUnit) ChronoUnit.WEEKS).e(j$.nio.channels.c.m(((Long) map.remove(aVar9)).longValue(), 1L), (TemporalUnit) ChronoUnit.DAYS);
                    }
                    int a9 = T(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
                    ChronoLocalDate e2 = D(a8, 1).e((T(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((a9 - 1) * 7), (TemporalUnit) ChronoUnit.DAYS);
                    if (f != j$.time.format.F.STRICT || e2.r(aVar2) == a8) {
                        return e2;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
                }
                j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar10)) {
                    int a10 = T(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return A(D(a10, 1), 0L, j$.nio.channels.c.m(((Long) map.remove(aVar8)).longValue(), 1L), j$.nio.channels.c.m(((Long) map.remove(aVar10)).longValue(), 1L));
                    }
                    ChronoLocalDate l2 = D(a10, 1).e((T(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (TemporalUnit) ChronoUnit.DAYS).l(new j$.time.temporal.m(j$.time.d.d0(T(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).getValue(), 0));
                    if (f != j$.time.format.F.STRICT || l2.r(aVar2) == a10) {
                        return l2;
                    }
                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return n().compareTo(((m) obj).n());
    }

    ChronoLocalDate d0(Map map, j$.time.format.F f) {
        int g;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.ERA;
            Long l2 = (Long) map.remove(aVar2);
            if (f != j$.time.format.F.LENIENT) {
                g = T(aVar).a(l.longValue(), aVar);
            } else {
                g = j$.nio.channels.c.g(l.longValue());
            }
            if (l2 != null) {
                o(map, j$.time.temporal.a.YEAR, h(a0(T(aVar2).a(l2.longValue(), aVar2)), g));
                return null;
            }
            j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar3)) {
                o(map, aVar3, h(D(T(aVar3).a(((Long) map.get(aVar3)).longValue(), aVar3), 1).K(), g));
                return null;
            } else if (f == j$.time.format.F.STRICT) {
                map.put(aVar, l);
                return null;
            } else {
                List W = W();
                if (W.isEmpty()) {
                    o(map, aVar3, g);
                    return null;
                }
                o(map, aVar3, h((n) W.get(W.size() - 1), g));
                return null;
            }
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.ERA;
        if (map.containsKey(aVar4)) {
            T(aVar4).b(((Long) map.get(aVar4)).longValue(), aVar4);
            return null;
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AbstractC0028a) && n().compareTo(((AbstractC0028a) obj).n()) == 0) {
            return true;
        }
        return false;
    }

    @Override // j$.time.chrono.m
    public final int hashCode() {
        return getClass().hashCode() ^ n().hashCode();
    }

    public abstract /* synthetic */ ChronoLocalDate r();

    @Override // j$.time.chrono.m
    public final String toString() {
        return n();
    }
}
