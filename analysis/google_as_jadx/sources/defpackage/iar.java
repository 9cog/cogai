package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.android.libraries.barhopper.Barcode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: iar  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class iar implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ iar(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r13v31, types: [iet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v34, types: [iet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [iet, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, huz] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.Object, iez] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        switch (this.b) {
            case 0:
                Void r13 = (Void) obj;
                Object obj2 = this.a;
                iba ibaVar = (iba) obj2;
                return knj.D(ibaVar.g.a(), new iar(obj2, 1), ibaVar.j);
            case 1:
                Void r132 = (Void) obj;
                return ((iba) this.a).e.b();
            case 2:
                Void r133 = (Void) obj;
                return ((iba) this.a).e.b();
            case 3:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj3 = this.a;
                    iey.h("%s Clearing MDD since FileManager failed or needs migration.", "MDDManager");
                    return ((iba) obj3).a();
                }
                return mai.a;
            case 4:
                if (!((Boolean) obj).booleanValue()) {
                    Object obj4 = this.a;
                    iey.h("%s Clearing MDD since FilesMetadata failed or needs migration.", "MDDManager");
                    return ((iba) obj4).a();
                }
                return mai.a;
            case Barcode.PRODUCT /* 5 */:
                ArrayList arrayList = new ArrayList();
                for (icm icmVar : (List) obj) {
                    Object obj5 = this.a;
                    hvs hvsVar = icmVar.a;
                    iba ibaVar2 = (iba) obj5;
                    arrayList.add(ihe.d(mai.a).f(new iar(icmVar, 12), ibaVar2.j).f(new iau(ibaVar2, icmVar, 2), ibaVar2.j));
                }
                return gsc.H(arrayList).m(new iaw(2), lzj.a);
            case Barcode.SMS /* 6 */:
                Void r134 = (Void) obj;
                iba ibaVar3 = (iba) this.a;
                SharedPreferences r = gsc.r(ibaVar3.b, "gms_icing_mdd_manager_metadata", ibaVar3.i);
                if (!r.getBoolean("mdd_migrated_to_offroad", false)) {
                    int i = iey.a;
                    return knj.C(ibaVar3.a(), new iap(r, 1), ibaVar3.j);
                }
                return mai.a;
            case Barcode.TEXT /* 7 */:
                Void r135 = (Void) obj;
                Object obj6 = this.a;
                iba ibaVar4 = (iba) obj6;
                icb icbVar = ibaVar4.f;
                SharedPreferences r2 = gsc.r(icbVar.a, "gms_icing_mdd_shared_file_manager_metadata", icbVar.i);
                if (r2.contains("migrated_to_new_file_key")) {
                    if (r2.getBoolean("migrated_to_new_file_key", false)) {
                        hgz.f(icbVar.a);
                    }
                    r2.edit().remove("migrated_to_new_file_key").commit();
                }
                return knj.D(mgb.I(true), new iar(obj6, 3), ibaVar4.j);
            case 8:
                Void r136 = (Void) obj;
                Object obj7 = this.a;
                iba ibaVar5 = (iba) obj7;
                return knj.D(ibaVar5.g.d(), new iar(obj7, 4), ibaVar5.j);
            case Barcode.WIFI /* 9 */:
                Void r137 = (Void) obj;
                return ((iba) this.a).e.f();
            case Barcode.GEO /* 10 */:
                Void r138 = (Void) obj;
                iba ibaVar6 = (iba) this.a;
                ibaVar6.l.m();
                return ihe.d(ibaVar6.m.b()).a(IOException.class, new iaq(3), lzj.a).e(new iaq(4), lzj.a);
            case Barcode.CALENDAR_EVENT /* 11 */:
                Integer num = (Integer) obj;
                ArrayList arrayList2 = new ArrayList();
                int i2 = iey.a;
                Object obj8 = this.a;
                iba ibaVar7 = (iba) obj8;
                arrayList2.add(knj.D(ibaVar7.e(), new iar(obj8, 14), ibaVar7.j));
                ibaVar7.l.v();
                hzv hzvVar = ibaVar7.d;
                arrayList2.add(hzvVar.m(new hyt(hzvVar, 16)));
                ibaVar7.l.y();
                hzv hzvVar2 = ibaVar7.d;
                arrayList2.add(hzvVar2.q(hzvVar2.c.d(), new hyt(hzvVar2, 8)));
                ibaVar7.l.x();
                ibaVar7.l.p();
                hzv hzvVar3 = ibaVar7.d;
                arrayList2.add(hzvVar3.m(new hyt(hzvVar3, 14)));
                ibaVar7.l.A();
                hym hymVar = ibaVar7.h;
                arrayList2.add(knj.D(knj.D(hymVar.b.e(), new hye(hymVar, 4), hymVar.g), new hye(hymVar, 2), hymVar.g));
                ibaVar7.c.k(1053);
                final int intValue = num.intValue();
                final izc izcVar = ibaVar7.n;
                arrayList2.add(izcVar.d.a(new lzb() { // from class: iew
                    /* JADX WARN: Type inference failed for: r1v0, types: [hzw, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
                    @Override // defpackage.lzb
                    public final man a() {
                        final izc izcVar2 = izc.this;
                        final int i3 = intValue;
                        return knj.D(izcVar2.c.c(), new lzc() { // from class: ieu
                            /* JADX WARN: Type inference failed for: r5v4, types: [java.util.concurrent.Executor, java.lang.Object] */
                            /* JADX WARN: Type inference failed for: r6v21, types: [java.util.concurrent.Executor, java.lang.Object] */
                            @Override // defpackage.lzc
                            public final man a(Object obj9) {
                                man C;
                                hvi hviVar;
                                ArrayList arrayList3 = new ArrayList();
                                for (icm icmVar2 : (List) obj9) {
                                    hvs hvsVar2 = icmVar2.a;
                                    hvj hvjVar = icmVar2.b;
                                    mns createBuilder = lwo.a.createBuilder();
                                    String str = hvsVar2.c;
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    mnz mnzVar = createBuilder.b;
                                    lwo lwoVar = (lwo) mnzVar;
                                    str.getClass();
                                    lwoVar.b |= 1;
                                    lwoVar.c = str;
                                    String str2 = hvsVar2.d;
                                    if (!mnzVar.isMutable()) {
                                        createBuilder.o();
                                    }
                                    mnz mnzVar2 = createBuilder.b;
                                    lwo lwoVar2 = (lwo) mnzVar2;
                                    str2.getClass();
                                    lwoVar2.b |= 4;
                                    lwoVar2.e = str2;
                                    int i4 = hvjVar.f;
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder.o();
                                    }
                                    lwo lwoVar3 = (lwo) createBuilder.b;
                                    lwoVar3.b |= 2;
                                    lwoVar3.d = i4;
                                    int size = hvjVar.o.size();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    lwo lwoVar4 = (lwo) createBuilder.b;
                                    lwoVar4.b |= 8;
                                    lwoVar4.f = size;
                                    int i5 = 0;
                                    for (hvh hvhVar : hvjVar.o) {
                                        if (hjl.o(hvhVar)) {
                                            i5++;
                                        }
                                    }
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    lwo lwoVar5 = (lwo) createBuilder.b;
                                    lwoVar5.b |= 16;
                                    lwoVar5.g = i5;
                                    boolean z = !hvsVar2.e.isEmpty();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    mnz mnzVar3 = createBuilder.b;
                                    lwo lwoVar6 = (lwo) mnzVar3;
                                    lwoVar6.b |= 32;
                                    lwoVar6.h = z;
                                    long j = hvjVar.s;
                                    if (!mnzVar3.isMutable()) {
                                        createBuilder.o();
                                    }
                                    mnz mnzVar4 = createBuilder.b;
                                    lwo lwoVar7 = (lwo) mnzVar4;
                                    lwoVar7.b |= 64;
                                    lwoVar7.i = j;
                                    String str3 = hvjVar.t;
                                    if (!mnzVar4.isMutable()) {
                                        createBuilder.o();
                                    }
                                    lwo lwoVar8 = (lwo) createBuilder.b;
                                    str3.getClass();
                                    lwoVar8.b |= 128;
                                    lwoVar8.j = str3;
                                    final lwo lwoVar9 = (lwo) createBuilder.m();
                                    final mns createBuilder2 = lww.a.createBuilder();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    int i6 = i3;
                                    lww lwwVar = (lww) createBuilder2.b;
                                    lwwVar.b |= 8;
                                    lwwVar.f = i6;
                                    hvi hviVar2 = hvjVar.c;
                                    if (hviVar2 == null) {
                                        hviVar2 = hvi.a;
                                    }
                                    if ((hviVar2.b & 2) != 0) {
                                        hvi hviVar3 = hvjVar.c;
                                        if (hviVar3 == null) {
                                            hviVar3 = hvi.a;
                                        }
                                        long j2 = hviVar3.d / 1000;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        lww lwwVar2 = (lww) createBuilder2.b;
                                        lwwVar2.b |= 2;
                                        lwwVar2.d = j2;
                                    } else {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        lww lwwVar3 = (lww) createBuilder2.b;
                                        lwwVar3.b |= 2;
                                        lwwVar3.d = -1L;
                                    }
                                    izc izcVar3 = izc.this;
                                    if (hvsVar2.f) {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        lww lwwVar4 = (lww) createBuilder2.b;
                                        lwwVar4.c = a.H(3);
                                        lwwVar4.b |= 1;
                                        hvi hviVar4 = hvjVar.c;
                                        if (hviVar4 == null) {
                                            hviVar = hvi.a;
                                        } else {
                                            hviVar = hviVar4;
                                        }
                                        if ((hviVar.b & 4) != 0) {
                                            if (hviVar4 == null) {
                                                hviVar4 = hvi.a;
                                            }
                                            long j3 = hviVar4.e / 1000;
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            lww lwwVar5 = (lww) createBuilder2.b;
                                            lwwVar5.b |= 4;
                                            lwwVar5.e = j3;
                                        } else {
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            lww lwwVar6 = (lww) createBuilder2.b;
                                            lwwVar6.b |= 4;
                                            lwwVar6.e = -1L;
                                        }
                                        C = mgb.I((lww) createBuilder2.m());
                                    } else {
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        lww lwwVar7 = (lww) createBuilder2.b;
                                        lwwVar7.b |= 4;
                                        lwwVar7.e = -1L;
                                        C = knj.C(((hzv) izcVar3.b).h(hvjVar), new kza() { // from class: iev
                                            @Override // defpackage.kza
                                            public final Object a(Object obj10) {
                                                if (r2 != 0) {
                                                    return new ies((lww) obj10, (lwo) createBuilder2);
                                                }
                                                hzu hzuVar = (hzu) obj10;
                                                Object obj11 = createBuilder2;
                                                if (hzuVar != hzu.DOWNLOADED && hzuVar != hzu.PENDING) {
                                                    mns mnsVar = (mns) obj11;
                                                    if (!mnsVar.b.isMutable()) {
                                                        mnsVar.o();
                                                    }
                                                    lww lwwVar8 = (lww) mnsVar.b;
                                                    lww lwwVar9 = lww.a;
                                                    lwwVar8.c = a.H(5);
                                                    lwwVar8.b |= 1;
                                                } else {
                                                    mns mnsVar2 = (mns) obj11;
                                                    if (!mnsVar2.b.isMutable()) {
                                                        mnsVar2.o();
                                                    }
                                                    lww lwwVar10 = (lww) mnsVar2.b;
                                                    lww lwwVar11 = lww.a;
                                                    lwwVar10.c = a.H(4);
                                                    lwwVar10.b |= 1;
                                                }
                                                return (lww) ((mns) obj11).m();
                                            }
                                        }, izcVar3.a);
                                    }
                                    arrayList3.add(knj.C(C, new kza() { // from class: iev
                                        @Override // defpackage.kza
                                        public final Object a(Object obj10) {
                                            if (r2 != 0) {
                                                return new ies((lww) obj10, (lwo) lwoVar9);
                                            }
                                            hzu hzuVar = (hzu) obj10;
                                            Object obj11 = lwoVar9;
                                            if (hzuVar != hzu.DOWNLOADED && hzuVar != hzu.PENDING) {
                                                mns mnsVar = (mns) obj11;
                                                if (!mnsVar.b.isMutable()) {
                                                    mnsVar.o();
                                                }
                                                lww lwwVar8 = (lww) mnsVar.b;
                                                lww lwwVar9 = lww.a;
                                                lwwVar8.c = a.H(5);
                                                lwwVar8.b |= 1;
                                            } else {
                                                mns mnsVar2 = (mns) obj11;
                                                if (!mnsVar2.b.isMutable()) {
                                                    mnsVar2.o();
                                                }
                                                lww lwwVar10 = (lww) mnsVar2.b;
                                                lww lwwVar11 = lww.a;
                                                lwwVar10.c = a.H(4);
                                                lwwVar10.b |= 1;
                                            }
                                            return (lww) ((mns) obj11).m();
                                        }
                                    }, izcVar3.a));
                                }
                                return mgb.E(arrayList3);
                            }
                        }, izcVar2.a);
                    }
                }));
                final int intValue2 = num.intValue();
                final jzm jzmVar = ibaVar7.o;
                arrayList2.add(jzmVar.a.d(new lzb() { // from class: ifr
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [hzw, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
                    @Override // defpackage.lzb
                    public final man a() {
                        final jzm jzmVar2 = jzm.this;
                        ihe d = ihe.d(jzmVar2.g.c());
                        final int i3 = intValue2;
                        return d.f(new lzc() { // from class: ifx
                            /* JADX WARN: Type inference failed for: r1v0, types: [hzw, java.lang.Object] */
                            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.concurrent.Executor, java.lang.Object] */
                            @Override // defpackage.lzc
                            public final man a(Object obj9) {
                                final jzm jzmVar3 = jzm.this;
                                final List list = (List) obj9;
                                final int i4 = i3;
                                return knj.D(jzmVar3.g.e(), new lzc() { // from class: ifs
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r10v20, types: [java.util.concurrent.Executor, java.lang.Object] */
                                    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.concurrent.Executor, java.lang.Object] */
                                    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.concurrent.Executor, java.lang.Object] */
                                    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.concurrent.Executor, java.lang.Object] */
                                    @Override // defpackage.lzc
                                    public final man a(Object obj10) {
                                        HashMap hashMap;
                                        Set set;
                                        List<hvj> list2 = (List) obj10;
                                        ArrayList arrayList3 = new ArrayList();
                                        for (icm icmVar2 : list) {
                                            arrayList3.add(icmVar2);
                                        }
                                        for (hvj hvjVar : list2) {
                                            mns createBuilder = hvs.a.createBuilder();
                                            String str = hvjVar.d;
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            hvs hvsVar2 = (hvs) createBuilder.b;
                                            str.getClass();
                                            hvsVar2.b = 1 | hvsVar2.b;
                                            hvsVar2.c = str;
                                            if (hvjVar.e.isEmpty()) {
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                hvs hvsVar3 = (hvs) createBuilder.b;
                                                hvsVar3.b |= 2;
                                                hvsVar3.d = "com.google.android.gms";
                                            } else {
                                                String str2 = hvjVar.e;
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                hvs hvsVar4 = (hvs) createBuilder.b;
                                                str2.getClass();
                                                hvsVar4.b |= 2;
                                                hvsVar4.d = str2;
                                            }
                                            arrayList3.add(new icm((hvs) createBuilder.m(), hvjVar));
                                        }
                                        final HashMap hashMap2 = new HashMap();
                                        HashMap hashMap3 = new HashMap();
                                        HashMap hashMap4 = new HashMap();
                                        final HashMap hashMap5 = new HashMap();
                                        HashSet hashSet = new HashSet();
                                        final AtomicLong atomicLong = new AtomicLong(0L);
                                        ArrayList arrayList4 = new ArrayList();
                                        int size = arrayList3.size();
                                        int i5 = 0;
                                        while (true) {
                                            final jzm jzmVar4 = jzm.this;
                                            if (i5 < size) {
                                                icm icmVar3 = (icm) arrayList3.get(i5);
                                                final Set c = jzm.c(hashMap3, jzm.b(icmVar3.a));
                                                String b = jzm.b(icmVar3.a);
                                                ify ifyVar = (ify) hashMap2.get(b);
                                                if (ifyVar == null) {
                                                    hashMap2.put(b, new ify());
                                                    ifyVar = (ify) hashMap2.get(b);
                                                }
                                                hvs hvsVar5 = icmVar3.a;
                                                if (hvsVar5.f) {
                                                    set = jzm.c(hashMap4, jzm.b(hvsVar5));
                                                    hashMap = hashMap3;
                                                    hashMap5.put(jzm.b(icmVar3.a), icmVar3.b);
                                                } else {
                                                    hashMap = hashMap3;
                                                    set = null;
                                                }
                                                int size2 = icmVar3.b.o.size();
                                                for (hvh hvhVar : icmVar3.b.o) {
                                                    final boolean o = hjl.o(hvhVar);
                                                    ArrayList arrayList5 = arrayList3;
                                                    int C = a.C(icmVar3.b.j);
                                                    if (C == 0) {
                                                        C = 1;
                                                    }
                                                    final hvw c2 = hgz.c(hvhVar, C);
                                                    HashMap hashMap6 = hashMap4;
                                                    final ify ifyVar2 = ifyVar;
                                                    final icm icmVar4 = icmVar3;
                                                    ihe e = ihe.d(((icb) jzmVar4.d).d(c2)).b(icc.class, new lzc() { // from class: ifv
                                                        @Override // defpackage.lzc
                                                        public final man a(Object obj11) {
                                                            icc iccVar = (icc) obj11;
                                                            return mgb.I(null);
                                                        }
                                                    }, jzmVar4.c).e(new kza() { // from class: ifw
                                                        @Override // defpackage.kza
                                                        public final Object a(Object obj11) {
                                                            jzm jzmVar5 = jzm.this;
                                                            Uri uri = (Uri) obj11;
                                                            if (uri != null) {
                                                                try {
                                                                    return Long.valueOf(((nzn) jzmVar5.b).h(uri));
                                                                } catch (IOException e2) {
                                                                    iey.g(e2, "%s: Failed to call mobstore fileSize on uri %s!", "StorageLogger", uri);
                                                                }
                                                            }
                                                            return 0L;
                                                        }
                                                    }, jzmVar4.c);
                                                    final HashSet hashSet2 = hashSet;
                                                    jzm jzmVar5 = jzmVar4;
                                                    final Set set2 = set;
                                                    arrayList4.add(knj.C(e, new kza() { // from class: ift
                                                        @Override // defpackage.kza
                                                        public final Object a(Object obj11) {
                                                            Long l = (Long) obj11;
                                                            Set set3 = hashSet2;
                                                            hvw hvwVar = c2;
                                                            if (!set3.contains(hvwVar)) {
                                                                atomicLong.getAndAdd(l.longValue());
                                                                set3.add(hvwVar);
                                                            }
                                                            ify ifyVar3 = ifyVar2;
                                                            boolean z = o;
                                                            Set set4 = c;
                                                            if (!set4.contains(hvwVar)) {
                                                                if (z) {
                                                                    ifyVar3.b += l.longValue();
                                                                }
                                                                ifyVar3.a += l.longValue();
                                                                set4.add(hvwVar);
                                                            }
                                                            if (icmVar4.a.f) {
                                                                Set set5 = set2;
                                                                hgz.at(set5);
                                                                if (!set5.contains(hvwVar)) {
                                                                    if (z) {
                                                                        ifyVar3.d += l.longValue();
                                                                        ifyVar3.f++;
                                                                    }
                                                                    ifyVar3.c += l.longValue();
                                                                    set5.add(hvwVar);
                                                                    return null;
                                                                }
                                                                return null;
                                                            }
                                                            return null;
                                                        }
                                                    }, jzmVar5.c));
                                                    jzmVar4 = jzmVar5;
                                                    arrayList3 = arrayList5;
                                                    hashMap4 = hashMap6;
                                                    ifyVar = ifyVar2;
                                                    icmVar3 = icmVar4;
                                                    hashSet = hashSet;
                                                    i5 = i5;
                                                    size = size;
                                                }
                                                ifyVar.e = size2;
                                                i5++;
                                                hashMap3 = hashMap;
                                            } else {
                                                final int i6 = i4;
                                                return gsc.H(arrayList4).m(new Callable() { // from class: ifu
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        mns createBuilder2 = lxe.a.createBuilder();
                                                        Map map = hashMap2;
                                                        jzm jzmVar6 = jzm.this;
                                                        for (String str3 : map.keySet()) {
                                                            ify ifyVar3 = (ify) map.get(str3);
                                                            List c3 = mjx.f("|").c(str3);
                                                            mns createBuilder3 = lwo.a.createBuilder();
                                                            String str4 = (String) c3.get(0);
                                                            if (!createBuilder3.b.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            lwo lwoVar = (lwo) createBuilder3.b;
                                                            str4.getClass();
                                                            lwoVar.b |= 1;
                                                            lwoVar.c = str4;
                                                            String str5 = (String) c3.get(1);
                                                            if (!createBuilder3.b.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            mnz mnzVar = createBuilder3.b;
                                                            lwo lwoVar2 = (lwo) mnzVar;
                                                            str5.getClass();
                                                            lwoVar2.b |= 4;
                                                            lwoVar2.e = str5;
                                                            int i7 = ifyVar3.e;
                                                            if (!mnzVar.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            mnz mnzVar2 = createBuilder3.b;
                                                            lwo lwoVar3 = (lwo) mnzVar2;
                                                            lwoVar3.b |= 8;
                                                            lwoVar3.f = i7;
                                                            int i8 = ifyVar3.f;
                                                            if (!mnzVar2.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            Map map2 = hashMap5;
                                                            lwo lwoVar4 = (lwo) createBuilder3.b;
                                                            lwoVar4.b |= 16;
                                                            lwoVar4.g = i8;
                                                            hvj hvjVar2 = (hvj) map2.get(str3);
                                                            if (hvjVar2 == null) {
                                                                if (!createBuilder3.b.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                lwo lwoVar5 = (lwo) createBuilder3.b;
                                                                lwoVar5.b |= 2;
                                                                lwoVar5.d = -1;
                                                            } else {
                                                                int i9 = hvjVar2.f;
                                                                if (!createBuilder3.b.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                mnz mnzVar3 = createBuilder3.b;
                                                                lwo lwoVar6 = (lwo) mnzVar3;
                                                                lwoVar6.b |= 2;
                                                                lwoVar6.d = i9;
                                                                long j = hvjVar2.s;
                                                                if (!mnzVar3.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                mnz mnzVar4 = createBuilder3.b;
                                                                lwo lwoVar7 = (lwo) mnzVar4;
                                                                lwoVar7.b |= 64;
                                                                lwoVar7.i = j;
                                                                String str6 = hvjVar2.t;
                                                                if (!mnzVar4.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                lwo lwoVar8 = (lwo) createBuilder3.b;
                                                                str6.getClass();
                                                                lwoVar8.b |= 128;
                                                                lwoVar8.j = str6;
                                                            }
                                                            lwo lwoVar9 = (lwo) createBuilder3.m();
                                                            if (!createBuilder2.b.isMutable()) {
                                                                createBuilder2.o();
                                                            }
                                                            lxe lxeVar = (lxe) createBuilder2.b;
                                                            lwoVar9.getClass();
                                                            moo mooVar = lxeVar.c;
                                                            if (!mooVar.c()) {
                                                                lxeVar.c = mnz.mutableCopy(mooVar);
                                                            }
                                                            lxeVar.c.add(lwoVar9);
                                                            long j2 = ifyVar3.a;
                                                            if (!createBuilder2.b.isMutable()) {
                                                                createBuilder2.o();
                                                            }
                                                            lxe lxeVar2 = (lxe) createBuilder2.b;
                                                            moi moiVar = lxeVar2.d;
                                                            if (!moiVar.c()) {
                                                                lxeVar2.d = mnz.mutableCopy(moiVar);
                                                            }
                                                            lxeVar2.d.f(j2);
                                                            long j3 = ifyVar3.b;
                                                            if (!createBuilder2.b.isMutable()) {
                                                                createBuilder2.o();
                                                            }
                                                            lxe lxeVar3 = (lxe) createBuilder2.b;
                                                            moi moiVar2 = lxeVar3.e;
                                                            if (!moiVar2.c()) {
                                                                lxeVar3.e = mnz.mutableCopy(moiVar2);
                                                            }
                                                            lxeVar3.e.f(j3);
                                                            long j4 = ifyVar3.c;
                                                            if (!createBuilder2.b.isMutable()) {
                                                                createBuilder2.o();
                                                            }
                                                            lxe lxeVar4 = (lxe) createBuilder2.b;
                                                            moi moiVar3 = lxeVar4.f;
                                                            if (!moiVar3.c()) {
                                                                lxeVar4.f = mnz.mutableCopy(moiVar3);
                                                            }
                                                            lxeVar4.f.f(j4);
                                                            long j5 = ifyVar3.d;
                                                            if (!createBuilder2.b.isMutable()) {
                                                                createBuilder2.o();
                                                            }
                                                            lxe lxeVar5 = (lxe) createBuilder2.b;
                                                            moi moiVar4 = lxeVar5.g;
                                                            if (!moiVar4.c()) {
                                                                lxeVar5.g = mnz.mutableCopy(moiVar4);
                                                            }
                                                            lxeVar5.g.f(j5);
                                                        }
                                                        long j6 = atomicLong.get();
                                                        if (!createBuilder2.b.isMutable()) {
                                                            createBuilder2.o();
                                                        }
                                                        lxe lxeVar6 = (lxe) createBuilder2.b;
                                                        lxeVar6.b = 1 | lxeVar6.b;
                                                        lxeVar6.h = j6;
                                                        long j7 = 0;
                                                        try {
                                                            Uri c4 = hie.c((Context) jzmVar6.f, (kzi) jzmVar6.e);
                                                            if (((nzn) jzmVar6.b).o(c4)) {
                                                                j7 = ((Long) ((nzn) jzmVar6.b).j(c4, new jyt())).longValue();
                                                            }
                                                        } catch (IOException e2) {
                                                            iey.g(e2, "%s: Failed to call Mobstore to compute MDD Directory bytes used!", "StorageLogger");
                                                        }
                                                        if (!createBuilder2.b.isMutable()) {
                                                            createBuilder2.o();
                                                        }
                                                        mnz mnzVar5 = createBuilder2.b;
                                                        lxe lxeVar7 = (lxe) mnzVar5;
                                                        lxeVar7.b |= 2;
                                                        lxeVar7.i = j7;
                                                        if (!mnzVar5.isMutable()) {
                                                            createBuilder2.o();
                                                        }
                                                        int i10 = i6;
                                                        lxe lxeVar8 = (lxe) createBuilder2.b;
                                                        lxeVar8.b |= 4;
                                                        lxeVar8.j = i10;
                                                        return (lxe) createBuilder2.m();
                                                    }
                                                }, jzmVar4.c);
                                            }
                                        }
                                    }
                                }, jzmVar3.c);
                            }
                        }, jzmVar2.c);
                    }
                }));
                nzn nznVar = ibaVar7.p;
                nznVar.b.w();
                final man a = nznVar.c.a();
                arrayList2.add(nznVar.a.c(new lzb() { // from class: ifi
                    @Override // defpackage.lzb
                    public final man a() {
                        return knj.C(man.this, new kza() { // from class: ifj
                            @Override // defpackage.kza
                            public final Object a(Object obj9) {
                                mns createBuilder = lxa.a.createBuilder();
                                long j = 0;
                                long j2 = 0;
                                for (hvn hvnVar : (List) obj9) {
                                    mns createBuilder2 = lwz.a.createBuilder();
                                    mns createBuilder3 = lwo.a.createBuilder();
                                    hvs hvsVar2 = hvnVar.c;
                                    if (hvsVar2 == null) {
                                        hvsVar2 = hvs.a;
                                    }
                                    String str = hvsVar2.d;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar = createBuilder3.b;
                                    lwo lwoVar = (lwo) mnzVar;
                                    str.getClass();
                                    lwoVar.b |= 4;
                                    lwoVar.e = str;
                                    hvs hvsVar3 = hvnVar.c;
                                    if (hvsVar3 == null) {
                                        hvsVar3 = hvs.a;
                                    }
                                    String str2 = hvsVar3.c;
                                    if (!mnzVar.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar2 = createBuilder3.b;
                                    lwo lwoVar2 = (lwo) mnzVar2;
                                    str2.getClass();
                                    lwoVar2.b |= 1;
                                    lwoVar2.c = str2;
                                    int i3 = hvnVar.f;
                                    if (!mnzVar2.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar3 = createBuilder3.b;
                                    lwo lwoVar3 = (lwo) mnzVar3;
                                    lwoVar3.b |= 2;
                                    lwoVar3.d = i3;
                                    long j3 = hvnVar.d;
                                    if (!mnzVar3.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar4 = createBuilder3.b;
                                    lwo lwoVar4 = (lwo) mnzVar4;
                                    lwoVar4.b |= 64;
                                    lwoVar4.i = j3;
                                    String str3 = hvnVar.e;
                                    if (!mnzVar4.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    lwo lwoVar5 = (lwo) createBuilder3.b;
                                    str3.getClass();
                                    lwoVar5.b |= 128;
                                    lwoVar5.j = str3;
                                    lwo lwoVar6 = (lwo) createBuilder3.m();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnz mnzVar5 = createBuilder2.b;
                                    lwz lwzVar = (lwz) mnzVar5;
                                    lwoVar6.getClass();
                                    lwzVar.c = lwoVar6;
                                    lwzVar.b |= 1;
                                    long j4 = hvnVar.h;
                                    if (!mnzVar5.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mnz mnzVar6 = createBuilder2.b;
                                    lwz lwzVar2 = (lwz) mnzVar6;
                                    lwzVar2.b |= 2;
                                    lwzVar2.d = j4;
                                    long j5 = hvnVar.g;
                                    if (!mnzVar6.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    lwz lwzVar3 = (lwz) createBuilder2.b;
                                    lwzVar3.b |= 4;
                                    lwzVar3.e = j5;
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    lxa lxaVar = (lxa) createBuilder.b;
                                    lwz lwzVar4 = (lwz) createBuilder2.m();
                                    lwzVar4.getClass();
                                    moo mooVar = lxaVar.c;
                                    if (!mooVar.c()) {
                                        lxaVar.c = mnz.mutableCopy(mooVar);
                                    }
                                    lxaVar.c.add(lwzVar4);
                                    j += hvnVar.h;
                                    j2 += hvnVar.g;
                                }
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar7 = createBuilder.b;
                                lxa lxaVar2 = (lxa) mnzVar7;
                                lxaVar2.b |= 1;
                                lxaVar2.d = j;
                                if (!mnzVar7.isMutable()) {
                                    createBuilder.o();
                                }
                                lxa lxaVar3 = (lxa) createBuilder.b;
                                lxaVar3.b |= 2;
                                lxaVar3.e = j2;
                                return (lxa) createBuilder.m();
                            }
                        }, lzj.a);
                    }
                }));
                if (ibaVar7.k.e()) {
                    hzv hzvVar4 = ibaVar7.d;
                    arrayList2.add(hzvVar4.q(hzvVar4.c.d(), new hyt(hzvVar4, 13)));
                }
                gsc.r(ibaVar7.b, "gms_icing_mdd_manager_metadata", ibaVar7.i).edit().remove("gms_icing_mdd_manager_ph_config_version").remove("gms_icing_mdd_manager_ph_config_version_timestamp").commit();
                ibaVar7.l.i();
                arrayList2.add(new ggp(mgb.T(ihe.d(ibaVar7.e.c()).e(new iaq(5), ibaVar7.j).f(new iar(obj8, 5), ibaVar7.j), ihe.d(ibaVar7.e.e()).e(new iap(obj8, 2), ibaVar7.j).f(new lzc() { // from class: iav
                    @Override // defpackage.lzc
                    public final man a(Object obj9) {
                        boolean z = iba.a;
                        return gsc.H((List) obj9).m(new iaw(3), lzj.a);
                    }
                }, ibaVar7.j)), (byte[]) null).m(new iaw(0), lzj.a));
                return gsc.H(arrayList2).m(new iaw(1), ibaVar7.j);
            case Barcode.DRIVER_LICENSE /* 12 */:
                Void r139 = (Void) obj;
                return iba.f(((icm) this.a).b);
            case Barcode.BOARDING_PASS /* 13 */:
                Void r1310 = (Void) obj;
                return ((iba) this.a).e.c();
            case 14:
                Void r1311 = (Void) obj;
                Object obj9 = this.a;
                iba ibaVar8 = (iba) obj9;
                SharedPreferences r3 = gsc.r(ibaVar8.b, "gms_icing_mdd_manager_metadata", ibaVar8.i);
                if (!r3.contains("gms_icing_mdd_reset_trigger")) {
                    SharedPreferences.Editor edit = r3.edit();
                    ibaVar8.l.C();
                    edit.putInt("gms_icing_mdd_reset_trigger", 0).commit();
                }
                int i3 = r3.getInt("gms_icing_mdd_reset_trigger", 0);
                ibaVar8.l.C();
                if (i3 < 0) {
                    r3.edit().putInt("gms_icing_mdd_reset_trigger", 0).commit();
                    int i4 = iey.a;
                    ibaVar8.c.k(1045);
                    icb icbVar2 = ibaVar8.f;
                    return knj.D(knj.D(icbVar2.b.c(), new ibt(icbVar2, 2), icbVar2.j), new iar(obj9, 15), ibaVar8.j);
                }
                return mai.a;
            default:
                Void r1312 = (Void) obj;
                Object obj10 = this.a;
                iba ibaVar9 = (iba) obj10;
                return knj.D(ibaVar9.g.a(), new iar(obj10, 2), ibaVar9.j);
        }
    }
}
