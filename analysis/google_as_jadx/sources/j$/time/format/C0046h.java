package j$.time.format;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.AbstractC0035h;
import j$.time.temporal.TemporalAccessor;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.time.format.h  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0046h implements InterfaceC0044f {
    @Override // j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        Long l;
        long j;
        Long e = zVar.e(j$.time.temporal.a.INSTANT_SECONDS);
        TemporalAccessor d = zVar.d();
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        if (d.g(aVar)) {
            l = Long.valueOf(zVar.d().A(aVar));
        } else {
            l = null;
        }
        int i = 0;
        if (e == null) {
            return false;
        }
        long longValue = e.longValue();
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        int d0 = aVar.d0(j);
        if (longValue >= -62167219200L) {
            long j2 = longValue - 253402300800L;
            long f = j$.nio.file.attribute.p.f(j2, 315569520000L) + 1;
            LocalDateTime j0 = LocalDateTime.j0(j$.nio.file.attribute.p.g(j2, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (f > 0) {
                sb.append('+');
                sb.append(f);
            }
            sb.append(j0);
            if (j0.getSecond() == 0) {
                sb.append(":00");
            }
        } else {
            long j3 = longValue + 62167219200L;
            long j4 = j3 / 315569520000L;
            long j5 = j3 % 315569520000L;
            LocalDateTime j02 = LocalDateTime.j0(j5 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb.length();
            sb.append(j02);
            if (j02.getSecond() == 0) {
                sb.append(":00");
            }
            if (j4 < 0) {
                if (j02.getYear() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j4 - 1));
                } else if (j5 == 0) {
                    sb.insert(length, j4);
                } else {
                    sb.insert(length + 1, Math.abs(j4));
                }
            }
        }
        if (d0 > 0) {
            sb.append('.');
            int i2 = 100000000;
            while (true) {
                if (d0 <= 0 && i % 3 == 0 && i >= -2) {
                    break;
                }
                int i3 = d0 / i2;
                sb.append((char) (i3 + 48));
                d0 -= i3 * i2;
                i2 /= 10;
                i++;
            }
        }
        sb.append('Z');
        return true;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        v vVar = new v();
        vVar.a(DateTimeFormatter.g);
        vVar.e('T');
        j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
        vVar.o(aVar, 2);
        vVar.e(':');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
        vVar.o(aVar2, 2);
        vVar.e(':');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
        vVar.o(aVar3, 2);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
        int i6 = 0;
        vVar.b(aVar4, 0, 9, true);
        vVar.e('Z');
        C0043e g = vVar.x().g();
        w d = wVar.d();
        int r = g.r(d, charSequence, i);
        if (r < 0) {
            return r;
        }
        long longValue = d.j(j$.time.temporal.a.YEAR).longValue();
        int intValue = d.j(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
        int intValue2 = d.j(j$.time.temporal.a.DAY_OF_MONTH).intValue();
        int intValue3 = d.j(aVar).intValue();
        int intValue4 = d.j(aVar2).intValue();
        Long j = d.j(aVar3);
        Long j2 = d.j(aVar4);
        if (j != null) {
            i2 = j.intValue();
        } else {
            i2 = 0;
        }
        if (j2 != null) {
            i3 = j2.intValue();
        } else {
            i3 = 0;
        }
        if (intValue3 == 24 && intValue4 == 0 && i2 == 0 && i3 == 0) {
            i5 = i2;
            i6 = 1;
            i4 = 0;
        } else if (intValue3 == 23 && intValue4 == 59 && i2 == 60) {
            wVar.p();
            i4 = intValue3;
            i5 = 59;
        } else {
            i4 = intValue3;
            i5 = i2;
        }
        try {
            int i7 = i3;
            return wVar.o(aVar4, i7, i, wVar.o(j$.time.temporal.a.INSTANT_SECONDS, j$.nio.channels.c.l(longValue / 10000, 315569520000L) + AbstractC0035h.n(LocalDateTime.of(((int) longValue) % 10000, intValue, intValue2, i4, intValue4, i5, 0).l0(i6), ZoneOffset.UTC), i, r));
        } catch (RuntimeException unused) {
            return ~i;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
