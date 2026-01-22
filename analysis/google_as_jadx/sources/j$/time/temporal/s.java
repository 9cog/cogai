package j$.time.temporal;

import j$.time.chrono.AbstractC0035h;
import j$.time.chrono.ChronoLocalDate;
import j$.time.format.F;
import java.util.HashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class s implements o {
    private static final r f = r.j(1, 7);
    private static final r g = r.k(0, 4, 6);
    private static final r h = r.k(0, 52, 54);
    private static final r i = r.k(1, 52, 53);
    private final String a;
    private final t b;
    private final Enum c;
    private final Enum d;
    private final r e;

    private s(String str, t tVar, TemporalUnit temporalUnit, TemporalUnit temporalUnit2, r rVar) {
        this.a = str;
        this.b = tVar;
        this.c = (Enum) temporalUnit;
        this.d = (Enum) temporalUnit2;
        this.e = rVar;
    }

    private static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    private int b(TemporalAccessor temporalAccessor) {
        return k.h(temporalAccessor.r(a.DAY_OF_WEEK) - this.b.e().getValue()) + 1;
    }

    private int c(TemporalAccessor temporalAccessor) {
        int b = b(temporalAccessor);
        int r = temporalAccessor.r(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int r2 = temporalAccessor.r(aVar);
        int l = l(r2, b);
        int a = a(l, r2);
        if (a == 0) {
            return r - 1;
        }
        if (a >= a(l, this.b.f() + ((int) temporalAccessor.w(aVar).d()))) {
            return r + 1;
        }
        return r;
    }

    private int d(TemporalAccessor temporalAccessor) {
        int b = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int r = temporalAccessor.r(aVar);
        int l = l(r, b);
        int a = a(l, r);
        if (a == 0) {
            return d(AbstractC0035h.p(temporalAccessor).s(temporalAccessor).V(r, ChronoUnit.DAYS));
        }
        if (a > 50) {
            int a2 = a(l, this.b.f() + ((int) temporalAccessor.w(aVar).d()));
            if (a >= a2) {
                return (a - a2) + 1;
            }
            return a;
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s e(t tVar) {
        return new s("DayOfWeek", tVar, ChronoUnit.DAYS, ChronoUnit.WEEKS, f);
    }

    private ChronoLocalDate f(j$.time.chrono.m mVar, int i2, int i3, int i4) {
        ChronoLocalDate P = mVar.P(i2, 1, 1);
        int l = l(1, b(P));
        int i5 = i4 - 1;
        return P.e(((Math.min(i3, a(l, this.b.f() + P.X()) - 1) - 1) * 7) + i5 + (-l), (TemporalUnit) ChronoUnit.DAYS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s g(t tVar) {
        return new s("WeekBasedYear", tVar, h.d, ChronoUnit.FOREVER, a.YEAR.o());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s h(t tVar) {
        return new s("WeekOfMonth", tVar, ChronoUnit.WEEKS, ChronoUnit.MONTHS, g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s i(t tVar) {
        return new s("WeekOfWeekBasedYear", tVar, ChronoUnit.WEEKS, h.d, i);
    }

    private r j(TemporalAccessor temporalAccessor, a aVar) {
        int l = l(temporalAccessor.r(aVar), b(temporalAccessor));
        r w = temporalAccessor.w(aVar);
        return r.j(a(l, (int) w.e()), a(l, (int) w.d()));
    }

    private r k(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.g(aVar)) {
            return h;
        }
        int b = b(temporalAccessor);
        int r = temporalAccessor.r(aVar);
        int l = l(r, b);
        int a = a(l, r);
        if (a == 0) {
            return k(AbstractC0035h.p(temporalAccessor).s(temporalAccessor).V(r + 7, ChronoUnit.DAYS));
        }
        int d = (int) temporalAccessor.w(aVar).d();
        int a2 = a(l, this.b.f() + d);
        if (a >= a2) {
            return k(AbstractC0035h.p(temporalAccessor).s(temporalAccessor).e((d - r) + 8, (TemporalUnit) ChronoUnit.DAYS));
        }
        return r.j(1L, a2 - 1);
    }

    private int l(int i2, int i3) {
        int h2 = k.h(i2 - i3);
        int i4 = -h2;
        if (h2 + 1 > this.b.f()) {
            return 7 - h2;
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Enum, j$.time.temporal.TemporalUnit] */
    @Override // j$.time.temporal.o
    public final Temporal A(Temporal temporal, long j) {
        o oVar;
        o oVar2;
        int a = this.e.a(j, this);
        int r = temporal.r(this);
        if (a == r) {
            return temporal;
        }
        if (this.d == ChronoUnit.FOREVER) {
            t tVar = this.b;
            oVar = tVar.c;
            int r2 = temporal.r(oVar);
            oVar2 = tVar.e;
            return f(AbstractC0035h.p(temporal), (int) j, temporal.r(oVar2), r2);
        }
        return temporal.e(a - r, this.c);
    }

    @Override // j$.time.temporal.o
    public final r G(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r1 = this.d;
        if (r1 == chronoUnit) {
            return this.e;
        }
        if (r1 == ChronoUnit.MONTHS) {
            return j(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (r1 == ChronoUnit.YEARS) {
            return j(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (r1 == t.h) {
            return k(temporalAccessor);
        }
        if (r1 == ChronoUnit.FOREVER) {
            return a.YEAR.o();
        }
        throw new IllegalStateException(j$.time.f.d("unreachable, rangeUnit: ", String.valueOf(r1), ", this: ", String.valueOf(this)));
    }

    @Override // j$.time.temporal.o
    public final boolean J() {
        return true;
    }

    @Override // j$.time.temporal.o
    public final r o() {
        return this.e;
    }

    @Override // j$.time.temporal.o
    public final TemporalAccessor r(HashMap hashMap, TemporalAccessor temporalAccessor, F f2) {
        long longValue;
        Object obj;
        Object obj2;
        o oVar;
        Object obj3;
        o oVar2;
        o oVar3;
        Object obj4;
        o oVar4;
        ChronoLocalDate chronoLocalDate;
        Object obj5;
        Object obj6;
        Object obj7;
        ChronoLocalDate chronoLocalDate2;
        a aVar;
        ChronoLocalDate chronoLocalDate3;
        int g2 = j$.nio.channels.c.g(((Long) hashMap.get(this)).longValue());
        TemporalUnit temporalUnit = ChronoUnit.WEEKS;
        Enum r7 = this.d;
        r rVar = this.e;
        t tVar = this.b;
        if (r7 == temporalUnit) {
            hashMap.remove(this);
            hashMap.put(a.DAY_OF_WEEK, Long.valueOf(k.h((rVar.a(longValue, this) - 1) + (tVar.e().getValue() - 1)) + 1));
        } else {
            a aVar2 = a.DAY_OF_WEEK;
            if (hashMap.containsKey(aVar2)) {
                int h2 = k.h(aVar2.d0(((Long) hashMap.get(aVar2)).longValue()) - tVar.e().getValue()) + 1;
                j$.time.chrono.m p = AbstractC0035h.p(temporalAccessor);
                a aVar3 = a.YEAR;
                if (hashMap.containsKey(aVar3)) {
                    int d0 = aVar3.d0(((Long) hashMap.get(aVar3)).longValue());
                    TemporalUnit temporalUnit2 = ChronoUnit.MONTHS;
                    if (r7 == temporalUnit2) {
                        Object obj8 = a.MONTH_OF_YEAR;
                        if (hashMap.containsKey(obj8)) {
                            long longValue2 = ((Long) hashMap.get(obj8)).longValue();
                            long j = g2;
                            if (f2 == F.LENIENT) {
                                ChronoLocalDate e = p.P(d0, 1, 1).e(j$.nio.channels.c.m(longValue2, 1L), temporalUnit2);
                                int b = b(e);
                                int r = e.r(a.DAY_OF_MONTH);
                                chronoLocalDate3 = e.e(j$.nio.channels.c.h(j$.nio.channels.c.l(j$.nio.channels.c.m(j, a(l(r, b), r)), 7), h2 - b(e)), ChronoUnit.DAYS);
                                aVar = obj8;
                            } else {
                                aVar = obj8;
                                ChronoLocalDate P = p.P(d0, aVar.d0(longValue2), 1);
                                int b2 = b(P);
                                int r2 = P.r(a.DAY_OF_MONTH);
                                ChronoLocalDate e2 = P.e((((int) (rVar.a(j, this) - a(l(r2, b2), r2))) * 7) + (h2 - b(P)), ChronoUnit.DAYS);
                                if (f2 == F.STRICT && e2.A(aVar) != longValue2) {
                                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different month");
                                }
                                chronoLocalDate3 = e2;
                            }
                            hashMap.remove(this);
                            hashMap.remove(aVar3);
                            hashMap.remove(aVar);
                            hashMap.remove(aVar2);
                            return chronoLocalDate3;
                        }
                    }
                    if (r7 == ChronoUnit.YEARS) {
                        long j2 = g2;
                        ChronoLocalDate P2 = p.P(d0, 1, 1);
                        if (f2 == F.LENIENT) {
                            int b3 = b(P2);
                            int r3 = P2.r(a.DAY_OF_YEAR);
                            chronoLocalDate2 = P2.e(j$.nio.channels.c.h(j$.nio.channels.c.l(j$.nio.channels.c.m(j2, a(l(r3, b3), r3)), 7), h2 - b(P2)), ChronoUnit.DAYS);
                        } else {
                            int b4 = b(P2);
                            int r4 = P2.r(a.DAY_OF_YEAR);
                            ChronoLocalDate e3 = P2.e((((int) (rVar.a(j2, this) - a(l(r4, b4), r4))) * 7) + (h2 - b(P2)), ChronoUnit.DAYS);
                            if (f2 == F.STRICT && e3.A(aVar3) != d0) {
                                throw new RuntimeException("Strict mode rejected resolved date as it is in a different year");
                            }
                            chronoLocalDate2 = e3;
                        }
                        hashMap.remove(this);
                        hashMap.remove(aVar3);
                        hashMap.remove(aVar2);
                        return chronoLocalDate2;
                    }
                } else if (r7 == t.h || r7 == ChronoUnit.FOREVER) {
                    obj = tVar.f;
                    if (hashMap.containsKey(obj)) {
                        obj2 = tVar.e;
                        if (hashMap.containsKey(obj2)) {
                            oVar = tVar.f;
                            r rVar2 = ((s) oVar).e;
                            obj3 = tVar.f;
                            long longValue3 = ((Long) hashMap.get(obj3)).longValue();
                            oVar2 = tVar.f;
                            int a = rVar2.a(longValue3, oVar2);
                            if (f2 != F.LENIENT) {
                                oVar3 = tVar.e;
                                r rVar3 = ((s) oVar3).e;
                                obj4 = tVar.e;
                                long longValue4 = ((Long) hashMap.get(obj4)).longValue();
                                oVar4 = tVar.e;
                                ChronoLocalDate f3 = f(p, a, rVar3.a(longValue4, oVar4), h2);
                                if (f2 == F.STRICT && c(f3) != a) {
                                    throw new RuntimeException("Strict mode rejected resolved date as it is in a different week-based-year");
                                }
                                chronoLocalDate = f3;
                            } else {
                                ChronoLocalDate f4 = f(p, a, 1, h2);
                                obj7 = tVar.e;
                                chronoLocalDate = f4.e(j$.nio.channels.c.m(((Long) hashMap.get(obj7)).longValue(), 1L), temporalUnit);
                            }
                            hashMap.remove(this);
                            obj5 = tVar.f;
                            hashMap.remove(obj5);
                            obj6 = tVar.e;
                            hashMap.remove(obj6);
                            hashMap.remove(aVar2);
                            return chronoLocalDate;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final String toString() {
        String tVar = this.b.toString();
        return this.a + "[" + tVar + "]";
    }

    @Override // j$.time.temporal.o
    public final long v(TemporalAccessor temporalAccessor) {
        int c;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r1 = this.d;
        if (r1 == chronoUnit) {
            c = b(temporalAccessor);
        } else if (r1 == ChronoUnit.MONTHS) {
            int b = b(temporalAccessor);
            int r = temporalAccessor.r(a.DAY_OF_MONTH);
            return a(l(r, b), r);
        } else if (r1 == ChronoUnit.YEARS) {
            int b2 = b(temporalAccessor);
            int r2 = temporalAccessor.r(a.DAY_OF_YEAR);
            return a(l(r2, b2), r2);
        } else if (r1 == t.h) {
            c = d(temporalAccessor);
        } else if (r1 == ChronoUnit.FOREVER) {
            c = c(temporalAccessor);
        } else {
            throw new IllegalStateException(j$.time.f.d("unreachable, rangeUnit: ", String.valueOf(r1), ", this: ", String.valueOf(this)));
        }
        return c;
    }

    @Override // j$.time.temporal.o
    public final boolean w(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.g(a.DAY_OF_WEEK)) {
            ChronoUnit chronoUnit = ChronoUnit.WEEKS;
            Enum r1 = this.d;
            if (r1 == chronoUnit) {
                return true;
            }
            if (r1 == ChronoUnit.MONTHS) {
                return temporalAccessor.g(a.DAY_OF_MONTH);
            }
            if (r1 == ChronoUnit.YEARS) {
                return temporalAccessor.g(a.DAY_OF_YEAR);
            }
            if (r1 == t.h) {
                return temporalAccessor.g(a.DAY_OF_YEAR);
            }
            if (r1 == ChronoUnit.FOREVER) {
                return temporalAccessor.g(a.YEAR);
            }
            return false;
        }
        return false;
    }
}
