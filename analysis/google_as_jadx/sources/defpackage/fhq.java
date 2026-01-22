package defpackage;

import android.app.usage.UsageStatsManager;
import android.content.ComponentName;
import android.util.LruCache;
import android.util.Pair;
import androidx.work.WorkerParameters;
import com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelSearchDatabase;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: fhq  reason: default package */
/* loaded from: classes.dex */
public final class fhq {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fhq(bkc bkcVar, WorkerParameters workerParameters) {
        this.b = this;
        this.a = bkcVar;
        this.c = workerParameters;
        this.d = new bkl(bkcVar, this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.Object] */
    public final eil a(String str) {
        ?? r0 = this.c;
        Integer num = (Integer) r0.get(str);
        if (num == null) {
            num = 0;
        }
        ?? r5 = this.d;
        eiq eiqVar = new eiq();
        Integer valueOf = Integer.valueOf(num.intValue() + 1);
        r5.put(str + "_itr" + valueOf, eiqVar);
        r0.put(str, valueOf);
        return eiqVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Set, java.lang.Object] */
    public final boolean b(ComponentName componentName) {
        ogo.e(componentName, "componentName");
        if (!this.b.contains(componentName.getPackageName()) && !this.c.contains(componentName)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set, java.lang.Object] */
    public final boolean c(boq boqVar) {
        ogo.e(boqVar, "item");
        if (this.b.contains(boqVar.a)) {
            return true;
        }
        ComponentName a = boqVar.a();
        if (this.c.contains(a)) {
            return true;
        }
        if (!boqVar.h()) {
            return false;
        }
        if (this.d.contains(Pair.create(boqVar.c, a)) || this.a.contains(Pair.create(boqVar.c, boqVar.a))) {
            return true;
        }
        return false;
    }

    public final man d(final cre creVar) {
        if (((HashMap) this.b).containsKey(creVar) && ((man) ((HashMap) this.b).get(creVar)).isDone()) {
            Future future = (Future) ((HashMap) this.b).get(creVar);
            if (future.isDone() && !future.isCancelled()) {
                try {
                    a.i(future);
                } catch (RuntimeException | ExecutionException unused) {
                }
            }
            ((HashMap) this.b).remove(creVar);
        }
        if (!((HashMap) this.b).containsKey(creVar)) {
            cre creVar2 = cre.FOREGROUND;
            if (creVar == creVar2) {
                creVar2 = cre.BACKGROUND;
            }
            if (((HashMap) this.b).containsKey(creVar2) && ((man) ((HashMap) this.b).get(creVar2)).isDone()) {
                HashMap hashMap = (HashMap) this.b;
                hashMap.put(creVar, (man) hashMap.get(creVar2));
            } else {
                Object obj = this.b;
                String b = ctc.b(creVar);
                if (!((HashSet) this.d).contains(b)) {
                    ((ctl) this.a).i(b, 10240L);
                    ((HashSet) this.d).add(b);
                }
                Object obj2 = this.a;
                final inc c = inc.c(b, ((nxn) this.c).b);
                Object obj3 = ((nxn) this.c).c;
                final mbc mbcVar = new mbc();
                iwp iwpVar = ((ctl) obj2).b;
                imc c2 = ctl.c();
                c2.a = (String) obj3;
                c2.g(ctl.b(creVar));
                c2.d(ctl.a(creVar));
                iwpVar.d(c, c2.a(), new ofx() { // from class: cth
                    @Override // defpackage.ofx
                    public final Object a(Object obj4, Object obj5) {
                        Object valueOf;
                        ijj ijjVar = (ijj) obj4;
                        Throwable th = (Throwable) obj5;
                        mbc mbcVar2 = mbcVar;
                        if (th == null && ijjVar != null) {
                            lpe lpeVar = (lpe) ((lpe) ctl.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "loadManifest", 87, "CaptionsSuperpacksHandler.java");
                            String c3 = ijjVar.c();
                            if (ijjVar.a() < 0) {
                                valueOf = "Unknown";
                            } else {
                                valueOf = Integer.valueOf(ijjVar.a());
                            }
                            lpeVar.G("loadManifest(): Successfully loaded embedded manifest of superpack '%s' (version %s)", c3, valueOf);
                            mbcVar2.d(ijjVar);
                            return ocn.a;
                        }
                        ctl.h(inc.this, ijjVar, th, mbcVar2, "loadManifest", creVar);
                        return ocn.a;
                    }
                });
                ((HashMap) obj).put(creVar, mbcVar);
            }
        }
        return (man) ((HashMap) this.b).get(creVar);
    }

    public fhq(ctl ctlVar, nxn nxnVar) {
        this.b = new HashMap();
        this.d = new HashSet();
        this.a = ctlVar;
        this.c = nxnVar;
    }

    public fhq(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4) {
        obtVar.getClass();
        this.d = obtVar;
        obtVar2.getClass();
        this.a = obtVar2;
        obtVar3.getClass();
        this.b = obtVar3;
        obtVar4.getClass();
        this.c = obtVar4;
    }

    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Set, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Set, java.lang.Object] */
    public fhq(Collection collection) {
        ogo.e(collection, "contentSelectors");
        ArrayList<boq> arrayList = new ArrayList();
        for (Object obj : collection) {
            boq boqVar = (boq) obj;
            if (!boqVar.h() && !boqVar.g()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
        for (boq boqVar2 : arrayList) {
            arrayList2.add(boqVar2.a);
        }
        this.b = obr.ax(arrayList2);
        ArrayList<boq> arrayList3 = new ArrayList();
        for (Object obj2 : collection) {
            boq boqVar3 = (boq) obj2;
            if (!boqVar3.h() && boqVar3.g() && !this.b.contains(boqVar3.a)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(obr.aC(arrayList3));
        for (boq boqVar4 : arrayList3) {
            arrayList4.add(boqVar4.a());
        }
        this.c = obr.ax(arrayList4);
        ArrayList<boq> arrayList5 = new ArrayList();
        for (Object obj3 : collection) {
            boq boqVar5 = (boq) obj3;
            if (boqVar5.h() && !boqVar5.g() && !this.b.contains(boqVar5.a)) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(obr.aC(arrayList5));
        for (boq boqVar6 : arrayList5) {
            Pair create = Pair.create(boqVar6.c, boqVar6.a);
            ogo.d(create, "create(...)");
            arrayList6.add(create);
        }
        this.a = obr.ax(arrayList6);
        ArrayList<boq> arrayList7 = new ArrayList();
        for (Object obj4 : collection) {
            boq boqVar7 = (boq) obj4;
            if (boqVar7.h() && boqVar7.g() && !this.b.contains(boqVar7.a) && !this.c.contains(boqVar7.a()) && !this.a.contains(Pair.create(boqVar7.c, boqVar7.a))) {
                arrayList7.add(obj4);
            }
        }
        ArrayList arrayList8 = new ArrayList(obr.aC(arrayList7));
        for (boq boqVar8 : arrayList7) {
            Pair create2 = Pair.create(boqVar8.c, boqVar8.a());
            ogo.d(create2, "create(...)");
            arrayList8.add(create2);
        }
        this.d = obr.ax(arrayList8);
    }

    public fhq(gbc gbcVar, ede edeVar) {
        this.d = gbcVar;
        this.a = lhz.G(gbcVar.e);
        this.b = new fhq(dor.o(gbcVar.c, edeVar));
        gbcVar.c.isEmpty();
        this.c = new fhq(dor.o(gbcVar.d, edeVar));
    }

    public fhq() {
        this.c = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.a = DesugarCollections.synchronizedMap(new ein(this));
        this.d = DesugarCollections.synchronizedMap(new eio(this));
    }

    public fhq(bpq bpqVar, bpj bpjVar) {
        this.c = bpqVar;
        this.b = bpjVar;
        this.d = "\n\n  \n\n";
        this.a = new LruCache(200);
    }

    public fhq(UsageStatsManager usageStatsManager, PixelSearchDatabase pixelSearchDatabase, hdy hdyVar) {
        ogo.e(pixelSearchDatabase, "pixelSearchDatabase");
        ogo.e(hdyVar, "configReader");
        this.a = usageStatsManager;
        this.b = pixelSearchDatabase;
        this.c = hdyVar;
        this.d = new AtomicBoolean(false);
    }
}
