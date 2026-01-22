package defpackage;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: PG */
/* renamed from: odt  reason: default package */
/* loaded from: classes.dex */
public final class odt implements Map, Serializable, ogz {
    public static final odt a;
    public Object[] b;
    public Object[] c;
    public int[] d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    private int[] i;
    private int j;
    private int k;
    private odv l;
    private odu m;
    private ocv n;

    static {
        odt odtVar = new odt(0);
        odtVar.h = true;
        a = odtVar;
    }

    public odt() {
        this(8);
    }

    private final int l() {
        return this.i.length;
    }

    private final int m(Object obj) {
        int i;
        if (obj != null) {
            i = obj.hashCode();
        } else {
            i = 0;
        }
        return (i * (-1640531527)) >>> this.k;
    }

    private final void n(boolean z) {
        int i;
        Object[] objArr = this.c;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.e;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.d;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                int i5 = i3 + 1;
                Object[] objArr2 = this.b;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.i[i4] = i5;
                }
                i3 = i5;
            }
            i2++;
        }
        obr.t(this.b, i3, i);
        if (objArr != null) {
            obr.t(objArr, i3, this.e);
        }
        this.e = i3;
    }

    private final void o(int i) {
        Object[] objArr;
        int d = d();
        int i2 = this.e;
        int i3 = d - i2;
        int i4 = i2 - this.g;
        if (i3 < i && i3 + i4 >= i && i4 >= (d() >> 2)) {
            n(true);
            return;
        }
        int i5 = this.e + i;
        if (i5 >= 0) {
            if (i5 > d()) {
                int i6 = obr.i(d(), i5);
                this.b = obr.w(this.b, i6);
                Object[] objArr2 = this.c;
                if (objArr2 != null) {
                    objArr = obr.w(objArr2, i6);
                } else {
                    objArr = null;
                }
                this.c = objArr;
                int[] copyOf = Arrays.copyOf(this.d, i6);
                ogo.d(copyOf, "copyOf(...)");
                this.d = copyOf;
                int o = obr.o(i6);
                if (o > l()) {
                    q(o);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    private final void p() {
        this.f++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
        r3[r0] = r6;
        r5.d[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q(int i) {
        p();
        int i2 = 0;
        if (this.e > this.g) {
            n(false);
        }
        this.i = new int[i];
        this.k = obr.p(i);
        while (i2 < this.e) {
            int i3 = i2 + 1;
            int m = m(this.b[i2]);
            int i4 = this.j;
            while (true) {
                int[] iArr = this.i;
                if (iArr[m] == 0) {
                    break;
                }
                i4--;
                if (i4 >= 0) {
                    int i5 = m - 1;
                    if (m == 0) {
                        m = l() - 1;
                    } else {
                        m = i5;
                    }
                } else {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
            }
        }
    }

    private final Object writeReplace() {
        if (this.h) {
            return new odx(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int a(Object obj) {
        f();
        while (true) {
            int m = m(obj);
            int i = this.j;
            int i2 = i + i;
            int l = l() >> 1;
            int i3 = 0;
            while (true) {
                int i4 = this.i[m];
                if (i4 <= 0) {
                    if (this.e >= d()) {
                        o(1);
                    } else {
                        int i5 = this.e;
                        int i6 = i5 + 1;
                        this.e = i6;
                        this.b[i5] = obj;
                        this.d[i5] = m;
                        this.i[m] = i6;
                        this.g++;
                        p();
                        if (i3 > this.j) {
                            this.j = i3;
                        }
                        return i5;
                    }
                } else if (ogo.i(this.b[i4 - 1], obj)) {
                    return -i4;
                } else {
                    i3++;
                    if (i3 > ogl.j(i2, l)) {
                        int l2 = l();
                        q(l2 + l2);
                        break;
                    }
                    int i7 = m - 1;
                    if (m == 0) {
                        m = l() - 1;
                    } else {
                        m = i7;
                    }
                }
            }
        }
    }

    public final int b(Object obj) {
        int m = m(obj);
        int i = this.j;
        while (true) {
            int i2 = this.i[m];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (ogo.i(this.b[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            int i4 = m - 1;
            if (m == 0) {
                m = l() - 1;
            } else {
                m = i4;
            }
        }
    }

    public final int c(Object obj) {
        int i = this.e;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.d[i] >= 0) {
                Object[] objArr = this.c;
                ogo.b(objArr);
                if (ogo.i(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        f();
        int i = this.e - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.i[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        obr.t(this.b, 0, this.e);
        Object[] objArr = this.c;
        if (objArr != null) {
            obr.t(objArr, 0, this.e);
        }
        this.g = 0;
        this.e = 0;
        p();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (b(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (c(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d() {
        return this.b.length;
    }

    public final Map e() {
        f();
        this.h = true;
        if (this.g > 0) {
            return this;
        }
        odt odtVar = a;
        ogo.c(odtVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return odtVar;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        odu oduVar = this.m;
        if (oduVar == null) {
            odu oduVar2 = new odu(this);
            this.m = oduVar2;
            return oduVar2;
        }
        return oduVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.g == map.size() && h(map.entrySet())) {
            return true;
        }
        return false;
    }

    public final void f() {
        if (!this.h) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i) {
        obr.s(this.b, i);
        Object[] objArr = this.c;
        if (objArr != null) {
            obr.s(objArr, i);
        }
        int i2 = this.d[i];
        int i3 = this.j;
        int j = ogl.j(i3 + i3, l() >> 1);
        int i4 = 0;
        int i5 = i2;
        while (true) {
            if (i2 == 0) {
                i2 = l() - 1;
            } else {
                i2--;
            }
            i4++;
            if (i4 > this.j) {
                this.i[i5] = 0;
                break;
            }
            int[] iArr = this.i;
            int i6 = iArr[i2];
            if (i6 == 0) {
                iArr[i5] = 0;
                break;
            }
            if (i6 < 0) {
                iArr[i5] = -1;
            } else {
                int i7 = i6 - 1;
                if (((m(this.b[i7]) - i2) & (l() - 1)) >= i4) {
                    this.i[i5] = i6;
                    this.d[i7] = i5;
                }
                j--;
                if (j < 0) {
                    this.i[i5] = -1;
                    break;
                }
            }
            i5 = i2;
            i4 = 0;
            j--;
            if (j < 0) {
            }
        }
        this.d[i] = -1;
        this.g--;
        p();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int b = b(obj);
        if (b < 0) {
            return null;
        }
        Object[] objArr = this.c;
        ogo.b(objArr);
        return objArr[b];
    }

    public final boolean h(Collection collection) {
        ogo.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!i((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i;
        int i2;
        odp odpVar = new odp(this);
        int i3 = 0;
        while (odpVar.hasNext()) {
            int i4 = odpVar.b;
            odt odtVar = odpVar.a;
            if (i4 < odtVar.e) {
                odpVar.b = i4 + 1;
                odpVar.c = i4;
                Object obj = odtVar.b[i4];
                if (obj != null) {
                    i = obj.hashCode();
                } else {
                    i = 0;
                }
                Object[] objArr = odpVar.a.c;
                ogo.b(objArr);
                Object obj2 = objArr[odpVar.c];
                if (obj2 != null) {
                    i2 = obj2.hashCode();
                } else {
                    i2 = 0;
                }
                odpVar.b();
                i3 += i ^ i2;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i3;
    }

    public final boolean i(Map.Entry entry) {
        ogo.e(entry, "entry");
        int b = b(entry.getKey());
        if (b < 0) {
            return false;
        }
        Object[] objArr = this.c;
        ogo.b(objArr);
        return ogo.i(objArr[b], entry.getValue());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.g == 0) {
            return true;
        }
        return false;
    }

    public final boolean j(Object obj) {
        f();
        int b = b(obj);
        if (b < 0) {
            return false;
        }
        g(b);
        return true;
    }

    public final Object[] k() {
        Object[] objArr = this.c;
        if (objArr != null) {
            return objArr;
        }
        Object[] v = obr.v(d());
        this.c = v;
        return v;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        odv odvVar = this.l;
        if (odvVar == null) {
            odv odvVar2 = new odv(this);
            this.l = odvVar2;
            return odvVar2;
        }
        return odvVar;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        f();
        int a2 = a(obj);
        Object[] k = k();
        if (a2 < 0) {
            int i = (-a2) - 1;
            Object obj3 = k[i];
            k[i] = obj2;
            return obj3;
        }
        k[a2] = obj2;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        ogo.e(map, "from");
        f();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            o(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a2 = a(entry.getKey());
                Object[] k = k();
                if (a2 >= 0) {
                    k[a2] = entry.getValue();
                } else {
                    int i = (-a2) - 1;
                    if (!ogo.i(entry.getValue(), k[i])) {
                        k[i] = entry.getValue();
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        f();
        int b = b(obj);
        if (b < 0) {
            return null;
        }
        Object[] objArr = this.c;
        ogo.b(objArr);
        Object obj2 = objArr[b];
        g(b);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.g * 3) + 2);
        sb.append("{");
        odp odpVar = new odp(this);
        int i = 0;
        while (odpVar.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = odpVar.b;
            odt odtVar = odpVar.a;
            if (i2 < odtVar.e) {
                odpVar.b = i2 + 1;
                odpVar.c = i2;
                Object obj = odtVar.b[i2];
                if (obj == odtVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = odpVar.a.c;
                ogo.b(objArr);
                Object obj2 = objArr[odpVar.c];
                if (obj2 == odpVar.a) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                odpVar.b();
                i++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        ocv ocvVar = this.n;
        if (ocvVar == null) {
            ocv ocvVar2 = new ocv(this);
            this.n = ocvVar2;
            return ocvVar2;
        }
        return ocvVar;
    }

    public odt(int i) {
        this.b = obr.v(i);
        this.c = null;
        this.d = new int[i];
        this.i = new int[obr.o(i)];
        this.j = 2;
        this.e = 0;
        this.k = obr.p(l());
    }
}
