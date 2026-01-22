package j$.util.concurrent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
/* loaded from: classes2.dex */
public class ConcurrentHashMap<K, V> extends AbstractMap<K, V> implements java.util.concurrent.ConcurrentMap<K, V>, Serializable, ConcurrentMap<K, V> {
    static final int g = Runtime.getRuntime().availableProcessors();
    private static final j$.sun.misc.a h;
    private static final long i;
    private static final long j;
    private static final long k;
    private static final long l;
    private static final long m;
    private static final int n;
    private static final int o;
    private static final ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;
    volatile transient l[] a;
    private volatile transient l[] b;
    private volatile transient long baseCount;
    private volatile transient c[] c;
    private volatile transient int cellsBusy;
    private transient i d;
    private transient t e;
    private transient e f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    static {
        ObjectStreamField objectStreamField = new ObjectStreamField("segments", o[].class);
        Class cls = Integer.TYPE;
        serialPersistentFields = new ObjectStreamField[]{objectStreamField, new ObjectStreamField("segmentMask", cls), new ObjectStreamField("segmentShift", cls)};
        j$.sun.misc.a h2 = j$.sun.misc.a.h();
        h = h2;
        i = h2.i(ConcurrentHashMap.class, "sizeCtl");
        j = h2.i(ConcurrentHashMap.class, "transferIndex");
        k = h2.i(ConcurrentHashMap.class, "baseCount");
        l = h2.i(ConcurrentHashMap.class, "cellsBusy");
        m = h2.i(c.class, "value");
        n = h2.a(l[].class);
        int b = h2.b(l[].class);
        if (((b - 1) & b) == 0) {
            o = 31 - Integer.numberOfLeadingZeros(b);
            return;
        }
        throw new ExceptionInInitializerError("array index scale not a power of two");
    }

    public ConcurrentHashMap() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
        if (r1.d(r25, r3, r5, r14) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x013f, code lost:
        if (r25.c != r7) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0141, code lost:
        r25.c = (j$.util.concurrent.c[]) java.util.Arrays.copyOf(r7, r8 << 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(long j2, int i2) {
        boolean z;
        boolean z2;
        int length;
        boolean z3;
        int length2;
        int length3;
        c cVar;
        long j3;
        l[] lVarArr;
        int length4;
        l[] lVarArr2;
        c[] cVarArr = this.c;
        if (cVarArr == null) {
            j$.sun.misc.a aVar = h;
            long j4 = k;
            long j5 = this.baseCount;
            j3 = j5 + j2;
        }
        if (cVarArr == null || (length3 = cVarArr.length - 1) < 0 || (cVar = cVarArr[length3 & ThreadLocalRandom.b()]) == null) {
            z = true;
        } else {
            j$.sun.misc.a aVar2 = h;
            long j6 = m;
            long j7 = cVar.value;
            z = aVar2.d(cVar, j6, j7, j7 + j2);
            if (z) {
                if (i2 <= 1) {
                    return;
                }
                j3 = j();
                if (i2 < 0) {
                    return;
                }
                while (true) {
                    int i3 = this.sizeCtl;
                    if (j3 < i3 || (lVarArr = this.a) == null || (length4 = lVarArr.length) >= 1073741824) {
                        return;
                    }
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(length4) | 32768;
                    if (i3 < 0) {
                        if ((i3 >>> 16) != numberOfLeadingZeros || i3 == numberOfLeadingZeros + 1 || i3 == numberOfLeadingZeros + 65535 || (lVarArr2 = this.b) == null || this.transferIndex <= 0) {
                            return;
                        }
                        if (h.c(this, i, i3, i3 + 1)) {
                            m(lVarArr, lVarArr2);
                        }
                    } else if (h.c(this, i, i3, (numberOfLeadingZeros << 16) + 2)) {
                        m(lVarArr, null);
                    }
                    j3 = j();
                }
            }
        }
        int b = ThreadLocalRandom.b();
        if (b == 0) {
            ThreadLocalRandom.c();
            b = ThreadLocalRandom.b();
            z = true;
        }
        boolean z4 = z;
        while (true) {
            boolean z5 = false;
            while (true) {
                c[] cVarArr2 = this.c;
                if (cVarArr2 != null && (length = cVarArr2.length) > 0) {
                    c cVar2 = cVarArr2[(length - 1) & b];
                    if (cVar2 == null) {
                        if (this.cellsBusy == 0) {
                            c cVar3 = new c(j2);
                            if (this.cellsBusy == 0 && h.c(this, l, 0, 1)) {
                                try {
                                    c[] cVarArr3 = this.c;
                                    if (cVarArr3 != null && (length2 = cVarArr3.length) > 0) {
                                        int i4 = (length2 - 1) & b;
                                        if (cVarArr3[i4] == null) {
                                            cVarArr3[i4] = cVar3;
                                            z3 = true;
                                            if (!z3) {
                                                return;
                                            }
                                        }
                                    }
                                    z3 = false;
                                    if (!z3) {
                                    }
                                } finally {
                                }
                            }
                        }
                    } else {
                        if (z4) {
                            j$.sun.misc.a aVar3 = h;
                            long j8 = m;
                            long j9 = cVar2.value;
                            if (aVar3.d(cVar2, j8, j9, j9 + j2)) {
                                return;
                            }
                            if (this.c == cVarArr2 && length < g) {
                                if (!z5) {
                                    z5 = true;
                                } else if (this.cellsBusy == 0 && aVar3.c(this, l, 0, 1)) {
                                    try {
                                        break;
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            z4 = true;
                        }
                        b = ThreadLocalRandom.a(b);
                    }
                    z5 = false;
                    b = ThreadLocalRandom.a(b);
                } else if (this.cellsBusy == 0 && this.c == cVarArr2 && h.c(this, l, 0, 1)) {
                    try {
                        if (this.c == cVarArr2) {
                            c[] cVarArr4 = new c[2];
                            cVarArr4[b & 1] = new c(j2);
                            this.c = cVarArr4;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            return;
                        }
                    } finally {
                    }
                } else {
                    j$.sun.misc.a aVar4 = h;
                    long j10 = k;
                    long j11 = this.baseCount;
                    if (aVar4.d(this, j10, j11, j11 + j2)) {
                        return;
                    }
                }
            }
        }
    }

    static final boolean b(l[] lVarArr, int i2, l lVar) {
        return h.e(lVarArr, (i2 << o) + n, lVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class c(Object obj) {
        Type[] actualTypeArguments;
        if (obj instanceof Comparable) {
            Class<?> cls = obj.getClass();
            if (cls == String.class) {
                return cls;
            }
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces != null) {
                for (Type type : genericInterfaces) {
                    if (type instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) type;
                        if (parameterizedType.getRawType() == Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                            return cls;
                        }
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private final l[] e() {
        int i2;
        while (true) {
            l[] lVarArr = this.a;
            if (lVarArr == null || lVarArr.length == 0) {
                int i3 = this.sizeCtl;
                if (i3 < 0) {
                    Thread.yield();
                } else if (h.c(this, i, i3, -1)) {
                    try {
                        l[] lVarArr2 = this.a;
                        if (lVarArr2 != null) {
                            if (lVarArr2.length == 0) {
                            }
                            this.sizeCtl = i3;
                            return lVarArr2;
                        }
                        if (i3 > 0) {
                            i2 = i3;
                        } else {
                            i2 = 16;
                        }
                        l[] lVarArr3 = new l[i2];
                        this.a = lVarArr3;
                        i3 = i2 - (i2 >>> 2);
                        lVarArr2 = lVarArr3;
                        this.sizeCtl = i3;
                        return lVarArr2;
                    } catch (Throwable th) {
                        this.sizeCtl = i3;
                        throw th;
                    }
                }
            } else {
                return lVarArr;
            }
        }
    }

    static final void h(l[] lVarArr, int i2, l lVar) {
        h.j(lVarArr, (i2 << o) + n, lVar);
    }

    static final int i(int i2) {
        return (i2 ^ (i2 >>> 16)) & Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final l k(l[] lVarArr, int i2) {
        return (l) h.g(lVarArr, (i2 << o) + n);
    }

    private static final int l(int i2) {
        int numberOfLeadingZeros = (-1) >>> Integer.numberOfLeadingZeros(i2 - 1);
        if (numberOfLeadingZeros < 0) {
            return 1;
        }
        if (numberOfLeadingZeros >= 1073741824) {
            return 1073741824;
        }
        return 1 + numberOfLeadingZeros;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r13v12, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r5v17, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r5v22, types: [j$.util.concurrent.l] */
    private final void m(l[] lVarArr, l[] lVarArr2) {
        l[] lVarArr3;
        int i2;
        int i3;
        g gVar;
        ConcurrentHashMap<K, V> concurrentHashMap;
        int i4;
        l rVar;
        l rVar2;
        s sVar;
        int i5;
        ConcurrentHashMap<K, V> concurrentHashMap2 = this;
        l[] lVarArr4 = lVarArr;
        int length = lVarArr4.length;
        int i6 = g;
        int i7 = i6 > 1 ? (length >>> 3) / i6 : length;
        int i8 = i7 < 16 ? 16 : i7;
        if (lVarArr2 == null) {
            try {
                l[] lVarArr5 = new l[length << 1];
                concurrentHashMap2.b = lVarArr5;
                concurrentHashMap2.transferIndex = length;
                lVarArr3 = lVarArr5;
            } catch (Throwable unused) {
                concurrentHashMap2.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            lVarArr3 = lVarArr2;
        }
        int length2 = lVarArr3.length;
        g gVar2 = new g(lVarArr3);
        int i9 = 0;
        int i10 = 0;
        boolean z = true;
        boolean z2 = false;
        while (true) {
            if (z) {
                int i11 = i10 - 1;
                if (i11 >= i9 || z2) {
                    i9 = i9;
                    i10 = i11;
                } else {
                    int i12 = concurrentHashMap2.transferIndex;
                    if (i12 <= 0) {
                        i10 = -1;
                    } else {
                        j$.sun.misc.a aVar = h;
                        long j2 = j;
                        int i13 = i12 > i8 ? i12 - i8 : 0;
                        int i14 = i9;
                        if (aVar.c(this, j2, i12, i13)) {
                            i10 = i12 - 1;
                            i9 = i13;
                        } else {
                            i9 = i14;
                            i10 = i11;
                        }
                    }
                }
                z = false;
            } else {
                int i15 = i9;
                s sVar2 = null;
                if (i10 >= 0 && i10 < length && (i4 = i10 + length) < length2) {
                    l k2 = k(lVarArr4, i10);
                    if (k2 == null) {
                        z = b(lVarArr4, i10, gVar2);
                        concurrentHashMap = concurrentHashMap2;
                        i2 = i8;
                        i3 = length2;
                        gVar = gVar2;
                    } else {
                        int i16 = k2.a;
                        if (i16 == -1) {
                            concurrentHashMap = concurrentHashMap2;
                            i2 = i8;
                            i3 = length2;
                            gVar = gVar2;
                            z = true;
                        } else {
                            synchronized (k2) {
                                try {
                                    if (k(lVarArr4, i10) == k2) {
                                        if (i16 >= 0) {
                                            int i17 = i16 & length;
                                            s sVar3 = k2;
                                            for (s sVar4 = k2.d; sVar4 != null; sVar4 = sVar4.d) {
                                                int i18 = sVar4.a & length;
                                                if (i18 != i17) {
                                                    sVar3 = sVar4;
                                                    i17 = i18;
                                                }
                                            }
                                            if (i17 == 0) {
                                                sVar = null;
                                                sVar2 = sVar3;
                                            } else {
                                                sVar = sVar3;
                                            }
                                            l lVar = k2;
                                            while (lVar != sVar3) {
                                                int i19 = lVar.a;
                                                Object obj = lVar.b;
                                                int i20 = i8;
                                                Object obj2 = lVar.c;
                                                if ((i19 & length) == 0) {
                                                    i5 = length2;
                                                    sVar2 = new l(i19, obj, obj2, sVar2);
                                                } else {
                                                    i5 = length2;
                                                    sVar = new l(i19, obj, obj2, sVar);
                                                }
                                                lVar = lVar.d;
                                                i8 = i20;
                                                length2 = i5;
                                            }
                                            i2 = i8;
                                            i3 = length2;
                                            h(lVarArr3, i10, sVar2);
                                            h(lVarArr3, i4, sVar);
                                            h(lVarArr4, i10, gVar2);
                                            gVar = gVar2;
                                        } else {
                                            i2 = i8;
                                            i3 = length2;
                                            if (k2 instanceof r) {
                                                r rVar3 = (r) k2;
                                                s sVar5 = null;
                                                s sVar6 = null;
                                                l lVar2 = rVar3.f;
                                                int i21 = 0;
                                                int i22 = 0;
                                                s sVar7 = null;
                                                while (lVar2 != null) {
                                                    r rVar4 = rVar3;
                                                    int i23 = lVar2.a;
                                                    g gVar3 = gVar2;
                                                    s sVar8 = new s(i23, lVar2.b, lVar2.c, null, null);
                                                    if ((i23 & length) == 0) {
                                                        sVar8.h = sVar6;
                                                        if (sVar6 == null) {
                                                            sVar2 = sVar8;
                                                        } else {
                                                            sVar6.d = sVar8;
                                                        }
                                                        i21++;
                                                        sVar6 = sVar8;
                                                    } else {
                                                        sVar8.h = sVar5;
                                                        if (sVar5 == null) {
                                                            sVar7 = sVar8;
                                                        } else {
                                                            sVar5.d = sVar8;
                                                        }
                                                        i22++;
                                                        sVar5 = sVar8;
                                                    }
                                                    lVar2 = lVar2.d;
                                                    rVar3 = rVar4;
                                                    gVar2 = gVar3;
                                                }
                                                r rVar5 = rVar3;
                                                g gVar4 = gVar2;
                                                if (i21 <= 6) {
                                                    rVar = p(sVar2);
                                                } else {
                                                    rVar = i22 != 0 ? new r(sVar2) : rVar5;
                                                }
                                                if (i22 <= 6) {
                                                    rVar2 = p(sVar7);
                                                } else {
                                                    rVar2 = i21 != 0 ? new r(sVar7) : rVar5;
                                                }
                                                h(lVarArr3, i10, rVar);
                                                h(lVarArr3, i4, rVar2);
                                                lVarArr4 = lVarArr;
                                                gVar = gVar4;
                                                h(lVarArr4, i10, gVar);
                                            }
                                        }
                                        z = true;
                                    } else {
                                        i2 = i8;
                                        i3 = length2;
                                    }
                                    gVar = gVar2;
                                } finally {
                                }
                            }
                            concurrentHashMap = this;
                        }
                    }
                } else {
                    i2 = i8;
                    i3 = length2;
                    gVar = gVar2;
                    if (z2) {
                        this.b = null;
                        this.a = lVarArr3;
                        this.sizeCtl = (length << 1) - (length >>> 1);
                        return;
                    }
                    concurrentHashMap = this;
                    j$.sun.misc.a aVar2 = h;
                    long j3 = i;
                    int i24 = concurrentHashMap.sizeCtl;
                    int i25 = i10;
                    if (!aVar2.c(this, j3, i24, i24 - 1)) {
                        i10 = i25;
                    } else if (i24 - 2 != ((Integer.numberOfLeadingZeros(length) | 32768) << 16)) {
                        return;
                    } else {
                        i10 = length;
                        z = true;
                        z2 = true;
                    }
                }
                gVar2 = gVar;
                concurrentHashMap2 = concurrentHashMap;
                i9 = i15;
                i8 = i2;
                length2 = i3;
            }
        }
    }

    private final void n(l[] lVarArr, int i2) {
        int length = lVarArr.length;
        if (length < 64) {
            o(length << 1);
            return;
        }
        l k2 = k(lVarArr, i2);
        if (k2 != null && k2.a >= 0) {
            synchronized (k2) {
                try {
                    if (k(lVarArr, i2) == k2) {
                        s sVar = null;
                        l lVar = k2;
                        s sVar2 = null;
                        while (lVar != null) {
                            s sVar3 = new s(lVar.a, lVar.b, lVar.c, null, null);
                            sVar3.h = sVar2;
                            if (sVar2 == null) {
                                sVar = sVar3;
                            } else {
                                sVar2.d = sVar3;
                            }
                            lVar = lVar.d;
                            sVar2 = sVar3;
                        }
                        h(lVarArr, i2, new r(sVar));
                    }
                } finally {
                }
            }
        }
    }

    private final void o(int i2) {
        int l2;
        int i3;
        int length;
        if (i2 >= 536870912) {
            l2 = 1073741824;
        } else {
            l2 = l(i2 + (i2 >>> 1) + 1);
        }
        while (true) {
            int i4 = this.sizeCtl;
            if (i4 >= 0) {
                l[] lVarArr = this.a;
                if (lVarArr != null && (length = lVarArr.length) != 0) {
                    if (l2 > i4 && length < 1073741824) {
                        if (lVarArr == this.a && h.c(this, i, i4, ((Integer.numberOfLeadingZeros(length) | 32768) << 16) + 2)) {
                            m(lVarArr, null);
                        }
                    } else {
                        return;
                    }
                } else {
                    if (i4 > l2) {
                        i3 = i4;
                    } else {
                        i3 = l2;
                    }
                    if (h.c(this, i, i4, -1)) {
                        try {
                            if (this.a == lVarArr) {
                                this.a = new l[i3];
                                i4 = i3 - (i3 >>> 2);
                            }
                        } finally {
                            this.sizeCtl = i4;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.l] */
    static l p(s sVar) {
        l lVar = null;
        l lVar2 = null;
        for (s sVar2 = sVar; sVar2 != null; sVar2 = sVar2.d) {
            l lVar3 = new l(sVar2.a, sVar2.b, sVar2.c);
            if (lVar2 == null) {
                lVar = lVar3;
            } else {
                lVar2.d = lVar3;
            }
            lVar2 = lVar3;
        }
        return lVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        long j2;
        int l2;
        boolean z;
        boolean z2;
        Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j3 = 0;
        long j4 = 0;
        l lVar = null;
        while (true) {
            Object readObject = objectInputStream.readObject();
            Object readObject2 = objectInputStream.readObject();
            j2 = 1;
            if (readObject == null || readObject2 == null) {
                break;
            }
            j4++;
            lVar = new l(i(readObject.hashCode()), readObject, readObject2, lVar);
        }
        if (j4 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j5 = (long) ((((float) j4) / 0.75f) + 1.0d);
        if (j5 >= 1073741824) {
            l2 = 1073741824;
        } else {
            l2 = l((int) j5);
        }
        l[] lVarArr = new l[l2];
        int i2 = l2 - 1;
        while (lVar != null) {
            l lVar2 = lVar.d;
            int i3 = lVar.a;
            int i4 = i3 & i2;
            l k2 = k(lVarArr, i4);
            if (k2 == null) {
                z2 = true;
            } else {
                Object obj2 = lVar.b;
                if (k2.a < 0) {
                    if (((r) k2).e(i3, obj2, lVar.c) == null) {
                        j3 += j2;
                    }
                } else {
                    int i5 = 0;
                    for (l lVar3 = k2; lVar3 != null; lVar3 = lVar3.d) {
                        if (lVar3.a == i3 && ((obj = lVar3.b) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z = false;
                            break;
                        }
                        i5++;
                    }
                    z = true;
                    if (z && i5 >= 8) {
                        long j6 = j3 + 1;
                        lVar.d = k2;
                        l lVar4 = lVar;
                        s sVar = null;
                        s sVar2 = null;
                        while (lVar4 != null) {
                            long j7 = j6;
                            s sVar3 = new s(lVar4.a, lVar4.b, lVar4.c, null, null);
                            sVar3.h = sVar2;
                            if (sVar2 == null) {
                                sVar = sVar3;
                            } else {
                                sVar2.d = sVar3;
                            }
                            lVar4 = lVar4.d;
                            sVar2 = sVar3;
                            j6 = j7;
                        }
                        h(lVarArr, i4, new r(sVar));
                        j3 = j6;
                    } else {
                        z2 = z;
                    }
                }
                z2 = false;
            }
            j2 = 1;
            if (z2) {
                j3++;
                lVar.d = k2;
                h(lVarArr, i4, lVar);
            }
            lVar = lVar2;
        }
        this.a = lVarArr;
        this.sizeCtl = l2 - (l2 >>> 2);
        this.baseCount = j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void writeObject(ObjectOutputStream objectOutputStream) {
        int i2 = 1;
        int i3 = 0;
        while (i2 < 16) {
            i3++;
            i2 <<= 1;
        }
        int i4 = 32 - i3;
        int i5 = i2 - 1;
        o[] oVarArr = new o[16];
        for (int i6 = 0; i6 < 16; i6++) {
            oVarArr[i6] = new ReentrantLock();
        }
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("segments", oVarArr);
        putFields.put("segmentShift", i4);
        putFields.put("segmentMask", i5);
        objectOutputStream.writeFields();
        l[] lVarArr = this.a;
        if (lVarArr != null) {
            q qVar = new q(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a = qVar.a();
                if (a == null) {
                    break;
                }
                objectOutputStream.writeObject(a.b);
                objectOutputStream.writeObject(a.c);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        l k2;
        l lVar;
        l[] lVarArr = this.a;
        long j2 = 0;
        loop0: while (true) {
            int i2 = 0;
            while (lVarArr != null && i2 < lVarArr.length) {
                k2 = k(lVarArr, i2);
                if (k2 == null) {
                    i2++;
                } else {
                    int i3 = k2.a;
                    if (i3 == -1) {
                        break;
                    }
                    synchronized (k2) {
                        try {
                            if (k(lVarArr, i2) == k2) {
                                if (i3 >= 0) {
                                    lVar = k2;
                                } else if (k2 instanceof r) {
                                    lVar = ((r) k2).f;
                                } else {
                                    lVar = null;
                                }
                                while (lVar != null) {
                                    j2--;
                                    lVar = lVar.d;
                                }
                                h(lVarArr, i2, null);
                                i2++;
                            }
                        } finally {
                        }
                    }
                }
            }
            lVarArr = d(lVarArr, k2);
        }
        if (j2 != 0) {
            a(j2, -1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0112, code lost:
        if (r4 == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0114, code lost:
        a(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0118, code lost:
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compute(Object obj, BiFunction biFunction) {
        l lVar;
        s sVar;
        Object obj2;
        Object obj3;
        if (obj != null && biFunction != null) {
            int i2 = i(obj.hashCode());
            l[] lVarArr = this.a;
            int i3 = 0;
            Object obj4 = null;
            int i4 = 0;
            while (true) {
                if (lVarArr != null) {
                    int length = lVarArr.length;
                    if (length != 0) {
                        int i5 = (length - 1) & i2;
                        l k2 = k(lVarArr, i5);
                        if (k2 == null) {
                            m mVar = new m();
                            synchronized (mVar) {
                                try {
                                    if (b(lVarArr, i5, mVar)) {
                                        obj4 = biFunction.apply(obj, null);
                                        if (obj4 != null) {
                                            lVar = new l(i2, obj, obj4);
                                            i4 = 1;
                                        } else {
                                            lVar = null;
                                        }
                                        h(lVarArr, i5, lVar);
                                        i3 = 1;
                                    }
                                } finally {
                                }
                            }
                            if (i3 != 0) {
                            }
                        } else {
                            int i6 = k2.a;
                            if (i6 == -1) {
                                lVarArr = d(lVarArr, k2);
                            } else {
                                synchronized (k2) {
                                    try {
                                        if (k(lVarArr, i5) == k2) {
                                            if (i6 >= 0) {
                                                l lVar2 = null;
                                                l lVar3 = k2;
                                                i3 = 1;
                                                while (true) {
                                                    if (lVar3.a == i2 && ((obj3 = lVar3.b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                        break;
                                                    }
                                                    l lVar4 = lVar3.d;
                                                    if (lVar4 == null) {
                                                        Object apply = biFunction.apply(obj, null);
                                                        if (apply != null) {
                                                            if (lVar3.d == null) {
                                                                lVar3.d = new l(i2, obj, apply);
                                                                obj4 = apply;
                                                                i4 = 1;
                                                            } else {
                                                                throw new IllegalStateException("Recursive update");
                                                            }
                                                        } else {
                                                            obj4 = apply;
                                                        }
                                                    } else {
                                                        i3++;
                                                        lVar2 = lVar3;
                                                        lVar3 = lVar4;
                                                    }
                                                }
                                                Object apply2 = biFunction.apply(obj, lVar3.c);
                                                if (apply2 != null) {
                                                    lVar3.c = apply2;
                                                    obj4 = apply2;
                                                } else {
                                                    l lVar5 = lVar3.d;
                                                    if (lVar2 != null) {
                                                        lVar2.d = lVar5;
                                                    } else {
                                                        h(lVarArr, i5, lVar5);
                                                    }
                                                    obj4 = apply2;
                                                    i4 = -1;
                                                }
                                            } else if (k2 instanceof r) {
                                                r rVar = (r) k2;
                                                s sVar2 = rVar.e;
                                                if (sVar2 != null) {
                                                    sVar = sVar2.b(i2, obj, null);
                                                } else {
                                                    sVar = null;
                                                }
                                                if (sVar == null) {
                                                    obj2 = null;
                                                } else {
                                                    obj2 = sVar.c;
                                                }
                                                Object apply3 = biFunction.apply(obj, obj2);
                                                if (apply3 != null) {
                                                    if (sVar != null) {
                                                        sVar.c = apply3;
                                                    } else {
                                                        rVar.e(i2, obj, apply3);
                                                        i4 = 1;
                                                    }
                                                } else if (sVar != null) {
                                                    if (rVar.f(sVar)) {
                                                        h(lVarArr, i5, p(rVar.f));
                                                    }
                                                    i4 = -1;
                                                }
                                                obj4 = apply3;
                                                i3 = 1;
                                            } else if (k2 instanceof m) {
                                                throw new IllegalStateException("Recursive update");
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                if (i3 != 0) {
                                    if (i3 >= 8) {
                                        n(lVarArr, i5);
                                    }
                                }
                            }
                        }
                    }
                }
                lVarArr = e();
            }
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x00f0, code lost:
        if (r5 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00f2, code lost:
        a(1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00f7, code lost:
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfAbsent(Object obj, Function function) {
        l lVar;
        s b;
        Object obj2;
        Object obj3;
        Object obj4;
        if (obj != null && function != null) {
            int i2 = i(obj.hashCode());
            l[] lVarArr = this.a;
            Object obj5 = null;
            int i3 = 0;
            while (true) {
                if (lVarArr != null) {
                    int length = lVarArr.length;
                    if (length != 0) {
                        int i4 = (length - 1) & i2;
                        l k2 = k(lVarArr, i4);
                        boolean z = true;
                        if (k2 == null) {
                            m mVar = new m();
                            synchronized (mVar) {
                                try {
                                    if (b(lVarArr, i4, mVar)) {
                                        obj5 = function.apply(obj);
                                        if (obj5 != null) {
                                            lVar = new l(i2, obj, obj5);
                                        } else {
                                            lVar = null;
                                        }
                                        h(lVarArr, i4, lVar);
                                        i3 = 1;
                                    }
                                } finally {
                                }
                            }
                            if (i3 != 0) {
                            }
                        } else {
                            int i5 = k2.a;
                            if (i5 == -1) {
                                lVarArr = d(lVarArr, k2);
                            } else if (i5 == i2 && (((obj3 = k2.b) == obj || (obj3 != null && obj.equals(obj3))) && (obj4 = k2.c) != null)) {
                                return obj4;
                            } else {
                                synchronized (k2) {
                                    try {
                                        if (k(lVarArr, i4) == k2) {
                                            if (i5 >= 0) {
                                                l lVar2 = k2;
                                                i3 = 1;
                                                while (true) {
                                                    if (lVar2.a == i2 && ((obj2 = lVar2.b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                        break;
                                                    }
                                                    l lVar3 = lVar2.d;
                                                    if (lVar3 == null) {
                                                        Object apply = function.apply(obj);
                                                        if (apply != null) {
                                                            if (lVar2.d == null) {
                                                                lVar2.d = new l(i2, obj, apply);
                                                                obj5 = apply;
                                                            } else {
                                                                throw new IllegalStateException("Recursive update");
                                                            }
                                                        } else {
                                                            obj5 = apply;
                                                        }
                                                    } else {
                                                        i3++;
                                                        lVar2 = lVar3;
                                                    }
                                                }
                                                obj5 = lVar2.c;
                                            } else if (k2 instanceof r) {
                                                r rVar = (r) k2;
                                                s sVar = rVar.e;
                                                if (sVar != null && (b = sVar.b(i2, obj, null)) != null) {
                                                    obj5 = b.c;
                                                } else {
                                                    obj5 = function.apply(obj);
                                                    if (obj5 != null) {
                                                        rVar.e(i2, obj, obj5);
                                                        i3 = 2;
                                                    }
                                                }
                                                z = false;
                                                i3 = 2;
                                            } else if (k2 instanceof m) {
                                                throw new IllegalStateException("Recursive update");
                                            }
                                        }
                                        z = false;
                                    } finally {
                                    }
                                }
                                if (i3 != 0) {
                                    if (i3 >= 8) {
                                        n(lVarArr, i4);
                                    }
                                    if (!z) {
                                        return obj5;
                                    }
                                }
                            }
                        }
                    }
                }
                lVarArr = e();
            }
        } else {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00aa, code lost:
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        s b;
        Object obj2;
        if (obj != null && biFunction != null) {
            int i2 = i(obj.hashCode());
            l[] lVarArr = this.a;
            int i3 = 0;
            Object obj3 = null;
            int i4 = 0;
            while (true) {
                if (lVarArr != null) {
                    int length = lVarArr.length;
                    if (length != 0) {
                        int i5 = (length - 1) & i2;
                        l k2 = k(lVarArr, i5);
                        if (k2 == null) {
                            break;
                        }
                        int i6 = k2.a;
                        if (i6 == -1) {
                            lVarArr = d(lVarArr, k2);
                        } else {
                            synchronized (k2) {
                                try {
                                    if (k(lVarArr, i5) == k2) {
                                        if (i6 >= 0) {
                                            i4 = 1;
                                            l lVar = null;
                                            l lVar2 = k2;
                                            while (true) {
                                                if (lVar2.a == i2 && ((obj2 = lVar2.b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                l lVar3 = lVar2.d;
                                                if (lVar3 == null) {
                                                    break;
                                                }
                                                i4++;
                                                lVar = lVar2;
                                                lVar2 = lVar3;
                                            }
                                            obj3 = biFunction.apply(obj, lVar2.c);
                                            if (obj3 != null) {
                                                lVar2.c = obj3;
                                            } else {
                                                l lVar4 = lVar2.d;
                                                if (lVar != null) {
                                                    lVar.d = lVar4;
                                                } else {
                                                    h(lVarArr, i5, lVar4);
                                                }
                                                i3 = -1;
                                            }
                                        } else if (k2 instanceof r) {
                                            r rVar = (r) k2;
                                            s sVar = rVar.e;
                                            if (sVar != null && (b = sVar.b(i2, obj, null)) != null) {
                                                obj3 = biFunction.apply(obj, b.c);
                                                if (obj3 != null) {
                                                    b.c = obj3;
                                                } else {
                                                    if (rVar.f(b)) {
                                                        h(lVarArr, i5, p(rVar.f));
                                                    }
                                                    i3 = -1;
                                                }
                                            }
                                            i4 = 2;
                                        } else if (k2 instanceof m) {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i4 != 0) {
                                break;
                            }
                        }
                    }
                }
                lVarArr = e();
            }
            if (i3 != 0) {
                a(i3, i4);
            }
            return obj3;
        }
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        obj.getClass();
        l[] lVarArr = this.a;
        if (lVarArr != null) {
            q qVar = new q(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a = qVar.a();
                if (a == null) {
                    break;
                }
                Object obj2 = a.c;
                if (obj2 != obj) {
                    if (obj2 != null && obj.equals(obj2)) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    final l[] d(l[] lVarArr, l lVar) {
        int i2;
        if (lVar instanceof g) {
            l[] lVarArr2 = ((g) lVar).e;
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(lVarArr.length) | 32768;
            while (true) {
                if (lVarArr2 != this.b || this.a != lVarArr || (i2 = this.sizeCtl) >= 0 || (i2 >>> 16) != numberOfLeadingZeros || i2 == numberOfLeadingZeros + 1 || i2 == 65535 + numberOfLeadingZeros || this.transferIndex <= 0) {
                    break;
                } else if (h.c(this, i, i2, i2 + 1)) {
                    m(lVarArr, lVarArr2);
                    break;
                }
            }
            return lVarArr2;
        }
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.concurrent.b, j$.util.concurrent.e, java.util.Set<java.util.Map$Entry<K, V>>] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        e eVar = this.f;
        if (eVar != null) {
            return eVar;
        }
        ?? r0 = (Set<Map.Entry<K, V>>) new b(this);
        this.f = r0;
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        int length;
        V value;
        V v;
        if (obj != this) {
            if (!(obj instanceof Map)) {
                return false;
            }
            Map map = (Map) obj;
            l[] lVarArr = this.a;
            if (lVarArr == null) {
                length = 0;
            } else {
                length = lVarArr.length;
            }
            q qVar = new q(lVarArr, length, 0, length);
            while (true) {
                l a = qVar.a();
                if (a != null) {
                    Object obj2 = a.c;
                    Object obj3 = map.get(a.b);
                    if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                        break;
                    }
                } else {
                    for (Map.Entry<K, V> entry : map.entrySet()) {
                        K key = entry.getKey();
                        if (key == null || (value = entry.getValue()) == null || (v = get(key)) == null || (value != v && !value.equals(v))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00a5, code lost:
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00b4, code lost:
        a(1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00b9, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Object obj, Object obj2, boolean z) {
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        if (obj != null && obj2 != null) {
            int i2 = i(obj.hashCode());
            l[] lVarArr = this.a;
            int i3 = 0;
            while (true) {
                if (lVarArr != null) {
                    int length = lVarArr.length;
                    if (length != 0) {
                        int i4 = (length - 1) & i2;
                        l k2 = k(lVarArr, i4);
                        if (k2 == null) {
                            if (b(lVarArr, i4, new l(i2, obj, obj2))) {
                                break;
                            }
                        } else {
                            int i5 = k2.a;
                            if (i5 == -1) {
                                lVarArr = d(lVarArr, k2);
                            } else if (z && i5 == i2 && (((obj5 = k2.b) == obj || (obj5 != null && obj.equals(obj5))) && (obj6 = k2.c) != null)) {
                                return obj6;
                            } else {
                                synchronized (k2) {
                                    try {
                                        if (k(lVarArr, i4) == k2) {
                                            if (i5 >= 0) {
                                                i3 = 1;
                                                l lVar = k2;
                                                while (true) {
                                                    if (lVar.a == i2 && ((obj4 = lVar.b) == obj || (obj4 != null && obj.equals(obj4)))) {
                                                        break;
                                                    }
                                                    l lVar2 = lVar.d;
                                                    if (lVar2 == null) {
                                                        lVar.d = new l(i2, obj, obj2);
                                                        break;
                                                    }
                                                    i3++;
                                                    lVar = lVar2;
                                                }
                                                obj3 = lVar.c;
                                                if (!z) {
                                                    lVar.c = obj2;
                                                }
                                            } else if (k2 instanceof r) {
                                                s e = ((r) k2).e(i2, obj, obj2);
                                                if (e != null) {
                                                    Object obj7 = e.c;
                                                    if (!z) {
                                                        e.c = obj2;
                                                    }
                                                    obj3 = obj7;
                                                } else {
                                                    obj3 = null;
                                                }
                                                i3 = 2;
                                            } else if (k2 instanceof m) {
                                                break;
                                            }
                                        }
                                        obj3 = null;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (i3 != 0) {
                                    if (i3 >= 8) {
                                        n(lVarArr, i4);
                                    }
                                    if (obj3 != null) {
                                        return obj3;
                                    }
                                }
                            }
                        }
                    }
                }
                lVarArr = e();
            }
        } else {
            throw null;
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        l[] lVarArr = this.a;
        if (lVarArr != null) {
            q qVar = new q(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a = qVar.a();
                if (a != null) {
                    biConsumer.accept(a.b, a.c);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ae, code lost:
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Object obj, Object obj2, Object obj3) {
        int length;
        int i2;
        l k2;
        boolean z;
        Object obj4;
        s b;
        Object obj5;
        int i3 = i(obj.hashCode());
        l[] lVarArr = this.a;
        while (true) {
            if (lVarArr == null || (length = lVarArr.length) == 0 || (k2 = k(lVarArr, (i2 = (length - 1) & i3))) == null) {
                break;
            }
            int i4 = k2.a;
            if (i4 == -1) {
                lVarArr = d(lVarArr, k2);
            } else {
                synchronized (k2) {
                    try {
                        if (k(lVarArr, i2) == k2) {
                            z = true;
                            if (i4 >= 0) {
                                l lVar = null;
                                l lVar2 = k2;
                                while (true) {
                                    if (lVar2.a == i3 && ((obj5 = lVar2.b) == obj || (obj5 != null && obj.equals(obj5)))) {
                                        break;
                                    }
                                    l lVar3 = lVar2.d;
                                    if (lVar3 == null) {
                                        break;
                                    }
                                    lVar = lVar2;
                                    lVar2 = lVar3;
                                }
                                obj4 = lVar2.c;
                                if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                    if (obj2 != null) {
                                        lVar2.c = obj2;
                                    } else if (lVar != null) {
                                        lVar.d = lVar2.d;
                                    } else {
                                        h(lVarArr, i2, lVar2.d);
                                    }
                                }
                                obj4 = null;
                            } else if (k2 instanceof r) {
                                r rVar = (r) k2;
                                s sVar = rVar.e;
                                if (sVar != null && (b = sVar.b(i3, obj, null)) != null) {
                                    obj4 = b.c;
                                    if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                        if (obj2 != null) {
                                            b.c = obj2;
                                        } else if (rVar.f(b)) {
                                            h(lVarArr, i2, p(rVar.f));
                                        }
                                    }
                                }
                                obj4 = null;
                            } else if (k2 instanceof m) {
                                break;
                            }
                        }
                        z = false;
                        obj4 = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
        return (V) r1.c;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V get(Object obj) {
        int length;
        l k2;
        Object obj2;
        int i2 = i(obj.hashCode());
        l[] lVarArr = this.a;
        if (lVarArr != null && (length = lVarArr.length) > 0 && (k2 = k(lVarArr, (length - 1) & i2)) != null) {
            int i3 = k2.a;
            if (i3 == i2) {
                Object obj3 = k2.b;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    return (V) k2.c;
                }
            } else if (i3 < 0) {
                l a = k2.a(i2, obj);
                if (a == null) {
                    return null;
                }
                return (V) a.c;
            }
            while (true) {
                k2 = k2.d;
                if (k2 == null) {
                    break;
                } else if (k2.a != i2 || ((obj2 = k2.b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                }
            }
        }
        return null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        V v = get(obj);
        if (v != null) {
            return v;
        }
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        l[] lVarArr = this.a;
        int i2 = 0;
        if (lVarArr != null) {
            q qVar = new q(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a = qVar.a();
                if (a == null) {
                    break;
                }
                i2 += a.c.hashCode() ^ a.b.hashCode();
            }
        }
        return i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (j() <= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long j() {
        c[] cVarArr = this.c;
        long j2 = this.baseCount;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    j2 += cVar.value;
                }
            }
        }
        return j2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [j$.util.concurrent.b, java.util.Set<K>, j$.util.concurrent.i] */
    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        i iVar = this.d;
        if (iVar != null) {
            return iVar;
        }
        ?? r0 = (Set<K>) new b(this);
        this.d = r0;
        return r0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00dd, code lost:
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i2;
        s b;
        Object apply;
        Object obj3;
        Object obj4 = obj2;
        if (obj != null && obj4 != null && biFunction != null) {
            int i3 = i(obj.hashCode());
            l[] lVarArr = this.a;
            int i4 = 0;
            Object obj5 = null;
            int i5 = 0;
            while (true) {
                if (lVarArr != null) {
                    int length = lVarArr.length;
                    if (length != 0) {
                        int i6 = (length - 1) & i3;
                        l k2 = k(lVarArr, i6);
                        i2 = 1;
                        if (k2 == null) {
                            if (b(lVarArr, i6, new l(i3, obj, obj4))) {
                                break;
                            }
                        } else {
                            int i7 = k2.a;
                            if (i7 == -1) {
                                lVarArr = d(lVarArr, k2);
                            } else {
                                synchronized (k2) {
                                    try {
                                        if (k(lVarArr, i6) == k2) {
                                            if (i7 >= 0) {
                                                l lVar = null;
                                                l lVar2 = k2;
                                                i4 = 1;
                                                while (true) {
                                                    if (lVar2.a == i3 && ((obj3 = lVar2.b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                        break;
                                                    }
                                                    l lVar3 = lVar2.d;
                                                    if (lVar3 == null) {
                                                        lVar2.d = new l(i3, obj, obj4);
                                                        obj5 = obj4;
                                                        i5 = 1;
                                                        break;
                                                    }
                                                    i4++;
                                                    lVar = lVar2;
                                                    lVar2 = lVar3;
                                                }
                                                Object apply2 = biFunction.apply(lVar2.c, obj4);
                                                if (apply2 != null) {
                                                    lVar2.c = apply2;
                                                    obj5 = apply2;
                                                } else {
                                                    l lVar4 = lVar2.d;
                                                    if (lVar != null) {
                                                        lVar.d = lVar4;
                                                    } else {
                                                        h(lVarArr, i6, lVar4);
                                                    }
                                                    obj5 = apply2;
                                                    i5 = -1;
                                                }
                                            } else if (k2 instanceof r) {
                                                r rVar = (r) k2;
                                                s sVar = rVar.e;
                                                if (sVar == null) {
                                                    b = null;
                                                } else {
                                                    b = sVar.b(i3, obj, null);
                                                }
                                                if (b == null) {
                                                    apply = obj4;
                                                } else {
                                                    apply = biFunction.apply(b.c, obj4);
                                                }
                                                if (apply != null) {
                                                    if (b != null) {
                                                        b.c = apply;
                                                    } else {
                                                        rVar.e(i3, obj, apply);
                                                        i5 = 1;
                                                    }
                                                } else if (b != null) {
                                                    if (rVar.f(b)) {
                                                        h(lVarArr, i6, p(rVar.f));
                                                    }
                                                    i5 = -1;
                                                }
                                                i4 = 2;
                                                obj5 = apply;
                                            } else if (k2 instanceof m) {
                                                break;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (i4 != 0) {
                                    if (i4 >= 8) {
                                        n(lVarArr, i6);
                                    }
                                    i2 = i5;
                                    obj4 = obj5;
                                }
                            }
                        }
                    }
                }
                lVarArr = e();
            }
            if (i2 != 0) {
                a(i2, i4);
            }
            return obj4;
        }
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v) {
        return (V) f(k2, v, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        o(map.size());
        for (Map.Entry<K, V> entry : map.entrySet()) {
            f(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public V putIfAbsent(K k2, V v) {
        return (V) f(k2, v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return (V) g(obj, null, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return g(obj, obj3, obj2) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        l[] lVarArr = this.a;
        if (lVarArr != null) {
            q qVar = new q(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l a = qVar.a();
                if (a != null) {
                    Object obj = a.c;
                    Object obj2 = a.b;
                    do {
                        Object apply = biFunction.apply(obj2, obj);
                        apply.getClass();
                        if (g(obj2, apply, obj) == null) {
                            obj = get(obj2);
                        }
                    } while (obj != null);
                } else {
                    return;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j2 = j();
        if (j2 < 0) {
            return 0;
        }
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j2;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        int length;
        l[] lVarArr = this.a;
        if (lVarArr == null) {
            length = 0;
        } else {
            length = lVarArr.length;
        }
        q qVar = new q(lVarArr, length, 0, length);
        StringBuilder sb = new StringBuilder("{");
        l a = qVar.a();
        if (a != null) {
            while (true) {
                Object obj = a.b;
                Object obj2 = a.c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                a = qVar.a();
                if (a == null) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection<V>, j$.util.concurrent.b, j$.util.concurrent.t] */
    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        t tVar = this.e;
        if (tVar != null) {
            return tVar;
        }
        b bVar = new b(this);
        this.e = bVar;
        return bVar;
    }

    public ConcurrentHashMap(int i2) {
        this(i2, 0.75f, 1);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || g(obj, null, obj2) == null) ? false : true;
    }

    public ConcurrentHashMap(int i2, float f, int i3) {
        if (f > 0.0f && i2 >= 0 && i3 > 0) {
            long j2 = (long) (((i2 < i3 ? i3 : i2) / f) + 1.0d);
            this.sizeCtl = j2 >= 1073741824 ? 1073741824 : l((int) j2);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            return g(obj, obj2, null);
        }
        throw null;
    }
}
