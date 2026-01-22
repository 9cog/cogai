package defpackage;

import android.net.Uri;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: hza  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hza implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ hza(hzv hzvVar, hvj hvjVar, hvh hvhVar, hvw hvwVar, int i) {
        this.e = i;
        this.a = hzvVar;
        this.b = hvjVar;
        this.d = hvhVar;
        this.c = hvwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v44, types: [lzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v27, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [lzc, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        hza hzaVar = this;
        int i = 1;
        switch (hzaVar.e) {
            case 0:
                Void r1 = (Void) obj;
                hzv hzvVar = (hzv) hzaVar.a;
                return hzvVar.q(hzvVar.c.i((hvs) hzaVar.b), new hyq(hzvVar, (hvs) hzaVar.c, (hvj) hzaVar.d, 19));
            case 1:
                Void r12 = (Void) obj;
                Object obj2 = hzaVar.c;
                Object obj3 = hzaVar.d;
                Object obj4 = hzaVar.b;
                hzv hzvVar2 = (hzv) hzaVar.a;
                hvj hvjVar = (hvj) obj4;
                hvh hvhVar = (hvh) obj3;
                hvw hvwVar = (hvw) obj2;
                return ihe.d(hzvVar2.l(hvjVar, hvhVar, hvwVar)).f(new hza(hzvVar2, hvjVar, hvhVar, hvwVar, 9), lzj.a);
            case 2:
                int i2 = ((igc) obj).a;
                hzv hzvVar3 = (hzv) hzaVar.a;
                iet ietVar = hzvVar3.b;
                Object obj5 = hzaVar.d;
                hvj hvjVar2 = (hvj) hzaVar.b;
                hvh hvhVar2 = (hvh) obj5;
                hzv.B(ietVar, hvjVar2, hvhVar2, i2);
                String str = hvhVar2.c;
                String str2 = hvjVar2.d;
                int i3 = iey.a;
                return hzvVar3.r(hvjVar2, hvhVar2, (hvw) hzaVar.c, hvjVar2.l);
            case 3:
                Void r13 = (Void) obj;
                hvj hvjVar3 = (hvj) hzaVar.b;
                return ((hzv) hzaVar.a).n((hvs) hzaVar.c, (huu) hzaVar.d, hvjVar3.s, hvjVar3.t);
            case 4:
                Void r14 = (Void) obj;
                hvj hvjVar4 = (hvj) hzaVar.b;
                return ((hzv) hzaVar.a).n((hvs) hzaVar.c, (huu) hzaVar.d, hvjVar4.s, hvjVar4.t);
            case Barcode.PRODUCT /* 5 */:
                Object obj6 = hzaVar.d;
                final hvj hvjVar5 = (hvj) obj;
                if (obj6 == null && (obj6 = hvjVar5.m) == null) {
                    obj6 = hvl.a;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = hvjVar5.o.iterator();
                while (true) {
                    Object obj7 = hzaVar.b;
                    Object obj8 = hzaVar.c;
                    if (it.hasNext()) {
                        final hvh hvhVar3 = (hvh) it.next();
                        if (!hjl.q(hvhVar3)) {
                            int C = a.C(hvjVar5.j);
                            if (C == 0) {
                                C = i;
                            }
                            final hvw c = hgz.c(hvhVar3, C);
                            final hzv hzvVar4 = (hzv) obj8;
                            man l = hzvVar4.l(hvjVar5, hvhVar3, c);
                            final hvs hvsVar = (hvs) obj7;
                            final hvl hvlVar = (hvl) obj6;
                            arrayList.add(hzvVar4.q(ihe.d(l).f(new hyq(hzvVar4, (mnz) hvhVar3, (mnz) hvjVar5, 6), hzvVar4.e).f(new hyy(hzvVar4, hvhVar3, hvjVar5, l, c, 2), hzvVar4.e).b(igc.class, new hyq(hzvVar4, (mnz) hvhVar3, (mnz) hvjVar5, 7), hzvVar4.e), new lzc() { // from class: hys
                                @Override // defpackage.lzc
                                public final man a(Object obj9) {
                                    man I;
                                    hvj hvjVar6;
                                    hzv hzvVar5;
                                    ihe b;
                                    Void r15 = (Void) obj9;
                                    hzv hzvVar6 = hzv.this;
                                    hvj hvjVar7 = hvjVar5;
                                    final hvh hvhVar4 = hvhVar3;
                                    final hvs hvsVar2 = hvsVar;
                                    final hvl hvlVar2 = hvlVar;
                                    try {
                                        final icb icbVar = hzvVar6.d;
                                        final int i4 = hvjVar7.p;
                                        final moo mooVar = hvjVar7.q;
                                        mmm mmmVar = hvjVar7.i;
                                        if (mmmVar == null) {
                                            mmmVar = mmm.a;
                                        }
                                        final mmm mmmVar2 = mmmVar;
                                        String str3 = hvhVar4.d;
                                        int i5 = iey.a;
                                        boolean startsWith = hvhVar4.d.startsWith("inlinefile");
                                        final hvw hvwVar2 = c;
                                        if (startsWith) {
                                            kob a = huu.a();
                                            a.d = hut.INVALID_INLINE_FILE_URL_SCHEME;
                                            a.c = "downloading a file with an inlinefile scheme is not supported, use importFiles instead.";
                                            hzvVar5 = hzvVar6;
                                            b = mgb.H(a.a());
                                            hvjVar6 = hvjVar7;
                                        } else {
                                            final man f = icbVar.f(hvwVar2);
                                            int C2 = a.C(hvwVar2.f);
                                            if (C2 == 0) {
                                                C2 = 1;
                                            }
                                            if (hgz.g(icbVar.a).d >= ian.USE_CHECKSUM_ONLY.d && icbVar.d.e() && ((hxn) icbVar.d.b()).b() != 1) {
                                                I = icbVar.h(hvhVar4.l, 0, C2);
                                                final man manVar = I;
                                                final man m = gsc.I(f, manVar).m(new Callable() { // from class: ibo
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        String str4 = ((hvy) mgb.P(man.this)).c;
                                                        hvk hvkVar = (hvk) mgb.P(manVar);
                                                        if (hvkVar != null) {
                                                            return hie.i(str4, hvkVar.e);
                                                        }
                                                        hvh hvhVar5 = hvhVar4;
                                                        if ((hvhVar5.b & 32) != 0) {
                                                            return hie.i(str4, hvhVar5.i);
                                                        }
                                                        return str4;
                                                    }
                                                }, lzj.a);
                                                final man D = knj.D(m, new ibp(icbVar, hvwVar2, hvhVar4, 0), icbVar.j);
                                                final man D2 = knj.D(icbVar.h.g(hvsVar2), new ibz(1), icbVar.j);
                                                hvjVar6 = hvjVar7;
                                                hzvVar5 = hzvVar6;
                                                b = ihe.d(gsc.I(f, manVar, m, D, D2).n(new lzb() { // from class: ibq
                                                    @Override // defpackage.lzb
                                                    public final man a() {
                                                        return mai.a;
                                                    }
                                                }, lzj.a)).f(new lzc() { // from class: ibr
                                                    @Override // defpackage.lzc
                                                    public final man a(Object obj10) {
                                                        Void r16 = (Void) obj10;
                                                        hvy hvyVar = (hvy) mgb.P(f);
                                                        final hvk hvkVar = (hvk) mgb.P(manVar);
                                                        final String str4 = (String) mgb.P(m);
                                                        final Uri uri = (Uri) mgb.P(D);
                                                        final hvj hvjVar8 = (hvj) mgb.P(D2);
                                                        int i6 = hvyVar.d;
                                                        final hvh hvhVar5 = hvhVar4;
                                                        String str5 = hvhVar5.d;
                                                        int i7 = iey.a;
                                                        int i8 = hvyVar.d;
                                                        hvr b2 = hvr.b(i8);
                                                        if (b2 == null) {
                                                            b2 = hvr.NONE;
                                                        }
                                                        final hvs hvsVar3 = hvsVar2;
                                                        final icb icbVar2 = icb.this;
                                                        if (b2 == hvr.DOWNLOAD_COMPLETE) {
                                                            if (icbVar2.e.e()) {
                                                                ((igx) icbVar2.e.b()).h(hvsVar3.c, hvhVar5.e);
                                                            }
                                                            return mai.a;
                                                        }
                                                        hvr b3 = hvr.b(i8);
                                                        if (b3 == null) {
                                                            b3 = hvr.NONE;
                                                        }
                                                        final mmm mmmVar3 = mmmVar2;
                                                        final List list = mooVar;
                                                        final int i9 = i4;
                                                        final hvl hvlVar3 = hvlVar2;
                                                        final hvw hvwVar3 = hvwVar2;
                                                        if (b3 == hvr.DOWNLOAD_IN_PROGRESS) {
                                                            ieq ieqVar = icbVar2.c;
                                                            String str6 = hvwVar3.e;
                                                            return knj.D(ieqVar.b(uri), new lzc() { // from class: ica
                                                                @Override // defpackage.lzc
                                                                public final man a(Object obj11) {
                                                                    kzi kziVar = (kzi) obj11;
                                                                    boolean e = kziVar.e();
                                                                    icb icbVar3 = icb.this;
                                                                    hvs hvsVar4 = hvsVar3;
                                                                    if (e) {
                                                                        icbVar3.g(hvsVar4, uri);
                                                                        return (man) kziVar.b();
                                                                    }
                                                                    mmm mmmVar4 = mmmVar3;
                                                                    List list2 = list;
                                                                    int i10 = i9;
                                                                    hvl hvlVar4 = hvlVar3;
                                                                    hvk hvkVar2 = hvkVar;
                                                                    hvh hvhVar6 = hvhVar5;
                                                                    hvj hvjVar9 = hvjVar8;
                                                                    return icbVar3.c(hvwVar3, str4, hvjVar9.f, hvjVar9.s, hvjVar9.t, hvsVar4, hvhVar6, hvkVar2, hvlVar4, i10, list2, mmmVar4);
                                                                }
                                                            }, icbVar2.j);
                                                        }
                                                        return icbVar2.c(hvwVar3, str4, hvjVar8.f, hvjVar8.s, hvjVar8.t, hvsVar3, hvhVar5, hvkVar, hvlVar3, i9, list, mmmVar3);
                                                    }
                                                }, icbVar.j).b(icc.class, new ibt(hvwVar2, 1), icbVar.j);
                                            }
                                            I = mgb.I(null);
                                            final man manVar2 = I;
                                            final man m2 = gsc.I(f, manVar2).m(new Callable() { // from class: ibo
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    String str4 = ((hvy) mgb.P(man.this)).c;
                                                    hvk hvkVar = (hvk) mgb.P(manVar2);
                                                    if (hvkVar != null) {
                                                        return hie.i(str4, hvkVar.e);
                                                    }
                                                    hvh hvhVar5 = hvhVar4;
                                                    if ((hvhVar5.b & 32) != 0) {
                                                        return hie.i(str4, hvhVar5.i);
                                                    }
                                                    return str4;
                                                }
                                            }, lzj.a);
                                            final man D3 = knj.D(m2, new ibp(icbVar, hvwVar2, hvhVar4, 0), icbVar.j);
                                            final man D22 = knj.D(icbVar.h.g(hvsVar2), new ibz(1), icbVar.j);
                                            hvjVar6 = hvjVar7;
                                            hzvVar5 = hzvVar6;
                                            b = ihe.d(gsc.I(f, manVar2, m2, D3, D22).n(new lzb() { // from class: ibq
                                                @Override // defpackage.lzb
                                                public final man a() {
                                                    return mai.a;
                                                }
                                            }, lzj.a)).f(new lzc() { // from class: ibr
                                                @Override // defpackage.lzc
                                                public final man a(Object obj10) {
                                                    Void r16 = (Void) obj10;
                                                    hvy hvyVar = (hvy) mgb.P(f);
                                                    final hvk hvkVar = (hvk) mgb.P(manVar2);
                                                    final String str4 = (String) mgb.P(m2);
                                                    final Uri uri = (Uri) mgb.P(D3);
                                                    final hvj hvjVar8 = (hvj) mgb.P(D22);
                                                    int i6 = hvyVar.d;
                                                    final hvh hvhVar5 = hvhVar4;
                                                    String str5 = hvhVar5.d;
                                                    int i7 = iey.a;
                                                    int i8 = hvyVar.d;
                                                    hvr b2 = hvr.b(i8);
                                                    if (b2 == null) {
                                                        b2 = hvr.NONE;
                                                    }
                                                    final hvs hvsVar3 = hvsVar2;
                                                    final icb icbVar2 = icb.this;
                                                    if (b2 == hvr.DOWNLOAD_COMPLETE) {
                                                        if (icbVar2.e.e()) {
                                                            ((igx) icbVar2.e.b()).h(hvsVar3.c, hvhVar5.e);
                                                        }
                                                        return mai.a;
                                                    }
                                                    hvr b3 = hvr.b(i8);
                                                    if (b3 == null) {
                                                        b3 = hvr.NONE;
                                                    }
                                                    final mmm mmmVar3 = mmmVar2;
                                                    final List list = mooVar;
                                                    final int i9 = i4;
                                                    final hvl hvlVar3 = hvlVar2;
                                                    final hvw hvwVar3 = hvwVar2;
                                                    if (b3 == hvr.DOWNLOAD_IN_PROGRESS) {
                                                        ieq ieqVar = icbVar2.c;
                                                        String str6 = hvwVar3.e;
                                                        return knj.D(ieqVar.b(uri), new lzc() { // from class: ica
                                                            @Override // defpackage.lzc
                                                            public final man a(Object obj11) {
                                                                kzi kziVar = (kzi) obj11;
                                                                boolean e = kziVar.e();
                                                                icb icbVar3 = icb.this;
                                                                hvs hvsVar4 = hvsVar3;
                                                                if (e) {
                                                                    icbVar3.g(hvsVar4, uri);
                                                                    return (man) kziVar.b();
                                                                }
                                                                mmm mmmVar4 = mmmVar3;
                                                                List list2 = list;
                                                                int i10 = i9;
                                                                hvl hvlVar4 = hvlVar3;
                                                                hvk hvkVar2 = hvkVar;
                                                                hvh hvhVar6 = hvhVar5;
                                                                hvj hvjVar9 = hvjVar8;
                                                                return icbVar3.c(hvwVar3, str4, hvjVar9.f, hvjVar9.s, hvjVar9.t, hvsVar4, hvhVar6, hvkVar2, hvlVar4, i10, list2, mmmVar4);
                                                            }
                                                        }, icbVar2.j);
                                                    }
                                                    return icbVar2.c(hvwVar3, str4, hvjVar8.f, hvjVar8.s, hvjVar8.t, hvsVar3, hvhVar5, hvkVar, hvlVar3, i9, list, mmmVar3);
                                                }
                                            }, icbVar.j).b(icc.class, new ibt(hvwVar2, 1), icbVar.j);
                                        }
                                        return hzvVar5.q(b, new hza(hzvVar5, hvjVar6, hvhVar4, hvwVar2, 1));
                                    } catch (RuntimeException e) {
                                        kob a2 = huu.a();
                                        a2.d = hut.UNKNOWN_ERROR;
                                        a2.b = e;
                                        return mgb.H(a2.a());
                                    }
                                }
                            }));
                            i = 1;
                            hzaVar = this;
                            it = it;
                        } else {
                            hzaVar = this;
                        }
                    } else {
                        hzv hzvVar5 = (hzv) obj8;
                        return gsc.H(arrayList).n(new hyz(hzvVar5, (hvs) obj7, hzaVar.a, arrayList, 1), hzvVar5.e);
                    }
                }
                break;
            case Barcode.SMS /* 6 */:
                huk hukVar = (huk) obj;
                if (hukVar == huk.SUCCESS) {
                    return mai.a;
                }
                Object obj9 = hzaVar.b;
                Object obj10 = hzaVar.d;
                Object obj11 = hzaVar.a;
                Object obj12 = hzaVar.c;
                ((ggp) obj11).s((hvj) obj10);
                man I = mgb.I(true);
                if (hukVar != huk.FAILURE_KEEP_PENDING) {
                    I = ((hzv) obj12).c.i((hvs) obj9);
                }
                return ((hzv) obj12).q(I, new hyv(obj12, (mnz) obj9, 10));
            case Barcode.TEXT /* 7 */:
                iey.e("%s: Shared file not found, newFileKey = %s", "FileGroupManager", hzaVar.c);
                hzv.B(((hzv) hzaVar.a).b, (hvj) hzaVar.b, (hvh) hzaVar.d, 26);
                return mgb.H((icc) obj);
            case 8:
                hzu hzuVar = (hzu) obj;
                Object obj13 = hzaVar.b;
                if (hzuVar != hzu.DOWNLOADED) {
                    hzv.w(hzaVar.a, (hvs) obj13);
                }
                Object obj14 = hzaVar.c;
                mns createBuilder = lwo.a.createBuilder();
                hvs hvsVar2 = (hvs) obj13;
                String str3 = hvsVar2.c;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar = createBuilder.b;
                lwo lwoVar = (lwo) mnzVar;
                str3.getClass();
                lwoVar.b = 1 | lwoVar.b;
                lwoVar.c = str3;
                String str4 = hvsVar2.d;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                Object obj15 = hzaVar.d;
                mnz mnzVar2 = createBuilder.b;
                lwo lwoVar2 = (lwo) mnzVar2;
                str4.getClass();
                lwoVar2.b |= 4;
                lwoVar2.e = str4;
                hvj hvjVar6 = (hvj) obj15;
                int i4 = hvjVar6.f;
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar3 = createBuilder.b;
                lwo lwoVar3 = (lwo) mnzVar3;
                lwoVar3.b |= 2;
                lwoVar3.d = i4;
                long j = hvjVar6.s;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar4 = createBuilder.b;
                lwo lwoVar4 = (lwo) mnzVar4;
                lwoVar4.b |= 64;
                lwoVar4.i = j;
                String str5 = hvjVar6.t;
                if (!mnzVar4.isMutable()) {
                    createBuilder.o();
                }
                iet ietVar2 = ((hzv) obj14).b;
                lwo lwoVar5 = (lwo) createBuilder.b;
                str5.getClass();
                lwoVar5.b |= 128;
                lwoVar5.j = str5;
                ietVar2.q(3, (lwo) createBuilder.m(), 2);
                return mgb.I(obj15);
            case Barcode.WIFI /* 9 */:
                hvy hvyVar = (hvy) obj;
                hvr b = hvr.b(hvyVar.d);
                if (b == null) {
                    b = hvr.NONE;
                }
                if (b != hvr.DOWNLOAD_COMPLETE) {
                    return mai.a;
                }
                Object obj16 = hzaVar.c;
                Object obj17 = hzaVar.d;
                Object obj18 = hzaVar.b;
                hzv hzvVar6 = (hzv) hzaVar.a;
                hvj hvjVar7 = (hvj) obj18;
                hvh hvhVar4 = (hvh) obj17;
                hvw hvwVar2 = (hvw) obj16;
                return ihe.d(hzvVar6.f(hvyVar, hvhVar4, hvjVar7)).f(new hyy(hzvVar6, hvhVar4, hvjVar7, hvyVar, hvwVar2, 0), hzvVar6.e).b(igc.class, new hza(hzvVar6, hvjVar7, hvhVar4, hvwVar2, 2), hzvVar6.e);
            case Barcode.GEO /* 10 */:
                icn icnVar = (icn) obj;
                hvj hvjVar8 = icnVar.a;
                if (hvjVar8 == null) {
                    hvjVar8 = icnVar.b;
                }
                hvj hvjVar9 = hvjVar8;
                ?? r5 = hzaVar.a;
                Object obj19 = hzaVar.d;
                if (hvjVar9 != null) {
                    ?? r2 = hzaVar.c;
                    hzv hzvVar7 = (hzv) hzaVar.b;
                    hvs hvsVar3 = (hvs) obj19;
                    return hzvVar7.q(hzvVar7.C(hvsVar3, hvjVar9, r2, new ggp(hzvVar7.b, (byte[]) null)), new hza(hzvVar7, (Object) r5, hvjVar9, hvsVar3, 8));
                }
                hzv.w(r5, (hvs) obj19);
                return mgb.H(new AssertionError("impossible error"));
            default:
                hvj hvjVar10 = (hvj) obj;
                Object obj20 = hzaVar.a;
                man manVar = mai.a;
                if (hvjVar10 != null) {
                    hzv hzvVar8 = (hzv) obj20;
                    manVar = hzvVar8.q(hzvVar8.c.i((hvs) hzaVar.b), new hyq(hzvVar8, (hvs) hzaVar.c, hvjVar10, 20));
                }
                return ((hzv) obj20).q(manVar, new hyv(obj20, (mnz) hzaVar.d, 13));
        }
    }

    public /* synthetic */ hza(hzv hzvVar, hvl hvlVar, hvs hvsVar, lzc lzcVar, int i) {
        this.e = i;
        this.c = hzvVar;
        this.d = hvlVar;
        this.b = hvsVar;
        this.a = lzcVar;
    }

    public /* synthetic */ hza(hzv hzvVar, hvs hvsVar, huu huuVar, hvj hvjVar, int i) {
        this.e = i;
        this.a = hzvVar;
        this.c = hvsVar;
        this.d = huuVar;
        this.b = hvjVar;
    }

    public /* synthetic */ hza(hzv hzvVar, hvs hvsVar, hvs hvsVar2, hvj hvjVar, int i) {
        this.e = i;
        this.a = hzvVar;
        this.b = hvsVar;
        this.c = hvsVar2;
        this.d = hvjVar;
    }

    public /* synthetic */ hza(hzv hzvVar, hvs hvsVar, lzc lzcVar, List list, int i) {
        this.e = i;
        this.b = hzvVar;
        this.d = hvsVar;
        this.c = lzcVar;
        this.a = list;
    }

    public /* synthetic */ hza(hzv hzvVar, hvw hvwVar, hvj hvjVar, hvh hvhVar, int i) {
        this.e = i;
        this.a = hzvVar;
        this.c = hvwVar;
        this.b = hvjVar;
        this.d = hvhVar;
    }

    public /* synthetic */ hza(hzv hzvVar, Object obj, hvj hvjVar, hvs hvsVar, int i) {
        this.e = i;
        this.c = hzvVar;
        this.a = obj;
        this.d = hvjVar;
        this.b = hvsVar;
    }
}
