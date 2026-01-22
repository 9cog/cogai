package defpackage;

import j$.util.concurrent.ConcurrentMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: lkp  reason: default package */
/* loaded from: classes.dex */
public final class lkp extends AbstractMap implements ConcurrentMap, Serializable, j$.util.concurrent.ConcurrentMap {
    static final lkm a = new ljd();
    public static final /* synthetic */ int k = 0;
    private static final long serialVersionUID = 5;
    final transient int b;
    final transient int c;
    final transient ljp[] d;
    final int e;
    final kyz f;
    final transient ljm g;
    transient Set h;
    transient Collection i;
    transient Set j;

    public lkp(ljc ljcVar, ljm ljmVar) {
        this.e = Math.min(ljcVar.a(), 65536);
        this.f = (kyz) hgz.aB(ljcVar.f, ljcVar.c().a());
        this.g = ljmVar;
        int min = Math.min(ljcVar.b(), 1073741824);
        int i = 1;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.e) {
            i4++;
            i3 += i3;
        }
        this.c = 32 - i4;
        this.b = i3 - 1;
        this.d = new ljp[i3];
        int i5 = min / i3;
        while (i < (i3 * i5 < min ? i5 + 1 : i5)) {
            i += i;
        }
        while (true) {
            ljp[] ljpVarArr = this.d;
            if (i2 < ljpVarArr.length) {
                ljpVarArr[i2] = this.g.c(this, i);
                i2++;
            } else {
                return;
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public final int a(Object obj) {
        return hnd.P(this.f.c(obj));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final kyz b() {
        return this.g.e().a();
    }

    public final ljp c(int i) {
        return this.d[(i >>> this.c) & this.b];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        ljp[] ljpVarArr = this.d;
        int length = ljpVarArr.length;
        for (int i = 0; i < length; i++) {
            ljp ljpVar = ljpVarArr[i];
            if (ljpVar.b != 0) {
                ljpVar.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = ljpVar.e;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    ljpVar.g();
                    ljpVar.f.set(0);
                    ljpVar.c++;
                    ljpVar.b = 0;
                } finally {
                    ljpVar.unlock();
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
        ljl b;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int a2 = a(obj);
        ljp c = c(a2);
        try {
            if (c.b != 0 && (b = c.b(obj, a2)) != null) {
                if (b.d() != null) {
                    z = true;
                }
            }
            return z;
        } finally {
            c.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object d;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        ljp[] ljpVarArr = this.d;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = ljpVarArr.length;
            long j2 = 0;
            for (int i2 = z; i2 < length; i2++) {
                ljp ljpVar = ljpVarArr[i2];
                int i3 = ljpVar.b;
                ?? r12 = ljpVar.e;
                for (int i4 = z; i4 < r12.length(); i4++) {
                    for (ljl ljlVar = (ljl) r12.get(i4); ljlVar != null; ljlVar = ljlVar.b()) {
                        if (ljlVar.c() == null) {
                            ljpVar.l();
                        } else {
                            d = ljlVar.d();
                            if (d == null) {
                                ljpVar.l();
                            }
                            if (d == null && b().d(obj, d)) {
                                return true;
                            }
                        }
                        d = null;
                        if (d == null) {
                        }
                    }
                }
                j2 += ljpVar.c;
                z = false;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
            z = false;
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.j;
        if (set != null) {
            return set;
        }
        ljj ljjVar = new ljj(this);
        this.j = ljjVar;
        return ljjVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        ConcurrentMap.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        int a2 = a(obj);
        ljp c = c(a2);
        try {
            ljl b = c.b(obj, a2);
            if (b != null && (obj2 = b.d()) == null) {
                c.l();
            }
            return obj2;
        } finally {
            c.i();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return ConcurrentMap.CC.$default$getOrDefault(this, obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        int i = 0;
        long j = 0;
        while (true) {
            ljp[] ljpVarArr = this.d;
            if (i < ljpVarArr.length) {
                if (ljpVarArr[i].b != 0) {
                    return false;
                }
                j += ljpVarArr[i].c;
                i++;
            } else if (j == 0) {
                return true;
            } else {
                for (int i2 = 0; i2 < ljpVarArr.length; i2++) {
                    if (ljpVarArr[i2].b != 0) {
                        return false;
                    }
                    j -= ljpVarArr[i2].c;
                }
                if (j != 0) {
                    return false;
                }
                return true;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.h;
        if (set != null) {
            return set;
        }
        ljo ljoVar = new ljo(this);
        this.h = ljoVar;
        return ljoVar;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        hgz.at(obj);
        hgz.at(obj2);
        int a2 = a(obj);
        return c(a2).d(obj, a2, obj2, false);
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
        return c(a2).d(obj, a2, obj2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
        r9 = r5.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        if (r9 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (defpackage.ljp.m(r5) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
        r8.c++;
        r2.set(r3, r8.c(r4, r5));
        r8.b--;
        r0 = r9;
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
        ljp c = c(a2);
        c.lock();
        try {
            c.j();
            int i = c.b;
            AtomicReferenceArray atomicReferenceArray = c.e;
            int length = (atomicReferenceArray.length() - 1) & a2;
            ljl ljlVar = (ljl) atomicReferenceArray.get(length);
            ljl ljlVar2 = ljlVar;
            while (true) {
                if (ljlVar2 == null) {
                    break;
                }
                Object c2 = ljlVar2.c();
                if (ljlVar2.a() == a2 && c2 != null && c.a.f.d(obj, c2)) {
                    break;
                }
                ljlVar2 = ljlVar2.b();
            }
            return obj2;
        } finally {
            c.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object obj3;
        hgz.at(obj);
        hgz.at(obj2);
        int a2 = a(obj);
        ljp c = c(a2);
        c.lock();
        try {
            c.j();
            AtomicReferenceArray atomicReferenceArray = c.e;
            int length = (atomicReferenceArray.length() - 1) & a2;
            ljl ljlVar = (ljl) atomicReferenceArray.get(length);
            ljl ljlVar2 = ljlVar;
            while (true) {
                obj3 = null;
                if (ljlVar2 == null) {
                    break;
                }
                Object c2 = ljlVar2.c();
                if (ljlVar2.a() == a2 && c2 != null && c.a.f.d(obj, c2)) {
                    Object d = ljlVar2.d();
                    if (d == null) {
                        if (ljp.m(ljlVar2)) {
                            int i = c.b;
                            c.c++;
                            atomicReferenceArray.set(length, c.c(ljlVar, ljlVar2));
                            c.b--;
                        }
                    } else {
                        c.c++;
                        c.k(ljlVar2, obj2);
                        obj3 = d;
                    }
                } else {
                    ljlVar2 = ljlVar2.b();
                }
            }
            return obj3;
        } finally {
            c.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        ConcurrentMap.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int i = 0;
        long j = 0;
        while (true) {
            ljp[] ljpVarArr = this.d;
            if (i < ljpVarArr.length) {
                j += ljpVarArr[i].b;
                i++;
            } else {
                return mgb.Y(j);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.i;
        if (collection != null) {
            return collection;
        }
        lkb lkbVar = new lkb(this);
        this.i = lkbVar;
        return lkbVar;
    }

    Object writeReplace() {
        ljm ljmVar = this.g;
        ljr d = ljmVar.d();
        ljr e = ljmVar.e();
        ljmVar.e().a();
        return new ljq(d, e, this.f, this.e, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        if (r8.a.b().d(r10, r5.d()) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (defpackage.ljp.m(r5) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        r8.c++;
        r2.set(r3, r8.c(r4, r5));
        r8.b--;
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
        ljp c = c(a2);
        c.lock();
        try {
            c.j();
            int i = c.b;
            AtomicReferenceArray atomicReferenceArray = c.e;
            int length = (atomicReferenceArray.length() - 1) & a2;
            ljl ljlVar = (ljl) atomicReferenceArray.get(length);
            ljl ljlVar2 = ljlVar;
            while (true) {
                if (ljlVar2 == null) {
                    break;
                }
                Object c2 = ljlVar2.c();
                if (ljlVar2.a() == a2 && c2 != null && c.a.f.d(obj, c2)) {
                    break;
                }
                ljlVar2 = ljlVar2.b();
            }
            return z;
        } finally {
            c.unlock();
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
        ljp c = c(a2);
        c.lock();
        try {
            c.j();
            AtomicReferenceArray atomicReferenceArray = c.e;
            int length = (atomicReferenceArray.length() - 1) & a2;
            ljl ljlVar = (ljl) atomicReferenceArray.get(length);
            ljl ljlVar2 = ljlVar;
            while (true) {
                if (ljlVar2 == null) {
                    break;
                }
                Object c2 = ljlVar2.c();
                if (ljlVar2.a() == a2 && c2 != null && c.a.f.d(obj, c2)) {
                    Object d = ljlVar2.d();
                    if (d == null) {
                        if (ljp.m(ljlVar2)) {
                            int i = c.b;
                            c.c++;
                            atomicReferenceArray.set(length, c.c(ljlVar, ljlVar2));
                            c.b--;
                        }
                    } else if (c.a.b().d(obj2, d)) {
                        c.c++;
                        c.k(ljlVar2, obj3);
                        z = true;
                    }
                } else {
                    ljlVar2 = ljlVar2.b();
                }
            }
            return z;
        } finally {
            c.unlock();
        }
    }
}
