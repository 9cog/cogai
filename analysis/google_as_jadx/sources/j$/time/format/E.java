package j$.time.format;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.InterfaceC0031d;
import j$.time.chrono.InterfaceC0037j;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class E implements TemporalAccessor {
    ZoneId b;
    j$.time.chrono.m c;
    boolean d;
    private F e;
    private ChronoLocalDate f;
    private LocalTime g;
    final HashMap a = new HashMap();
    j$.time.r h = j$.time.r.d;

    private void h(TemporalAccessor temporalAccessor) {
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.o oVar = (j$.time.temporal.o) entry.getKey();
            if (temporalAccessor.g(oVar)) {
                try {
                    long A = temporalAccessor.A(oVar);
                    long longValue = ((Long) entry.getValue()).longValue();
                    if (A == longValue) {
                        it.remove();
                    } else {
                        String valueOf = String.valueOf(oVar);
                        String valueOf2 = String.valueOf(oVar);
                        String valueOf3 = String.valueOf(temporalAccessor);
                        throw new RuntimeException("Conflict found: Field " + valueOf + " " + A + " differs from " + valueOf2 + " " + longValue + " derived from " + valueOf3);
                    }
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    private void n() {
        HashMap hashMap = this.a;
        if (hashMap.containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.b;
            if (zoneId != null) {
                p(zoneId);
                return;
            }
            Long l = (Long) hashMap.get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l != null) {
                p(ZoneOffset.o0(l.intValue()));
            }
        }
    }

    private void p(ZoneId zoneId) {
        HashMap hashMap = this.a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        InterfaceC0037j U = this.c.U(Instant.f0(((Long) hashMap.remove(aVar)).longValue()), zoneId);
        x(U.c());
        z(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(U.b().v0()));
    }

    private void s(long j, long j2, long j3, long j4) {
        if (this.e == F.LENIENT) {
            long h = j$.nio.channels.c.h(j$.nio.channels.c.h(j$.nio.channels.c.h(j$.nio.channels.c.l(j, 3600000000000L), j$.nio.channels.c.l(j2, 60000000000L)), j$.nio.channels.c.l(j3, 1000000000L)), j4);
            u(LocalTime.m0(j$.nio.file.attribute.p.g(h, 86400000000000L)), j$.time.r.b((int) j$.nio.file.attribute.p.f(h, 86400000000000L)));
            return;
        }
        int d0 = j$.time.temporal.a.MINUTE_OF_HOUR.d0(j2);
        int d02 = j$.time.temporal.a.NANO_OF_SECOND.d0(j4);
        if (this.e == F.SMART && j == 24 && d0 == 0 && j3 == 0 && d02 == 0) {
            u(LocalTime.g, j$.time.r.b(1));
        } else {
            u(LocalTime.l0(j$.time.temporal.a.HOUR_OF_DAY.d0(j), d0, j$.time.temporal.a.SECOND_OF_MINUTE.d0(j3), d02), j$.time.r.d);
        }
    }

    private void t() {
        HashMap hashMap = this.a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (hashMap.containsKey(aVar)) {
            long longValue = ((Long) hashMap.remove(aVar)).longValue();
            F f = this.e;
            if (f == F.STRICT || (f == F.SMART && longValue != 0)) {
                aVar.e0(longValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (longValue == 24) {
                longValue = 0;
            }
            z(aVar, aVar2, Long.valueOf(longValue));
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (hashMap.containsKey(aVar3)) {
            long longValue2 = ((Long) hashMap.remove(aVar3)).longValue();
            F f2 = this.e;
            if (f2 == F.STRICT || (f2 == F.SMART && longValue2 != 0)) {
                aVar3.e0(longValue2);
            }
            z(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(longValue2 != 12 ? longValue2 : 0L));
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (hashMap.containsKey(aVar4)) {
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (hashMap.containsKey(aVar5)) {
                long longValue3 = ((Long) hashMap.remove(aVar4)).longValue();
                long longValue4 = ((Long) hashMap.remove(aVar5)).longValue();
                if (this.e == F.LENIENT) {
                    z(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(j$.nio.channels.c.h(j$.nio.channels.c.l(longValue3, 12), longValue4)));
                } else {
                    aVar4.e0(longValue3);
                    aVar5.e0(longValue3);
                    z(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((longValue3 * 12) + longValue4));
                }
            }
        }
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (hashMap.containsKey(aVar6)) {
            long longValue5 = ((Long) hashMap.remove(aVar6)).longValue();
            if (this.e != F.LENIENT) {
                aVar6.e0(longValue5);
            }
            z(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue5 / 3600000000000L));
            z(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue5 / 60000000000L) % 60));
            z(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((longValue5 / 1000000000) % 60));
            z(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue5 % 1000000000));
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (hashMap.containsKey(aVar7)) {
            long longValue6 = ((Long) hashMap.remove(aVar7)).longValue();
            if (this.e != F.LENIENT) {
                aVar7.e0(longValue6);
            }
            z(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue6 / 1000000));
            z(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue6 % 1000000));
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (hashMap.containsKey(aVar8)) {
            long longValue7 = ((Long) hashMap.remove(aVar8)).longValue();
            if (this.e != F.LENIENT) {
                aVar8.e0(longValue7);
            }
            z(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(longValue7 / 1000));
            z(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue7 % 1000));
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (hashMap.containsKey(aVar9)) {
            long longValue8 = ((Long) hashMap.remove(aVar9)).longValue();
            if (this.e != F.LENIENT) {
                aVar9.e0(longValue8);
            }
            z(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue8 / 3600));
            z(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((longValue8 / 60) % 60));
            z(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(longValue8 % 60));
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (hashMap.containsKey(aVar10)) {
            long longValue9 = ((Long) hashMap.remove(aVar10)).longValue();
            if (this.e != F.LENIENT) {
                aVar10.e0(longValue9);
            }
            z(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(longValue9 / 60));
            z(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(longValue9 % 60));
        }
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (hashMap.containsKey(aVar11)) {
            long longValue10 = ((Long) hashMap.get(aVar11)).longValue();
            F f3 = this.e;
            F f4 = F.LENIENT;
            if (f3 != f4) {
                aVar11.e0(longValue10);
            }
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (hashMap.containsKey(aVar12)) {
                long longValue11 = ((Long) hashMap.remove(aVar12)).longValue();
                if (this.e != f4) {
                    aVar12.e0(longValue11);
                }
                longValue10 = (longValue10 % 1000) + (longValue11 * 1000);
                z(aVar12, aVar11, Long.valueOf(longValue10));
            }
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (hashMap.containsKey(aVar13)) {
                long longValue12 = ((Long) hashMap.remove(aVar13)).longValue();
                if (this.e != f4) {
                    aVar13.e0(longValue12);
                }
                z(aVar13, aVar11, Long.valueOf((longValue10 % 1000000) + (longValue12 * 1000000)));
            }
        }
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (hashMap.containsKey(aVar14)) {
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (hashMap.containsKey(aVar15)) {
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (hashMap.containsKey(aVar16) && hashMap.containsKey(aVar11)) {
                    s(((Long) hashMap.remove(aVar14)).longValue(), ((Long) hashMap.remove(aVar15)).longValue(), ((Long) hashMap.remove(aVar16)).longValue(), ((Long) hashMap.remove(aVar11)).longValue());
                }
            }
        }
    }

    private void u(LocalTime localTime, j$.time.r rVar) {
        LocalTime localTime2 = this.g;
        if (localTime2 != null) {
            if (localTime2.equals(localTime)) {
                j$.time.r rVar2 = this.h;
                rVar2.getClass();
                j$.time.r rVar3 = j$.time.r.d;
                if (rVar2 == rVar3 || rVar == rVar3 || this.h.equals(rVar)) {
                    this.h = rVar;
                    return;
                }
                throw new RuntimeException(j$.time.f.d("Conflict found: Fields resolved to different excess periods: ", String.valueOf(this.h), " ", String.valueOf(rVar)));
            }
            throw new RuntimeException(j$.time.f.d("Conflict found: Fields resolved to different times: ", String.valueOf(this.g), " ", String.valueOf(localTime)));
        }
        this.g = localTime;
        this.h = rVar;
    }

    private void x(ChronoLocalDate chronoLocalDate) {
        ChronoLocalDate chronoLocalDate2 = this.f;
        if (chronoLocalDate2 != null) {
            if (chronoLocalDate != null && !chronoLocalDate2.equals(chronoLocalDate)) {
                throw new RuntimeException(j$.time.f.d("Conflict found: Fields resolved to two different dates: ", String.valueOf(this.f), " ", String.valueOf(chronoLocalDate)));
            }
        } else if (chronoLocalDate != null) {
            if (this.c.equals(chronoLocalDate.a())) {
                this.f = chronoLocalDate;
                return;
            }
            throw new RuntimeException("ChronoLocalDate must use the effective parsed chronology: ".concat(String.valueOf(this.c)));
        }
    }

    private void z(j$.time.temporal.o oVar, j$.time.temporal.a aVar, Long l) {
        Long l2 = (Long) this.a.put(aVar, l);
        if (l2 != null && l2.longValue() != l.longValue()) {
            String valueOf = String.valueOf(aVar);
            String valueOf2 = String.valueOf(aVar);
            String valueOf3 = String.valueOf(oVar);
            throw new RuntimeException("Conflict found: " + valueOf + " " + l2 + " differs from " + valueOf2 + " " + l + " while resolving  " + valueOf3);
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        Objects.requireNonNull(oVar, "field");
        Long l = (Long) this.a.get(oVar);
        if (l != null) {
            return l.longValue();
        }
        ChronoLocalDate chronoLocalDate = this.f;
        if (chronoLocalDate != null && chronoLocalDate.g(oVar)) {
            return this.f.A(oVar);
        }
        LocalTime localTime = this.g;
        if (localTime != null && localTime.g(oVar)) {
            return this.g.A(oVar);
        }
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.v(this);
        }
        throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.l()) {
            return this.b;
        }
        if (pVar == j$.time.temporal.k.e()) {
            return this.c;
        }
        if (pVar == j$.time.temporal.k.f()) {
            ChronoLocalDate chronoLocalDate = this.f;
            if (chronoLocalDate == null) {
                return null;
            }
            return LocalDate.f0(chronoLocalDate);
        } else if (pVar == j$.time.temporal.k.g()) {
            return this.g;
        } else {
            if (pVar == j$.time.temporal.k.i()) {
                Long l = (Long) this.a.get(j$.time.temporal.a.OFFSET_SECONDS);
                if (l != null) {
                    return ZoneOffset.o0(l.intValue());
                }
                ZoneId zoneId = this.b;
                if (zoneId instanceof ZoneOffset) {
                    return zoneId;
                }
                return pVar.h(this);
            } else if (pVar == j$.time.temporal.k.k()) {
                return pVar.h(this);
            } else {
                if (pVar == j$.time.temporal.k.j()) {
                    return null;
                }
                return pVar.h(this);
            }
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (this.a.containsKey(oVar)) {
            return true;
        }
        ChronoLocalDate chronoLocalDate = this.f;
        if (chronoLocalDate != null && chronoLocalDate.g(oVar)) {
            return true;
        }
        LocalTime localTime = this.g;
        if (localTime != null && localTime.g(oVar)) {
            return true;
        }
        if (oVar != null && !(oVar instanceof j$.time.temporal.a) && oVar.w(this)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(F f) {
        ChronoLocalDate chronoLocalDate;
        LocalTime localTime;
        j$.time.temporal.a aVar;
        j$.time.r rVar;
        j$.time.r rVar2;
        long j;
        long j2;
        long j3;
        HashMap hashMap = this.a;
        this.e = f;
        n();
        x(this.c.S(hashMap, this.e));
        t();
        if (hashMap.size() > 0) {
            int i = 0;
            loop0: while (i < 50) {
                for (Map.Entry entry : hashMap.entrySet()) {
                    j$.time.temporal.o oVar = (j$.time.temporal.o) entry.getKey();
                    TemporalAccessor r = oVar.r(hashMap, this, this.e);
                    if (r != null) {
                        if (r instanceof InterfaceC0037j) {
                            InterfaceC0037j interfaceC0037j = (InterfaceC0037j) r;
                            ZoneId zoneId = this.b;
                            if (zoneId == null) {
                                this.b = interfaceC0037j.y();
                            } else if (!zoneId.equals(interfaceC0037j.y())) {
                                throw new RuntimeException("ChronoZonedDateTime must use the effective parsed zone: ".concat(String.valueOf(this.b)));
                            }
                            r = interfaceC0037j.O();
                        }
                        if (r instanceof InterfaceC0031d) {
                            InterfaceC0031d interfaceC0031d = (InterfaceC0031d) r;
                            u(interfaceC0031d.b(), j$.time.r.d);
                            x(interfaceC0031d.c());
                        } else if (r instanceof ChronoLocalDate) {
                            x((ChronoLocalDate) r);
                        } else if (r instanceof LocalTime) {
                            u((LocalTime) r, j$.time.r.d);
                        } else {
                            throw new RuntimeException("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                        }
                    } else if (!hashMap.containsKey(oVar)) {
                        break;
                    }
                    i++;
                }
            }
            if (i != 50) {
                if (i > 0) {
                    n();
                    x(this.c.S(hashMap, this.e));
                    t();
                }
            } else {
                throw new RuntimeException("One of the parsed fields has an incorrectly implemented resolve method");
            }
        }
        if (this.g == null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (hashMap.containsKey(aVar2)) {
                long longValue = ((Long) hashMap.remove(aVar2)).longValue();
                j$.time.temporal.a aVar3 = j$.time.temporal.a.MICRO_OF_SECOND;
                if (hashMap.containsKey(aVar3)) {
                    long longValue2 = (((Long) hashMap.get(aVar3)).longValue() % 1000) + (longValue * 1000);
                    z(aVar2, aVar3, Long.valueOf(longValue2));
                    hashMap.remove(aVar3);
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue2 * 1000));
                } else {
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(longValue * 1000000));
                }
            } else {
                Object obj = j$.time.temporal.a.MICRO_OF_SECOND;
                if (hashMap.containsKey(obj)) {
                    hashMap.put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(((Long) hashMap.remove(obj)).longValue() * 1000));
                }
            }
            Object obj2 = j$.time.temporal.a.HOUR_OF_DAY;
            Long l = (Long) hashMap.get(obj2);
            if (l != null) {
                Object obj3 = j$.time.temporal.a.MINUTE_OF_HOUR;
                Long l2 = (Long) hashMap.get(obj3);
                Object obj4 = j$.time.temporal.a.SECOND_OF_MINUTE;
                Long l3 = (Long) hashMap.get(obj4);
                Object obj5 = j$.time.temporal.a.NANO_OF_SECOND;
                Long l4 = (Long) hashMap.get(obj5);
                if ((l2 != null || (l3 == null && l4 == null)) && (l2 == null || l3 != null || l4 == null)) {
                    if (l2 != null) {
                        j = l2.longValue();
                    } else {
                        j = 0;
                    }
                    if (l3 != null) {
                        j2 = l3.longValue();
                    } else {
                        j2 = 0;
                    }
                    if (l4 != null) {
                        j3 = l4.longValue();
                    } else {
                        j3 = 0;
                    }
                    s(l.longValue(), j, j2, j3);
                    hashMap.remove(obj2);
                    hashMap.remove(obj3);
                    hashMap.remove(obj4);
                    hashMap.remove(obj5);
                }
                chronoLocalDate = this.f;
                if (chronoLocalDate != null) {
                    h(chronoLocalDate);
                }
                localTime = this.g;
                if (localTime != null) {
                    h(localTime);
                    if (this.f != null && hashMap.size() > 0) {
                        h(this.f.E(this.g));
                    }
                }
                if (this.f != null && this.g != null) {
                    rVar = this.h;
                    rVar.getClass();
                    rVar2 = j$.time.r.d;
                    if (rVar != rVar2) {
                        this.f = this.f.R(this.h);
                        this.h = rVar2;
                    }
                }
                if (this.g == null && (hashMap.containsKey(j$.time.temporal.a.INSTANT_SECONDS) || hashMap.containsKey(j$.time.temporal.a.SECOND_OF_DAY) || hashMap.containsKey(j$.time.temporal.a.SECOND_OF_MINUTE))) {
                    aVar = j$.time.temporal.a.NANO_OF_SECOND;
                    if (!hashMap.containsKey(aVar)) {
                        long longValue3 = ((Long) hashMap.get(aVar)).longValue();
                        hashMap.put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(longValue3 / 1000));
                        hashMap.put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(longValue3 / 1000000));
                    } else {
                        hashMap.put(aVar, 0L);
                        hashMap.put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                        hashMap.put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                    }
                }
                if (this.f == null && this.g != null) {
                    Long l5 = (Long) hashMap.get(j$.time.temporal.a.OFFSET_SECONDS);
                    if (l5 != null) {
                        hashMap.put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(this.f.E(this.g).q(ZoneOffset.o0(l5.intValue())).c0()));
                        return;
                    } else if (this.b != null) {
                        hashMap.put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(this.f.E(this.g).q(this.b).c0()));
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (this.e != F.LENIENT && hashMap.size() > 0) {
            for (Map.Entry entry2 : hashMap.entrySet()) {
                j$.time.temporal.o oVar2 = (j$.time.temporal.o) entry2.getKey();
                if ((oVar2 instanceof j$.time.temporal.a) && ((j$.time.temporal.a) oVar2).f0()) {
                    ((j$.time.temporal.a) oVar2).e0(((Long) entry2.getValue()).longValue());
                }
            }
        }
        chronoLocalDate = this.f;
        if (chronoLocalDate != null) {
        }
        localTime = this.g;
        if (localTime != null) {
        }
        if (this.f != null) {
            rVar = this.h;
            rVar.getClass();
            rVar2 = j$.time.r.d;
            if (rVar != rVar2) {
            }
        }
        if (this.g == null) {
            aVar = j$.time.temporal.a.NANO_OF_SECOND;
            if (!hashMap.containsKey(aVar)) {
            }
        }
        if (this.f == null) {
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ int r(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.a(this, oVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.a);
        sb.append(',');
        sb.append(this.c);
        if (this.b != null) {
            sb.append(',');
            sb.append(this.b);
        }
        if (this.f != null || this.g != null) {
            sb.append(" resolved to ");
            ChronoLocalDate chronoLocalDate = this.f;
            if (chronoLocalDate != null) {
                sb.append(chronoLocalDate);
                if (this.g != null) {
                    sb.append('T');
                    sb.append(this.g);
                }
            } else {
                sb.append(this.g);
            }
        }
        return sb.toString();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ j$.time.temporal.r w(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.d(this, oVar);
    }
}
