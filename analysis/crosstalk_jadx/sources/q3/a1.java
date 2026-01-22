package q3;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a1 extends AbstractMap implements Serializable {

    /* renamed from: n  reason: collision with root package name */
    private static final Object f12794n = new Object();

    /* renamed from: e  reason: collision with root package name */
    private transient Object f12795e;

    /* renamed from: f  reason: collision with root package name */
    transient int[] f12796f;

    /* renamed from: g  reason: collision with root package name */
    transient Object[] f12797g;

    /* renamed from: h  reason: collision with root package name */
    transient Object[] f12798h;

    /* renamed from: i  reason: collision with root package name */
    private transient int f12799i;

    /* renamed from: j  reason: collision with root package name */
    private transient int f12800j;

    /* renamed from: k  reason: collision with root package name */
    private transient Set f12801k;

    /* renamed from: l  reason: collision with root package name */
    private transient Set f12802l;

    /* renamed from: m  reason: collision with root package name */
    private transient Collection f12803m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(int i10) {
        m(12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object h(a1 a1Var) {
        Object obj = a1Var.f12795e;
        obj.getClass();
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int p() {
        return (1 << (this.f12799i & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int q(Object obj) {
        if (o()) {
            return -1;
        }
        int a10 = c1.a(obj);
        int p10 = p();
        Object obj2 = this.f12795e;
        obj2.getClass();
        int c10 = b1.c(obj2, a10 & p10);
        if (c10 != 0) {
            int i10 = ~p10;
            int i11 = a10 & i10;
            do {
                int i12 = c10 - 1;
                int[] iArr = this.f12796f;
                iArr.getClass();
                int i13 = iArr[i12];
                if ((i13 & i10) == i11) {
                    Object[] objArr = this.f12797g;
                    objArr.getClass();
                    if (r.a(obj, objArr[i12])) {
                        return i12;
                    }
                }
                c10 = i13 & p10;
            } while (c10 != 0);
            return -1;
        }
        return -1;
    }

    private final int r(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object d10 = b1.d(i11);
        if (i13 != 0) {
            b1.e(d10, i12 & i14, i13 + 1);
        }
        Object obj = this.f12795e;
        obj.getClass();
        int[] iArr = this.f12796f;
        iArr.getClass();
        for (int i15 = 0; i15 <= i10; i15++) {
            int c10 = b1.c(obj, i15);
            while (c10 != 0) {
                int i16 = c10 - 1;
                int i17 = iArr[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int c11 = b1.c(d10, i19);
                b1.e(d10, i19, c10);
                iArr[i16] = ((~i14) & i18) | (c11 & i14);
                c10 = i17 & i10;
            }
        }
        this.f12795e = d10;
        t(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(Object obj) {
        if (o()) {
            return f12794n;
        }
        int p10 = p();
        Object obj2 = this.f12795e;
        obj2.getClass();
        int[] iArr = this.f12796f;
        iArr.getClass();
        Object[] objArr = this.f12797g;
        objArr.getClass();
        int b10 = b1.b(obj, null, p10, obj2, iArr, objArr, null);
        if (b10 == -1) {
            return f12794n;
        }
        Object[] objArr2 = this.f12798h;
        objArr2.getClass();
        Object obj3 = objArr2[b10];
        n(b10, p10);
        this.f12800j--;
        l();
        return obj3;
    }

    private final void t(int i10) {
        this.f12799i = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f12799i & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (o()) {
            return;
        }
        l();
        Map j10 = j();
        if (j10 == null) {
            Object[] objArr = this.f12797g;
            objArr.getClass();
            Arrays.fill(objArr, 0, this.f12800j, (Object) null);
            Object[] objArr2 = this.f12798h;
            objArr2.getClass();
            Arrays.fill(objArr2, 0, this.f12800j, (Object) null);
            Object obj = this.f12795e;
            obj.getClass();
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            int[] iArr = this.f12796f;
            iArr.getClass();
            Arrays.fill(iArr, 0, this.f12800j, 0);
        } else {
            this.f12799i = k2.a(size(), 3, 1073741823);
            j10.clear();
            this.f12795e = null;
        }
        this.f12800j = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map j10 = j();
        return j10 != null ? j10.containsKey(obj) : q(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map j10 = j();
        if (j10 == null) {
            for (int i10 = 0; i10 < this.f12800j; i10++) {
                Object[] objArr = this.f12798h;
                objArr.getClass();
                if (r.a(obj, objArr[i10])) {
                    return true;
                }
            }
            return false;
        }
        return j10.containsValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int e() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f12802l;
        if (set == null) {
            u0 u0Var = new u0(this);
            this.f12802l = u0Var;
            return u0Var;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int f(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f12800j) {
            return i11;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map j10 = j();
        if (j10 != null) {
            return j10.get(obj);
        }
        int q10 = q(obj);
        if (q10 == -1) {
            return null;
        }
        Object[] objArr = this.f12798h;
        objArr.getClass();
        return objArr[q10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map j() {
        Object obj = this.f12795e;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f12801k;
        if (set == null) {
            x0 x0Var = new x0(this);
            this.f12801k = x0Var;
            return x0Var;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l() {
        this.f12799i += 32;
    }

    final void m(int i10) {
        this.f12799i = k2.a(12, 1, 1073741823);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void n(int i10, int i11) {
        Object obj = this.f12795e;
        obj.getClass();
        int[] iArr = this.f12796f;
        iArr.getClass();
        Object[] objArr = this.f12797g;
        objArr.getClass();
        Object[] objArr2 = this.f12798h;
        objArr2.getClass();
        int size = size() - 1;
        if (i10 >= size) {
            objArr[i10] = null;
            objArr2[i10] = null;
            iArr[i10] = 0;
            return;
        }
        Object obj2 = objArr[size];
        objArr[i10] = obj2;
        objArr2[i10] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        iArr[i10] = iArr[size];
        iArr[size] = 0;
        int a10 = c1.a(obj2) & i11;
        int c10 = b1.c(obj, a10);
        int i12 = size + 1;
        if (c10 == i12) {
            b1.e(obj, a10, i10 + 1);
            return;
        }
        while (true) {
            int i13 = c10 - 1;
            int i14 = iArr[i13];
            int i15 = i14 & i11;
            if (i15 == i12) {
                iArr[i13] = ((i10 + 1) & i11) | (i14 & (~i11));
                return;
            }
            c10 = i15;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean o() {
        return this.f12795e == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int length;
        int min;
        if (o()) {
            w.e(o(), "Arrays already allocated");
            int i10 = this.f12799i;
            int max = Math.max(i10 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f12795e = b1.d(max2);
            t(max2 - 1);
            this.f12796f = new int[i10];
            this.f12797g = new Object[i10];
            this.f12798h = new Object[i10];
        }
        Map j10 = j();
        if (j10 != null) {
            return j10.put(obj, obj2);
        }
        int[] iArr = this.f12796f;
        iArr.getClass();
        Object[] objArr = this.f12797g;
        objArr.getClass();
        Object[] objArr2 = this.f12798h;
        objArr2.getClass();
        int i11 = this.f12800j;
        int i12 = i11 + 1;
        int a10 = c1.a(obj);
        int p10 = p();
        int i13 = a10 & p10;
        Object obj3 = this.f12795e;
        obj3.getClass();
        int c10 = b1.c(obj3, i13);
        if (c10 == 0) {
            if (i12 <= p10) {
                Object obj4 = this.f12795e;
                obj4.getClass();
                b1.e(obj4, i13, i12);
                int[] iArr2 = this.f12796f;
                iArr2.getClass();
                length = iArr2.length;
                if (i12 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                    int[] iArr3 = this.f12796f;
                    iArr3.getClass();
                    this.f12796f = Arrays.copyOf(iArr3, min);
                    Object[] objArr3 = this.f12797g;
                    objArr3.getClass();
                    this.f12797g = Arrays.copyOf(objArr3, min);
                    Object[] objArr4 = this.f12798h;
                    objArr4.getClass();
                    this.f12798h = Arrays.copyOf(objArr4, min);
                }
                int[] iArr4 = this.f12796f;
                iArr4.getClass();
                iArr4[i11] = (~p10) & a10;
                Object[] objArr5 = this.f12797g;
                objArr5.getClass();
                objArr5[i11] = obj;
                Object[] objArr6 = this.f12798h;
                objArr6.getClass();
                objArr6[i11] = obj2;
                this.f12800j = i12;
                l();
                return null;
            }
            p10 = r(p10, b1.a(p10), a10, i11);
            int[] iArr22 = this.f12796f;
            iArr22.getClass();
            length = iArr22.length;
            if (i12 > length) {
                int[] iArr32 = this.f12796f;
                iArr32.getClass();
                this.f12796f = Arrays.copyOf(iArr32, min);
                Object[] objArr32 = this.f12797g;
                objArr32.getClass();
                this.f12797g = Arrays.copyOf(objArr32, min);
                Object[] objArr42 = this.f12798h;
                objArr42.getClass();
                this.f12798h = Arrays.copyOf(objArr42, min);
            }
            int[] iArr42 = this.f12796f;
            iArr42.getClass();
            iArr42[i11] = (~p10) & a10;
            Object[] objArr52 = this.f12797g;
            objArr52.getClass();
            objArr52[i11] = obj;
            Object[] objArr62 = this.f12798h;
            objArr62.getClass();
            objArr62[i11] = obj2;
            this.f12800j = i12;
            l();
            return null;
        }
        int i14 = ~p10;
        int i15 = a10 & i14;
        int i16 = 0;
        while (true) {
            int i17 = c10 - 1;
            int i18 = iArr[i17];
            int i19 = i18 & i14;
            if (i19 == i15 && r.a(obj, objArr[i17])) {
                Object obj5 = objArr2[i17];
                objArr2[i17] = obj2;
                return obj5;
            }
            int i20 = i18 & p10;
            i16++;
            if (i20 != 0) {
                c10 = i20;
            } else if (i16 >= 9) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(p() + 1, 1.0f);
                int e10 = e();
                while (e10 >= 0) {
                    Object[] objArr7 = this.f12797g;
                    objArr7.getClass();
                    Object obj6 = objArr7[e10];
                    Object[] objArr8 = this.f12798h;
                    objArr8.getClass();
                    linkedHashMap.put(obj6, objArr8[e10]);
                    e10 = f(e10);
                }
                this.f12795e = linkedHashMap;
                this.f12796f = null;
                this.f12797g = null;
                this.f12798h = null;
                l();
                return linkedHashMap.put(obj, obj2);
            } else if (i12 <= p10) {
                iArr[i17] = (i12 & p10) | i19;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map j10 = j();
        if (j10 != null) {
            return j10.remove(obj);
        }
        Object s9 = s(obj);
        if (s9 == f12794n) {
            return null;
        }
        return s9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map j10 = j();
        return j10 != null ? j10.size() : this.f12800j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f12803m;
        if (collection == null) {
            z0 z0Var = new z0(this);
            this.f12803m = z0Var;
            return z0Var;
        }
        return collection;
    }
}
