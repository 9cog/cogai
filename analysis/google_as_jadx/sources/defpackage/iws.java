package defpackage;

import android.app.Service;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import j$.util.Map;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: iws  reason: default package */
/* loaded from: classes.dex */
public abstract class iws extends Service {
    private static final ExecutorService a;
    public static final /* synthetic */ int e = 0;
    public RemoteCallbackList b;
    private final Map f = new HashMap();
    public final pac d = new pac(this, null);
    public final ivz c = new ivz(this);

    static {
        nhh nhhVar = new nhh(null, null);
        nhhVar.h("superpacks-service-%d");
        a = Executors.newCachedThreadPool(nhh.j(nhhVar));
    }

    private final synchronized void b() {
        for (iwh iwhVar : this.f.values()) {
            iwhVar.a.close();
        }
        this.f.clear();
    }

    private final synchronized void bg(String str) {
        iwh iwhVar = (iwh) this.f.get(str);
        hgz.at(iwhVar);
        iwhVar.a.close();
        this.f.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract ikf a();

    public final inv e(String str) {
        return f(str, "UnspecifiedLegacyClient");
    }

    public final synchronized inv f(String str, String str2) {
        List unmodifiableList;
        Iterator it;
        boolean z;
        ipt iptVar;
        inq inqVar;
        if (this.f.containsKey(str)) {
            iwh iwhVar = (iwh) this.f.get(str);
            hgz.at(iwhVar);
            Set set = iwhVar.b;
            if ((set.size() == 1 && set.contains(str2)) || iwhVar.a.a.isEmpty()) {
                bg(str);
            } else {
                set.add(str2);
                return inv.b(iwhVar.a);
            }
        }
        try {
            ikf a2 = a();
            int a3 = a2.h.a(str);
            a2.g();
            iow a4 = a2.b.a(str, true);
            if (a4 == null) {
                inqVar = inq.c(null);
            } else if (a4.a.isEmpty()) {
                inqVar = inq.c(a4.b);
            } else {
                List<ino> e2 = a2.e(str, a4.a);
                a2.k(str, e2);
                ism ismVar = a2.d;
                byte[] bArr = a4.b;
                if (e2.isEmpty()) {
                    inqVar = inq.c(bArr);
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (ino inoVar : e2) {
                        ily o = inoVar.o();
                        int i = iln.a;
                        arrayList.add(o);
                    }
                    ips ipsVar = ismVar.a;
                    synchronized (ipsVar.b) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                ily ilyVar = (ily) it2.next();
                                if (!ipsVar.g(ilyVar).exists()) {
                                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "getExistingFileRefs", 349, "FileManager.java")).v("File %s is not available", ilyVar);
                                    unmodifiableList = Collections.emptyList();
                                    break;
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    ily ilyVar2 = (ily) it3.next();
                                    synchronized (ipsVar.b) {
                                        ipsVar.e(ilyVar2.b()).a();
                                        ipv ipvVar = ipsVar.i;
                                        File g = ipsVar.g(ilyVar2);
                                        synchronized (ipvVar.a) {
                                            ipu ipuVar = (ipu) ipvVar.a.get(g);
                                            if (ipuVar == null) {
                                                ipuVar = new ipu(g);
                                                it = it3;
                                                ipvVar.a.put(g, ipuVar);
                                                z = true;
                                                ipvVar.a(g, 1);
                                            } else {
                                                it = it3;
                                                z = true;
                                            }
                                            iptVar = new ipt(ipvVar, ipuVar);
                                        }
                                    }
                                    arrayList2.add(iptVar);
                                    it3 = it;
                                }
                                unmodifiableList = DesugarCollections.unmodifiableList(arrayList2);
                            }
                        }
                    }
                    if (unmodifiableList.isEmpty()) {
                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/Packs", "getPacks", 188, "Packs.java")).s("Not all packs are available, returning empty set");
                        inqVar = inq.c(bArr);
                    } else {
                        lub lubVar = new lub();
                        try {
                            inp inpVar = new inp(new HashMap());
                            lubVar.c(inpVar);
                            for (int i2 = 0; i2 < unmodifiableList.size(); i2++) {
                                ipt iptVar2 = (ipt) unmodifiableList.get(i2);
                                lubVar.c(iptVar2);
                                inl inlVar = new inl(iptVar2.a(), (ino) e2.get(i2));
                                lubVar.c(inlVar);
                                ina.o(inpVar.d);
                                String i3 = inlVar.a.i();
                                if (Map.EL.putIfAbsent(inpVar.a, i3, inlVar.a()) != null) {
                                    ilj.a.l().v("A pack has already been added named %s", i3);
                                }
                            }
                            inpVar.b = ismVar.i;
                            inpVar.c = bArr;
                            inqVar = new inq(lgy.h(inpVar.a), inpVar.b, inpVar.c);
                        } finally {
                        }
                    }
                }
            }
            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "openPacks", 447, "Superpacks.java")).K("Opening packs %s for %s, version: %d", inqVar, str, Integer.valueOf(a3));
            ilh.a();
            HashSet hashSet = new HashSet();
            hashSet.add(str2);
            this.f.put(str, new iwh(inqVar, hashSet));
            return inv.b(inqVar);
        } catch (ilp | IOException e3) {
            ((lpe) ((lpe) ((lpe) ilj.e.g()).i(e3)).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService", "openPackSetForClient", 311, "SuperpacksService.java")).v("Failed to open %s", str);
            return null;
        }
    }

    public final synchronized java.util.Map g(String str) {
        HashMap hashMap;
        hashMap = new HashMap();
        inv e2 = e(str);
        if (e2 != null) {
            lnq it = e2.e().iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                hashMap.put(str2, e2.a(str2).b);
            }
        }
        return hashMap;
    }

    public final synchronized void h(String str) {
        if (this.f.containsKey(str)) {
            iwh iwhVar = (iwh) this.f.get(str);
            hgz.at(iwhVar);
            Set set = iwhVar.b;
            if (set.size() > 1 || (set.size() == 1 && !set.contains("UnspecifiedLegacyClient"))) {
                ((lpe) ((lpe) ilj.e.g()).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService", "closePacks", 330, "SuperpacksService.java")).v("%s is opened by other clients. It will stay open until all clients close it.", str);
            }
        }
        i(str, "UnspecifiedLegacyClient");
    }

    public final synchronized void i(String str, String str2) {
        if (this.f.containsKey(str)) {
            iwh iwhVar = (iwh) this.f.get(str);
            hgz.at(iwhVar);
            Set set = iwhVar.b;
            if (!set.remove(str2)) {
                ((lpe) ((lpe) ilj.e.f()).j("com/google/android/libraries/micore/superpacks/service/SuperpacksService", "closePacksForClient", 346, "SuperpacksService.java")).G("%s is already not in the set of current clients for %s", str2, str);
            }
            if (set.isEmpty()) {
                iwhVar.a.close();
                this.f.remove(str);
            }
        }
    }

    public final synchronized void j(final inc incVar, final imd imdVar, ivu ivuVar) {
        final ikf a2 = a();
        final int c = imdVar.c();
        final int b = imdVar.b();
        final int d = imdVar.d();
        final int a3 = imdVar.a();
        final int e2 = imdVar.e();
        final String i = imdVar.i();
        final String h = imdVar.h();
        final man N = mgb.N(new lzb() { // from class: ijp
            @Override // defpackage.lzb
            public final man a() {
                final ikf ikfVar = ikf.this;
                ikfVar.g();
                final inc incVar2 = incVar;
                final int a4 = incVar2.a();
                ioj iojVar = ikfVar.h;
                final String b2 = incVar2.b();
                int a5 = iojVar.a(b2);
                lpe lpeVar = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "registerManifest", 514, "Superpacks.java");
                int i2 = c;
                int i3 = b;
                int i4 = d;
                int i5 = e2;
                int i6 = a3;
                String b3 = ina.b(i2, i3, i4, i6);
                String m = ina.m(i5);
                Integer valueOf = Integer.valueOf(a4);
                Integer valueOf2 = Integer.valueOf(a5);
                String str = i;
                lpeVar.N("Registering %s, url: %s, constraints: %s, flags: %s, requested: %d, current: %d", incVar2, str, b3, m, valueOf, valueOf2);
                if (a5 == a4) {
                    try {
                        final ijj a6 = ikfVar.a(b2, a4, "registerManifest");
                        if (a6 != null) {
                            return lys.h(ikfVar.d.a(ikf.d(b2), Collections.emptySet()), new lzc() { // from class: ijt
                                @Override // defpackage.lzc
                                public final man a(Object obj) {
                                    Boolean bool = (Boolean) obj;
                                    return mgb.I(ijj.this);
                                }
                            }, ikfVar.f);
                        }
                    } catch (IOException e3) {
                        ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e3)).j("com/google/android/libraries/micore/superpacks/Superpacks", "registerManifest", (char) 549, "Superpacks.java")).s("Manifest is corrupted, will delete and re-fetch");
                    }
                    ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "registerManifest", 555, "Superpacks.java")).s("Deleting and re-fetching the manifest");
                    ips ipsVar = ikfVar.e;
                    String d2 = iln.d(b2, a4);
                    int i7 = ily.c;
                    ipsVar.r(new ikq("manifests", d2), its.INVALID_PACK, true);
                }
                imd imdVar2 = imdVar;
                inn p = ino.p();
                p.k(iln.d(b2, a4));
                p.a = incVar2;
                p.l("manifests");
                p.f(imdVar2.g());
                p.c().f(imdVar2.f().b);
                p.h(ikfVar.d.l.m(b2).b());
                p.n(false);
                if (str != null) {
                    p.d(str);
                }
                String str2 = h;
                if (str2 != null) {
                    p.c = str2;
                }
                final ino a7 = p.a();
                lpe lpeVar2 = (lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "registerManifest", 581, "Superpacks.java");
                ine ineVar = (ine) a7;
                if (ineVar.n == null) {
                    synchronized (a7) {
                        if (((ine) a7).n == null) {
                            kzh kzhVar = new kzh("");
                            kzhVar.b("name", a7.o());
                            kzhVar.f("size", ((ine) a7).d);
                            kzhVar.f("compressed", ((ine) a7).e);
                            kzhVar.e("gc priority", ((ine) a7).f);
                            kzhVar.e("down. priority", ((ine) a7).g);
                            if (!((ine) a7).h.isEmpty()) {
                                kzhVar.b("urls", ((ine) a7).h);
                            }
                            ((ine) a7).n = kzhVar.toString();
                            if (((ine) a7).n == null) {
                                throw new NullPointerException("toDetailedString() cannot return null");
                            }
                        }
                    }
                }
                lpeVar2.v("Assembled manifest pack: %s", ineVar.n);
                final String d3 = ikf.d(b2);
                inx g = iny.g();
                g.f(a7);
                g.d(i2);
                g.c(i3);
                g.e(i4);
                g.b(i6);
                g.g(i5);
                return lys.h(ikfVar.d.c(d3, Collections.singletonList(g.a()), Collections.emptySet()), new lzc() { // from class: iju
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        inc c2;
                        Void r11 = (Void) obj;
                        ino inoVar = a7;
                        ily o = inoVar.o();
                        int i8 = iln.a;
                        String str3 = d3;
                        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "registerManifest", 606, "Superpacks.java")).G("Successfully got manifest for %s: %s", str3, o);
                        final inc incVar3 = incVar2;
                        String str4 = b2;
                        int i9 = a4;
                        ikf ikfVar2 = ikf.this;
                        try {
                            ijj a8 = ikfVar2.m.a(str4, i9);
                            if (a8 != null) {
                                ikfVar2.h.d(incVar3);
                                String b4 = incVar3.b();
                                HashSet hashSet = new HashSet();
                                hashSet.add(Integer.valueOf(incVar3.a()));
                                List b5 = ikfVar2.d.f.b(str3);
                                if (b5.isEmpty()) {
                                    c2 = null;
                                } else {
                                    if (b5.size() > 1) {
                                        ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/packs/PackUtil", "getPendingManifest", 29, "PackUtil.java")).E("There is more than 1 pending pack for manifest %s, count: %d", str3, b5.size());
                                    }
                                    c2 = iln.c(((ikq) ((ios) b5.iterator().next()).a).b);
                                }
                                if (c2 != null) {
                                    hashSet.add(Integer.valueOf(((ikw) c2).b));
                                }
                                lnr listIterator = ((lgq) ikfVar2.b.c(b4)).listIterator();
                                while (listIterator.hasNext()) {
                                    hashSet.add(Integer.valueOf(((ilz) listIterator.next()).a()));
                                }
                                ikfVar2.m.c(incVar3.b(), hashSet, ikfVar2.k);
                                ilh.a();
                                ikfVar2.i.c(new ijk(a8, 3));
                                return mgb.I(a8);
                            }
                            throw new ilp("Manifest registration failed for ".concat(str4));
                        } catch (iiv e4) {
                            final String j = ikfVar2.e.j(inoVar.o());
                            ikfVar2.j.c(new ihn() { // from class: ikd
                                @Override // defpackage.ihn
                                public final void a(Object obj2) {
                                    ((iki) obj2).l(inc.this, j, e4);
                                }
                            });
                            throw e4;
                        }
                    }
                }, ikfVar.f);
            }
        }, a2.f);
        if (!a2.i.d()) {
            N = lxz.h(N, Throwable.class, new lzc() { // from class: ijq
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    Throwable t = hfc.t((Throwable) obj);
                    incVar.b();
                    if (!(t instanceof CancellationException)) {
                        ikf ikfVar = ikf.this;
                        ikfVar.i.c(new ika(1));
                        t.getMessage();
                        ilh.a();
                    }
                    return N;
                }
            }, a2.f);
        }
        mgb.Q(N, new iwr(ivuVar, 1), a);
    }

    public final synchronized void k(List list, ivx ivxVar) {
        mgb.Q(a().c(list), new iwr(ivxVar, 2), a);
    }

    public final synchronized void l(String str, ikz ikzVar) {
        a().h(str, ikzVar);
    }

    public final synchronized void m(String str, int i) {
        a().i(str, i);
    }

    public final synchronized void n(String str, long j) {
        a().j(str, j);
    }

    public final synchronized void o(final String str, final ijf ijfVar, iwg iwgVar) {
        ikf a2 = a();
        ijg ijgVar = new ijg() { // from class: iwq
            @Override // defpackage.ijg
            public final ijf a(ijj ijjVar) {
                int i = iws.e;
                return ijf.this;
            }

            @Override // defpackage.ijg
            public final /* synthetic */ void b() {
            }
        };
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "registerSlicingStrategy", 348, "Superpacks.java")).G("Registering slicing strategy for %s: %s", str, ijgVar);
        a2.c.g(str, ijgVar);
        final ikf a3 = a();
        ilx ilxVar = ilx.a;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        man N = mgb.N(new lzb() { // from class: ijw
            @Override // defpackage.lzb
            public final man a() {
                lgq lgqVar;
                final ikf ikfVar = ikf.this;
                ikfVar.g();
                ioj iojVar = ikfVar.h;
                final String str2 = str;
                int a4 = iojVar.a(str2);
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "sync", 776, "Superpacks.java")).E("Syncing %s, version: %d", str2, a4);
                final ijj a5 = ikfVar.a(str2, a4, "sync");
                if (a5 != null) {
                    final String str3 = ((ikw) a5.e()).a;
                    ijg d = ikfVar.c.d(str3);
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "requestSlices", 1698, "Superpacks.java")).G("Slicing strategy for %s: %s", a5.e(), d);
                    boolean z = true;
                    final iow a6 = ikfVar.b.a(str3, true);
                    if (a6 != null) {
                        lgqVar = a6.a;
                    } else {
                        int i = lgq.d;
                        lgqVar = lmc.a;
                    }
                    final lgq lgqVar2 = lgqVar;
                    Set<ily> c = ilz.c(lgqVar2);
                    final ijf a7 = d.a(a5);
                    ikfVar.k(str3, a7.d());
                    final lgq a8 = a7.a();
                    lpe lpeVar = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "requestSlices", 1726, "Superpacks.java");
                    Integer valueOf = Integer.valueOf(a4);
                    String h = ina.h(a8, new kza() { // from class: ijr
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            return ((iny) obj).i(true, false);
                        }
                    });
                    if (a7.c() == null) {
                        z = false;
                    }
                    lpeVar.L("Syncing %s (%d) with slices: %s, metadata: %b", str3, valueOf, h, Boolean.valueOf(z));
                    for (ily ilyVar : c) {
                        ilg.a.a(ikfVar.e.g(ilyVar));
                    }
                    final long j = elapsedRealtime;
                    d.b();
                    return lys.h(lys.h(ikfVar.d.c(str3, a8, c), new lzc() { // from class: ijs
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            byte[] bArr;
                            boolean z2;
                            Void r11 = (Void) obj;
                            ikf ikfVar2 = ikf.this;
                            ikh ikhVar = ikfVar2.c;
                            String str4 = str3;
                            iiy b = ikhVar.b(str4);
                            List e2 = ikfVar2.e(str4, lgqVar2);
                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "requestSlices", 1754, "Superpacks.java")).K("Merging %d synced packs with current selection of %d packs using strategy: %s", Integer.valueOf(((lmc) a8).c), Integer.valueOf(e2.size()), b);
                            iow iowVar = a6;
                            ijf ijfVar2 = a7;
                            lgq d2 = ijfVar2.d();
                            if (iowVar != null) {
                                bArr = iowVar.b;
                            } else {
                                bArr = null;
                            }
                            byte[] c2 = ijfVar2.c();
                            boolean b2 = ijfVar2.b();
                            lgq C = lgq.C(ikn.a, e2);
                            lgq C2 = lgq.C(ikn.a, d2);
                            final lgl lglVar = new lgl();
                            final lgl lglVar2 = new lgl();
                            ina.p(C, C2, new imz() { // from class: ikk
                                @Override // defpackage.imz
                                public final void a(Object obj2, int i2) {
                                    ino inoVar = (ino) obj2;
                                    if (i2 == 1) {
                                        lgl.this.h(inoVar);
                                    } else {
                                        lglVar2.h(inoVar);
                                    }
                                }
                            }, ikn.a);
                            lgq f = lglVar.f();
                            lgq f2 = lglVar2.f();
                            if (f.isEmpty() && f2.isEmpty() && Arrays.equals(bArr, c2)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            return mgb.I(new ihx(C, C2, f, f2, z2, b2, c2));
                        }
                    }, ikfVar.f), new lzc() { // from class: ijv
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            String str4;
                            boolean z2;
                            String str5;
                            ikn iknVar;
                            final ikf ikfVar2;
                            boolean z3;
                            ikn iknVar2 = (ikn) obj;
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                            lpe lpeVar2 = (lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "sync", 793, "Superpacks.java");
                            Long valueOf2 = Long.valueOf(elapsedRealtime2);
                            hgz.at(iknVar2);
                            lgq a9 = iknVar2.a();
                            lgq d2 = iknVar2.d();
                            boolean f = iknVar2.f();
                            boolean z4 = true;
                            if (a9.isEmpty() && d2.isEmpty() && f) {
                                str5 = "no changes";
                            } else {
                                if (!a9.isEmpty()) {
                                    str4 = "{added: ".concat(ikn.i(a9));
                                } else {
                                    str4 = "{";
                                }
                                if (!d2.isEmpty()) {
                                    if (str4.length() > 1) {
                                        str4 = str4.concat(", ");
                                    }
                                    str4 = str4 + "removed: " + ikn.i(d2);
                                }
                                if (iknVar2.g() != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                str5 = str4 + ", metadata: " + z2;
                                if (!f) {
                                    str5 = str5.concat(", not last batch");
                                }
                            }
                            ijj ijjVar = a5;
                            lpeVar2.K("Sync for %s succeeded in %d ms: %s", str2, valueOf2, str5);
                            hgz.at(ijjVar);
                            inc e2 = ijjVar.e();
                            hgz.at(iknVar2);
                            if (iknVar2.e()) {
                                lgq c2 = iknVar2.c();
                                lmc lmcVar = (lmc) c2;
                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "updateReservations", 1810, "Superpacks.java")).z("Releasing previous selection of %d packs for manifest %s", lmcVar.c, e2);
                                int i2 = lmcVar.c;
                                int i3 = 0;
                                while (true) {
                                    ikfVar2 = ikf.this;
                                    if (i3 >= i2) {
                                        break;
                                    }
                                    ino inoVar = (ino) c2.get(i3);
                                    ips ipsVar = ikfVar2.e;
                                    ily o = inoVar.o();
                                    int i4 = iln.a;
                                    if (ikfVar2.c.a(((ikw) e2).a) == 2 && Collections.binarySearch(iknVar2.b(), inoVar, ikn.a) < 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    ipsVar.m(o, z3);
                                    i3++;
                                }
                                lgq b = iknVar2.b();
                                HashSet hashSet = new HashSet();
                                lmc lmcVar2 = (lmc) b;
                                int i5 = lmcVar2.c;
                                int i6 = 0;
                                while (i6 < i5) {
                                    ino inoVar2 = (ino) b.get(i6);
                                    ipw g = ipx.g();
                                    g.b(inoVar2.b());
                                    g.a = ikfVar2.e.b(((ikq) inoVar2.o()).a);
                                    ily o2 = inoVar2.o();
                                    int i7 = iln.a;
                                    g.c(o2);
                                    g.e(inoVar2.d());
                                    g.d(1);
                                    hashSet.add(g.a());
                                    i6++;
                                    b = b;
                                    iknVar2 = iknVar2;
                                }
                                iknVar = iknVar2;
                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "updateReservations", 1835, "Superpacks.java")).z("Making reservation for new selection of %d packs for %s", lmcVar2.c, e2);
                                ikfVar2.e.o(new ArrayList(hashSet));
                                lgq b2 = iknVar.b();
                                ArrayList<ilz> arrayList = new ArrayList();
                                int i8 = ((lmc) b2).c;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    ino inoVar3 = (ino) b2.get(i9);
                                    ily o3 = inoVar3.o();
                                    inc e3 = inoVar3.e();
                                    hgz.at(e3);
                                    int a10 = e3.a();
                                    mjx mjxVar = ilz.a;
                                    arrayList.add(new ikr(o3, a10));
                                }
                                iox ioxVar = ikfVar2.b;
                                byte[] g2 = iknVar.g();
                                try {
                                    SQLiteDatabase writableDatabase = ((ipg) ioxVar).a.getWritableDatabase();
                                    ContentValues contentValues = new ContentValues(3);
                                    contentValues.put("superpack_name", ((ikw) e2).a);
                                    contentValues.put("superpack_version", Integer.valueOf(((ikw) e2).b));
                                    mjx mjxVar2 = iol.a;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("1#");
                                    for (ilz ilzVar : arrayList) {
                                        if (!z4) {
                                            sb.append(',');
                                        }
                                        mjx mjxVar3 = ilz.a;
                                        sb.append(ilzVar.b().toString() + ";" + ilzVar.a());
                                        z4 = false;
                                    }
                                    contentValues.put("pack_list", sb.toString());
                                    contentValues.put("sync_metadata", g2);
                                    long replaceOrThrow = writableDatabase.replaceOrThrow("selected_packs", null, contentValues);
                                    if (replaceOrThrow >= 0) {
                                        ina.p(iknVar.c(), iknVar.b(), new imz() { // from class: ijn
                                            @Override // defpackage.imz
                                            public final void a(Object obj2, int i10) {
                                                ino inoVar4 = (ino) obj2;
                                                ily o4 = inoVar4.o();
                                                ikf ikfVar3 = ikf.this;
                                                ikfVar3.j.c(new ikb(o4, inoVar4, ikfVar3.e.j(o4), i10, 0));
                                            }
                                        }, new Comparator() { // from class: ijo
                                            @Override // java.util.Comparator
                                            public final int compare(Object obj2, Object obj3) {
                                                return ((ino) obj2).o().compareTo(((ino) obj3).o());
                                            }
                                        });
                                    } else {
                                        iod iodVar = ((ipg) ioxVar).a;
                                        IOException iOException = new IOException("SqliteSelectedPacks#write, SQL replace returned < 0, superpackName: " + String.valueOf(e2) + "rowId: " + replaceOrThrow);
                                        iodVar.a(iOException);
                                        throw iOException;
                                    }
                                } catch (SQLiteException e4) {
                                    iod iodVar2 = ((ipg) ioxVar).a;
                                    IOException iOException2 = new IOException("SqliteSelectedPacks#write, SQL replace failed, superpackName: ".concat(String.valueOf(String.valueOf(e2))), e4);
                                    iodVar2.a(iOException2);
                                    throw iOException2;
                                }
                            } else {
                                iknVar = iknVar2;
                            }
                            ilh.a();
                            iknVar.e();
                            iknVar.b();
                            return mgb.I(iknVar);
                        }
                    }, ikfVar.f);
                }
                throw new ilp("No manifest registered for ".concat(String.valueOf(str2)));
            }
        }, a3.f);
        man b = mgb.T(N).b(new ikc(a3, str, N, 1), a3.f);
        if (!a3.i.d()) {
            b = mgb.T(b).b(new ikc(a3, N, str, 0), a3.f);
        }
        mgb.Q(b, new iwr(iwgVar, 0), a);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        a().i.a(this.d);
        this.b = new RemoteCallbackList();
        return this.c;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        b();
        a().i.b(this.d);
        this.b.kill();
        return super.onUnbind(intent);
    }
}
