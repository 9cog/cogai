package defpackage;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.ToDoubleFunction;
/* compiled from: PG */
/* renamed from: fce  reason: default package */
/* loaded from: classes.dex */
public final class fce {
    public static final Integer a = 6;
    public static final Integer b;
    public static final Integer c;
    public static final Integer d;
    public static final Integer e;
    public static final long f;
    private static final Integer m;
    private static final Comparator n;
    public final Optional g;
    public final Optional h;
    public final Optional i;
    public final hdy j;
    public final Comparator k = n;
    public final hdy l;
    private final Context o;

    static {
        TimeUnit.MINUTES.toMillis(10L);
        m = 8;
        b = 8;
        c = 3;
        d = 2;
        e = 1;
        f = TimeUnit.HOURS.toMillis(1L);
        n = new Comparator() { // from class: fbp
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                ShortcutInfo shortcutInfo2 = (ShortcutInfo) obj2;
                Integer num = fce.a;
                if (shortcutInfo.isDynamic() && shortcutInfo2.isDynamic()) {
                    return Integer.compare(shortcutInfo.getRank(), shortcutInfo2.getRank());
                }
                if (!shortcutInfo.isDynamic() && !shortcutInfo2.isDynamic()) {
                    return -Long.compare(shortcutInfo.getLastChangedTimestamp(), shortcutInfo2.getLastChangedTimestamp());
                }
                if (!shortcutInfo.isDynamic()) {
                    return 1;
                }
                return -1;
            }
        };
    }

    public fce(Optional optional, Optional optional2, Optional optional3, hdy hdyVar, hdy hdyVar2, Context context) {
        this.g = optional;
        this.h = optional2;
        this.i = optional3;
        this.j = hdyVar;
        this.l = hdyVar2;
        this.o = context;
    }

    public static float a(long j) {
        Duration ofMillis = Duration.ofMillis(j);
        if (ofMillis.compareTo(Duration.ofDays(1L)) <= 0) {
            return 1.0f;
        }
        if (ofMillis.compareTo(Duration.ofDays(3L)) <= 0) {
            return 0.9f;
        }
        if (ofMillis.compareTo(Duration.ofDays(7L)) <= 0) {
            return 0.8f;
        }
        if (ofMillis.compareTo(Duration.ofDays(14L)) <= 0) {
            return 0.7f;
        }
        return 0.6f;
    }

    public static float b(int i, boolean z) {
        if (z) {
            if (i == 1) {
                return 0.2f;
            }
            if (i != 2) {
                return 0.0f;
            }
            return 0.15f;
        } else if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0.0f;
                }
                return 0.2f;
            }
            return 0.4f;
        } else {
            return 0.45f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float c(float f2, float f3) {
        if (f2 <= 0.0f && f3 <= 0.0f) {
            return ((f2 + 1.0f) * (f3 + 1.0f)) - 1.0f;
        }
        return 1.0f - ((1.0f - f2) * (1.0f - f3));
    }

    public static fcb d(Map map) {
        return new fcb(Collection.EL.stream(map.values()).filter(new fbt(3)).mapToDouble(new ToDoubleFunction() { // from class: fca
            @Override // java.util.function.ToDoubleFunction
            public final double applyAsDouble(Object obj) {
                return ((Float) obj).doubleValue();
            }
        }).average().orElse(0.0d), Collection.EL.stream(map.values()).filter(new fbt(4)).mapToDouble(new ToDoubleFunction() { // from class: fca
            @Override // java.util.function.ToDoubleFunction
            public final double applyAsDouble(Object obj) {
                return ((Float) obj).doubleValue();
            }
        }).average().orElse(0.0d));
    }

    public static String e(ewi ewiVar) {
        if ("com.google.android.apps.messaging".equals(ewiVar.b)) {
            return "classname.placeholder";
        }
        return ewiVar.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(ewi ewiVar) {
        return String.format("%s/%s/%s", ewiVar.b, e(ewiVar), Integer.valueOf(ewiVar.d));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(ewi ewiVar) {
        String str;
        evx evxVar = evx.a;
        int ordinal = ewiVar.a.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return ewiVar.d();
            }
            ShortcutInfo shortcutInfo = ewiVar.e;
            if (shortcutInfo != null) {
                str = shortcutInfo.getId();
            } else {
                str = null;
            }
            return String.format("%s/%s/%s/%s", str, ewiVar.b, e(ewiVar), Integer.valueOf(ewiVar.d));
        }
        return f(ewiVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l(String str) {
        if (str == null) {
            return 1;
        }
        if (str.startsWith("text/")) {
            return 2;
        }
        if (str.startsWith("image/")) {
            return 3;
        }
        if (str.startsWith("video/")) {
            return 4;
        }
        if (str.startsWith("audio/")) {
            return 5;
        }
        if (!str.startsWith("application/")) {
            return 1;
        }
        return 6;
    }

    public static void m(List list, Map map, Map map2, Map map3, int i, long j) {
        float f2 = 0.4f;
        for (int size = list.size() - 1; size >= 0; size--) {
            ewq ewqVar = (ewq) list.get(size);
            String g = g(ewqVar.b);
            int l = l(ewqVar.c);
            float f3 = 0.0f;
            Float valueOf = Float.valueOf(0.0f);
            map2.put(g, Float.valueOf(((Float) Map.EL.getOrDefault(map2, g, valueOf)).floatValue() + a(j - ewqVar.g.toEpochMilli())));
            if (i != 1 && i == l) {
                map3.put(g, Float.valueOf(((Float) Map.EL.getOrDefault(map3, g, valueOf)).floatValue() + a(j - ewqVar.g.toEpochMilli())));
            }
            int size2 = map.size();
            a.intValue();
            if (size2 < 6 || map.containsKey(g)) {
                float f4 = 0.05f;
                if (i != 1 && i == l) {
                    f3 = 0.05f;
                }
                map.put(g, Float.valueOf(Math.max(f3 + f2, ((Float) Map.EL.getOrDefault(map, g, valueOf)).floatValue())));
                if (size != list.size() - 1) {
                    f4 = 0.02f;
                }
                f2 -= f4;
            }
        }
    }

    public final void h(fcd fcdVar) {
        if (((exb) this.j.f()).r && fcdVar.a.e.isPinned()) {
            fcdVar.b += 10.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(lih lihVar, float f2) {
        char c2;
        lnq it = lihVar.o().iterator();
        float f3 = 1.0f;
        int i = 0;
        while (it.hasNext()) {
            float f4 = ((fcd) it.next()).b;
            if (Float.compare(f4, 0.0f) > 0) {
                i++;
                f3 = Math.min(f4, f3);
            }
        }
        m.intValue();
        if (i < 8) {
            String upperCase = this.o.getResources().getConfiguration().getLocales().get(0).getCountry().toUpperCase(Locale.ROOT);
            gbt.c(((ggi) this.l.f()).b, flu.a, "defaultDeviceCountry %s", upperCase);
            ArrayList<String> arrayList = new ArrayList();
            if (((ggi) this.l.f()).c) {
                int hashCode = upperCase.hashCode();
                if (hashCode != 2155) {
                    if (hashCode != 2177) {
                        if (hashCode != 2341) {
                            if (hashCode != 2374) {
                                if (hashCode != 2407) {
                                    if (hashCode != 2627) {
                                        if (hashCode == 2691 && upperCase.equals("TW")) {
                                            c2 = 5;
                                            switch (c2) {
                                                case 0:
                                                    arrayList.addAll(ewd.p);
                                                    break;
                                                case 1:
                                                    arrayList.addAll(ewd.q);
                                                    break;
                                                case 2:
                                                    arrayList.addAll(ewd.r);
                                                    break;
                                                case 3:
                                                    arrayList.addAll(ewd.s);
                                                    break;
                                                case 4:
                                                    arrayList.addAll(ewd.t);
                                                    break;
                                                case Barcode.PRODUCT /* 5 */:
                                                    arrayList.addAll(ewd.u);
                                                    break;
                                                case Barcode.SMS /* 6 */:
                                                    arrayList.addAll(ewd.v);
                                                    break;
                                            }
                                        }
                                        c2 = 65535;
                                        switch (c2) {
                                        }
                                    } else {
                                        if (upperCase.equals("RU")) {
                                            c2 = 3;
                                            switch (c2) {
                                            }
                                        }
                                        c2 = 65535;
                                        switch (c2) {
                                        }
                                    }
                                } else {
                                    if (upperCase.equals("KR")) {
                                        c2 = 0;
                                        switch (c2) {
                                        }
                                    }
                                    c2 = 65535;
                                    switch (c2) {
                                    }
                                }
                            } else {
                                if (upperCase.equals("JP")) {
                                    c2 = 4;
                                    switch (c2) {
                                    }
                                }
                                c2 = 65535;
                                switch (c2) {
                                }
                            }
                        } else {
                            if (upperCase.equals("IN")) {
                                c2 = 2;
                                switch (c2) {
                                }
                            }
                            c2 = 65535;
                            switch (c2) {
                            }
                        }
                    } else {
                        if (upperCase.equals("DE")) {
                            c2 = 6;
                            switch (c2) {
                            }
                        }
                        c2 = 65535;
                        switch (c2) {
                        }
                    }
                } else {
                    if (upperCase.equals("CN")) {
                        c2 = 1;
                        switch (c2) {
                        }
                    }
                    c2 = 65535;
                    switch (c2) {
                    }
                }
            }
            arrayList.addAll(ewd.o);
            float f5 = f3 * f2;
            for (String str : arrayList) {
                if (lihVar.g(str) && !Collection.EL.stream(lihVar.p(str).values()).anyMatch(new fbt(0))) {
                    ((fcd) Collection.EL.stream(lihVar.p(str).values()).findAny().get()).b = f5;
                    gbt.c(((ggi) this.l.f()).b, flu.a, "Promote popular app share target, packageId: %s, score: %.2f", str, Float.valueOf(f5));
                    i++;
                    f5 *= 0.9f;
                    m.intValue();
                    if (i == 8) {
                        return;
                    }
                }
            }
        }
    }

    public final boolean j(String str) {
        if (((exb) this.j.f()).p && ewd.w.contains(str)) {
            return true;
        }
        return false;
    }

    public final float k(String str, java.util.Map map, java.util.Map map2, java.util.Map map3, java.util.Map map4, fcb fcbVar, fcb fcbVar2) {
        double d2;
        float f2;
        double d3;
        float f3;
        Float valueOf = Float.valueOf(0.0f);
        Float f4 = (Float) Map.EL.getOrDefault(map, str, valueOf);
        float floatValue = f4.floatValue();
        Float f5 = (Float) Map.EL.getOrDefault(map2, str, valueOf);
        double d4 = fcbVar.a;
        Double valueOf2 = Double.valueOf(d4);
        double d5 = fcbVar.b;
        Double valueOf3 = Double.valueOf(d5);
        int compareTo = f5.compareTo(valueOf);
        Double valueOf4 = Double.valueOf(0.0d);
        if (compareTo > 0 && valueOf2.compareTo(valueOf4) > 0) {
            valueOf2.getClass();
            d2 = f5.floatValue() / d4;
        } else if (f5.compareTo(valueOf) < 0 && valueOf3.compareTo(valueOf4) < 0) {
            valueOf3.getClass();
            d2 = f5.floatValue() / d5;
        } else {
            d2 = 0.0d;
        }
        if (d2 >= 2.5d) {
            f2 = 0.2f;
        } else if (d2 >= 1.5d) {
            f2 = 0.15f;
        } else if (d2 >= 1.0d) {
            f2 = 0.1f;
        } else if (d2 >= 0.75d) {
            f2 = 0.05f;
        } else if (d2 > 0.0d) {
            f2 = 0.02f;
        } else {
            f2 = 0.0f;
        }
        if (f5.compareTo(valueOf) <= 0) {
            f2 = -f2;
        }
        Float f6 = (Float) Map.EL.getOrDefault(map3, str, valueOf);
        double d6 = fcbVar2.a;
        double d7 = fcbVar2.b;
        Double valueOf5 = Double.valueOf(d6);
        Double valueOf6 = Double.valueOf(d7);
        if (f6.compareTo(valueOf) > 0 && valueOf5.compareTo(valueOf4) > 0) {
            valueOf5.getClass();
            d3 = f6.floatValue() / d6;
        } else if (f6.compareTo(valueOf) < 0 && valueOf6.compareTo(valueOf4) < 0) {
            valueOf6.getClass();
            d3 = f6.floatValue() / d7;
        } else {
            d3 = 0.0d;
        }
        if (d3 >= 2.0d) {
            f3 = 0.2f;
        } else if (d3 >= 1.2d) {
            f3 = 0.15f;
        } else if (d3 > 0.0d) {
            f3 = 0.1f;
        } else {
            f3 = 0.0f;
        }
        if (f6.compareTo(valueOf) <= 0) {
            f3 = -f3;
        }
        float max = Math.max(c(c(floatValue, f2), f3) - ((Float) Map.EL.getOrDefault(map4, str, valueOf)).floatValue(), -1.0f) + 0.0f;
        gbt.c(((ggi) this.l.f()).b, flu.a, "Id: %s, recency:%.2f, freq_all:%.2f, freq_mime:%.2f, penalty:%.2f, total:%.2f", str, f4, Float.valueOf(f2), Float.valueOf(f3), Map.EL.getOrDefault(map4, str, valueOf), Float.valueOf(max));
        return max;
    }
}
