package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: hyt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyt implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ hyt(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r9v48, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        long j;
        kzi a;
        man e;
        int m;
        switch (this.b) {
            case 0:
                icc iccVar = (icc) obj;
                iey.e("%s: Encountered SharedFileMissingException for group: %s", "FileGroupManager", ((hvj) this.a).d);
                return mgb.I(hvr.NONE);
            case 1:
                hvj hvjVar = (hvj) obj;
                Object obj2 = this.a;
                if (hvjVar != null && hzv.s((hvj) obj2, hvjVar)) {
                    hvi hviVar = hvjVar.c;
                    if (hviVar == null) {
                        hviVar = hvi.a;
                    }
                    j = hviVar.d;
                } else {
                    j = hfc.j();
                }
                hvi hviVar2 = ((hvj) obj2).c;
                if (hviVar2 == null) {
                    hviVar2 = hvi.a;
                }
                mns builder = hviVar2.toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                hvi hviVar3 = (hvi) builder.b;
                hviVar3.b = 2 | hviVar3.b;
                hviVar3.d = j;
                hvi hviVar4 = (hvi) builder.m();
                mns builder2 = ((mnz) obj2).toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                hvj hvjVar2 = (hvj) builder2.b;
                hviVar4.getClass();
                hvjVar2.c = hviVar4;
                hvjVar2.b |= 1;
                return mgb.I((hvj) builder2.m());
            case 2:
                if (!((Boolean) obj).booleanValue()) {
                    ((hzv) this.a).b.k(1036);
                }
                return mai.a;
            case 3:
                hvj hvjVar3 = (hvj) obj;
                if (hvjVar3 == null) {
                    a = kzi.h(lxj.GROUP_NOT_FOUND);
                } else {
                    a = hzv.a((hvj) this.a, hvjVar3);
                }
                return mgb.I(a);
            case 4:
                if (!((Boolean) obj).booleanValue()) {
                    ((hzv) this.a).b.k(1036);
                    return mgb.H(new IOException("Failed to commit new group metadata to disk."));
                }
                return mai.a;
            case Barcode.PRODUCT /* 5 */:
                Void r10 = (Void) obj;
                String str = ((hvj) this.a).d;
                return mai.a;
            case Barcode.SMS /* 6 */:
                Void r102 = (Void) obj;
                throw ((Throwable) this.a);
            case Barcode.TEXT /* 7 */:
                kzi kziVar = (kzi) obj;
                if (!kziVar.e()) {
                    return mai.a;
                }
                Object obj3 = this.a;
                hzv hzvVar = (hzv) obj3;
                return hzvVar.q(hzvVar.c.a((hvj) kziVar.b()), new hyt(obj3, 12));
            case 8:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) obj).iterator();
                while (true) {
                    Object obj4 = this.a;
                    if (it.hasNext()) {
                        hvs hvsVar = (hvs) it.next();
                        hzv hzvVar2 = (hzv) obj4;
                        if (!hzvVar2.t(hvsVar.d)) {
                            arrayList.add(hzvVar2.q(hzvVar2.c.g(hvsVar), new hyv(obj4, (mnz) hvsVar, 5)));
                        }
                    } else {
                        return gsc.H(arrayList).m(new hyx(0), ((hzv) obj4).e);
                    }
                }
            case Barcode.WIFI /* 9 */:
                return ((hzv) this.a).p(mai.a, new hzh((hzu) obj, 1));
            case Barcode.GEO /* 10 */:
                return ((hzv) this.a).d.b.f(lhz.G(((lgy) obj).values()));
            case Barcode.CALENDAR_EVENT /* 11 */:
                lgy lgyVar = (lgy) obj;
                HashMap hashMap = new HashMap();
                lnq it2 = ((lgy) mgb.P(this.a)).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (lgyVar.containsKey(entry.getValue())) {
                        hvh hvhVar = (hvh) entry.getKey();
                        hvr b = hvr.b(((hvy) lgyVar.get(entry.getValue())).d);
                        if (b == null) {
                            b = hvr.NONE;
                        }
                        hashMap.put(hvhVar, b);
                    }
                }
                return mgb.I(lgy.h(hashMap));
            case Barcode.DRIVER_LICENSE /* 12 */:
                if (!((Boolean) obj).booleanValue()) {
                    ((hzv) this.a).b.k(1036);
                }
                return mai.a;
            case Barcode.BOARDING_PASS /* 13 */:
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = ((List) obj).iterator();
                while (true) {
                    Object obj5 = this.a;
                    if (it3.hasNext()) {
                        hvs hvsVar2 = (hvs) it3.next();
                        if (!hvsVar2.f) {
                            hzv hzvVar3 = (hzv) obj5;
                            arrayList2.add(hzvVar3.q(hzvVar3.c.g(hvsVar2), new hyt(obj5, 15)));
                        }
                    } else {
                        return gsc.H(arrayList2).m(new hyx(5), ((hzv) obj5).e);
                    }
                }
            case 14:
                icm icmVar = (icm) obj;
                hvs hvsVar3 = icmVar.a;
                hvj hvjVar4 = icmVar.b;
                boolean z = hvsVar3.f;
                Object obj6 = this.a;
                if (z && hjl.p(hvjVar4)) {
                    hzv hzvVar4 = (hzv) obj6;
                    hzvVar4.h.p();
                    if (!hjl.p(hvjVar4)) {
                        e = mgb.I(true);
                    } else {
                        e = ihe.d(hzvVar4.k(hvjVar4)).e(new hzj(obj6, hvjVar4, 1), hzvVar4.e);
                    }
                    return hzvVar4.q(e, new hyv(obj6, (mnz) hvjVar4, 14));
                }
                ((hzv) obj6).b.o(hzv.v(hvjVar4), 2);
                return mai.a;
            case 15:
                hvj hvjVar5 = (hvj) obj;
                if (hvjVar5 != null && (m = gsc.m(hvjVar5.r)) != 0 && m != 1) {
                    return ((ihm) ((lab) ((hzv) this.a).g.b()).a()).b();
                }
                return mgb.I(true);
            default:
                icm icmVar2 = (icm) obj;
                hvj hvjVar6 = icmVar2.b;
                for (hvh hvhVar2 : hvjVar6.o) {
                    int C = a.C(hvjVar6.j);
                    if (C == 0) {
                        C = 1;
                    }
                    Object obj7 = this.a;
                    hvw c = hgz.c(hvhVar2, C);
                    hzv hzvVar5 = (hzv) obj7;
                    icb icbVar = hzvVar5.d;
                    knj.z(ihe.d(icbVar.f(c)).f(new ibp(icbVar, c, hvhVar2, 1), icbVar.j), icc.class, new hzq(hzvVar5, hvjVar6, icmVar2, 1), hzvVar5.e);
                }
                return mai.a;
        }
    }
}
