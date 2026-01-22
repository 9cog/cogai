package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: hwj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hwj implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hwj(hxj hxjVar, Object obj, int i) {
        this.c = i;
        this.a = hxjVar;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v30, types: [java.lang.Object, man] */
    /* JADX WARN: Type inference failed for: r12v35, types: [java.lang.Object, man] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        kzi kziVar;
        mmm mmmVar;
        boolean z;
        switch (this.c) {
            case 0:
                Void r13 = (Void) obj;
                return ((hxj) this.a).b.b((String) this.b, kyi.a);
            case 1:
                hyd hydVar = (hyd) obj;
                int b = hydVar.b() - 1;
                if (b != 1) {
                    if (b != 2) {
                        Object obj2 = this.a;
                        mns createBuilder = hvs.a.createBuilder();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        final huw huwVar = (huw) obj2;
                        final String str = huwVar.a;
                        Object obj3 = this.b;
                        hvs hvsVar = (hvs) createBuilder.b;
                        str.getClass();
                        hvsVar.b = 1 | hvsVar.b;
                        hvsVar.c = str;
                        final hxj hxjVar = (hxj) obj3;
                        String packageName = hxjVar.a.getPackageName();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        hvs hvsVar2 = (hvs) createBuilder.b;
                        packageName.getClass();
                        hvsVar2.b |= 2;
                        hvsVar2.d = packageName;
                        hvs hvsVar3 = (hvs) createBuilder.m();
                        if (huwVar.h.e()) {
                            ((igx) hxjVar.f.b()).g(str, (hux) huwVar.h.b());
                        }
                        try {
                            if (((huw) obj2).g.e()) {
                                kziVar = kzi.h(hjl.b((huq) ((huw) obj2).g.b()));
                            } else {
                                kziVar = kyi.a;
                            }
                            hxw a = hxw.a(huwVar.a);
                            mao maoVar = new mao(new hwr(0));
                            ihe e = ihe.d(maoVar).f(new hws(hxjVar, hvsVar3, kziVar, 2), hxjVar.e).f(new hwj(obj3, obj2, 7), hxjVar.e).e(new hwp(4), hxjVar.e);
                            final ihe f = ihe.d(hxjVar.j.f(a.a, e)).f(new hwj(maoVar, e, 9), hxjVar.e);
                            ihe f2 = f.f(new hwj(hxjVar, (Object) a, 10), hxjVar.e).f(new lzc() { // from class: hwd
                                @Override // defpackage.lzc
                                public final man a(Object obj4) {
                                    Void r4 = (Void) obj4;
                                    hug hugVar = (hug) mgb.P(f);
                                    huw huwVar2 = huwVar;
                                    if (huwVar2.h.e()) {
                                        try {
                                            ((hux) huwVar2.h.b()).a(hugVar);
                                        } catch (Exception e2) {
                                            iey.j(e2, "%s: Listener onComplete failed for group %s", "MobileDataDownload", hugVar.c);
                                        }
                                        hxj hxjVar2 = hxj.this;
                                        ((igx) hxjVar2.f.b()).i(str);
                                    }
                                    return mgb.I(hugVar);
                                }
                            }, hxjVar.e);
                            knj.E(f2, new hwz(hxjVar, huwVar, str, a), hxjVar.e);
                            return f2;
                        } catch (mor e2) {
                            return mgb.H(e2);
                        }
                    }
                    return mgb.I(hydVar.a());
                }
                return hydVar.c();
            case 2:
                Throwable th = (Exception) obj;
                if (th instanceof ExecutionException) {
                    ExecutionException executionException = (ExecutionException) th;
                    if (executionException.getCause() != null) {
                        th = executionException.getCause();
                    }
                }
                Object obj4 = this.b;
                Object obj5 = this.a;
                hgz.at(th);
                hxj hxjVar2 = (hxj) obj5;
                return ihe.d(hxjVar2.b.b((String) obj4, kzi.h(th))).f(new hwg(th, 2), hxjVar2.e);
            case 3:
                lgq lgqVar = (lgq) obj;
                int i = lgq.d;
                man I = mgb.I(new lgl());
                int size = lgqVar.size();
                int i2 = 0;
                while (true) {
                    Object obj6 = this.b;
                    if (i2 < size) {
                        hxj hxjVar3 = (hxj) obj6;
                        I = knj.D(I, new hws(hxjVar3, (icm) lgqVar.get(i2), (hvd) this.a, 1), hxjVar3.e);
                        i2++;
                    } else {
                        return knj.C(I, new hwp(0), ((hxj) obj6).e);
                    }
                }
            case 4:
                hxj hxjVar4 = (hxj) this.b;
                return knj.C(hxjVar4.d.d((hvs) this.a, true), new hwq((hvj) obj, 2), hxjVar4.e);
            case Barcode.PRODUCT /* 5 */:
                hvj hvjVar = (hvj) obj;
                kzi p = hxj.p(hvjVar);
                hxj hxjVar5 = (hxj) this.b;
                nzn nznVar = hxjVar5.k;
                return hxj.r(hvjVar, p, null, 2, false, ((huw) this.a).j, hxjVar5.d, hxjVar5.e, nznVar);
            case Barcode.SMS /* 6 */:
                Void r132 = (Void) obj;
                ((mao) this.b).run();
                return this.a;
            case Barcode.TEXT /* 7 */:
                hvj hvjVar2 = (hvj) obj;
                kzi p2 = hxj.p(hvjVar2);
                hxj hxjVar6 = (hxj) this.b;
                nzn nznVar2 = hxjVar6.k;
                return hxj.r(hvjVar2, p2, null, 2, false, ((huw) this.a).j, hxjVar6.d, hxjVar6.e, nznVar2);
            case 8:
                lgy lgyVar = (lgy) obj;
                for (hvh hvhVar : this.b) {
                    String str2 = hvhVar.c;
                    long j = hvhVar.e;
                    long j2 = hvhVar.j;
                    if ((hvhVar.b & 8192) != 0) {
                        mmmVar = hvhVar.q;
                        if (mmmVar == null) {
                            mmmVar = mmm.a;
                        }
                    } else {
                        mmmVar = null;
                    }
                    mmm mmmVar2 = mmmVar;
                    if (lgyVar.containsKey(hvhVar) && lgyVar.get(hvhVar) == hvr.DOWNLOAD_COMPLETE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((mns) this.a).R(hxj.k(str2, j, j2, null, mmmVar2, z));
                }
                return mai.a;
            case Barcode.WIFI /* 9 */:
                Void r133 = (Void) obj;
                ((mao) this.b).run();
                return this.a;
            default:
                hug hugVar = (hug) obj;
                return ((hxj) this.a).j.i(((hxw) this.b).a);
        }
    }

    public /* synthetic */ hwj(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj;
        this.a = obj2;
    }
}
