package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: ikf  reason: default package */
/* loaded from: classes.dex */
public final class ikf {
    public final Context a;
    public final iox b;
    public final ikh c;
    public final ism d;
    public final ips e;
    public final maq f;
    public final iod g;
    public final ioj h;
    public final ilm i = new ilm(lzj.a);
    public final ilm j;
    public final int k;
    public final imj l;
    public final iib m;
    public final ict n;
    private final iot o;
    private final AtomicBoolean p;

    /* JADX WARN: Type inference failed for: r2v7, types: [ilk, java.lang.Object] */
    public ikf(ike ikeVar) {
        ivf ivfVar;
        imj imjVar;
        ilm ilmVar = new ilm(lzj.a);
        this.j = ilmVar;
        this.p = new AtomicBoolean(false);
        Context context = ikeVar.a;
        this.a = context;
        ipi b = ipi.b(context);
        this.g = b;
        maq maqVar = ikeVar.f;
        maqVar = maqVar == null ? imk.a : maqVar;
        this.f = maqVar;
        imm immVar = imm.a;
        ilg ilgVar = ilg.a;
        ikh ikhVar = new ikh(ikeVar.g);
        this.c = ikhVar;
        ips ipsVar = new ips(new File(ikeVar.a.getFilesDir(), "superpacks"), new ipa(b, new pac(this)), immVar, ilgVar, ikhVar);
        this.e = ipsVar;
        synchronized (ipsVar.b) {
            if (!ipsVar.d.containsKey("manifests")) {
                ipsVar.d.put("manifests", new iqb("manifests", 0L, true));
            } else {
                throw new IllegalArgumentException(a.aq("manifests", "Namespace is already registered: "));
            }
        }
        iiq iiqVar = ikeVar.j;
        if (iiqVar == null) {
            ilw ilwVar = new ilw();
            ilwVar.e(ikeVar.i);
            ilwVar.a = iiq.b;
            iiqVar = ilwVar.d();
        }
        this.m = new iib(ipsVar, new iis(iiqVar, ikeVar.e, null));
        ipe ipeVar = new ipe(b);
        this.o = ipeVar;
        ilu iluVar = new ilu(ikeVar.b);
        ilu iluVar2 = new ilu(ikeVar.c);
        ilu iluVar3 = new ilu(ikeVar.d);
        if (maqVar == null) {
            nhh nhhVar = new nhh(null, null);
            nhhVar.h("superpacks-packs-control-%d");
            maqVar = mgb.B(Executors.newSingleThreadExecutor(nhh.j(nhhVar)));
        }
        ism ismVar = new ism(ipsVar, iluVar, iluVar2, iluVar3, maqVar, ipeVar, ikhVar, ikeVar.i);
        this.d = ismVar;
        this.b = new ipg(b);
        this.h = new iob(new ipc(b));
        this.k = 32;
        this.n = new ict(ipsVar, ilgVar);
        iii iiiVar = new iii(ilmVar);
        ipsVar.j.a(iiiVar);
        b.a.a(iiiVar);
        ismVar.k.d.a(iiiVar);
        iki ikiVar = ikeVar.h;
        if (ikiVar != null) {
            ilmVar.a(ikiVar);
        }
        Iterator it = ismVar.l.n().iterator();
        while (true) {
            if (it.hasNext()) {
                inj injVar = (inj) it.next();
                if (injVar instanceof ivf) {
                    ivfVar = (ivf) injVar;
                    break;
                }
            } else {
                ivfVar = null;
                break;
            }
        }
        if (ivfVar != null) {
            imjVar = new ijc(ivfVar.b, this.n, this.m);
        } else {
            imjVar = imj.c;
        }
        this.l = imjVar;
    }

    public static String d(String str) {
        return String.valueOf(str).concat("-manifest");
    }

    public final ijj a(String str, int i, String str2) {
        ijj ijjVar = null;
        if (i >= 0) {
            try {
                ijjVar = this.m.a(str, i);
                if (ijjVar == null) {
                    ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/Superpacks", "getSuperpackManifest", 1915, "Superpacks.java")).E("Manifest for %s is not available, version: %d", str, i);
                }
            } catch (iiv e) {
                ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/Superpacks", "getSuperpackManifest", 1923, "Superpacks.java")).E("Failed to parse manifest for %s, version: %d", str, i);
                this.j.c(new ikb(str, i, str2, e, 1));
            }
        }
        return ijjVar;
    }

    public final man b(final String str) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "release", 1026, "Superpacks.java")).v("Releasing superpack %s", str);
        final ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(this.d.a(str, ilz.c(this.b.c(str))));
        } catch (IOException e) {
            arrayList.add(mgb.H(e));
        }
        arrayList.add(this.d.a(d(str), Collections.emptySet()));
        if (arrayList.isEmpty()) {
            return mgb.I(null);
        }
        return mgb.S(arrayList).a(new Callable() { // from class: ijm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                final String str2 = str;
                List<man> list = arrayList;
                ikf ikfVar = ikf.this;
                try {
                    ikx.a(list, "Cancellation request for pack '%s' failed", str2);
                    boolean z2 = false;
                    for (man manVar : list) {
                        z2 |= ((Boolean) mgb.P(manVar)).booleanValue();
                    }
                    if (z2) {
                        ikfVar.j.c(new ijk(str2, 1));
                    }
                    iow a = ikfVar.b.a(str2, false);
                    if (a != null) {
                        lgq lgqVar = a.a;
                        if (!lgqVar.isEmpty()) {
                            ips ipsVar = ikfVar.e;
                            Set<ily> c = ilz.c(lgqVar);
                            if (ikfVar.c.a(str2) == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            synchronized (ipsVar.b) {
                                for (ily ilyVar : c) {
                                    ipsVar.m(ilyVar, z);
                                }
                            }
                        }
                        iox ioxVar = ikfVar.b;
                        try {
                            ((ipg) ioxVar).a.getWritableDatabase().delete("selected_packs", "superpack_name=?", new String[]{str2});
                        } catch (SQLiteException e2) {
                            iod iodVar = ((ipg) ioxVar).a;
                            IOException iOException = new IOException("SqliteSelectedPacks#remove, SQL delete failed, superpackName: ".concat(String.valueOf(str2)), e2);
                            iodVar.a(iOException);
                            throw iOException;
                        }
                    }
                    ikfVar.m.c(str2, Collections.emptySet(), 0);
                    ikfVar.h.c(str2);
                    ikfVar.m.a.b(str2);
                    ips ipsVar2 = ikfVar.e;
                    its itsVar = its.RELEASE_SUPERPACK;
                    ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/gc/FileManager", "deleteNamespaceFiles", 582, "FileManager.java")).v("Deleting all files in namespace %s", str2);
                    File h = ipsVar2.h(str2);
                    if (h.exists()) {
                        ilg ilgVar = ipsVar2.g;
                        for (File file : ilg.e(h)) {
                            String name = file.getName();
                            int i = ily.c;
                            ipsVar2.r(new ikq(str2, name), itsVar, true);
                        }
                        ioh iohVar = ipsVar2.e;
                        try {
                            ((ipa) iohVar).b.getWritableDatabase().delete("file_metadata", "namespace=?", new String[]{str2});
                            ipsVar2.g.b(str2, h, itsVar);
                        } catch (SQLiteException e3) {
                            iod iodVar2 = ((ipa) iohVar).b;
                            IOException iOException2 = new IOException("SqliteFileMetadataTable#removeNamespace, SQL delete failed, namespace: ".concat(String.valueOf(str2)), e3);
                            iodVar2.a(iOException2);
                            throw iOException2;
                        }
                    }
                    ikfVar.j.c(new ijk(str2, 0));
                    return null;
                } catch (Throwable th) {
                    ikfVar.j.c(new ihn() { // from class: ijl
                        @Override // defpackage.ihn
                        public final void a(Object obj) {
                            if (r3 != 0) {
                                ((iki) obj).c(str2, th);
                                return;
                            }
                            ((iki) obj).n(str2, th);
                        }
                    });
                    ikfVar.j.c(new ihn() { // from class: ijl
                        @Override // defpackage.ihn
                        public final void a(Object obj) {
                            if (r3 != 0) {
                                ((iki) obj).c(str2, th);
                                return;
                            }
                            ((iki) obj).n(str2, th);
                        }
                    });
                    throw th;
                }
            }
        }, this.f);
    }

    public final man c(final Collection collection) {
        return mgb.N(new lzb() { // from class: ijx
            @Override // defpackage.lzb
            public final man a() {
                Collection<String> collection2 = collection;
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "release", 1037, "Superpacks.java")).v("Releasing superpacks: %s", collection2);
                ikf ikfVar = ikf.this;
                ikfVar.g();
                ArrayList arrayList = new ArrayList();
                for (String str : collection2) {
                    arrayList.add(ikfVar.b(str));
                }
                return mgb.S(arrayList).a(new ijz(arrayList, 1), ikfVar.f);
            }
        }, this.f);
    }

    public final List e(String str, List list) {
        ArrayList arrayList = new ArrayList();
        this.m.b.lock();
        try {
            lnr listIterator = ((lgq) list).listIterator();
            while (listIterator.hasNext()) {
                ilz ilzVar = (ilz) listIterator.next();
                ijj a = a(str, ilzVar.a(), "openPacks");
                if (a != null) {
                    String str2 = ((ikq) ilzVar.b()).b;
                    if (!((ihw) a).c.containsKey(str2) && !((ihw) a).c.containsKey(ino.q(str2))) {
                        String valueOf = String.valueOf(ilzVar);
                        throw new ilp("The manifest does not contain " + valueOf);
                    }
                    arrayList.add(a.g(ilzVar.b()));
                } else {
                    String valueOf2 = String.valueOf(ilzVar);
                    throw new ilp("A manifest could not be found for " + valueOf2);
                }
            }
            return arrayList;
        } finally {
            this.m.b.unlock();
        }
    }

    public final Set f() {
        HashSet hashSet = new HashSet();
        for (String str : this.o.a()) {
            hashSet.add(str.replace("-manifest", ""));
        }
        hashSet.addAll(this.b.b());
        iib iibVar = this.m;
        HashSet hashSet2 = new HashSet();
        iibVar.e(new ihz(hashSet2, 1));
        hashSet.addAll(hashSet2);
        for (inc incVar : this.h.b()) {
            hashSet.add(incVar.b());
        }
        return hashSet;
    }

    public final void g() {
        if (this.p.getAndSet(true)) {
            return;
        }
        this.g.getReadableDatabase();
    }

    public final void h(String str, ikz ikzVar) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "setBaseDownloadPriority", 339, "Superpacks.java")).G("Setting base download priority for %s to %s", str, ikzVar);
        this.d.h.put(str, ikzVar);
    }

    public final void i(String str, int i) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "setGcBehavior", 325, "Superpacks.java")).G("Setting GC behavior for %s: %s", str, ina.f(i));
        this.c.f(str, i);
    }

    public final void j(String str, long j) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/Superpacks", "setQuota", 314, "Superpacks.java")).G("Setting quota for %s to %s", str, ina.i(j));
        if (j >= 0) {
            ips ipsVar = this.e;
            synchronized (ipsVar.b) {
                if (ipsVar.d.containsKey(str)) {
                    long j2 = ((iqb) ipsVar.d.get(str)).b;
                    if (j2 != j) {
                        ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/gc/FileManager", "registerNamespace", 215, "FileManager.java")).K("Namespace %s is already registered with different quota!(%s instead of the requested %s). The new quota will be ignored as this operation is not yet supported", str, ina.i(j2), ina.i(j));
                    }
                    return;
                }
                ipsVar.d.put(str, new iqb(str, j, false));
                return;
            }
        }
        throw new IllegalArgumentException(a.as(j, "Quota must be larger or equal than zero, value: "));
    }

    public final void k(String str, List list) {
        if (this.c.c(str) != ija.a) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ino inoVar = (ino) it.next();
            }
        }
    }
}
