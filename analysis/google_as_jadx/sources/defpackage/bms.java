package defpackage;

import android.app.usage.UsageEvents;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: bms  reason: default package */
/* loaded from: classes.dex */
public final class bms implements bmc {
    public static final long a;
    private static final lph b;
    private static final double c;
    private final long d;
    private final maq e;
    private final long f;
    private long g;
    private lgy h;
    private final bno i;

    static {
        lph lphVar = fmf.a;
        ogo.d(lphVar, "textClassifier(...)");
        b = lphVar;
        a = 2592000000L;
        c = 8.64E7d;
    }

    public bms(bno bnoVar, long j, maq maqVar, long j2) {
        ogo.e(bnoVar, "usageStatsManager");
        this.i = bnoVar;
        this.d = j;
        this.e = maqVar;
        this.f = j2;
        this.g = -1L;
        this.h = lmh.a;
    }

    @Override // defpackage.bmc
    public final synchronized List a() {
        ArrayList arrayList;
        List<bmb> ap = obr.ap(this.h.values(), new bmr(1));
        arrayList = new ArrayList(obr.aC(ap));
        for (bmb bmbVar : ap) {
            arrayList.add(bmbVar.a);
        }
        return arrayList;
    }

    @Override // defpackage.bmc
    public final synchronized void b(long j) {
        lgq lgqVar;
        String packageName;
        String className;
        Object obj;
        Object obj2;
        long j2;
        Object next;
        long j3;
        ocb ocbVar;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        HashMap hashMap = new HashMap(this.h);
        if (bkr.a(h(j), j) > 0) {
            int a2 = bkr.a(h(j), j);
            if (a2 > 0 && c()) {
                for (Map.Entry entry : hashMap.entrySet()) {
                    bmb bmbVar = (bmb) entry.getValue();
                    hashMap.put((String) entry.getKey(), bmb.a(bmbVar, 0L, ogl.h(bkr.c(a2, bmbVar.c), c), 0.0d, 11));
                }
            }
            long h = h(j);
            Calendar calendar = Calendar.getInstance();
            ogo.d(calendar, "getInstance(...)");
            bkr.b(calendar, Long.valueOf(h));
            Calendar calendar2 = Calendar.getInstance();
            ogo.d(calendar2, "getInstance(...)");
            bkr.b(calendar2, Long.valueOf(j));
            calendar2.add(14, -1);
            List<bmj> a3 = this.i.a(calendar.getTimeInMillis(), calendar2.getTimeInMillis());
            for (bmj bmjVar : a3) {
                if (bmjVar.d > 0) {
                    String str = bmjVar.a;
                    bmb bmbVar2 = (bmb) hashMap.get(str);
                    if (bmbVar2 == null) {
                        ogo.b(str);
                        bmbVar2 = new bmb(str);
                    }
                    bmb bmbVar3 = bmbVar2;
                    hashMap.put(str, bmb.a(bmbVar3, 0L, ogl.h(bmbVar3.c + bkr.c(bkr.a(bmjVar.b, j), bmjVar.d), c), 0.0d, 11));
                }
            }
            b.l().t("AppUsageStatsDataManager - foregroundTimeScore refreshed, total number of app foreground time stats events retrieved : %d", a3.size());
        }
        long h2 = h(j);
        if (j > h2) {
            List<bmj> a4 = this.i.a(h2, j);
            for (bmj bmjVar2 : a4) {
                if (bmjVar2.d > 0) {
                    String str2 = bmjVar2.a;
                    bmb bmbVar4 = (bmb) hashMap.get(str2);
                    if (bmbVar4 == null) {
                        ogo.b(str2);
                        bmbVar4 = new bmb(str2);
                    }
                    bmb bmbVar5 = bmbVar4;
                    long j4 = bmjVar2.c;
                    if (j4 > bmbVar5.b) {
                        hashMap.put(str2, bmb.a(bmbVar5, j4, 0.0d, 0.0d, 13));
                    }
                }
            }
            b.l().t("AppUsageStatsDataManager - lastTimeUsed refreshed, total number of UsageStats retrieved : %d", a4.size());
        }
        int a5 = bkr.a(h(j), j);
        if (a5 > 0 && c()) {
            for (Map.Entry entry2 : hashMap.entrySet()) {
                bmb bmbVar6 = (bmb) entry2.getValue();
                hashMap.put((String) entry2.getKey(), bmb.a(bmbVar6, 0L, 0.0d, ogl.h(bkr.c(a5, bmbVar6.d), 1000.0d), 7));
            }
        }
        bno bnoVar = this.i;
        long h3 = h(j);
        ogo.e(bnoVar, "usageStatsManager");
        char[] cArr = null;
        if (h3 >= j) {
            int i = lgq.d;
            lgqVar = lmc.a;
        } else {
            try {
                UsageEvents queryEvents = bnoVar.b.queryEvents(h3, j);
                if (queryEvents == null) {
                    int i2 = lgq.d;
                    lgqVar = lmc.a;
                } else {
                    ArrayList arrayList = new ArrayList();
                    while (queryEvents.hasNextEvent()) {
                        UsageEvents.Event event = new UsageEvents.Event();
                        queryEvents.getNextEvent(event);
                        cpm cpmVar = new cpm(cArr);
                        cpmVar.g(0L);
                        cpmVar.f("");
                        cpmVar.e("");
                        cpmVar.g(event.getTimeStamp());
                        if (event.getPackageName() == null) {
                            packageName = "";
                        } else {
                            packageName = event.getPackageName();
                        }
                        cpmVar.f(packageName);
                        if (event.getClassName() == null) {
                            className = "";
                        } else {
                            className = event.getClassName();
                        }
                        cpmVar.e(className);
                        int eventType = event.getEventType();
                        int i3 = cpmVar.b | 2;
                        cpmVar.b = (byte) i3;
                        if (i3 == 3 && (obj = cpmVar.d) != null && (obj2 = cpmVar.c) != null) {
                            arrayList.add(new bmh(cpmVar.a, (String) obj, (String) obj2, eventType));
                            cArr = null;
                        }
                        StringBuilder sb = new StringBuilder();
                        if ((cpmVar.b & 1) == 0) {
                            sb.append(" timeStampMillis");
                        }
                        if (cpmVar.d == null) {
                            sb.append(" packageName");
                        }
                        if (cpmVar.c == null) {
                            sb.append(" className");
                        }
                        if ((cpmVar.b & 2) == 0) {
                            sb.append(" eventType");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                    lgqVar = lgq.j(arrayList);
                }
            } catch (IllegalStateException e) {
                ((lnz) ((lnz) ((lnz) bno.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/actions/ranking/impl/UsageStatsManagerWrapperImpl", "queryEvents", 31, "UsageStatsManagerWrapperImpl.java")).s("UsageStatsManager is misbehaving. Skipping");
                int i4 = lgq.d;
                lgqVar = lmc.a;
            }
        }
        ogo.d(lgqVar, "queryEvents(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : lgqVar) {
            int i5 = ((bmh) obj3).c;
            if (i5 == 1 || i5 == 8) {
                arrayList2.add(obj3);
            }
        }
        List ap = obr.ap(arrayList2, new bks());
        ArrayList<bmh> arrayList3 = new ArrayList();
        int i6 = 0;
        for (Object obj4 : ap) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                obr.T();
            }
            bmh bmhVar = (bmh) obj4;
            if (i6 == 0 || !ogo.i(bmhVar.b, ((bmh) ap.get(i6 - 1)).b)) {
                arrayList3.add(obj4);
            }
            i6 = i7;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj5 : arrayList3) {
            String str3 = ((bmh) obj5).b;
            Object obj6 = linkedHashMap.get(str3);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap.put(str3, obj6);
            }
            ((List) obj6).add(obj5);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            Iterator it = ((Iterable) entry3.getValue()).iterator();
            if (!it.hasNext()) {
                j3 = timeInMillis;
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    long j5 = ((bmh) next).a;
                    while (true) {
                        Object next2 = it.next();
                        j3 = timeInMillis;
                        long j6 = ((bmh) next2).a;
                        int i8 = (j5 > j6 ? 1 : (j5 == j6 ? 0 : -1));
                        if (i8 < 0) {
                            j5 = j6;
                        }
                        if (i8 < 0) {
                            next = next2;
                        }
                        if (!it.hasNext()) {
                            break;
                        }
                        timeInMillis = j3;
                    }
                } else {
                    j3 = timeInMillis;
                }
            }
            bmh bmhVar2 = (bmh) next;
            if (bmhVar2 != null) {
                ocbVar = new ocb(entry3.getKey(), Long.valueOf(bmhVar2.a));
            } else {
                ocbVar = null;
            }
            if (ocbVar != null) {
                arrayList4.add(ocbVar);
            }
            timeInMillis = j3;
        }
        long j7 = timeInMillis;
        Map F = obr.F(arrayList4);
        ArrayList arrayList5 = new ArrayList(obr.aC(arrayList3));
        for (bmh bmhVar3 : arrayList3) {
            arrayList5.add(new ocb(bmhVar3.b, Integer.valueOf(bkr.a(bmhVar3.a, j))));
        }
        Map L = obr.L(new bmq(arrayList5));
        ArrayList arrayList6 = new ArrayList(L.size());
        for (Map.Entry entry4 : L.entrySet()) {
            String str4 = (String) ((ocb) entry4.getKey()).a;
            bmb bmbVar7 = (bmb) hashMap.get(str4);
            if (bmbVar7 == null) {
                ogo.b(str4);
                bmbVar7 = new bmb(str4);
            }
            double h4 = ogl.h(bmbVar7.d + bkr.c(((Number) ((ocb) entry4.getKey()).b).intValue(), ((Number) entry4.getValue()).intValue()), 1000.0d);
            Long l = (Long) F.get(str4);
            if (l != null) {
                j2 = l.longValue();
            } else {
                j2 = 0;
            }
            hashMap.put(str4, bmb.a(bmbVar7, ogl.k(bmbVar7.b, j2), 0.0d, h4, 5));
            arrayList6.add(ocn.a);
        }
        b.l().t("AppUsageStatsDataManager - launchFrequencyScore refreshed, total valid number of app launch events retrieved : %d", arrayList3.size());
        if (hashMap.size() > 3000) {
            int floor = (int) Math.floor(300.0d);
            int i9 = 0;
            for (ocb ocbVar2 : obr.ap(obr.K(hashMap), new bmr(0))) {
                int i10 = i9 + 1;
                if (i9 >= floor) {
                    break;
                }
                bmb bmbVar8 = (bmb) hashMap.remove(ocbVar2.a);
                i9 = i10;
            }
        }
        if (j <= g()) {
            return;
        }
        this.h = lgy.h(hashMap);
        b.l().B("AppUsageStatsDataManager cache refreshed, time took : %d ms, current number of app profiles : %d", Calendar.getInstance().getTimeInMillis() - j7, this.h.size());
        this.g = j;
    }

    @Override // defpackage.bmc
    public final boolean c() {
        if (!this.h.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ekd
    public final synchronized man d(final int i) {
        man b2;
        b2 = this.e.b(new Callable() { // from class: bmp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!a.j(i)) {
                    return false;
                }
                bms.this.j();
                return true;
            }
        });
        ogo.d(b2, "submit(...)");
        return b2;
    }

    @Override // defpackage.ekd
    public final synchronized man e(int i, long j, long j2) {
        return d(i);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    public final synchronized long g() {
        return this.g;
    }

    public final synchronized long h(long j) {
        return ogl.k(ogl.k(g(), this.d), j - this.f);
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        return a.j(i);
    }

    public final synchronized void j() {
        this.h = lmh.a;
        this.g = -1L;
        b.l().y("AppUsageStatsDataManager - All cached data cleared, current cache size %d, with timestamp %d.", this.h.size(), g());
    }
}
