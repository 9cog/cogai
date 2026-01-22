package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
/* compiled from: PG */
/* renamed from: lhz  reason: default package */
/* loaded from: classes.dex */
public abstract class lhz extends lgh implements Set, j$.util.Set {
    private static final long serialVersionUID = 912559;
    private transient lgq a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int C(int i) {
        boolean z;
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit += highestOneBit;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        }
        if (max < 1073741824) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "collection too large");
        return 1073741824;
    }

    public static lhx E(int i) {
        hgz.S(i, "expectedSize");
        return new lhx(i);
    }

    public static lhz F(int i, Object... objArr) {
        if (i != 0) {
            if (i != 1) {
                int C = C(i);
                Object[] objArr2 = new Object[C];
                int i2 = C - 1;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    Object obj = objArr[i5];
                    hie.B(obj, i5);
                    int hashCode = obj.hashCode();
                    int E = hgz.E(hashCode);
                    while (true) {
                        int i6 = E & i2;
                        Object obj2 = objArr2[i6];
                        if (obj2 == null) {
                            objArr[i4] = obj;
                            objArr2[i6] = obj;
                            i3 += hashCode;
                            i4++;
                            break;
                        } else if (!obj2.equals(obj)) {
                            E++;
                        }
                    }
                }
                Arrays.fill(objArr, i4, i, (Object) null);
                if (i4 == 1) {
                    return new lmy(Objects.requireNonNull(objArr[0]));
                }
                if (C(i4) < C / 2) {
                    return F(i4, objArr);
                }
                if (O(i4, objArr.length)) {
                    objArr = Arrays.copyOf(objArr, i4);
                }
                return new lmi(objArr, i3, objArr2, i2, i4);
            }
            return new lmy(Objects.requireNonNull(objArr[0]));
        }
        return lmi.a;
    }

    public static lhz G(Collection collection) {
        if ((collection instanceof lhz) && !(collection instanceof SortedSet)) {
            lhz lhzVar = (lhz) collection;
            if (!lhzVar.bs()) {
                return lhzVar;
            }
        }
        Object[] array = collection.toArray();
        return F(array.length, array);
    }

    public static lhz H(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            if (length != 1) {
                return F(length, (Object[]) objArr.clone());
            }
            return new lmy(objArr[0]);
        }
        return lmi.a;
    }

    public static lhz I() {
        return lmi.a;
    }

    public static lhz J(Object obj, Object obj2) {
        return F(2, obj, obj2);
    }

    public static lhz K(Object obj, Object obj2, Object obj3) {
        return F(3, obj, obj2, obj3);
    }

    public static lhz L(Object obj, Object obj2, Object obj3, Object obj4) {
        return F(4, obj, obj2, obj3, obj4);
    }

    public static lhz M(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return F(5, obj, obj2, obj3, obj4, obj5);
    }

    @SafeVarargs
    public static lhz N(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        hgz.ab(true, "the total number of elements must fit in an int");
        int length = objArr.length;
        int i = length + 6;
        Object[] objArr2 = new Object[i];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return F(i, objArr2);
    }

    public static boolean O(int i, int i2) {
        if (i < (i2 >> 1) + (i2 >> 2)) {
            return true;
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public lgq D() {
        return lgq.f(toArray());
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public abstract lnq iterator();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof lhz) && x() && ((lhz) obj).x() && hashCode() != obj.hashCode()) {
            return false;
        }
        return hie.v(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return hie.q(this);
    }

    @Override // defpackage.lgh
    public lgq w() {
        lgq lgqVar = this.a;
        if (lgqVar == null) {
            lgq D = D();
            this.a = D;
            return D;
        }
        return lgqVar;
    }

    @Override // defpackage.lgh
    public Object writeReplace() {
        return new lhy(toArray());
    }

    public boolean x() {
        return false;
    }
}
