package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class h {

    /* loaded from: classes.dex */
    private static class a extends AbstractList<Long> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final long[] f16803e;

        /* renamed from: f  reason: collision with root package name */
        final int f16804f;

        /* renamed from: g  reason: collision with root package name */
        final int f16805g;

        a(long[] jArr, int i10, int i11) {
            this.f16803e = jArr;
            this.f16804f = i10;
            this.f16805g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Long) && h.d(this.f16803e, ((Long) obj).longValue(), this.f16804f, this.f16805g) != -1;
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
                    if (this.f16803e[this.f16804f + i10] != aVar.f16803e[aVar.f16804f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Long get(int i10) {
            y4.d.e(i10, size());
            return Long.valueOf(this.f16803e[this.f16804f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16804f; i11 < this.f16805g; i11++) {
                i10 = (i10 * 31) + h.c(this.f16803e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int d10;
            if (!(obj instanceof Long) || (d10 = h.d(this.f16803e, ((Long) obj).longValue(), this.f16804f, this.f16805g)) < 0) {
                return -1;
            }
            return d10 - this.f16804f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int e10;
            if (!(obj instanceof Long) || (e10 = h.e(this.f16803e, ((Long) obj).longValue(), this.f16804f, this.f16805g)) < 0) {
                return -1;
            }
            return e10 - this.f16804f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Long set(int i10, Long l10) {
            y4.d.e(i10, size());
            long[] jArr = this.f16803e;
            int i11 = this.f16804f;
            long j10 = jArr[i11 + i10];
            jArr[i11 + i10] = ((Long) y4.d.g(l10)).longValue();
            return Long.valueOf(j10);
        }

        long[] o() {
            return Arrays.copyOfRange(this.f16803e, this.f16804f, this.f16805g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16805g - this.f16804f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            long[] jArr = this.f16803e;
            int i12 = this.f16804f;
            return new a(jArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 10);
            sb.append('[');
            sb.append(this.f16803e[this.f16804f]);
            int i10 = this.f16804f;
            while (true) {
                i10++;
                if (i10 >= this.f16805g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f16803e[i10]);
            }
        }
    }

    public static int c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(long[] jArr, long j10, int i10, int i11) {
        while (i10 < i11) {
            if (jArr[i10] == j10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(long[] jArr, long j10, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            if (jArr[i12] == j10) {
                return i12;
            }
        }
        return -1;
    }

    public static long[] f(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            jArr[i10] = ((Number) y4.d.g(array[i10])).longValue();
        }
        return jArr;
    }
}
