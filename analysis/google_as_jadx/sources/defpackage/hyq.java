package defpackage;

import android.net.Uri;
import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: hyq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyq implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ hyq(hzv hzvVar, hvs hvsVar, hvj hvjVar, int i) {
        this.d = i;
        this.a = hzvVar;
        this.c = hvsVar;
        this.b = hvjVar;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, man] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v59, types: [java.util.List, java.lang.Object, java.lang.Iterable] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        hvj hvjVar;
        huu huuVar;
        int i = 0;
        switch (this.d) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj2 = this.c;
                    Object obj3 = this.b;
                    Object obj4 = this.a;
                    hvh hvhVar = (hvh) obj3;
                    hvj hvjVar2 = (hvj) obj2;
                    iey.f("%s: Failed to set new state for file %s, filegroup %s", "FileGroupManager", hvhVar.c, hvjVar2.d);
                    hzv.B(((hzv) obj4).b, hvjVar2, hvhVar, 14);
                }
                return mai.a;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj5 = this.b;
                    ((hzv) this.c).b.k(1036);
                    return mgb.H(new IOException("Failed to write updated group: ".concat(String.valueOf(((hvs) obj5).c))));
                }
                return this.a;
            case 2:
                Void r1 = (Void) obj;
                hzv hzvVar = (hzv) this.a;
                if (hzvVar.g.e()) {
                    hvj hvjVar3 = (hvj) this.b;
                    int m = gsc.m(hvjVar3.r);
                    if (m != 0 && m != 1) {
                        Object obj6 = this.c;
                        int i2 = hvjVar3.r;
                        String str = ((hvs) obj6).c;
                        return ((ihm) ((lab) hzvVar.g.b()).a()).b();
                    }
                }
                return mgb.I(true);
            case 3:
                Exception exc = (Exception) obj;
                hvj hvjVar4 = (hvj) ((AtomicReference) this.a).get();
                if (hvjVar4 == null) {
                    hvjVar4 = hvj.a;
                }
                Object obj7 = this.b;
                Object obj8 = this.c;
                boolean z = exc instanceof huu;
                man manVar = mai.a;
                if (z) {
                    huu huuVar2 = (huu) exc;
                    hut hutVar = huuVar2.a;
                    int i3 = iey.a;
                    hzv hzvVar2 = (hzv) obj8;
                    manVar = hzvVar2.q(manVar, new hza(hzvVar2, (hvs) obj7, huuVar2, hvjVar4, 3));
                } else if (exc instanceof huj) {
                    int i4 = iey.a;
                    lgq lgqVar = ((huj) exc).a;
                    int i5 = ((lmc) lgqVar).c;
                    while (i < i5) {
                        Throwable th = (Throwable) lgqVar.get(i);
                        if (!(th instanceof huu)) {
                            iey.d("%s: Expecting DownloadException's in AggregateException", "FileGroupManager");
                            hvjVar = hvjVar4;
                        } else {
                            hzv hzvVar3 = (hzv) obj8;
                            hvjVar = hvjVar4;
                            manVar = hzvVar3.q(manVar, new hza(hzvVar3, (hvs) obj7, (huu) th, hvjVar4, 4));
                        }
                        i++;
                        hvjVar4 = hvjVar;
                    }
                }
                return ((hzv) obj8).q(manVar, new hyt(exc, 6));
            case 4:
                lgy lgyVar = (lgy) obj;
                ?? r2 = this.a;
                Object obj9 = this.c;
                Object obj10 = this.b;
                for (hvh hvhVar2 : r2) {
                    try {
                        Uri uri = (Uri) ((lgy) obj9).get(hvhVar2);
                        hgz.at(uri);
                        Uri uri2 = (Uri) lgyVar.get(hvhVar2);
                        hgz.at(uri2);
                        Uri parse = Uri.parse(uri.toString().substring(0, uri.toString().lastIndexOf("/")));
                        if (!((hzv) obj10).j.o(parse)) {
                            ((hzv) obj10).j.k(parse);
                        }
                        igo.b(((hzv) obj10).a, uri, uri2);
                    } catch (IOException | NullPointerException e) {
                        kob a = huu.a();
                        a.d = hut.UNABLE_TO_CREATE_SYMLINK_STRUCTURE;
                        a.c = "Unable to create symlink";
                        a.b = e;
                        return mgb.H(a.a());
                    }
                }
                return mai.a;
            case Barcode.PRODUCT /* 5 */:
                Void r12 = (Void) obj;
                Object obj11 = this.c;
                mns builder = ((mnz) obj11).toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                Object obj12 = this.b;
                Object obj13 = this.a;
                hvs hvsVar = (hvs) builder.b;
                hvsVar.b |= 8;
                hvsVar.f = true;
                hvs hvsVar2 = (hvs) builder.m();
                hzv hzvVar4 = (hzv) obj13;
                return hzvVar4.q(hzvVar4.c.g(hvsVar2), new hza(hzvVar4, hvsVar2, (hvs) obj11, (hvj) obj12, 11));
            case Barcode.SMS /* 6 */:
                Object obj14 = this.c;
                return ((hzv) this.a).f((hvy) obj, (hvh) this.b, (hvj) obj14);
            case Barcode.TEXT /* 7 */:
                hvh hvhVar3 = (hvh) this.b;
                String str2 = hvhVar3.c;
                hvj hvjVar5 = (hvj) this.c;
                String str3 = hvjVar5.d;
                int i6 = iey.a;
                hzv.B(((hzv) this.a).b, hvjVar5, hvhVar3, ((igc) obj).a);
                return mai.a;
            case 8:
                hvj hvjVar6 = (hvj) obj;
                Object obj15 = this.c;
                Object obj16 = this.a;
                man manVar2 = mai.a;
                if (hvjVar6 != null) {
                    int m2 = gsc.m(hvjVar6.r);
                    if (m2 != 0 && m2 != 1) {
                        hzv hzvVar5 = (hzv) obj16;
                        if (hzvVar5.g.e()) {
                            manVar2 = ((ihm) ((lab) hzvVar5.g.b()).a()).a();
                        }
                    }
                    hzv hzvVar6 = (hzv) obj16;
                    manVar2 = hzvVar6.q(manVar2, new hza(hzvVar6, (hvs) this.b, (hvs) obj15, hvjVar6, 0));
                }
                hzv hzvVar7 = (hzv) obj16;
                return hzvVar7.q(manVar2, new hyq(hzvVar7, (hvs) obj15, hvjVar6, 5));
            case Barcode.WIFI /* 9 */:
                hvj hvjVar7 = (hvj) obj;
                return ((hzv) this.a).c.l((hvs) this.c, (hvj) this.b);
            case Barcode.GEO /* 10 */:
                hvj hvjVar8 = (hvj) obj;
                Object obj17 = this.a;
                if (hvjVar8 != null) {
                    int i7 = hvjVar8.f;
                    mns mnsVar = (mns) obj17;
                    if (!mnsVar.b.isMutable()) {
                        mnsVar.o();
                    }
                    lwo lwoVar = (lwo) mnsVar.b;
                    lwo lwoVar2 = lwo.a;
                    lwoVar.b |= 2;
                    lwoVar.d = i7;
                }
                ((hzv) this.c).b.q(lre.q(((huu) this.b).a.aF), (lwo) ((mns) obj17).m(), lre.s(huuVar.b - 1));
                return mai.a;
            case Barcode.CALENDAR_EVENT /* 11 */:
                Void r13 = (Void) obj;
                hzv hzvVar8 = (hzv) this.a;
                hzw hzwVar = hzvVar8.c;
                hvs hvsVar3 = (hvs) this.c;
                ihe e2 = ihe.d(hzwVar.g(hvsVar3)).e(new hzr(0), hzvVar8.e);
                return e2.f(new hzq(hzvVar8, hvsVar3, (hvj) this.b, 2), hzvVar8.e).f(new hyq(hzvVar8, hvsVar3, (Object) e2, 1), hzvVar8.e);
            case Barcode.DRIVER_LICENSE /* 12 */:
                hvj hvjVar9 = (hvj) obj;
                Object obj18 = this.b;
                if (hvjVar9 != null) {
                    return mgb.I(hzv.a((hvj) obj18, hvjVar9));
                }
                mns builder2 = ((mnz) this.c).toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                Object obj19 = this.a;
                hvs hvsVar4 = (hvs) builder2.b;
                hvsVar4.b |= 8;
                hvsVar4.f = true;
                hzv hzvVar9 = (hzv) obj19;
                return hzvVar9.q(hzvVar9.c.g((hvs) builder2.m()), new hyt(obj18, 3));
            case Barcode.BOARDING_PASS /* 13 */:
                hvt hvtVar = (hvt) obj;
                if (hvtVar == null) {
                    hvtVar = hvt.a;
                }
                if (hvtVar.b) {
                    return mgb.I(null);
                }
                Object obj20 = this.b;
                Object obj21 = this.c;
                Object obj22 = this.a;
                hvs hvsVar5 = (hvs) obj21;
                String str4 = hvsVar5.c;
                String str5 = hvsVar5.d;
                int i8 = iey.a;
                hzv.A(1055, ((hzv) obj22).b, (hvj) obj20);
                throw new hxy();
            case 14:
                Boolean bool = (Boolean) obj;
                mnz mnzVar = (mnz) this.c;
                mns builder3 = mnzVar.toBuilder();
                if (!builder3.b.isMutable()) {
                    builder3.o();
                }
                Object obj23 = this.b;
                Object obj24 = this.a;
                hvs hvsVar6 = (hvs) builder3.b;
                hvsVar6.b |= 8;
                hvsVar6.f = false;
                hzv hzvVar10 = (hzv) obj24;
                return hzvVar10.q(hzvVar10.c.g((hvs) builder3.m()), new hyq(hzvVar10, (mnz) obj23, mnzVar, 12));
            case 15:
                kzi kziVar = (kzi) obj;
                boolean e3 = kziVar.e();
                Object obj25 = this.c;
                if (!e3) {
                    String str6 = ((hvs) obj25).c;
                    int i9 = iey.a;
                    return mgb.I(false);
                }
                Object obj26 = this.b;
                hvj hvjVar10 = (hvj) obj26;
                if (hjl.p(hvjVar10)) {
                    int i10 = ltd.b;
                    ltb c = ltc.a.c();
                    c.i(hvjVar10.t);
                    c.i("|");
                    c.i(((hvs) obj25).e);
                    c.i("|");
                    lsp lspVar = (lsp) c;
                    lspVar.a.putLong(hvjVar10.s);
                    lspVar.d(8);
                    String format = String.format("%s_%s", hvjVar10.d, c.n().toString());
                    mns builder4 = ((mnz) obj26).toBuilder();
                    if (!builder4.b.isMutable()) {
                        builder4.o();
                    }
                    hvj hvjVar11 = (hvj) builder4.b;
                    format.getClass();
                    hvjVar11.b |= 524288;
                    hvjVar11.w = format;
                    obj26 = (hvj) builder4.m();
                }
                mns builder5 = ((mnz) obj25).toBuilder();
                if (!builder5.b.isMutable()) {
                    builder5.o();
                }
                Object obj27 = this.a;
                hvs hvsVar7 = (hvs) builder5.b;
                hvsVar7.b |= 8;
                hvsVar7.f = false;
                hzv hzvVar11 = (hzv) obj27;
                return hzvVar11.q(hzvVar11.q(hzvVar11.c.g((hvs) builder5.m()), new hyt(obj26, 1)), new hyq(hzvVar11, (hvs) obj25, (Object) kziVar, 16));
            case 16:
                hvj hvjVar12 = (hvj) obj;
                hvs hvsVar8 = (hvs) this.b;
                String str7 = hvsVar8.c;
                int i11 = iey.a;
                mns createBuilder = lwo.a.createBuilder();
                String str8 = hvjVar12.d;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar2 = createBuilder.b;
                lwo lwoVar3 = (lwo) mnzVar2;
                str8.getClass();
                lwoVar3.b |= 1;
                lwoVar3.c = str8;
                String str9 = hvjVar12.e;
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar3 = createBuilder.b;
                lwo lwoVar4 = (lwo) mnzVar3;
                str9.getClass();
                lwoVar4.b = 4 | lwoVar4.b;
                lwoVar4.e = str9;
                int i12 = hvjVar12.f;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar4 = createBuilder.b;
                lwo lwoVar5 = (lwo) mnzVar4;
                lwoVar5.b = 2 | lwoVar5.b;
                lwoVar5.d = i12;
                long j = hvjVar12.s;
                if (!mnzVar4.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar5 = createBuilder.b;
                lwo lwoVar6 = (lwo) mnzVar5;
                lwoVar6.b |= 64;
                lwoVar6.i = j;
                String str10 = hvjVar12.t;
                if (!mnzVar5.isMutable()) {
                    createBuilder.o();
                }
                Object obj28 = this.a;
                lwo lwoVar7 = (lwo) createBuilder.b;
                str10.getClass();
                lwoVar7.b |= 128;
                lwoVar7.j = str10;
                lwo lwoVar8 = (lwo) createBuilder.m();
                mns createBuilder2 = lxg.a.createBuilder();
                lxj lxjVar = (lxj) ((kzi) obj28).b();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                Object obj29 = this.c;
                lxg lxgVar = (lxg) createBuilder2.b;
                lxgVar.c = lxjVar.a();
                lxgVar.b |= 1;
                hzv hzvVar12 = (hzv) obj29;
                hzvVar12.b.j(lwoVar8, (lxg) createBuilder2.m());
                return hzvVar12.q(hzvVar12.o(hvjVar12, 0, hvjVar12.o.size()), new hyq(hzvVar12, hvsVar8, hvjVar12, 18));
            case 17:
                Iterator it = ((List) obj).iterator();
                while (true) {
                    ?? r22 = this.a;
                    Object obj30 = this.b;
                    if (it.hasNext()) {
                        Object obj31 = this.c;
                        hvs hvsVar9 = (hvs) it.next();
                        hzv hzvVar13 = (hzv) obj30;
                        r22.add(hzvVar13.q(hzvVar13.c.g(hvsVar9), new hyv(obj31, (mnz) hvsVar9, 11)));
                    } else {
                        return gsc.H(r22).m(new hyx(2), ((hzv) obj30).e);
                    }
                }
            case 18:
                if (((Boolean) obj).booleanValue()) {
                    mnz mnzVar6 = (mnz) this.c;
                    mns builder6 = mnzVar6.toBuilder();
                    if (!builder6.b.isMutable()) {
                        builder6.o();
                    }
                    Object obj32 = this.b;
                    Object obj33 = this.a;
                    hvs hvsVar10 = (hvs) builder6.b;
                    hvsVar10.b = 8 | hvsVar10.b;
                    hvsVar10.f = false;
                    hvs hvsVar11 = (hvs) builder6.m();
                    hzv hzvVar14 = (hzv) obj33;
                    man g = hzvVar14.c.g(hvsVar11);
                    return hzvVar14.q(ihe.d(g).f(new hyq(hzvVar14, hvsVar11, (hvj) obj32, 9), hzvVar14.e).f(new hyt(obj33, 4), hzvVar14.e).f(new hyt(obj32, 5), hzvVar14.e).f(new hyv(obj33, g, 6), hzvVar14.e), new hyq(hzvVar14, (mnz) obj32, mnzVar6, 2));
                }
                throw new IOException("Subscribing to group failed");
            case 19:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj34 = this.c;
                    Object obj35 = this.a;
                    hvs hvsVar12 = (hvs) obj34;
                    iey.f("%s: Failed to remove pending version for group: '%s'; account: '%s'", "FileGroupManager", hvsVar12.c, hvsVar12.e);
                    ((hzv) obj35).b.k(1036);
                    return mgb.H(new IOException("Failed to remove pending group: ".concat(String.valueOf(hvsVar12.c))));
                }
                lgq.m(this.b);
                return mai.a;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Object obj36 = this.c;
                Object obj37 = this.a;
                if (!booleanValue) {
                    hvs hvsVar13 = (hvs) obj36;
                    iey.f("%s: Failed to remove the downloaded version for group: '%s'; account: '%s'", "FileGroupManager", hvsVar13.c, hvsVar13.e);
                    ((hzv) obj37).b.k(1036);
                    return mgb.H(new IOException("Failed to remove downloaded group: ".concat(String.valueOf(hvsVar13.c))));
                }
                hzv hzvVar15 = (hzv) obj37;
                return hzvVar15.q(hzvVar15.c.a((hvj) this.b), new hyv(obj37, (mnz) obj36, 1));
        }
    }

    public /* synthetic */ hyq(hzv hzvVar, hvs hvsVar, Object obj, int i) {
        this.d = i;
        this.c = hzvVar;
        this.b = hvsVar;
        this.a = obj;
    }

    public /* synthetic */ hyq(hzv hzvVar, Object obj, Object obj2, int i) {
        this.d = i;
        this.c = hzvVar;
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ hyq(hzv hzvVar, List list, Object obj, int i) {
        this.d = i;
        this.b = hzvVar;
        this.a = list;
        this.c = obj;
    }

    public /* synthetic */ hyq(hzv hzvVar, mnz mnzVar, mnz mnzVar2, int i) {
        this.d = i;
        this.a = hzvVar;
        this.b = mnzVar;
        this.c = mnzVar2;
    }
}
