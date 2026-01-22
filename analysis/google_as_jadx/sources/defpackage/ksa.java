package defpackage;

import java.util.AbstractMap;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ksa  reason: default package */
/* loaded from: classes.dex */
public final class ksa extends AbstractMap implements Cloneable {
    int a;
    public Object[] b;

    private final int e(Object obj) {
        int i = this.a;
        int i2 = i + i;
        Object[] objArr = this.b;
        for (int i3 = 0; i3 < i2; i3 += 2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 == null) {
                    return i3;
                }
            } else if (obj.equals(obj2)) {
                return i3;
            }
        }
        return -2;
    }

    private final Object f(int i) {
        if (i < 0) {
            return null;
        }
        return this.b[i];
    }

    private final void g(int i, Object obj, Object obj2) {
        Object[] objArr = this.b;
        objArr[i] = obj;
        objArr[i + 1] = obj2;
    }

    @Override // java.util.AbstractMap
    /* renamed from: a */
    public final ksa clone() {
        try {
            ksa ksaVar = (ksa) super.clone();
            Object[] objArr = this.b;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                ksaVar.b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return ksaVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final Object b(int i) {
        if (i >= 0 && i < this.a) {
            return f(i + i + 1);
        }
        return null;
    }

    public final Object c(int i) {
        int i2 = this.a;
        int i3 = i2 + i2;
        if (i < 0 || i >= i3) {
            return null;
        }
        Object f = f(i + 1);
        Object[] objArr = this.b;
        int i4 = (i3 - i) - 2;
        if (i4 != 0) {
            System.arraycopy(objArr, i + 2, objArr, i, i4);
        }
        this.a--;
        g(i3 - 2, null, null);
        return f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.a = 0;
        this.b = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (e(obj) != -2) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i = this.a;
        int i2 = i + i;
        Object[] objArr = this.b;
        for (int i3 = 1; i3 < i2; i3 += 2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else if (obj.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    public final Object d(int i, Object obj) {
        int i2 = this.a;
        if (i >= 0 && i < i2) {
            int i3 = i + i + 1;
            Object f = f(i3);
            this.b[i3] = obj;
            return f;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new krz(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return f(e(obj) + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int length;
        int e = e(obj) >> 1;
        if (e == -1) {
            e = this.a;
        }
        if (e >= 0) {
            int i = e + 1;
            if (i >= 0) {
                Object[] objArr = this.b;
                if (objArr == null) {
                    length = 0;
                } else {
                    length = objArr.length;
                }
                int i2 = i + i;
                if (i2 > length) {
                    int i3 = (length >> 1) * 3;
                    int i4 = i3 + 1;
                    if (i4 % 2 != 0) {
                        i4 = i3 + 2;
                    }
                    int i5 = this.a;
                    if (i4 >= i2) {
                        i2 = i4;
                    }
                    if (i5 == 0 || i2 != objArr.length) {
                        Object[] objArr2 = new Object[i2];
                        this.b = objArr2;
                        if (i5 != 0) {
                            System.arraycopy(objArr, 0, objArr2, 0, i5 + i5);
                        }
                    }
                }
                int i6 = e + e;
                Object f = f(i6 + 1);
                g(i6, obj, obj2);
                if (i > this.a) {
                    this.a = i;
                }
                return f;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return c(e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.a;
    }
}
