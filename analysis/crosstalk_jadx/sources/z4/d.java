package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class d extends e {

    /* loaded from: classes.dex */
    private static class a extends AbstractList<Float> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final float[] f16797e;

        /* renamed from: f  reason: collision with root package name */
        final int f16798f;

        /* renamed from: g  reason: collision with root package name */
        final int f16799g;

        a(float[] fArr, int i10, int i11) {
            this.f16797e = fArr;
            this.f16798f = i10;
            this.f16799g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Float) && d.d(this.f16797e, ((Float) obj).floatValue(), this.f16798f, this.f16799g) != -1;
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
                    if (this.f16797e[this.f16798f + i10] != aVar.f16797e[aVar.f16798f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Float get(int i10) {
            y4.d.e(i10, size());
            return Float.valueOf(this.f16797e[this.f16798f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16798f; i11 < this.f16799g; i11++) {
                i10 = (i10 * 31) + d.c(this.f16797e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int d10;
            if (!(obj instanceof Float) || (d10 = d.d(this.f16797e, ((Float) obj).floatValue(), this.f16798f, this.f16799g)) < 0) {
                return -1;
            }
            return d10 - this.f16798f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int e10;
            if (!(obj instanceof Float) || (e10 = d.e(this.f16797e, ((Float) obj).floatValue(), this.f16798f, this.f16799g)) < 0) {
                return -1;
            }
            return e10 - this.f16798f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Float set(int i10, Float f10) {
            y4.d.e(i10, size());
            float[] fArr = this.f16797e;
            int i11 = this.f16798f;
            float f11 = fArr[i11 + i10];
            fArr[i11 + i10] = ((Float) y4.d.g(f10)).floatValue();
            return Float.valueOf(f11);
        }

        float[] o() {
            return Arrays.copyOfRange(this.f16797e, this.f16798f, this.f16799g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16799g - this.f16798f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Float> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            float[] fArr = this.f16797e;
            int i12 = this.f16798f;
            return new a(fArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f16797e[this.f16798f]);
            int i10 = this.f16798f;
            while (true) {
                i10++;
                if (i10 >= this.f16799g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f16797e[i10]);
            }
        }
    }

    public static int c(float f10) {
        return Float.valueOf(f10).hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(float[] fArr, float f10, int i10, int i11) {
        while (i10 < i11) {
            if (fArr[i10] == f10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(float[] fArr, float f10, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            if (fArr[i12] == f10) {
                return i12;
            }
        }
        return -1;
    }

    public static float[] f(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        float[] fArr = new float[length];
        for (int i10 = 0; i10 < length; i10++) {
            fArr[i10] = ((Number) y4.d.g(array[i10])).floatValue();
        }
        return fArr;
    }
}
