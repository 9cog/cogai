package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: isv  reason: default package */
/* loaded from: classes.dex */
public final class isv {
    public final String a;
    public final List b;
    public final Set c;
    public final ism f;
    public boolean d = false;
    public man e = mai.a;
    private man g = null;

    public isv(String str, List list, Set set, ism ismVar) {
        this.a = str;
        this.b = list;
        this.c = set;
        this.f = ismVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a() {
        this.d = true;
        man manVar = this.g;
        if (manVar != null) {
            manVar.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b(isv isvVar) {
        man manVar = isvVar.g;
        if (manVar != null) {
            c(manVar);
        }
    }

    final synchronized void c(man manVar) {
        this.e = manVar;
    }

    public final synchronized void d(man manVar) {
        this.g = manVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x014f, code lost:
        r0 = ((defpackage.ipe) r24).a;
        r1 = new java.io.IOException("SqlitePendingPacks#add, SQL replace returned < 0, parentId: " + r3 + " rowId: " + r4);
        r0.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0176, code lost:
        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, man] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final man e(final Collection collection, boolean z, ips ipsVar, maq maqVar, iot iotVar, pac pacVar, final osh oshVar) {
        inj injVar;
        ing ingVar;
        itd itdVar;
        lgy b;
        Iterator it;
        lgq lgqVar;
        int i;
        iqn iqnVar;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "requestNewPacks", 233, "PacksRequest.java")).t("Start Requesting %d slices.", collection.size());
        if (z) {
            final HashSet hashSet = new HashSet();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                ino f = ((iny) it2.next()).f();
                boolean exists = ipsVar.g(f.o()).exists();
                ikz b2 = ipsVar.b(((ikq) f.o()).a);
                ipw g = ipx.g();
                g.d(2);
                ily o = f.o();
                String k = f.k();
                int i2 = iln.a;
                g.c(o);
                g.e(f.d());
                hashSet.add(g.a());
                if (!exists) {
                    ily a = iln.a(o, k);
                    g.c(f.o());
                    g.b(f.b());
                    g.a = b2;
                    if (k == null) {
                        g.c(a);
                        g.e(0L);
                        hashSet.add(g.a());
                    } else {
                        g.c(a);
                        g.e(f.c());
                        hashSet.add(g.a());
                        g.c(iln.b(o));
                        g.e(0L);
                        hashSet.add(g.a());
                    }
                }
            }
            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "requestNewPacks", 253, "PacksRequest.java")).L("Attempting %d reservations for %s for %d bytes: %s", Integer.valueOf(hashSet.size()), this.a, new lab() { // from class: iss
                @Override // defpackage.lab
                public final Object a() {
                    long j = 0;
                    for (ipx ipxVar : hashSet) {
                        j += ipxVar.c();
                    }
                    return Long.valueOf(j);
                }
            }.a(), hashSet);
            ipsVar.o(new ArrayList(hashSet));
        }
        Iterator it3 = collection.iterator();
        while (true) {
            inj injVar2 = null;
            if (it3.hasNext()) {
                ino f2 = ((iny) it3.next()).f();
                ios iosVar = new ios(f2.o(), f2.k());
                String str = this.a;
                try {
                    SQLiteDatabase writableDatabase = ((ipe) iotVar).a.getWritableDatabase();
                    ContentValues contentValues = new ContentValues(3);
                    contentValues.put("parent_id", str);
                    contentValues.put("pack_name", iosVar.a.toString());
                    contentValues.put("packing_scheme", iosVar.b);
                    long replaceOrThrow = writableDatabase.replaceOrThrow("pending_packs", null, contentValues);
                    if (replaceOrThrow < 0) {
                        break;
                    }
                } catch (SQLiteException e) {
                    iod iodVar = ((ipe) iotVar).a;
                    IOException iOException = new IOException("SqlitePendingPacks#add, SQL replace failed, parentId: ".concat(str), e);
                    iodVar.a(iOException);
                    throw iOException;
                }
            } else {
                ArrayList<irl> arrayList = new ArrayList(collection.size());
                Iterator it4 = collection.iterator();
                while (true) {
                    int i3 = 0;
                    if (it4.hasNext()) {
                        iny inyVar = (iny) it4.next();
                        ino f3 = inyVar.f();
                        Iterator it5 = pacVar.n().iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                injVar = (inj) it5.next();
                                ingVar = injVar.b(f3);
                                if (ingVar != null) {
                                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/FetchContext", "create", 66, "FetchContext.java")).G("Found fetcher for %s: %s", f3, injVar.a());
                                    break;
                                }
                            } else {
                                injVar = injVar2;
                                ingVar = injVar;
                                break;
                            }
                        }
                        if (injVar != null) {
                            hgz.at(ingVar);
                            String str2 = ingVar.b;
                            if (str2 != null) {
                                Iterator it6 = pacVar.o().iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        itdVar = (itd) it6.next();
                                        if (itd.f(str2)) {
                                            ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/FetchContext", "create", 83, "FetchContext.java")).G("Found unpacker for %s: %s", f3, "ZipUnpacker");
                                            break;
                                        }
                                    } else {
                                        itdVar = null;
                                        break;
                                    }
                                }
                                if (itdVar == null) {
                                    throw new isk(f3, str2);
                                }
                            } else {
                                itdVar = null;
                            }
                            lgq h = f3.h();
                            int i4 = ((lmc) h).c;
                            lgu lguVar = null;
                            while (i3 < i4) {
                                String str3 = (String) h.get(i3);
                                Iterator it7 = pacVar.p().iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        iqn iqnVar2 = (iqn) it7.next();
                                        if (str3 != null && hgz.p(str3) != null) {
                                            it = it4;
                                            lgqVar = h;
                                            i = i4;
                                            ((lpe) ilj.a.m().j("com/google/android/libraries/micore/superpacks/packs/FetchContext", "create", 103, "FetchContext.java")).G("Found validator for %s: %s", f3, "ChecksumValidator");
                                            iqnVar = iqnVar2;
                                            break;
                                        }
                                        it4 = it4;
                                        h = h;
                                        i4 = i4;
                                    } else {
                                        it = it4;
                                        lgqVar = h;
                                        i = i4;
                                        iqnVar = null;
                                        break;
                                    }
                                }
                                if (iqnVar != null) {
                                    if (lguVar == null) {
                                        lguVar = new lgu();
                                    }
                                    lguVar.h(str3, iqnVar);
                                    i3++;
                                    it4 = it;
                                    h = lgqVar;
                                    i4 = i;
                                } else {
                                    throw new isl(f3, str3);
                                }
                            }
                            Iterator it8 = it4;
                            if (lguVar == null) {
                                b = lmh.a;
                            } else {
                                b = lguVar.b();
                            }
                            arrayList.add(new iqj(inyVar, injVar, ingVar, itdVar, b, pacVar.m(((ikq) f3.o()).a)));
                            it4 = it8;
                            injVar2 = null;
                        } else {
                            throw new isj(f3);
                        }
                    } else {
                        final HashMap hashMap = new HashMap();
                        for (irl irlVar : arrayList) {
                            ino f4 = irlVar.d().f();
                            iny d = irlVar.d();
                            final ily o2 = d.f().o();
                            ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "request", 242, "FetchPipeline.java")).v("Fetch pipeline requesting slice %s", d);
                            iru iruVar = (iru) oshVar.c.get(o2);
                            if (iruVar != null) {
                                ((lpe) ilj.c.l().j("com/google/android/libraries/micore/superpacks/packs/FetchPipeline", "request", 247, "FetchPipeline.java")).v("There is a pending fetch request for %s", o2);
                                iruVar.b.cancel(true);
                                ((ilb) iruVar.c).b();
                            }
                            iru iruVar2 = new iru(irlVar);
                            final man f5 = oshVar.f(iruVar2);
                            man b3 = mgb.T(f5).b(new lzb() { // from class: irm
                                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
                                @Override // defpackage.lzb
                                public final man a() {
                                    osh.this.c.remove(o2);
                                    return f5;
                                }
                            }, oshVar.a);
                            iruVar2.b = b3;
                            oshVar.c.put(o2, iruVar2);
                            hashMap.put(f4, mgb.J(b3));
                        }
                        return mgb.S(hashMap.values()).a(new Callable() { // from class: ist
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/PacksRequest", "requestNewPacks", 288, "PacksRequest.java")).t("Done Requesting %d slices", collection.size());
                                return hashMap;
                            }
                        }, maqVar);
                    }
                }
            }
        }
    }
}
