package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.StrictMode;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: jim  reason: default package */
/* loaded from: classes.dex */
public final class jim {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public final lab c;
    public final lab d;
    public final lab e;
    public final Uri f;
    public volatile jhi g;
    public final Uri h;
    public volatile jhj i;

    public jim(Context context, final lab labVar, lab labVar2, lab labVar3) {
        this.d = labVar;
        this.c = labVar3;
        this.e = labVar2;
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(context);
        jxkVar.c("phenotype_storage_info");
        jxkVar.d("storage-info.pb");
        this.f = jxkVar.a();
        jxk jxkVar2 = new jxk(context);
        jxkVar2.c("phenotype_storage_info");
        jxkVar2.d("device-encrypted-storage-info.pb");
        int i = hsw.a;
        jxkVar2.e();
        this.h = jxkVar2.a();
        hgz.W(new lab() { // from class: jik
            /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, lab] */
            @Override // defpackage.lab
            public final Object a() {
                if (r2 != 0) {
                    final jim jimVar = (jim) this;
                    mar marVar = (mar) jimVar.d.a();
                    hgz.at(marVar);
                    ico icoVar = (ico) jimVar.c.a();
                    hgz.at(icoVar);
                    nzi nziVar = new nzi((byte[]) null);
                    nziVar.b = new hlb() { // from class: hoa
                        @Override // defpackage.hlb
                        public final void a(Object obj, Object obj2) {
                            int i2 = hod.i;
                            hog hogVar = (hog) ((hoh) obj).q();
                            hoe hoeVar = new hoe((ico) obj2);
                            Parcel a2 = hogVar.a();
                            bjq.e(a2, hoeVar);
                            hogVar.z(27, a2);
                        }
                    };
                    nziVar.c = new hiv[]{hnp.i};
                    nziVar.a = false;
                    final man g = lys.g(lxz.g(maf.q(ico.h(((hjr) icoVar.a).b(nziVar.d()))), jhg.class, new kza() { // from class: jih
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            jhg jhgVar = (jhg) obj;
                            if (jhgVar.a == 29514) {
                                mns createBuilder = jhk.a.createBuilder();
                                mns createBuilder2 = jhi.a.createBuilder();
                                long currentTimeMillis = System.currentTimeMillis();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                jhi jhiVar = (jhi) createBuilder2.b;
                                jhiVar.b |= 8;
                                jhiVar.c = currentTimeMillis;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                jhk jhkVar = (jhk) createBuilder.b;
                                jhi jhiVar2 = (jhi) createBuilder2.m();
                                jhiVar2.getClass();
                                jhkVar.c = jhiVar2;
                                jhkVar.b |= 1;
                                return (jhk) createBuilder.m();
                            }
                            throw jhgVar;
                        }
                    }, marVar), new kza() { // from class: jii
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            jhk jhkVar = (jhk) obj;
                            nfq nfqVar = new nfq(null, null);
                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                            jim jimVar2 = jim.this;
                            try {
                                try {
                                    synchronized (jim.a) {
                                        nzn nznVar = (nzn) jimVar2.e.a();
                                        Uri uri = jimVar2.f;
                                        jhi jhiVar = jhkVar.c;
                                        if (jhiVar == null) {
                                            jhiVar = jhi.a;
                                        }
                                        jyv jyvVar = new jyv(jhiVar);
                                        jyvVar.a = new nfq[]{nfqVar};
                                        nznVar.j(uri, jyvVar);
                                        jhi jhiVar2 = jhkVar.c;
                                        if (jhiVar2 == null) {
                                            jhiVar2 = jhi.a;
                                        }
                                        jimVar2.g = jhiVar2;
                                    }
                                    synchronized (jim.b) {
                                        nzn nznVar2 = (nzn) jimVar2.e.a();
                                        Uri uri2 = jimVar2.h;
                                        jhj jhjVar = jhkVar.d;
                                        if (jhjVar == null) {
                                            jhjVar = jhj.a;
                                        }
                                        jyv jyvVar2 = new jyv(jhjVar);
                                        jyvVar2.a = new nfq[]{nfqVar};
                                        nznVar2.j(uri2, jyvVar2);
                                        jhj jhjVar2 = jhkVar.d;
                                        if (jhjVar2 == null) {
                                            jhjVar2 = jhj.a;
                                        }
                                        jimVar2.i = jhjVar2;
                                    }
                                    return null;
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            } finally {
                                StrictMode.setThreadPolicy(threadPolicy);
                            }
                        }
                    }, marVar);
                    g.c(new Runnable() { // from class: jij
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                mgb.P(man.this);
                            } catch (Exception unused) {
                            }
                        }
                    }, marVar);
                    return g;
                }
                mar marVar2 = (mar) this.a();
                hgz.at(marVar2);
                return marVar2.e(new Callable() { // from class: jil
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, 10000L, TimeUnit.MILLISECONDS);
            }
        });
        hgz.W(new lab() { // from class: jik
            /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, lab] */
            @Override // defpackage.lab
            public final Object a() {
                if (r2 != 0) {
                    final jim jimVar = (jim) labVar;
                    mar marVar = (mar) jimVar.d.a();
                    hgz.at(marVar);
                    ico icoVar = (ico) jimVar.c.a();
                    hgz.at(icoVar);
                    nzi nziVar = new nzi((byte[]) null);
                    nziVar.b = new hlb() { // from class: hoa
                        @Override // defpackage.hlb
                        public final void a(Object obj, Object obj2) {
                            int i2 = hod.i;
                            hog hogVar = (hog) ((hoh) obj).q();
                            hoe hoeVar = new hoe((ico) obj2);
                            Parcel a2 = hogVar.a();
                            bjq.e(a2, hoeVar);
                            hogVar.z(27, a2);
                        }
                    };
                    nziVar.c = new hiv[]{hnp.i};
                    nziVar.a = false;
                    final man g = lys.g(lxz.g(maf.q(ico.h(((hjr) icoVar.a).b(nziVar.d()))), jhg.class, new kza() { // from class: jih
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            jhg jhgVar = (jhg) obj;
                            if (jhgVar.a == 29514) {
                                mns createBuilder = jhk.a.createBuilder();
                                mns createBuilder2 = jhi.a.createBuilder();
                                long currentTimeMillis = System.currentTimeMillis();
                                if (!createBuilder2.b.isMutable()) {
                                    createBuilder2.o();
                                }
                                jhi jhiVar = (jhi) createBuilder2.b;
                                jhiVar.b |= 8;
                                jhiVar.c = currentTimeMillis;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                jhk jhkVar = (jhk) createBuilder.b;
                                jhi jhiVar2 = (jhi) createBuilder2.m();
                                jhiVar2.getClass();
                                jhkVar.c = jhiVar2;
                                jhkVar.b |= 1;
                                return (jhk) createBuilder.m();
                            }
                            throw jhgVar;
                        }
                    }, marVar), new kza() { // from class: jii
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            jhk jhkVar = (jhk) obj;
                            nfq nfqVar = new nfq(null, null);
                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                            jim jimVar2 = jim.this;
                            try {
                                try {
                                    synchronized (jim.a) {
                                        nzn nznVar = (nzn) jimVar2.e.a();
                                        Uri uri = jimVar2.f;
                                        jhi jhiVar = jhkVar.c;
                                        if (jhiVar == null) {
                                            jhiVar = jhi.a;
                                        }
                                        jyv jyvVar = new jyv(jhiVar);
                                        jyvVar.a = new nfq[]{nfqVar};
                                        nznVar.j(uri, jyvVar);
                                        jhi jhiVar2 = jhkVar.c;
                                        if (jhiVar2 == null) {
                                            jhiVar2 = jhi.a;
                                        }
                                        jimVar2.g = jhiVar2;
                                    }
                                    synchronized (jim.b) {
                                        nzn nznVar2 = (nzn) jimVar2.e.a();
                                        Uri uri2 = jimVar2.h;
                                        jhj jhjVar = jhkVar.d;
                                        if (jhjVar == null) {
                                            jhjVar = jhj.a;
                                        }
                                        jyv jyvVar2 = new jyv(jhjVar);
                                        jyvVar2.a = new nfq[]{nfqVar};
                                        nznVar2.j(uri2, jyvVar2);
                                        jhj jhjVar2 = jhkVar.d;
                                        if (jhjVar2 == null) {
                                            jhjVar2 = jhj.a;
                                        }
                                        jimVar2.i = jhjVar2;
                                    }
                                    return null;
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            } finally {
                                StrictMode.setThreadPolicy(threadPolicy);
                            }
                        }
                    }, marVar);
                    g.c(new Runnable() { // from class: jij
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                mgb.P(man.this);
                            } catch (Exception unused) {
                            }
                        }
                    }, marVar);
                    return g;
                }
                mar marVar2 = (mar) labVar.a();
                hgz.at(marVar2);
                return marVar2.e(new Callable() { // from class: jil
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, 10000L, TimeUnit.MILLISECONDS);
            }
        });
    }
}
