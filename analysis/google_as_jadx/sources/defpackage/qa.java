package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
/* compiled from: PG */
/* renamed from: qa  reason: default package */
/* loaded from: classes.dex */
public class qa {
    public int[] d;
    public Object[] e;
    public int f;

    public qa() {
        this((byte[]) null);
    }

    private final int h(Object obj, int i) {
        int i2 = this.f;
        if (i2 == 0) {
            return -1;
        }
        int a = qd.a(this.d, i2, i);
        if (a < 0) {
            return a;
        }
        if (ogo.i(obj, this.e[a + a])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.d[i3] == i) {
            if (ogo.i(obj, this.e[i3 + i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.d[i4] == i; i4--) {
            if (ogo.i(obj, this.e[i4 + i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    private final int i() {
        int i = this.f;
        if (i == 0) {
            return -1;
        }
        int a = qd.a(this.d, i, 0);
        if (a < 0) {
            return a;
        }
        if (this.e[a + a] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.d[i2] == 0) {
            if (this.e[i2 + i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.d[i3] == 0; i3--) {
            if (this.e[i3 + i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final int a(Object obj) {
        int i = this.f;
        int i2 = i + i;
        Object[] objArr = this.e;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (ogo.i(obj, objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final int b(Object obj) {
        if (obj == null) {
            return i();
        }
        return h(obj, obj.hashCode());
    }

    public final Object c(int i) {
        if (i < 0 || i >= this.f) {
            kr.z(a.ak(i, "Expected index to be within 0..size()-1, but was "));
        }
        return this.e[i + i];
    }

    public final void clear() {
        if (this.f > 0) {
            this.d = qd.a;
            this.e = qd.c;
            this.f = 0;
        }
    }

    public final boolean containsKey(Object obj) {
        if (b(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final Object d(int i) {
        if (i < 0 || i >= this.f) {
            kr.z(a.ak(i, "Expected index to be within 0..size()-1, but was "));
        }
        Object[] objArr = this.e;
        int i2 = i + i;
        Object obj = objArr[i2 + 1];
        int i3 = this.f;
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.d;
            int length = iArr.length;
            int i5 = 8;
            if (length > 8 && i3 < length / 3) {
                if (i3 > 8) {
                    i5 = i3 + (i3 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i5);
                ogo.d(copyOf, "copyOf(...)");
                this.d = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.e, i5 + i5);
                ogo.d(copyOf2, "copyOf(...)");
                this.e = copyOf2;
                if (i3 == this.f) {
                    if (i > 0) {
                        obr.aZ(iArr, this.d, 0, 0, i);
                        obr.ba(objArr, this.e, 0, 0, i2);
                    }
                    if (i < i4) {
                        int i6 = i + 1;
                        obr.aZ(iArr, this.d, i, i6, i3);
                        obr.ba(objArr, this.e, i2, i6 + i6, i3 + i3);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i < i4) {
                    int i7 = i + 1;
                    obr.aZ(iArr, iArr, i, i7, i3);
                    Object[] objArr2 = this.e;
                    obr.ba(objArr2, objArr2, i2, i7 + i7, i3 + i3);
                }
                Object[] objArr3 = this.e;
                int i8 = i4 + i4;
                objArr3[i8] = null;
                objArr3[i8 + 1] = null;
            }
            if (i3 == this.f) {
                this.f = i4;
            } else {
                throw new ConcurrentModificationException();
            }
        }
        return obj;
    }

    public final Object e(int i, Object obj) {
        if (i < 0 || i >= this.f) {
            kr.z(a.ak(i, "Expected index to be within 0..size()-1, but was "));
        }
        Object[] objArr = this.e;
        int i2 = i + i + 1;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof qa) {
                int i = this.f;
                qa qaVar = (qa) obj;
                if (i != qaVar.f) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    Object c = c(i2);
                    Object f = f(i2);
                    Object obj2 = qaVar.get(c);
                    if (f == null) {
                        if (obj2 != null || !qaVar.containsKey(c)) {
                            return false;
                        }
                    } else if (!ogo.i(f, obj2)) {
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof Map) || this.f != ((Map) obj).size()) {
                return false;
            } else {
                int i3 = this.f;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object c2 = c(i4);
                    Object f2 = f(i4);
                    Map map = (Map) obj;
                    Object obj3 = map.get(c2);
                    if (f2 == null) {
                        if (obj3 != null || !map.containsKey(c2)) {
                            return false;
                        }
                    } else if (!ogo.i(f2, obj3)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        if (i < 0 || i >= this.f) {
            kr.z(a.ak(i, "Expected index to be within 0..size()-1, but was "));
        }
        return this.e[i + i + 1];
    }

    public final void g(int i) {
        int i2 = this.f;
        int[] iArr = this.d;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, i);
            ogo.d(copyOf, "copyOf(...)");
            this.d = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.e, i + i);
            ogo.d(copyOf2, "copyOf(...)");
            this.e = copyOf2;
        }
        if (this.f == i2) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final Object get(Object obj) {
        int b = b(obj);
        if (b >= 0) {
            return this.e[b + b + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int b = b(obj);
        if (b >= 0) {
            return this.e[b + b + 1];
        }
        return obj2;
    }

    public final int hashCode() {
        int i;
        int[] iArr = this.d;
        Object[] objArr = this.e;
        int i2 = this.f;
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            int i6 = iArr[i4];
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i5 += i ^ i6;
            i4++;
            i3 += 2;
        }
        return i5;
    }

    public final boolean isEmpty() {
        if (this.f <= 0) {
            return true;
        }
        return false;
    }

    public final Object put(Object obj, Object obj2) {
        int i;
        int i2;
        int i3 = this.f;
        if (obj != null) {
            i = obj.hashCode();
        } else {
            i = 0;
        }
        if (obj != null) {
            i2 = h(obj, i);
        } else {
            i2 = i();
        }
        if (i2 >= 0) {
            int i4 = i2 + i2 + 1;
            Object[] objArr = this.e;
            Object obj3 = objArr[i4];
            objArr[i4] = obj2;
            return obj3;
        }
        int i5 = ~i2;
        int[] iArr = this.d;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i6);
            ogo.d(copyOf, "copyOf(...)");
            this.d = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.e, i6 + i6);
            ogo.d(copyOf2, "copyOf(...)");
            this.e = copyOf2;
            if (i3 != this.f) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.d;
            int i7 = i5 + 1;
            obr.aZ(iArr2, iArr2, i7, i5, i3);
            Object[] objArr2 = this.e;
            int i8 = this.f;
            obr.ba(objArr2, objArr2, i7 + i7, i5 + i5, i8 + i8);
        }
        int i9 = this.f;
        if (i3 == i9) {
            int[] iArr3 = this.d;
            if (i5 < iArr3.length) {
                iArr3[i5] = i;
                Object[] objArr3 = this.e;
                int i10 = i5 + i5;
                objArr3[i10] = obj;
                objArr3[i10 + 1] = obj2;
                this.f = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public final Object remove(Object obj) {
        int b = b(obj);
        if (b >= 0) {
            return d(b);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int b = b(obj);
        if (b >= 0) {
            return e(b, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f * 28);
        sb.append('{');
        int i = this.f;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object c = c(i2);
            if (c != sb) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public qa(int i) {
        this.d = i == 0 ? qd.a : new int[i];
        this.e = i == 0 ? qd.c : new Object[i + i];
    }

    public final boolean remove(Object obj, Object obj2) {
        int b = b(obj);
        if (b < 0 || !ogo.i(obj2, f(b))) {
            return false;
        }
        d(b);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int b = b(obj);
        if (b < 0 || !ogo.i(obj2, f(b))) {
            return false;
        }
        e(b, obj3);
        return true;
    }

    public /* synthetic */ qa(byte[] bArr) {
        this(0);
    }
}
