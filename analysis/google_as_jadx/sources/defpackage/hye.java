package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: hye  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hye implements lzc {
    public final /* synthetic */ hym a;
    private final /* synthetic */ int b;

    public /* synthetic */ hye(hym hymVar, int i) {
        this.b = i;
        this.a = hymVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.a.e.k(1036);
                                    iey.d("%s: Failed to write back stale groups!", "ExpirationHandler");
                                }
                                return mai.a;
                            }
                            Void r14 = (Void) obj;
                            hym hymVar = this.a;
                            return knj.D(knj.D(hymVar.b.c(), new hye(hymVar, 1), hymVar.g), new hye(hymVar, 3), hymVar.g);
                        }
                        final ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) obj).iterator();
                        while (true) {
                            final hym hymVar2 = this.a;
                            if (it.hasNext()) {
                                hvj hvjVar = (hvj) it.next();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                hvi hviVar = hvjVar.c;
                                if (hviVar == null) {
                                    hviVar = hvi.a;
                                }
                                if (hjl.r(Math.min(timeUnit.toMillis(hviVar.c), hjl.h(hvjVar)))) {
                                    hymVar2.e.l(1052, hvjVar.d, hvjVar.f, hvjVar.s, hvjVar.t);
                                    if (hjl.p(hvjVar)) {
                                        hjl.y(hymVar2.a, hymVar2.f, hvjVar, hymVar2.j);
                                    }
                                } else {
                                    arrayList.add(hvjVar);
                                }
                            } else {
                                return knj.D(hymVar2.b.k(), new lzc() { // from class: hyf
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Set, java.lang.Object] */
                                    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List, java.lang.Object] */
                                    @Override // defpackage.lzc
                                    public final man a(Object obj2) {
                                        if (r3 != 0) {
                                            final ArrayList arrayList2 = new ArrayList();
                                            final ArrayList arrayList3 = new ArrayList();
                                            final AtomicInteger atomicInteger = new AtomicInteger(0);
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator it2 = ((List) obj2).iterator();
                                            while (true) {
                                                final hym hymVar3 = hymVar2;
                                                if (it2.hasNext()) {
                                                    ?? r6 = arrayList;
                                                    final hvw hvwVar = (hvw) it2.next();
                                                    if (!r6.contains(hvwVar)) {
                                                        arrayList4.add(knj.D(hymVar3.d.e(hvwVar), new lzc() { // from class: hyj
                                                            @Override // defpackage.lzc
                                                            public final man a(Object obj3) {
                                                                final hym hymVar4 = hym.this;
                                                                hvy hvyVar = (hvy) obj3;
                                                                if (hvyVar != null && hvyVar.e) {
                                                                    arrayList3.add(hie.d(hymVar4.a, hvyVar.g));
                                                                }
                                                                final AtomicInteger atomicInteger2 = atomicInteger;
                                                                final hvw hvwVar2 = hvwVar;
                                                                icb icbVar = hymVar4.c;
                                                                return knj.C(knj.D(icbVar.b.e(hvwVar2), new ibs(icbVar, hvwVar2, 2), icbVar.j), new kza() { // from class: hyi
                                                                    @Override // defpackage.kza
                                                                    public final Object a(Object obj4) {
                                                                        if (((Boolean) obj4).booleanValue()) {
                                                                            atomicInteger2.getAndIncrement();
                                                                            return null;
                                                                        }
                                                                        hvw hvwVar3 = hvwVar2;
                                                                        hym.this.e.k(1036);
                                                                        iey.e("%s: Unsubscribe from file %s failed!", "ExpirationHandler", hvwVar3);
                                                                        return null;
                                                                    }
                                                                }, hymVar4.g);
                                                            }
                                                        }, hymVar3.g));
                                                    } else {
                                                        arrayList4.add(knj.C(hymVar3.c.d(hvwVar), new hyk(arrayList2, 0), hymVar3.g));
                                                    }
                                                } else {
                                                    hymVar3.h.p();
                                                    final ArrayList arrayList5 = new ArrayList();
                                                    arrayList4.add(knj.C(knj.C(hymVar3.b.c(), new kza() { // from class: hyg
                                                        @Override // defpackage.kza
                                                        public final Object a(Object obj3) {
                                                            Iterator it3 = ((List) obj3).iterator();
                                                            while (true) {
                                                                List list = arrayList5;
                                                                if (it3.hasNext()) {
                                                                    hvj hvjVar2 = ((icm) it3.next()).b;
                                                                    if (hjl.p(hvjVar2)) {
                                                                        for (hvh hvhVar : hvjVar2.o) {
                                                                            hym hymVar4 = hym.this;
                                                                            list.add(hjl.i(hjl.j(hymVar4.a, hymVar4.f, hvjVar2), hvhVar));
                                                                        }
                                                                    }
                                                                } else {
                                                                    return list;
                                                                }
                                                            }
                                                        }
                                                    }, hymVar3.g), new hyk(arrayList2, 2), hymVar3.g));
                                                    return gsc.H(arrayList4).m(new Callable() { // from class: hyl
                                                        @Override // java.util.concurrent.Callable
                                                        public final Object call() {
                                                            hym hymVar4 = hym.this;
                                                            AtomicInteger atomicInteger2 = atomicInteger;
                                                            if (atomicInteger2.get() > 0) {
                                                                hymVar4.e.m(4, atomicInteger2.get());
                                                            }
                                                            List<Uri> list = arrayList3;
                                                            Uri c = hie.c(hymVar4.a, hymVar4.f);
                                                            int i2 = 0;
                                                            for (Uri uri : list) {
                                                                try {
                                                                    hymVar4.j.m(uri);
                                                                    i2++;
                                                                    hymVar4.e.k(1086);
                                                                } catch (IOException e) {
                                                                    hymVar4.e.k(1076);
                                                                    iey.g(e, "%s: Failed to release unaccounted file!", "ExpirationHandler");
                                                                }
                                                            }
                                                            List list2 = arrayList2;
                                                            int i3 = iey.a;
                                                            int a = hymVar4.a(c, list2);
                                                            if (a > 0) {
                                                                hymVar4.e.m(5, a);
                                                            }
                                                            if (i2 > 0) {
                                                                hymVar4.e.m(8, i2);
                                                                return null;
                                                            }
                                                            return null;
                                                        }
                                                    }, hymVar3.g);
                                                }
                                            }
                                        } else {
                                            Void r10 = (Void) obj2;
                                            hym hymVar4 = hymVar2;
                                            return knj.D(hymVar4.b.m(arrayList), new hye(hymVar4, 6), hymVar4.g);
                                        }
                                    }
                                }, hymVar2.g);
                            }
                        }
                    } else {
                        final hym hymVar3 = this.a;
                        final Set set = (Set) obj;
                        return knj.D(hymVar3.d.c(), new lzc() { // from class: hyf
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Set, java.lang.Object] */
                            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List, java.lang.Object] */
                            @Override // defpackage.lzc
                            public final man a(Object obj2) {
                                if (r3 != 0) {
                                    final List arrayList2 = new ArrayList();
                                    final List arrayList3 = new ArrayList();
                                    final AtomicInteger atomicInteger = new AtomicInteger(0);
                                    ArrayList arrayList4 = new ArrayList();
                                    Iterator it2 = ((List) obj2).iterator();
                                    while (true) {
                                        final hym hymVar32 = hymVar3;
                                        if (it2.hasNext()) {
                                            ?? r6 = set;
                                            final hvw hvwVar = (hvw) it2.next();
                                            if (!r6.contains(hvwVar)) {
                                                arrayList4.add(knj.D(hymVar32.d.e(hvwVar), new lzc() { // from class: hyj
                                                    @Override // defpackage.lzc
                                                    public final man a(Object obj3) {
                                                        final hym hymVar4 = hym.this;
                                                        hvy hvyVar = (hvy) obj3;
                                                        if (hvyVar != null && hvyVar.e) {
                                                            arrayList3.add(hie.d(hymVar4.a, hvyVar.g));
                                                        }
                                                        final AtomicInteger atomicInteger2 = atomicInteger;
                                                        final hvw hvwVar2 = hvwVar;
                                                        icb icbVar = hymVar4.c;
                                                        return knj.C(knj.D(icbVar.b.e(hvwVar2), new ibs(icbVar, hvwVar2, 2), icbVar.j), new kza() { // from class: hyi
                                                            @Override // defpackage.kza
                                                            public final Object a(Object obj4) {
                                                                if (((Boolean) obj4).booleanValue()) {
                                                                    atomicInteger2.getAndIncrement();
                                                                    return null;
                                                                }
                                                                hvw hvwVar3 = hvwVar2;
                                                                hym.this.e.k(1036);
                                                                iey.e("%s: Unsubscribe from file %s failed!", "ExpirationHandler", hvwVar3);
                                                                return null;
                                                            }
                                                        }, hymVar4.g);
                                                    }
                                                }, hymVar32.g));
                                            } else {
                                                arrayList4.add(knj.C(hymVar32.c.d(hvwVar), new hyk(arrayList2, 0), hymVar32.g));
                                            }
                                        } else {
                                            hymVar32.h.p();
                                            final List arrayList5 = new ArrayList();
                                            arrayList4.add(knj.C(knj.C(hymVar32.b.c(), new kza() { // from class: hyg
                                                @Override // defpackage.kza
                                                public final Object a(Object obj3) {
                                                    Iterator it3 = ((List) obj3).iterator();
                                                    while (true) {
                                                        List list = arrayList5;
                                                        if (it3.hasNext()) {
                                                            hvj hvjVar2 = ((icm) it3.next()).b;
                                                            if (hjl.p(hvjVar2)) {
                                                                for (hvh hvhVar : hvjVar2.o) {
                                                                    hym hymVar4 = hym.this;
                                                                    list.add(hjl.i(hjl.j(hymVar4.a, hymVar4.f, hvjVar2), hvhVar));
                                                                }
                                                            }
                                                        } else {
                                                            return list;
                                                        }
                                                    }
                                                }
                                            }, hymVar32.g), new hyk(arrayList2, 2), hymVar32.g));
                                            return gsc.H(arrayList4).m(new Callable() { // from class: hyl
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    hym hymVar4 = hym.this;
                                                    AtomicInteger atomicInteger2 = atomicInteger;
                                                    if (atomicInteger2.get() > 0) {
                                                        hymVar4.e.m(4, atomicInteger2.get());
                                                    }
                                                    List<Uri> list = arrayList3;
                                                    Uri c = hie.c(hymVar4.a, hymVar4.f);
                                                    int i2 = 0;
                                                    for (Uri uri : list) {
                                                        try {
                                                            hymVar4.j.m(uri);
                                                            i2++;
                                                            hymVar4.e.k(1086);
                                                        } catch (IOException e) {
                                                            hymVar4.e.k(1076);
                                                            iey.g(e, "%s: Failed to release unaccounted file!", "ExpirationHandler");
                                                        }
                                                    }
                                                    List list2 = arrayList2;
                                                    int i3 = iey.a;
                                                    int a = hymVar4.a(c, list2);
                                                    if (a > 0) {
                                                        hymVar4.e.m(5, a);
                                                    }
                                                    if (i2 > 0) {
                                                        hymVar4.e.m(8, i2);
                                                        return null;
                                                    }
                                                    return null;
                                                }
                                            }, hymVar32.g);
                                        }
                                    }
                                } else {
                                    Void r10 = (Void) obj2;
                                    hym hymVar4 = hymVar3;
                                    return knj.D(hymVar4.b.m(set), new hye(hymVar4, 6), hymVar4.g);
                                }
                            }
                        }, hymVar3.g);
                    }
                } else {
                    Void r142 = (Void) obj;
                    hym hymVar4 = this.a;
                    return knj.D(knj.D(hymVar4.b.c(), new hye(hymVar4, 0), hymVar4.g), new hye(hymVar4, 5), hymVar4.g);
                }
            } else {
                final HashSet hashSet = new HashSet();
                final ArrayList arrayList2 = new ArrayList();
                for (icm icmVar : (List) obj) {
                    arrayList2.add(icmVar.b);
                }
                final hym hymVar5 = this.a;
                return knj.C(hymVar5.b.e(), new kza() { // from class: hyh
                    @Override // defpackage.kza
                    public final Object a(Object obj2) {
                        List list = arrayList2;
                        list.addAll((List) obj2);
                        Iterator it2 = list.iterator();
                        while (true) {
                            Set set2 = hashSet;
                            if (it2.hasNext()) {
                                hvj hvjVar2 = (hvj) it2.next();
                                for (hvh hvhVar : hvjVar2.o) {
                                    hym hymVar6 = hym.this;
                                    int C = a.C(hvjVar2.j);
                                    if (C == 0) {
                                        C = 1;
                                    }
                                    Context context = hymVar6.a;
                                    mns createBuilder = hvw.a.createBuilder();
                                    String l = hjl.l(hvhVar);
                                    int ordinal = hgz.g(context).ordinal();
                                    if (ordinal != 0) {
                                        if (ordinal != 1) {
                                            if (ordinal == 2) {
                                                int i2 = C - 1;
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mnz mnzVar = createBuilder.b;
                                                hvw hvwVar = (hvw) mnzVar;
                                                l.getClass();
                                                hvwVar.b |= 4;
                                                hvwVar.e = l;
                                                if (!mnzVar.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                hvw hvwVar2 = (hvw) createBuilder.b;
                                                hvwVar2.f = i2;
                                                hvwVar2.b |= 8;
                                            }
                                        } else {
                                            int i3 = C - 1;
                                            String str = hvhVar.d;
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar2 = createBuilder.b;
                                            hvw hvwVar3 = (hvw) mnzVar2;
                                            str.getClass();
                                            hvwVar3.b = 1 | hvwVar3.b;
                                            hvwVar3.c = str;
                                            long j = hvhVar.e;
                                            if (!mnzVar2.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar3 = createBuilder.b;
                                            hvw hvwVar4 = (hvw) mnzVar3;
                                            hvwVar4.b = 2 | hvwVar4.b;
                                            hvwVar4.d = j;
                                            if (!mnzVar3.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar4 = createBuilder.b;
                                            hvw hvwVar5 = (hvw) mnzVar4;
                                            l.getClass();
                                            hvwVar5.b |= 4;
                                            hvwVar5.e = l;
                                            if (!mnzVar4.isMutable()) {
                                                createBuilder.o();
                                            }
                                            hvw hvwVar6 = (hvw) createBuilder.b;
                                            hvwVar6.f = i3;
                                            hvwVar6.b |= 8;
                                            if ((hvhVar.b & 32) != 0) {
                                                ncm ncmVar = hvhVar.h;
                                                if (ncmVar == null) {
                                                    ncmVar = ncm.a;
                                                }
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                hvw hvwVar7 = (hvw) createBuilder.b;
                                                ncmVar.getClass();
                                                hvwVar7.g = ncmVar;
                                                hvwVar7.b |= 16;
                                            }
                                        }
                                    } else {
                                        int i4 = C - 1;
                                        String str2 = hvhVar.d;
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        mnz mnzVar5 = createBuilder.b;
                                        hvw hvwVar8 = (hvw) mnzVar5;
                                        str2.getClass();
                                        hvwVar8.b = 1 | hvwVar8.b;
                                        hvwVar8.c = str2;
                                        long j2 = hvhVar.e;
                                        if (!mnzVar5.isMutable()) {
                                            createBuilder.o();
                                        }
                                        mnz mnzVar6 = createBuilder.b;
                                        hvw hvwVar9 = (hvw) mnzVar6;
                                        hvwVar9.b = 2 | hvwVar9.b;
                                        hvwVar9.d = j2;
                                        if (!mnzVar6.isMutable()) {
                                            createBuilder.o();
                                        }
                                        mnz mnzVar7 = createBuilder.b;
                                        hvw hvwVar10 = (hvw) mnzVar7;
                                        l.getClass();
                                        hvwVar10.b |= 4;
                                        hvwVar10.e = l;
                                        if (!mnzVar7.isMutable()) {
                                            createBuilder.o();
                                        }
                                        hvw hvwVar11 = (hvw) createBuilder.b;
                                        hvwVar11.f = i4;
                                        hvwVar11.b |= 8;
                                    }
                                    set2.add((hvw) createBuilder.m());
                                }
                            } else {
                                return set2;
                            }
                        }
                    }
                }, hymVar5.g);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) obj).iterator();
            while (true) {
                hym hymVar6 = this.a;
                if (it2.hasNext()) {
                    icm icmVar2 = (icm) it2.next();
                    hvs hvsVar = icmVar2.a;
                    hvj hvjVar2 = icmVar2.b;
                    long h = hjl.h(hvjVar2);
                    Long valueOf = Long.valueOf(h);
                    int i2 = iey.a;
                    valueOf.getClass();
                    if (hjl.r(h)) {
                        hymVar6.e.l(1051, hvjVar2.d, hvjVar2.f, hvjVar2.s, hvjVar2.t);
                        arrayList3.add(hvsVar);
                        if (hjl.p(hvjVar2)) {
                            hjl.y(hymVar6.a, hymVar6.f, hvjVar2, hymVar6.j);
                        }
                    }
                } else {
                    return knj.C(hymVar6.b.j(arrayList3), new hyk(hymVar6, 1), hymVar6.g);
                }
            }
        }
    }
}
