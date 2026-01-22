package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class i extends j {

    /* loaded from: classes.dex */
    private static class a extends AbstractList<Short> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final short[] f16806e;

        /* renamed from: f  reason: collision with root package name */
        final int f16807f;

        /* renamed from: g  reason: collision with root package name */
        final int f16808g;

        a(short[] sArr, int i10, int i11) {
            this.f16806e = sArr;
            this.f16807f = i10;
            this.f16808g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Short) && i.d(this.f16806e, ((Short) obj).shortValue(), this.f16807f, this.f16808g) != -1;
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
                    if (this.f16806e[this.f16807f + i10] != aVar.f16806e[aVar.f16807f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Short get(int i10) {
            y4.d.e(i10, size());
            return Short.valueOf(this.f16806e[this.f16807f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16807f; i11 < this.f16808g; i11++) {
                i10 = (i10 * 31) + i.c(this.f16806e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int d10;
            if (!(obj instanceof Short) || (d10 = i.d(this.f16806e, ((Short) obj).shortValue(), this.f16807f, this.f16808g)) < 0) {
                return -1;
            }
            return d10 - this.f16807f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int e10;
            if (!(obj instanceof Short) || (e10 = i.e(this.f16806e, ((Short) obj).shortValue(), this.f16807f, this.f16808g)) < 0) {
                return -1;
            }
            return e10 - this.f16807f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Short set(int i10, Short sh) {
            y4.d.e(i10, size());
            short[] sArr = this.f16806e;
            int i11 = this.f16807f;
            short s9 = sArr[i11 + i10];
            sArr[i11 + i10] = ((Short) y4.d.g(sh)).shortValue();
            return Short.valueOf(s9);
        }

        short[] o() {
            return Arrays.copyOfRange(this.f16806e, this.f16807f, this.f16808g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16808g - this.f16807f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Short> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            short[] sArr = this.f16806e;
            int i12 = this.f16807f;
            return new a(sArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 6);
            sb.append('[');
            sb.append((int) this.f16806e[this.f16807f]);
            int i10 = this.f16807f;
            while (true) {
                i10++;
                if (i10 >= this.f16808g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append((int) this.f16806e[i10]);
            }
        }
    }

    public static int c(short s9) {
        return s9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(short[] sArr, short s9, int i10, int i11) {
        while (i10 < i11) {
            if (sArr[i10] == s9) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(short[] sArr, short s9, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            if (sArr[i12] == s9) {
                return i12;
            }
        }
        return -1;
    }

    public static short[] f(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 < length; i10++) {
            sArr[i10] = ((Number) y4.d.g(array[i10])).shortValue();
        }
        return sArr;
    }
}
