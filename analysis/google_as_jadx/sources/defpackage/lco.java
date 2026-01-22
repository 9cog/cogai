package defpackage;

import j$.util.concurrent.ConcurrentLinkedQueue;
import j$.util.concurrent.ConcurrentMap;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: lco  reason: default package */
/* loaded from: classes.dex */
public final class lco extends AbstractMap implements ConcurrentMap, j$.util.concurrent.ConcurrentMap {
    static final Logger a = Logger.getLogger(lco.class.getName());
    static final lcd b = new lat();
    static final Queue c = new lau();
    public static final /* synthetic */ int x = 0;
    final int d;
    final int e;
    final lbu[] f;
    final int g;
    public final kyz h;
    final kyz i;
    final lbw j;
    final lbw k;
    final long l;
    final long m;
    final long n;
    final Queue o;
    final lcr p;
    public final lai q;
    final lbg r;
    Set s;
    Collection t;
    Set u;
    final lao v;
    public final pac w;

    public lco(lap lapVar, pac pacVar) {
        long j;
        Queue concurrentLinkedQueue;
        boolean z;
        char c2;
        boolean z2;
        int i;
        int i2 = lapVar.d;
        this.g = Math.min(i2 == -1 ? 4 : i2, 65536);
        lbw b2 = lapVar.b();
        this.j = b2;
        this.k = lapVar.c();
        this.h = (kyz) hgz.aB(lapVar.k, lapVar.b().a());
        this.i = (kyz) hgz.aB(lapVar.l, lapVar.c().a());
        if (lapVar.i != 0 && lapVar.j != 0) {
            if (lapVar.p == null) {
                j = lapVar.e;
            } else {
                j = lapVar.f;
            }
        } else {
            j = 0;
        }
        this.l = j;
        this.v = (lao) hgz.aB(lapVar.p, lao.a);
        long j2 = lapVar.j;
        this.m = j2 == -1 ? 0L : j2;
        long j3 = lapVar.i;
        this.n = j3 != -1 ? j3 : 0L;
        lcr lcrVar = (lcr) hgz.aB(lapVar.m, lan.a);
        this.p = lcrVar;
        if (lcrVar == lan.a) {
            concurrentLinkedQueue = c;
        } else {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
        }
        this.o = concurrentLinkedQueue;
        int i3 = 1;
        if (!l() && !i()) {
            z = false;
        } else {
            z = true;
        }
        lai laiVar = lapVar.n;
        if (laiVar == null) {
            if (z) {
                laiVar = lai.a;
            } else {
                laiVar = lap.b;
            }
        }
        this.q = laiVar;
        if (!m() && !i()) {
            c2 = 0;
        } else {
            c2 = 1;
        }
        if (!j() && !l()) {
            z2 = false;
        } else {
            z2 = true;
        }
        lbg lbgVar = lbg.a;
        int i4 = (b2 != lbw.WEAK ? (char) 0 : (char) 4) | c2;
        if (true != z2) {
            i = 0;
        } else {
            i = 2;
        }
        this.r = lbg.i[i4 | i];
        this.w = pacVar;
        int min = Math.min(16, 1073741824);
        if (h() && !g()) {
            min = (int) Math.min(min, j);
        }
        int i5 = 0;
        int i6 = 1;
        while (i6 < this.g && (!h() || i6 * 20 <= this.l)) {
            i5++;
            i6 += i6;
        }
        this.e = 32 - i5;
        this.d = i6 - 1;
        this.f = new lbu[i6];
        int i7 = min / i6;
        while (i3 < (i7 * i6 < min ? i7 + 1 : i7)) {
            i3 += i3;
        }
        if (h()) {
            long j4 = i6;
            long j5 = this.l;
            long j6 = j5 % j4;
            long j7 = (j5 / j4) + 1;
            int i8 = 0;
            while (true) {
                lbu[] lbuVarArr = this.f;
                if (i8 < lbuVarArr.length) {
                    if (i8 == j6) {
                        j7--;
                    }
                    long j8 = j7;
                    lbuVarArr[i8] = new lbu(this, i3, j8, (hgz) ((laf) lapVar.o).a);
                    i8++;
                    j7 = j8;
                } else {
                    return;
                }
            }
        } else {
            int i9 = 0;
            while (true) {
                lbu[] lbuVarArr2 = this.f;
                if (i9 < lbuVarArr2.length) {
                    lbuVarArr2[i9] = new lbu(this, i3, -1L, (hgz) ((laf) lapVar.o).a);
                    i9++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(lcp lcpVar, lcp lcpVar2) {
        lcpVar.l(lcpVar2);
        lcpVar2.n(lcpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(lcp lcpVar, lcp lcpVar2) {
        lcpVar.m(lcpVar2);
        lcpVar2.o(lcpVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(lcp lcpVar) {
        lbs lbsVar = lbs.a;
        lcpVar.l(lbsVar);
        lcpVar.n(lbsVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(lcp lcpVar) {
        lbs lbsVar = lbs.a;
        lcpVar.m(lbsVar);
        lcpVar.o(lbsVar);
    }

    public final int a(Object obj) {
        return hnd.P(this.h.c(obj));
    }

    public final lbu b(int i) {
        return this.f[(i >>> this.e) & this.d];
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[Catch: all -> 0x00ae, LOOP:5: B:33:0x0088->B:34:0x008e, LOOP_START, TryCatch #0 {all -> 0x00ae, blocks: (B:7:0x0010, B:8:0x001e, B:10:0x0024, B:12:0x002c, B:14:0x0036, B:18:0x0047, B:20:0x004c, B:19:0x004a, B:21:0x005a, B:22:0x005f, B:24:0x0063, B:26:0x0069, B:27:0x0070, B:29:0x0078, B:31:0x0080, B:33:0x0088, B:35:0x0090), top: B:42:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #0 {all -> 0x00ae, blocks: (B:7:0x0010, B:8:0x001e, B:10:0x0024, B:12:0x002c, B:14:0x0036, B:18:0x0047, B:20:0x004c, B:19:0x004a, B:21:0x005a, B:22:0x005f, B:24:0x0063, B:26:0x0069, B:27:0x0070, B:29:0x0078, B:31:0x0080, B:33:0x0088, B:35:0x0090), top: B:42:0x0010 }] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void clear() {
        lcq lcqVar;
        lbu[] lbuVarArr = this.f;
        int length = lbuVarArr.length;
        for (int i = 0; i < length; i++) {
            lbu lbuVar = lbuVarArr[i];
            if (lbuVar.b != 0) {
                lbuVar.lock();
                try {
                    lbuVar.t(lbuVar.a.q.a());
                    AtomicReferenceArray atomicReferenceArray = lbuVar.f;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        for (lcp lcpVar = (lcp) atomicReferenceArray.get(i2); lcpVar != null; lcpVar = lcpVar.e()) {
                            if (lcpVar.d().f()) {
                                Object j = lcpVar.j();
                                Object obj = lcpVar.d().get();
                                if (j != null && obj != null) {
                                    lcqVar = lcq.EXPLICIT;
                                    lcpVar.a();
                                    lbuVar.y(j, obj, lcpVar.d().a(), lcqVar);
                                }
                                lcqVar = lcq.COLLECTED;
                                lcpVar.a();
                                lbuVar.y(j, obj, lcpVar.d().a(), lcqVar);
                            }
                        }
                    }
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        atomicReferenceArray.set(i3, null);
                    }
                    if (lbuVar.a.n()) {
                        do {
                        } while (lbuVar.h.poll() != null);
                        if (!lbuVar.a.o()) {
                            do {
                            } while (lbuVar.i.poll() != null);
                            lbuVar.l.clear();
                            lbuVar.m.clear();
                            lbuVar.k.set(0);
                            lbuVar.d++;
                            lbuVar.b = 0;
                        } else {
                            lbuVar.l.clear();
                            lbuVar.m.clear();
                            lbuVar.k.set(0);
                            lbuVar.d++;
                            lbuVar.b = 0;
                        }
                    } else if (!lbuVar.a.o()) {
                    }
                } finally {
                    lbuVar.unlock();
                    lbuVar.u();
                }
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return ConcurrentMap.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        lcp c2;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int a2 = a(obj);
        lbu b2 = b(a2);
        try {
            if (b2.b != 0 && (c2 = b2.c(obj, a2, b2.a.q.a())) != null) {
                if (c2.d().get() != null) {
                    z = true;
                }
            }
            return z;
        } finally {
            b2.p();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
        r15 = r15 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsValue(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        lai laiVar = this.q;
        lbu[] lbuVarArr = this.f;
        long a2 = laiVar.a();
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = lbuVarArr.length;
            long j2 = 0;
            for (int i2 = z; i2 < length; i2++) {
                lbu lbuVar = lbuVarArr[i2];
                int i3 = lbuVar.b;
                ?? r14 = lbuVar.f;
                int i4 = z;
                while (i4 < r14.length()) {
                    lcp lcpVar = (lcp) r14.get(i4);
                    while (true) {
                        lbu[] lbuVarArr2 = lbuVarArr;
                        if (lcpVar != null) {
                            Object h = lbuVar.h(lcpVar, a2);
                            long j3 = a2;
                            if (h != null && this.i.d(obj, h)) {
                                return true;
                            }
                            lcpVar = lcpVar.e();
                            lbuVarArr = lbuVarArr2;
                            a2 = j3;
                        }
                    }
                }
                j2 += lbuVar.d;
                lbuVarArr = lbuVarArr;
                a2 = a2;
                z = false;
            }
            lbu[] lbuVarArr3 = lbuVarArr;
            long j4 = a2;
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
            lbuVarArr = lbuVarArr3;
            a2 = j4;
            z = false;
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.u;
        if (set != null) {
            return set;
        }
        lbi lbiVar = new lbi(this);
        this.u = lbiVar;
        return lbiVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        ConcurrentMap.CC.$default$forEach(this, biConsumer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean g() {
        if (this.v != lao.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int a2 = a(obj);
        return b(a2).f(obj, a2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h() {
        if (this.l >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean i() {
        if (this.m > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        lbu[] lbuVarArr = this.f;
        long j = 0;
        for (lbu lbuVar : lbuVarArr) {
            if (lbuVar.b != 0) {
                return false;
            }
            j += lbuVar.d;
        }
        if (j == 0) {
            return true;
        }
        for (lbu lbuVar2 : lbuVarArr) {
            if (lbuVar2.b != 0) {
                return false;
            }
            j -= lbuVar2.d;
        }
        if (j != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean j() {
        if (this.n > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean k(lcp lcpVar, long j) {
        hgz.at(lcpVar);
        if (i() && j - lcpVar.b() >= this.m) {
            return true;
        }
        if (j() && j - lcpVar.c() >= this.n) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.s;
        if (set != null) {
            return set;
        }
        lbl lblVar = new lbl(this);
        this.s = lblVar;
        return lblVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean l() {
        if (!j()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean m() {
        if (!i() && !h()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$merge(this, obj, obj2, biFunction);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean n() {
        if (this.j != lbw.STRONG) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean o() {
        if (this.k != lbw.STRONG) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        hgz.at(obj);
        hgz.at(obj2);
        int a2 = a(obj);
        return b(a2).i(obj, a2, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        hgz.at(obj);
        hgz.at(obj2);
        int a2 = a(obj);
        return b(a2).i(obj, a2, obj2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        r7 = r4.d();
        r12 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        if (r12 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
        r0 = defpackage.lcq.EXPLICIT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r7.f() == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
        r0 = defpackage.lcq.COLLECTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        r11.d++;
        r9.set(r10, r11.z(r3, r4, r5, r12, r7, r8));
        r11.b--;
        r0 = r12;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        int a2 = a(obj);
        lbu b2 = b(a2);
        b2.lock();
        try {
            b2.t(b2.a.q.a());
            int i = b2.b;
            AtomicReferenceArray atomicReferenceArray = b2.f;
            int length = a2 & (atomicReferenceArray.length() - 1);
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                if (lcpVar2 == null) {
                    break;
                }
                Object j = lcpVar2.j();
                if (lcpVar2.a() == a2 && j != null && b2.a.h.d(obj, j)) {
                    break;
                }
                lcpVar2 = lcpVar2.e();
            }
            return obj2;
        } finally {
            b2.unlock();
            b2.u();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object obj3;
        hgz.at(obj);
        hgz.at(obj2);
        int a2 = a(obj);
        lbu b2 = b(a2);
        b2.lock();
        try {
            long a3 = b2.a.q.a();
            b2.t(a3);
            AtomicReferenceArray atomicReferenceArray = b2.f;
            int length = a2 & (atomicReferenceArray.length() - 1);
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                obj3 = null;
                if (lcpVar2 == null) {
                    break;
                }
                Object j = lcpVar2.j();
                if (lcpVar2.a() == a2 && j != null && b2.a.h.d(obj, j)) {
                    lcd d = lcpVar2.d();
                    Object obj4 = d.get();
                    if (obj4 == null) {
                        if (d.f()) {
                            int i = b2.b;
                            b2.d++;
                            atomicReferenceArray.set(length, b2.z(lcpVar, lcpVar2, j, null, d, lcq.COLLECTED));
                            b2.b--;
                        }
                    } else {
                        b2.d++;
                        b2.y(obj, obj4, d.a(), lcq.REPLACED);
                        b2.A(lcpVar2, obj2, a3);
                        b2.m(lcpVar2);
                        obj3 = obj4;
                    }
                } else {
                    lcpVar2 = lcpVar2.e();
                }
            }
            return obj3;
        } finally {
            b2.unlock();
            b2.u();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        ConcurrentMap.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        lbu[] lbuVarArr;
        long j = 0;
        for (int i = 0; i < this.f.length; i++) {
            j += Math.max(0, lbuVarArr[i].b);
        }
        return mgb.Y(j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.t;
        if (collection != null) {
            return collection;
        }
        lce lceVar = new lce(this);
        this.t = lceVar;
        return lceVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        r7 = r4.d();
        r12 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
        if (r11.a.i.d(r13, r12) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        r13 = defpackage.lcq.EXPLICIT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
        if (r12 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
        if (r7.f() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        r13 = defpackage.lcq.COLLECTED;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
        r11.d++;
        r9.set(r10, r11.z(r3, r4, r5, r6, r7, r13));
        r11.b--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
        if (r13 != defpackage.lcq.EXPLICIT) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
        r0 = true;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj, Object obj2) {
        boolean z = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int a2 = a(obj);
        lbu b2 = b(a2);
        b2.lock();
        try {
            b2.t(b2.a.q.a());
            int i = b2.b;
            AtomicReferenceArray atomicReferenceArray = b2.f;
            int length = a2 & (atomicReferenceArray.length() - 1);
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                if (lcpVar2 == null) {
                    break;
                }
                Object j = lcpVar2.j();
                if (lcpVar2.a() == a2 && j != null && b2.a.h.d(obj, j)) {
                    break;
                }
                lcpVar2 = lcpVar2.e();
            }
            return z;
        } finally {
            b2.unlock();
            b2.u();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        hgz.at(obj);
        hgz.at(obj3);
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        int a2 = a(obj);
        lbu b2 = b(a2);
        b2.lock();
        try {
            long a3 = b2.a.q.a();
            b2.t(a3);
            AtomicReferenceArray atomicReferenceArray = b2.f;
            int length = a2 & (atomicReferenceArray.length() - 1);
            lcp lcpVar = (lcp) atomicReferenceArray.get(length);
            lcp lcpVar2 = lcpVar;
            while (true) {
                if (lcpVar2 == null) {
                    break;
                }
                Object j = lcpVar2.j();
                if (lcpVar2.a() == a2 && j != null && b2.a.h.d(obj, j)) {
                    lcd d = lcpVar2.d();
                    Object obj4 = d.get();
                    if (obj4 == null) {
                        if (d.f()) {
                            int i = b2.b;
                            b2.d++;
                            atomicReferenceArray.set(length, b2.z(lcpVar, lcpVar2, j, null, d, lcq.COLLECTED));
                            b2.b--;
                        }
                    } else if (b2.a.i.d(obj2, obj4)) {
                        b2.d++;
                        b2.y(obj, obj4, d.a(), lcq.REPLACED);
                        b2.A(lcpVar2, obj3, a3);
                        b2.m(lcpVar2);
                        z = true;
                    } else {
                        b2.q(lcpVar2, a3);
                    }
                } else {
                    lcpVar2 = lcpVar2.e();
                }
            }
            return z;
        } finally {
            b2.unlock();
            b2.u();
        }
    }
}
