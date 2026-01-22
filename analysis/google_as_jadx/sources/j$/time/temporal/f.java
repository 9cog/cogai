package j$.time.temporal;

import j$.time.LocalDate;
import j$.time.chrono.AbstractC0035h;
import j$.time.format.F;
import java.util.HashMap;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
abstract class f implements o {
    public static final f DAY_OF_QUARTER;
    public static final f QUARTER_OF_YEAR;
    public static final f WEEK_BASED_YEAR;
    public static final f WEEK_OF_WEEK_BASED_YEAR;
    private static final int[] a;
    private static final /* synthetic */ f[] b;

    static {
        f fVar = new f() { // from class: j$.time.temporal.b
            @Override // j$.time.temporal.o
            public final Temporal A(Temporal temporal, long j) {
                long v = v(temporal);
                o().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.d((j - v) + temporal.A(aVar), aVar);
            }

            @Override // j$.time.temporal.o
            public final r G(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    long A = temporalAccessor.A(f.QUARTER_OF_YEAR);
                    if (A == 1) {
                        if (j$.time.chrono.t.d.Z(temporalAccessor.A(a.YEAR))) {
                            return r.j(1L, 91L);
                        }
                        return r.j(1L, 90L);
                    } else if (A == 2) {
                        return r.j(1L, 91L);
                    } else {
                        if (A != 3 && A != 4) {
                            return o();
                        }
                        return r.j(1L, 92L);
                    }
                }
                throw new RuntimeException("Unsupported field: DayOfQuarter");
            }

            @Override // j$.time.temporal.o
            public final r o() {
                return r.k(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.f, j$.time.temporal.o
            public final TemporalAccessor r(HashMap hashMap, TemporalAccessor temporalAccessor, F f) {
                long j;
                LocalDate localDate;
                a aVar = a.YEAR;
                Long l = (Long) hashMap.get(aVar);
                o oVar = f.QUARTER_OF_YEAR;
                Long l2 = (Long) hashMap.get(oVar);
                if (l != null && l2 != null) {
                    int d0 = aVar.d0(l.longValue());
                    long longValue = ((Long) hashMap.get(f.DAY_OF_QUARTER)).longValue();
                    o oVar2 = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        if (f == F.LENIENT) {
                            localDate = LocalDate.of(d0, 1, 1).r0(j$.nio.channels.c.l(j$.nio.channels.c.m(l2.longValue(), 1L), 3));
                            j = j$.nio.channels.c.m(longValue, 1L);
                        } else {
                            LocalDate of = LocalDate.of(d0, ((oVar.o().a(l2.longValue(), oVar) - 1) * 3) + 1, 1);
                            if (longValue < 1 || longValue > 90) {
                                if (f == F.STRICT) {
                                    G(of).b(longValue, this);
                                } else {
                                    o().b(longValue, this);
                                }
                            }
                            j = longValue - 1;
                            localDate = of;
                        }
                        hashMap.remove(this);
                        hashMap.remove(aVar);
                        hashMap.remove(oVar);
                        return localDate.plusDays(j);
                    }
                    throw new RuntimeException("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override // j$.time.temporal.o
            public final long v(TemporalAccessor temporalAccessor) {
                int[] iArr;
                int i;
                if (w(temporalAccessor)) {
                    int r = temporalAccessor.r(a.DAY_OF_YEAR);
                    int r2 = temporalAccessor.r(a.MONTH_OF_YEAR);
                    long A = temporalAccessor.A(a.YEAR);
                    iArr = f.a;
                    int i2 = (r2 - 1) / 3;
                    if (j$.time.chrono.t.d.Z(A)) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    return r - iArr[i2 + i];
                }
                throw new RuntimeException("Unsupported field: DayOfQuarter");
            }

            @Override // j$.time.temporal.o
            public final boolean w(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.g(a.DAY_OF_YEAR) && temporalAccessor.g(a.MONTH_OF_YEAR) && temporalAccessor.g(a.YEAR)) {
                    o oVar = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        return true;
                    }
                }
                return false;
            }
        };
        DAY_OF_QUARTER = fVar;
        f fVar2 = new f() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.o
            public final Temporal A(Temporal temporal, long j) {
                long v = v(temporal);
                o().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.d(((j - v) * 3) + temporal.A(aVar), aVar);
            }

            @Override // j$.time.temporal.o
            public final r G(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    return o();
                }
                throw new RuntimeException("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.o
            public final r o() {
                return r.j(1L, 4L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override // j$.time.temporal.o
            public final long v(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    return (temporalAccessor.A(a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new RuntimeException("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.o
            public final boolean w(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.g(a.MONTH_OF_YEAR)) {
                    o oVar = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        return true;
                    }
                }
                return false;
            }
        };
        QUARTER_OF_YEAR = fVar2;
        f fVar3 = new f() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.o
            public final Temporal A(Temporal temporal, long j) {
                o().b(j, this);
                return temporal.e(j$.nio.channels.c.m(j, v(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.o
            public final r G(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    return f.h0(LocalDate.f0(temporalAccessor));
                }
                throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final r o() {
                return r.k(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.f, j$.time.temporal.o
            public final TemporalAccessor r(HashMap hashMap, TemporalAccessor temporalAccessor, F f) {
                LocalDate d;
                long j;
                long j2;
                o oVar = f.WEEK_BASED_YEAR;
                Long l = (Long) hashMap.get(oVar);
                a aVar = a.DAY_OF_WEEK;
                Long l2 = (Long) hashMap.get(aVar);
                if (l != null && l2 != null) {
                    int a2 = oVar.o().a(l.longValue(), oVar);
                    long longValue = ((Long) hashMap.get(f.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    o oVar2 = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        LocalDate of = LocalDate.of(a2, 1, 4);
                        if (f == F.LENIENT) {
                            long longValue2 = l2.longValue();
                            if (longValue2 > 7) {
                                long j3 = longValue2 - 1;
                                of = of.s0(j3 / 7);
                                j2 = j3 % 7;
                            } else {
                                j = 1;
                                if (longValue2 < 1) {
                                    of = of.s0(j$.nio.channels.c.m(longValue2, 7L) / 7);
                                    j2 = (longValue2 + 6) % 7;
                                }
                                d = of.s0(j$.nio.channels.c.m(longValue, j)).d(longValue2, aVar);
                            }
                            j = 1;
                            longValue2 = j2 + 1;
                            d = of.s0(j$.nio.channels.c.m(longValue, j)).d(longValue2, aVar);
                        } else {
                            int d0 = aVar.d0(l2.longValue());
                            if (longValue < 1 || longValue > 52) {
                                if (f == F.STRICT) {
                                    f.h0(of).b(longValue, this);
                                } else {
                                    o().b(longValue, this);
                                }
                            }
                            d = of.s0(longValue - 1).d(d0, aVar);
                        }
                        hashMap.remove(this);
                        hashMap.remove(oVar);
                        hashMap.remove(aVar);
                        return d;
                    }
                    throw new RuntimeException("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override // j$.time.temporal.o
            public final long v(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    return f.e0(LocalDate.f0(temporalAccessor));
                }
                throw new RuntimeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final boolean w(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.g(a.EPOCH_DAY)) {
                    o oVar = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        return true;
                    }
                }
                return false;
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = fVar3;
        f fVar4 = new f() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.o
            public final Temporal A(Temporal temporal, long j) {
                int j0;
                if (w(temporal)) {
                    int a2 = a.YEAR.o().a(j, f.WEEK_BASED_YEAR);
                    LocalDate f0 = LocalDate.f0(temporal);
                    a aVar = a.DAY_OF_WEEK;
                    int r = f0.r(aVar);
                    int e0 = f.e0(f0);
                    if (e0 == 53) {
                        j0 = f.j0(a2);
                        if (j0 == 52) {
                            e0 = 52;
                        }
                    }
                    LocalDate of = LocalDate.of(a2, 1, 4);
                    return temporal.v(of.plusDays(((e0 - 1) * 7) + (r - of.r(aVar))));
                }
                throw new RuntimeException("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final r G(TemporalAccessor temporalAccessor) {
                if (w(temporalAccessor)) {
                    return o();
                }
                throw new RuntimeException("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final r o() {
                return a.YEAR.o();
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override // j$.time.temporal.o
            public final long v(TemporalAccessor temporalAccessor) {
                int i0;
                if (w(temporalAccessor)) {
                    i0 = f.i0(LocalDate.f0(temporalAccessor));
                    return i0;
                }
                throw new RuntimeException("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final boolean w(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.g(a.EPOCH_DAY)) {
                    o oVar = h.a;
                    if (AbstractC0035h.p(temporalAccessor).equals(j$.time.chrono.t.d)) {
                        return true;
                    }
                }
                return false;
            }
        };
        WEEK_BASED_YEAR = fVar4;
        b = new f[]{fVar, fVar2, fVar3, fVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e0(LocalDate localDate) {
        int ordinal = localDate.h0().ordinal();
        int i = 1;
        int i0 = localDate.i0() - 1;
        int i2 = (3 - ordinal) + i0;
        int i3 = i2 - ((i2 / 7) * 7);
        int i4 = i3 - 3;
        if (i4 < -3) {
            i4 = i3 + 4;
        }
        if (i0 < i4) {
            return (int) r.j(1L, j0(i0(localDate.x0(180).t0(-1L)))).d();
        }
        int i5 = ((i0 - i4) / 7) + 1;
        if (i5 != 53 || i4 == -3 || (i4 == -2 && localDate.Q())) {
            i = i5;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static r h0(LocalDate localDate) {
        return r.j(1L, j0(i0(localDate)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i0(LocalDate localDate) {
        int year = localDate.getYear();
        int i0 = localDate.i0();
        if (i0 <= 3) {
            if (i0 - localDate.h0().ordinal() < -2) {
                return year - 1;
            }
            return year;
        } else if (i0 >= 363) {
            if (((i0 - 363) - (localDate.Q() ? 1 : 0)) - localDate.h0().ordinal() >= 0) {
                return year + 1;
            }
            return year;
        } else {
            return year;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j0(int i) {
        LocalDate of = LocalDate.of(i, 1, 1);
        if (of.h0() != j$.time.d.THURSDAY) {
            if (of.h0() != j$.time.d.WEDNESDAY || !of.Q()) {
                return 52;
            }
            return 53;
        }
        return 53;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) b.clone();
    }

    @Override // j$.time.temporal.o
    public final boolean J() {
        return true;
    }

    public /* synthetic */ TemporalAccessor r(HashMap hashMap, TemporalAccessor temporalAccessor, F f) {
        return null;
    }
}
