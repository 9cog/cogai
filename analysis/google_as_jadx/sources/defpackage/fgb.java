package defpackage;

import android.os.Process;
import j$.time.Duration;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: fgb  reason: default package */
/* loaded from: classes.dex */
public final class fgb implements ffr {
    public static final Duration a;
    private final eyu b;
    private final hdy c;
    private final Optional d;
    private final int e;
    private final erm f;

    static {
        Duration ofMinutes = Duration.ofMinutes(5L);
        ogo.d(ofMinutes, "ofMinutes(...)");
        a = ofMinutes;
    }

    public fgb(lxu lxuVar, eyu eyuVar, hdy hdyVar, erm ermVar, Optional optional) {
        ogo.e(lxuVar, "timeSource");
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(hdyVar, "configReader");
        ogo.e(ermVar, "appCacheManager");
        ogo.e(optional, "postureManager");
        this.b = eyuVar;
        this.c = hdyVar;
        this.f = ermVar;
        this.d = optional;
        this.e = Process.myUserHandle().getIdentifier();
    }

    @Override // defpackage.ffs
    public final int a() {
        return this.b.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0275, code lost:
        if (r0 == null) goto L154;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    @Override // defpackage.ffr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ewx b(String str) {
        float f;
        Map map;
        float f2;
        eww ewwVar;
        boolean z;
        Instant instant;
        ffx ffxVar;
        float f3;
        eww ewwVar2;
        HashMap hashMap = new HashMap();
        boolean z2 = ((exb) this.c.f()).c;
        Instant now = Instant.now();
        ogo.d(now, "instant(...)");
        Instant o = now.o(14L, ChronoUnit.DAYS);
        ogo.d(o, "minus(...)");
        List c = this.b.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : c) {
            if (obj instanceof ewk) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((ewk) obj2).e.isAfter(o)) {
                arrayList2.add(obj2);
            }
        }
        if (((exb) this.c.f()).O) {
            this.d.isPresent();
        }
        eww ewwVar3 = eww.a;
        odj odjVar = new odj(new odk(arrayList2), 0);
        boolean z3 = false;
        ewk ewkVar = null;
        ewk ewkVar2 = null;
        float f4 = 0.0f;
        float f5 = 0.0f;
        while (odjVar.hasNext()) {
            ewk ewkVar3 = (ewk) odjVar.next();
            if ((!ogo.i(str, "home") || z2 || ogo.i(ewkVar3.d, ewe.e.s) || ogo.i(ewkVar3.d, ewe.h.s) || ogo.i(ewkVar3.d, ewe.i.s)) && (ewwVar3 == (ewwVar = eww.a) || (ewwVar2 = ewkVar3.f) == ewwVar || ewwVar2 == ewwVar3)) {
                long millis = Duration.between(ewkVar3.e, now).toMillis();
                if (ewkVar == null) {
                    ewkVar = ewk.e(ewkVar3);
                    z = z2;
                    if (Duration.between(ewkVar.e, now).compareTo(a) <= 0) {
                        z3 = true;
                    }
                } else {
                    z = z2;
                }
                if (ewkVar2 != null && z3) {
                    if (!ogo.i(ewkVar2.c, ewkVar3.c) && ogo.i(ewkVar.c, ewkVar3.c) && Duration.between(ewkVar3.e, ewkVar2.e).compareTo(a) <= 0) {
                        instant = now;
                        ffx ffxVar2 = (ffx) Map.EL.getOrDefault(hashMap, ewkVar2.c, new ffx(null));
                        ffxVar2.d += 1.0f;
                        hashMap.put(ewkVar2.c, ffxVar2);
                        if (!fha.d(ewkVar3)) {
                            ewkVar2 = null;
                        } else {
                            ewkVar2 = ewk.e(ewkVar3);
                        }
                        eww ewwVar4 = ewwVar3;
                        odj odjVar2 = odjVar;
                        ffxVar = (ffx) Map.EL.getOrDefault(hashMap, ewkVar3.c, new ffx(null));
                        float f6 = ((int) (millis / 1200000)) + 1;
                        if (!ffxVar.f) {
                            f4 += 1.0f;
                            float f7 = f5 + f4;
                            if (f7 != 0.0f && f6 != 0.0f) {
                                ffxVar.a = 1.0f / (f7 * f6);
                            }
                            ffxVar.f = true;
                        }
                        if (!fha.d(ewkVar3)) {
                            float f8 = f6 + 12.0f;
                            if (f8 != 0.0f) {
                                ffxVar.b += 12.0f / f8;
                            }
                            long j = millis % 86400000;
                            if (millis >= 85200000 && (j <= 1200000 || j >= 85200000)) {
                                float f9 = ffxVar.c;
                                int i = (int) ((millis + 1210000) / 86400000);
                                if (i > 0 && i < 4) {
                                    f3 = 0.2f;
                                } else if (i >= 4 && i < 8) {
                                    f3 = 0.15f;
                                } else if (i >= 8 && i < 11) {
                                    f3 = 0.1f;
                                } else {
                                    f3 = 0.05f;
                                }
                                ffxVar.c = f9 + (f3 * 0.2f);
                            }
                        }
                        hashMap.put(ewkVar3.c, ffxVar);
                        f5 += 1.0f;
                        ewwVar3 = ewwVar4;
                        z2 = z;
                        now = instant;
                        odjVar = odjVar2;
                    }
                }
                instant = now;
                if (!fha.d(ewkVar3)) {
                }
                eww ewwVar42 = ewwVar3;
                odj odjVar22 = odjVar;
                ffxVar = (ffx) Map.EL.getOrDefault(hashMap, ewkVar3.c, new ffx(null));
                float f62 = ((int) (millis / 1200000)) + 1;
                if (!ffxVar.f) {
                }
                if (!fha.d(ewkVar3)) {
                }
                hashMap.put(ewkVar3.c, ffxVar);
                f5 += 1.0f;
                ewwVar3 = ewwVar42;
                z2 = z;
                now = instant;
                odjVar = odjVar22;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (Map.Entry entry : hashMap.entrySet()) {
            ewi ewiVar = (ewi) entry.getKey();
            ffx ffxVar3 = (ffx) entry.getValue();
            f11 += ffxVar3.b;
            float f12 = ffxVar3.d;
            if (f12 > 0.0f) {
                arrayList4.add(new ocb(ewiVar, Float.valueOf(f12)));
                f10 += ffxVar3.d;
            }
        }
        float min = Math.min(f10 / 10.0f, 1.0f);
        float f13 = f11 / (((1.0f - min) * 0.5f) + 0.5f);
        if (f10 != 0.0f && ewkVar != null) {
            int i2 = this.e;
            ewi ewiVar2 = ewkVar.c;
            if (ewiVar2.d == i2) {
                erm ermVar = this.f;
                ogo.e(ewiVar2, "echoAppTarget");
                if (ewiVar2.d != ermVar.g) {
                    map = odd.a;
                } else {
                    map = ((lnh) ermVar.e.n()).get(ewiVar2);
                }
                List ap = obr.ap(arrayList4, new fga());
                ArrayList<ocb> arrayList5 = new ArrayList();
                int i3 = 0;
                for (Object obj3 : ap) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        obr.T();
                    }
                    ocb ocbVar = (ocb) obj3;
                    if (i3 < 10) {
                        arrayList5.add(obj3);
                    }
                    i3 = i4;
                }
                boolean z4 = false;
                for (ocb ocbVar2 : arrayList5) {
                    ewi ewiVar3 = (ewi) ocbVar2.a;
                    ffx ffxVar4 = (ffx) hashMap.get(ewiVar3);
                    if (ffxVar4 != null) {
                        if (!z4 && ((Number) Map.EL.getOrDefault(map, ewiVar3, Float.valueOf(0.0f))).floatValue() > 0.0f) {
                            f2 = 0.9f;
                            z4 = true;
                        } else {
                            f2 = (ffxVar4.d / f10) * min;
                        }
                        ffxVar4.e = f2;
                    }
                }
            }
            map = odd.a;
            List ap2 = obr.ap(arrayList4, new fga());
            ArrayList<ocb> arrayList52 = new ArrayList();
            int i32 = 0;
            while (r5.hasNext()) {
            }
            boolean z42 = false;
            while (r5.hasNext()) {
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (((ffx) entry2.getValue()).f) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            ewi ewiVar4 = (ewi) entry3.getKey();
            ffx ffxVar5 = (ffx) entry3.getValue();
            float f14 = ffxVar5.a;
            if (f13 == 0.0f) {
                f = 0.0f;
            } else {
                f = ffxVar5.b / f13;
            }
            float f15 = 0.0f;
            for (Number number : obr.P(Float.valueOf(f14), Float.valueOf(f), Float.valueOf(ffxVar5.c), Float.valueOf(ffxVar5.e))) {
                float floatValue = number.floatValue();
                f15 = (f15 + floatValue) - (f15 * floatValue);
            }
            arrayList3.add(new ewi(ewiVar4.a, ewiVar4.b, ewiVar4.c, ewiVar4.d, ewiVar4.e, f15));
        }
        final ffz ffzVar = ffz.a;
        Collection.EL.removeIf(arrayList3, new Predicate() { // from class: ffy
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj4) {
                boolean booleanValue;
                Duration duration = fgb.a;
                booleanValue = ((Boolean) oft.this.a(obj4)).booleanValue();
                return booleanValue;
            }
        });
        return new ewx(str, arrayList3);
    }

    @Override // defpackage.ffs
    public final ffu d() {
        return ffu.e;
    }

    @Override // defpackage.ffs
    public final void g(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.ffs
    public final void l(String str) {
        ogo.e(str, "uiSurface");
    }

    @Override // defpackage.ffs
    public final void e() {
    }

    @Override // defpackage.ffs
    public final void j() {
    }

    @Override // defpackage.ffs
    public final /* synthetic */ void k() {
    }

    @Override // defpackage.ffs
    public final void f(long j, long j2) {
    }
}
