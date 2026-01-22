package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: hyv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyv implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ hyv(Object obj, Object obj2, int i) {
        this.c = i;
        this.b = obj;
        this.a = obj2;
    }

    /* JADX WARN: Type inference failed for: r8v56, types: [lzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        switch (this.c) {
            case 0:
                hvj hvjVar = (hvj) obj;
                mns builder = ((mnz) this.b).toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                Object obj2 = this.a;
                hvs hvsVar = (hvs) builder.b;
                hvsVar.b |= 8;
                hvsVar.f = false;
                return ((hzv) obj2).c.l((hvs) builder.m(), hvjVar);
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj3 = this.b;
                    Object obj4 = this.a;
                    hvs hvsVar2 = (hvs) obj3;
                    iey.f("%s: Failed to add to stale for group: '%s'; account: '%s'", "FileGroupManager", hvsVar2.c, hvsVar2.e);
                    ((hzv) obj4).b.k(1036);
                    return mgb.H(new IOException("Failed to add downloaded group to stale: ".concat(String.valueOf(hvsVar2.c))));
                }
                return mai.a;
            case 2:
                lhz lhzVar = (lhz) obj;
                ArrayList arrayList = new ArrayList();
                hvj hvjVar2 = (hvj) this.b;
                Iterator it = hvjVar2.o.iterator();
                while (true) {
                    Object obj5 = this.a;
                    int i = 1;
                    if (it.hasNext()) {
                        hvh hvhVar = (hvh) it.next();
                        if (!hjl.q(hvhVar)) {
                            int C = a.C(hvjVar2.j);
                            if (C != 0) {
                                i = C;
                            }
                            hvw c = hgz.c(hvhVar, i);
                            if (!lhzVar.contains(c)) {
                                arrayList.add(((hzv) obj5).d.a(c));
                            }
                        }
                    } else {
                        return gsc.H(arrayList).m(new hyx(1), ((hzv) obj5).e);
                    }
                }
            case 3:
                hvj hvjVar3 = (hvj) this.b;
                iey.j((huu) obj, "%s: Unable to correct isolated structure, returning null instead of group %s", "FileGroupManager", hvjVar3.d);
                ((hzv) this.a).b.o(hzv.v(hvjVar3), 5);
                return mai.a;
            case 4:
                Void r9 = (Void) obj;
                ((hzv) this.a).b.o(hzv.v((hvj) this.b), 4);
                return mai.a;
            case Barcode.PRODUCT /* 5 */:
                if (((hvj) obj) == null) {
                    return mai.a;
                }
                Object obj6 = this.b;
                Object obj7 = this.a;
                hvs hvsVar3 = (hvs) obj6;
                String str = hvsVar3.c;
                String str2 = hvsVar3.d;
                int i2 = iey.a;
                hzv hzvVar = (hzv) obj7;
                hzvVar.b.k(1049);
                return hzvVar.q(hzvVar.c.i(hvsVar3), new hyt(obj7, 2));
            case Barcode.SMS /* 6 */:
                Void r92 = (Void) obj;
                hvj hvjVar4 = (hvj) mgb.P(this.a);
                if (hvjVar4 != null) {
                    Object obj8 = this.b;
                    lwo v = hzv.v(hvjVar4);
                    hvi hviVar = hvjVar4.c;
                    if (hviVar == null) {
                        hviVar = hvi.a;
                    }
                    ((hzv) obj8).b.i(v, hviVar.g);
                    lgq.m(hvjVar4);
                    return mai.a;
                }
                return mai.a;
            case Barcode.TEXT /* 7 */:
                hvj hvjVar5 = (hvj) obj;
                if (hvjVar5 == null) {
                    Object obj9 = this.b;
                    kob a = huu.a();
                    a.d = hut.GROUP_NOT_FOUND_ERROR;
                    a.c = "Nothing to download for file group: ".concat(String.valueOf(((hvs) obj9).c));
                    return mgb.H(a.a());
                }
                ((AtomicReference) this.a).set(hvjVar5);
                return mgb.I(hvjVar5);
            case 8:
                Void r93 = (Void) obj;
                hvj hvjVar6 = (hvj) this.b;
                if (hjl.p(hvjVar6)) {
                    return ((hzv) this.a).d(hvjVar6);
                }
                return mai.a;
            case Barcode.WIFI /* 9 */:
                hzv hzvVar2 = (hzv) this.a;
                return hzvVar2.p(hzvVar2.c.i((hvs) this.b), new hzj(hzvVar2, (kzi) obj, 0));
            case Barcode.GEO /* 10 */:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj10 = this.b;
                    Object obj11 = this.a;
                    hvs hvsVar4 = (hvs) obj10;
                    iey.f("%s: Failed to remove pending version for group: '%s'; account: '%s'", "FileGroupManager", hvsVar4.c, hvsVar4.e);
                    ((hzv) obj11).b.k(1036);
                    return mgb.H(new IOException("Failed to remove pending group: ".concat(String.valueOf(hvsVar4.c))));
                }
                kob a2 = huu.a();
                hut hutVar = hut.CUSTOM_FILEGROUP_VALIDATION_FAILED;
                a2.d = hutVar;
                a2.c = hutVar.name();
                return mgb.H(a2.a());
            case Barcode.CALENDAR_EVENT /* 11 */:
                hvj hvjVar7 = (hvj) obj;
                if (hvjVar7 != null) {
                    return this.a.a(new icm((hvs) this.b, hvjVar7));
                }
                return mai.a;
            case Barcode.DRIVER_LICENSE /* 12 */:
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((List) obj).iterator();
                while (true) {
                    Object obj12 = this.b;
                    if (it2.hasNext()) {
                        hvs hvsVar5 = (hvs) it2.next();
                        if (!hvsVar5.f) {
                            hzv hzvVar3 = (hzv) obj12;
                            arrayList2.add(hzvVar3.q(hzvVar3.g(hvsVar5, false), new hzq(hzvVar3, hvsVar5, this.a, 0)));
                        }
                    } else {
                        return gsc.H(arrayList2).m(new hyx(4), ((hzv) obj12).e);
                    }
                }
            case Barcode.BOARDING_PASS /* 13 */:
                Void r94 = (Void) obj;
                Object obj13 = this.b;
                if (obj13 != null) {
                    Object obj14 = this.a;
                    hzv hzvVar4 = (hzv) obj14;
                    return hzvVar4.q(hzvVar4.p(hzvVar4.c.c(), new hzh(new lhx(), 2)), new hyv(obj14, (mnz) obj13, 2));
                }
                return mai.a;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Object obj15 = this.b;
                Object obj16 = this.a;
                if (!booleanValue) {
                    mnz mnzVar = (mnz) obj15;
                    return ihe.d(((hzv) obj16).d((hvj) obj15)).b(huu.class, new hyv(obj16, mnzVar, 3), lzj.a).f(new hyv(obj16, mnzVar, 4), lzj.a);
                }
                ((hzv) obj16).b.o(hzv.v((hvj) obj15), 3);
                return mai.a;
        }
    }

    public /* synthetic */ hyv(Object obj, mnz mnzVar, int i) {
        this.c = i;
        this.a = obj;
        this.b = mnzVar;
    }
}
