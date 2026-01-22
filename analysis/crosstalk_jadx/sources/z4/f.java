package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class f extends g {

    /* loaded from: classes.dex */
    private static class a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final int[] f16800e;

        /* renamed from: f  reason: collision with root package name */
        final int f16801f;

        /* renamed from: g  reason: collision with root package name */
        final int f16802g;

        a(int[] iArr, int i10, int i11) {
            this.f16800e = iArr;
            this.f16801f = i10;
            this.f16802g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && f.d(this.f16800e, ((Integer) obj).intValue(), this.f16801f, this.f16802g) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                int size = size();
                if (aVar.size() != size) {
                    return false;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f16800e[this.f16801f + i10] != aVar.f16800e[aVar.f16801f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Integer get(int i10) {
            y4.d.e(i10, size());
            return Integer.valueOf(this.f16800e[this.f16801f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16801f; i11 < this.f16802g; i11++) {
                i10 = (i10 * 31) + f.c(this.f16800e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int d10;
            if (!(obj instanceof Integer) || (d10 = f.d(this.f16800e, ((Integer) obj).intValue(), this.f16801f, this.f16802g)) < 0) {
                return -1;
            }
            return d10 - this.f16801f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int e10;
            if (!(obj instanceof Integer) || (e10 = f.e(this.f16800e, ((Integer) obj).intValue(), this.f16801f, this.f16802g)) < 0) {
                return -1;
            }
            return e10 - this.f16801f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Integer set(int i10, Integer num) {
            y4.d.e(i10, size());
            int[] iArr = this.f16800e;
            int i11 = this.f16801f;
            int i12 = iArr[i11 + i10];
            iArr[i11 + i10] = ((Integer) y4.d.g(num)).intValue();
            return Integer.valueOf(i12);
        }

        int[] o() {
            return Arrays.copyOfRange(this.f16800e, this.f16801f, this.f16802g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16802g - this.f16801f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            int[] iArr = this.f16800e;
            int i12 = this.f16801f;
            return new a(iArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append(this.f16800e[this.f16801f]);
            int i10 = this.f16801f;
            while (true) {
                i10++;
                if (i10 >= this.f16802g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f16800e[i10]);
            }
        }
    }

    public static int c(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(int[] iArr, int i10, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(int[] iArr, int i10, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (iArr[i13] == i10) {
                return i13;
            }
        }
        return -1;
    }

    public static int[] f(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = ((Number) y4.d.g(array[i10])).intValue();
        }
        return iArr;
    }
}
