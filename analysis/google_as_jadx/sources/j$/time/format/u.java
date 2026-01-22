package j$.time.format;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class u extends t {
    private static final ConcurrentHashMap i = new ConcurrentHashMap();
    private final H e;
    private final boolean f;
    private final HashMap g;
    private final HashMap h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u(H h, boolean z) {
        super(r0, "ZoneText(" + r1 + ")");
        j$.time.temporal.p k = j$.time.temporal.k.k();
        String valueOf = String.valueOf(h);
        this.g = new HashMap();
        this.h = new HashMap();
        this.e = (H) Objects.requireNonNull(h, "textStyle");
        this.f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.time.format.t
    public final n a(w wVar) {
        HashMap hashMap;
        n f;
        H h = H.NARROW;
        H h2 = this.e;
        if (h2 == h) {
            return super.a(wVar);
        }
        Locale i2 = wVar.i();
        boolean k = wVar.k();
        Set a = j$.time.zone.i.a();
        int size = a.size();
        if (k) {
            hashMap = this.g;
        } else {
            hashMap = this.h;
        }
        Map.Entry entry = (Map.Entry) hashMap.get(i2);
        if (entry == null || ((Integer) entry.getKey()).intValue() != size || (f = (n) ((SoftReference) entry.getValue()).get()) == null) {
            f = n.f(wVar);
            String[][] zoneStrings = DateFormatSymbols.getInstance(i2).getZoneStrings();
            int length = zoneStrings.length;
            int i3 = 0;
            while (true) {
                int i4 = 1;
                if (i3 >= length) {
                    break;
                }
                String[] strArr = zoneStrings[i3];
                String str = strArr[0];
                if (a.contains(str)) {
                    f.a(str, str);
                    String a2 = I.a(str, i2);
                    if (h2 != H.FULL) {
                        i4 = 2;
                    }
                    while (i4 < strArr.length) {
                        f.a(strArr[i4], a2);
                        i4 += 2;
                    }
                }
                i3++;
            }
            hashMap.put(i2, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(f)));
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // j$.time.format.t, j$.time.format.InterfaceC0044f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(z zVar, StringBuilder sb) {
        ?? r0;
        H h;
        String str;
        H h2;
        String[] strArr;
        ZoneId zoneId = (ZoneId) zVar.f(j$.time.temporal.k.l());
        if (zoneId == null) {
            return false;
        }
        String n = zoneId.n();
        if (!(zoneId instanceof ZoneOffset)) {
            TemporalAccessor d = zVar.d();
            if (!this.f) {
                if (d.g(j$.time.temporal.a.INSTANT_SECONDS)) {
                    r0 = zoneId.e0().h(Instant.e0(d));
                } else {
                    j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
                    if (d.g(aVar)) {
                        j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_DAY;
                        if (d.g(aVar2)) {
                            LocalDateTime E = LocalDate.p0(d.A(aVar)).E(LocalTime.m0(d.A(aVar2)));
                            if (zoneId.e0().f(E) == null) {
                                r0 = zoneId.e0().h(E.q(zoneId).toInstant());
                            }
                        }
                    }
                }
                Locale c = zVar.c();
                h = H.NARROW;
                str = null;
                Map map = null;
                h2 = this.e;
                if (h2 != h) {
                    ConcurrentHashMap concurrentHashMap = i;
                    SoftReference softReference = (SoftReference) concurrentHashMap.get(n);
                    if (softReference == null || (map = (Map) softReference.get()) == null || (strArr = (String[]) map.get(c)) == null) {
                        TimeZone timeZone = TimeZone.getTimeZone(n);
                        String[] strArr2 = {n, timeZone.getDisplayName(false, 1, c), timeZone.getDisplayName(false, 0, c), timeZone.getDisplayName(true, 1, c), timeZone.getDisplayName(true, 0, c), n, n};
                        if (map == null) {
                            map = new ConcurrentHashMap();
                        }
                        map.put(c, strArr2);
                        concurrentHashMap.put(n, new SoftReference(map));
                        strArr = strArr2;
                    }
                    if (r0 != 0) {
                        if (r0 != 1) {
                            str = strArr[h2.o() + 5];
                        } else {
                            str = strArr[h2.o() + 3];
                        }
                    } else {
                        str = strArr[h2.o() + 1];
                    }
                }
                if (str != null) {
                    n = str;
                }
            }
            r0 = 2;
            Locale c2 = zVar.c();
            h = H.NARROW;
            str = null;
            Map map2 = null;
            h2 = this.e;
            if (h2 != h) {
            }
            if (str != null) {
            }
        }
        sb.append(n);
        return true;
    }
}
