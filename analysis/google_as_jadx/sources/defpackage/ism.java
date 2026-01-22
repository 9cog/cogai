package defpackage;

import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ism  reason: default package */
/* loaded from: classes.dex */
public final class ism implements imj {
    public final ips a;
    public final ilu b;
    public final ilu d;
    public final ilu e;
    public final iot f;
    public final Map g = new HashMap();
    public final Map h = new HashMap();
    public final lgq i;
    public final ikh j;
    public final osh k;
    public final pac l;
    private final maq m;

    public ism(ips ipsVar, ilu iluVar, ilu iluVar2, ilu iluVar3, maq maqVar, iot iotVar, ikh ikhVar, lgq lgqVar) {
        this.a = ipsVar;
        this.b = iluVar;
        this.d = iluVar2;
        this.e = iluVar3;
        this.m = maqVar;
        this.f = iotVar;
        this.j = ikhVar;
        pac pacVar = new pac(this, null);
        this.l = pacVar;
        this.k = new osh(ipsVar, maqVar, pacVar);
        this.i = lgqVar;
    }

    private final synchronized isv h(String str, isv isvVar) {
        isv isvVar2;
        isvVar2 = (isv) this.g.get(str);
        this.g.put(str, isvVar);
        return isvVar2;
    }

    public final man a(final String str, final Set set) {
        return mgb.N(new lzb() { // from class: ish
            @Override // defpackage.lzb
            public final man a() {
                ism ismVar = ism.this;
                Map map = ismVar.g;
                String str2 = str;
                isv isvVar = (isv) map.remove(str2);
                if (isvVar != null) {
                    isvVar.a();
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancel", 366, "Packs.java")).v("There was a previous request pending for %s", str2);
                }
                return ismVar.b(str2, Collections.emptySet(), set);
            }
        }, this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, man] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Map, java.lang.Object] */
    public final man b(final String str, Set set, Set set2) {
        final int i;
        Set set3 = set;
        try {
            List b = this.f.b(str);
            if (b.isEmpty()) {
                return mgb.I(false);
            }
            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancelAndReleasePendingPacks", 468, "Packs.java")).G("Scanning for previously pending packs for %s that are not in the new requested set of %s", str, set3);
            ArrayList arrayList = new ArrayList();
            Iterator it = b.iterator();
            while (it.hasNext()) {
                final ios iosVar = (ios) it.next();
                ily ilyVar = iosVar.a;
                if (!set3.contains(ilyVar)) {
                    if (!this.a.s(((ikq) ilyVar).a)) {
                        if (true != set2.contains(ilyVar)) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                    } else {
                        i = 1;
                    }
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancelAndReleasePendingPack", 375, "Packs.java")).G("Cancelling and releasing pack %s for %s", iosVar, str);
                    final ily ilyVar2 = iosVar.a;
                    osh oshVar = this.k;
                    Iterator it2 = it;
                    ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "cancel", 282, "FetchPipeline.java")).v("Fetch pipeline canceling operations for %s", ilyVar2);
                    iru iruVar = (iru) oshVar.c.get(ilyVar2);
                    if (iruVar != null) {
                        iruVar.b.cancel(true);
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    for (ilc ilcVar : lfq.a(((pac) oshVar.b).n(), ((pac) oshVar.b).o(), ((pac) oshVar.b).p())) {
                        arrayList2.add(mgb.J(ilcVar.c(ilyVar2)));
                    }
                    arrayList.add(lys.h(mgb.S(arrayList2).a(new Callable() { // from class: irr
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ikx.a(arrayList2, "Cancellation request for pack '%s' failed", ilyVar2);
                            return null;
                        }
                    }, oshVar.a), new lzc() { // from class: isg
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            boolean z;
                            Void r4 = (Void) obj;
                            ism ismVar = ism.this;
                            ikh ikhVar = ismVar.j;
                            String str2 = str;
                            if (ikhVar.a(str2) == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ismVar.g(str2, iosVar, i, z);
                            return mgb.I(null);
                        }
                    }, this.m));
                    ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancelAndReleasePendingPacks", 489, "Packs.java")).G("Pending pack %s is not in the new set for %s, will cancel and release it", iosVar.a, str);
                    set3 = set;
                    it = it2;
                } else {
                    set3 = set;
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancelAndReleasePendingPacks", 496, "Packs.java")).z("Cancelling %d packs for %s", size, str);
                return lys.h(mgb.E(arrayList), new lzc() { // from class: isi
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        List list = (List) obj;
                        return mgb.I(true);
                    }
                }, this.m);
            }
            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/Packs", "cancelAndReleasePendingPacks", 502, "Packs.java")).v("No packs to cancel or release for %s", str);
            return mgb.I(false);
        } catch (IOException e) {
            return mgb.H(e);
        }
    }

    public final man c(String str, Collection collection, Set set) {
        return e(str, lgq.m(collection), set);
    }

    public final synchronized man e(final String str, List list, Set set) {
        final isv isvVar;
        final man b;
        isvVar = new isv(str, list, set, this);
        isv h = h(str, isvVar);
        if (h != null) {
            h.a();
            isvVar.b(h);
            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/Packs", "request", 276, "Packs.java")).v("There was a previous request pending for %s", str);
        }
        final ips ipsVar = this.a;
        final maq maqVar = this.m;
        final iot iotVar = this.f;
        final pac pacVar = this.l;
        final osh oshVar = this.k;
        b = mgb.T(isvVar.e).b(new lzb() { // from class: isp
            @Override // defpackage.lzb
            public final man a() {
                final ips ipsVar2;
                final isv isvVar2 = isv.this;
                if (isvVar2.d) {
                    return mai.a;
                }
                final HashSet hashSet = new HashSet();
                lnr listIterator = ((lgq) isvVar2.b).listIterator();
                boolean z = false;
                while (true) {
                    ipsVar2 = ipsVar;
                    if (!listIterator.hasNext()) {
                        break;
                    }
                    for (iny inyVar : (Collection) listIterator.next()) {
                        ily o = inyVar.f().o();
                        hashSet.add(o);
                        z |= ipsVar2.s(((ikq) o).a);
                    }
                }
                if (z && hashSet.size() > 1) {
                    throw new IllegalArgumentException("Only one file can be requested for a detached namespace.");
                }
                final osh oshVar2 = oshVar;
                final pac pacVar2 = pacVar;
                final iot iotVar2 = iotVar;
                final maq maqVar2 = maqVar;
                final boolean z2 = !z;
                return lys.h(isvVar2.f.b(isvVar2.a, hashSet, isvVar2.c), new lzc() { // from class: isn
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        isv isvVar3;
                        man h2;
                        Boolean bool = (Boolean) obj;
                        if (hashSet.isEmpty()) {
                            return mai.a;
                        }
                        final osh oshVar3 = oshVar2;
                        final pac pacVar3 = pacVar2;
                        final iot iotVar3 = iotVar2;
                        final maq maqVar3 = maqVar2;
                        ips ipsVar3 = ipsVar2;
                        boolean z3 = z2;
                        isv isvVar4 = isv.this;
                        List list2 = isvVar4.b;
                        if (((lmc) list2).c == 1) {
                            h2 = isvVar4.e((Collection) list2.get(0), z3, ipsVar3, maqVar3, iotVar3, pacVar3, oshVar3);
                            isvVar3 = isvVar4;
                        } else {
                            HashMap hashMap = new HashMap();
                            man I = mgb.I(new HashMap());
                            lnr listIterator2 = ((lgq) isvVar4.b).listIterator();
                            man manVar = I;
                            while (listIterator2.hasNext()) {
                                final Collection collection = (Collection) listIterator2.next();
                                final isv isvVar5 = isvVar4;
                                final man manVar2 = manVar;
                                final HashMap hashMap2 = hashMap;
                                final ips ipsVar4 = ipsVar3;
                                final boolean z4 = z3;
                                manVar = lys.h(manVar, new lzc() { // from class: isq
                                    @Override // defpackage.lzc
                                    public final man a(Object obj2) {
                                        isv isvVar6 = isv.this;
                                        Map map = (Map) obj2;
                                        if (isvVar6.d) {
                                            man manVar3 = manVar2;
                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "iterativelyRequestNewPacks", 196, "PacksRequest.java")).s("Request is canceled, will not request any other slices");
                                            manVar3.cancel(false);
                                            return mgb.I(new HashMap());
                                        }
                                        hashMap2.putAll(map);
                                        Set keySet = map.keySet();
                                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "releaseCompressed", 400, "PacksRequest.java")).z("Releasing %d compressed files %s", keySet.size(), isvVar6.a);
                                        Iterator it = keySet.iterator();
                                        while (true) {
                                            ips ipsVar5 = ipsVar4;
                                            if (it.hasNext()) {
                                                ino inoVar = (ino) it.next();
                                                ily o2 = inoVar.o();
                                                ily b2 = iln.b(o2);
                                                ily a = iln.a(o2, inoVar.k());
                                                if (!isvVar6.c.contains(b2)) {
                                                    ipsVar5.m(b2, false);
                                                }
                                                if (!isvVar6.c.contains(a)) {
                                                    ipsVar5.m(a, false);
                                                }
                                            } else {
                                                osh oshVar4 = oshVar3;
                                                pac pacVar4 = pacVar3;
                                                iot iotVar4 = iotVar3;
                                                maq maqVar4 = maqVar3;
                                                return isvVar6.e(collection, z4, ipsVar5, maqVar4, iotVar4, pacVar4, oshVar4);
                                            }
                                        }
                                    }
                                }, maqVar3);
                                isvVar4 = isvVar4;
                                hashMap = hashMap;
                                z3 = z3;
                                ipsVar3 = ipsVar3;
                            }
                            isvVar3 = isvVar4;
                            final HashMap hashMap3 = hashMap;
                            h2 = lys.h(manVar, new lzc() { // from class: isr
                                @Override // defpackage.lzc
                                public final man a(Object obj2) {
                                    Map map = hashMap3;
                                    map.putAll((Map) obj2);
                                    return mgb.I(map);
                                }
                            }, maqVar3);
                        }
                        final isv isvVar6 = isvVar3;
                        return lys.h(h2, new lzc() { // from class: iso
                            @Override // defpackage.lzc
                            public final man a(Object obj2) {
                                final Map map = (Map) obj2;
                                ngw S = mgb.S(map.values());
                                final isv isvVar7 = isv.this;
                                final iot iotVar4 = iotVar3;
                                return S.a(new Callable() { // from class: isu
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i;
                                        isv isvVar8 = isv.this;
                                        List<ios> b2 = iotVar4.b(isvVar8.a);
                                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "releaseAllPacks", 304, "PacksRequest.java")).G("Releasing all pending packs for %s: %s", isvVar8.a, b2);
                                        for (ios iosVar : b2) {
                                            ism ismVar = isvVar8.f;
                                            String str2 = isvVar8.a;
                                            if (true != isvVar8.c.contains(iosVar.a)) {
                                                i = 2;
                                            } else {
                                                i = 3;
                                            }
                                            ismVar.g(str2, iosVar, i, false);
                                        }
                                        Map map2 = map;
                                        String str3 = isvVar8.a;
                                        Collection values = map2.values();
                                        int size = map2.size();
                                        ikx.a(values, "Request of " + size + " packs for " + str3 + " failed", new Object[0]);
                                        return null;
                                    }
                                }, maqVar3);
                            }
                        }, maqVar3);
                    }
                }, maqVar2);
            }
        }, maqVar);
        isvVar.d(b);
        return mgb.J(mgb.T(b).b(new lzb() { // from class: isf
            @Override // defpackage.lzb
            public final man a() {
                ism.this.f(str, isvVar);
                return b;
            }
        }, this.m));
    }

    public final synchronized void f(String str, isv isvVar) {
        if (this.g.get(str) == isvVar) {
            this.g.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(String str, ios iosVar, int i, boolean z) {
        ily ilyVar = iosVar.a;
        ily a = iln.a(ilyVar, iosVar.b);
        ily b = iln.b(ilyVar);
        this.a.m(a, z);
        this.a.m(b, z);
        if (i != 1) {
            if (i != 2) {
                ips ipsVar = this.a;
                String str2 = ((ikq) ilyVar).a;
                synchronized (ipsVar.b) {
                    ipsVar.e(str2).a();
                    if (((inz) ipsVar.e.a(ilyVar)).d >= 2) {
                        ipsVar.e.c(ilyVar, 1);
                    }
                }
            } else {
                this.a.m(ilyVar, z);
            }
        }
        iot iotVar = this.f;
        try {
            ((ipe) iotVar).a.getWritableDatabase().delete("pending_packs", "parent_id=? AND pack_name=?", new String[]{str, ilyVar.toString()});
        } catch (SQLiteException e) {
            iod iodVar = ((ipe) iotVar).a;
            String obj = ilyVar.toString();
            IOException iOException = new IOException("SqlitePendingPacks#remove, SQL delete failed, parentId: " + str + ", packName: " + obj, e);
            iodVar.a(iOException);
            throw iOException;
        }
    }

    @Override // defpackage.imj
    public final synchronized void v(PrintWriter printWriter, boolean z) {
        String str;
        printWriter.println("## Pending pack fetches");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "id";
        a2.b(a.a());
        a2.b = "-There are no pending fetches-";
        for (String str2 : this.g.keySet()) {
            a2.c(str2);
        }
        a2.a().m(printWriter);
        printWriter.println();
        printWriter.println("## Namespace download priorities");
        imo a3 = ina.a();
        a.a = "namespace";
        a3.b(a.a());
        a.a = "priority";
        a3.b(a.a());
        a3.b = "-There are no pending fetches-";
        for (Map.Entry entry : this.h.entrySet()) {
            a3.c(entry.getKey(), entry.getValue());
        }
        a3.a().m(printWriter);
        printWriter.println();
        printWriter.println("## Pipeline components");
        imo a4 = ina.a();
        a.a = "type";
        a4.b(a.a());
        a.a = "name";
        a4.b(a.a());
        a4.b = "-There are no pending fetches-";
        for (ilc ilcVar : lfq.a(this.b, this.d, this.e)) {
            if (ilcVar instanceof inj) {
                str = "fetcher";
            } else if (ilcVar instanceof itd) {
                str = "unpacker";
            } else if (ilcVar instanceof iqn) {
                str = "validator";
            } else {
                str = "?";
            }
            a4.c(str, hfc.p(ilcVar));
        }
        a4.a().m(printWriter);
        printWriter.println();
        ((ipe) this.f).b.v(printWriter, z);
        printWriter.println();
        for (ilc ilcVar2 : lfq.a(this.b, this.d, this.e)) {
            if (ilcVar2 instanceof imj) {
                ((imj) ilcVar2).v(printWriter, z);
            }
        }
    }
}
