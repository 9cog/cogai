package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    static final Pattern f16793a = c();

    /* loaded from: classes.dex */
    private static class a extends AbstractList<Double> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final double[] f16794e;

        /* renamed from: f  reason: collision with root package name */
        final int f16795f;

        /* renamed from: g  reason: collision with root package name */
        final int f16796g;

        a(double[] dArr, int i10, int i11) {
            this.f16794e = dArr;
            this.f16795f = i10;
            this.f16796g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Double) && b.e(this.f16794e, ((Double) obj).doubleValue(), this.f16795f, this.f16796g) != -1;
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
                    if (this.f16794e[this.f16795f + i10] != aVar.f16794e[aVar.f16795f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Double get(int i10) {
            y4.d.e(i10, size());
            return Double.valueOf(this.f16794e[this.f16795f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16795f; i11 < this.f16796g; i11++) {
                i10 = (i10 * 31) + b.d(this.f16794e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int e10;
            if (!(obj instanceof Double) || (e10 = b.e(this.f16794e, ((Double) obj).doubleValue(), this.f16795f, this.f16796g)) < 0) {
                return -1;
            }
            return e10 - this.f16795f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int f10;
            if (!(obj instanceof Double) || (f10 = b.f(this.f16794e, ((Double) obj).doubleValue(), this.f16795f, this.f16796g)) < 0) {
                return -1;
            }
            return f10 - this.f16795f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Double set(int i10, Double d10) {
            y4.d.e(i10, size());
            double[] dArr = this.f16794e;
            int i11 = this.f16795f;
            double d11 = dArr[i11 + i10];
            dArr[i11 + i10] = ((Double) y4.d.g(d10)).doubleValue();
            return Double.valueOf(d11);
        }

        double[] o() {
            return Arrays.copyOfRange(this.f16794e, this.f16795f, this.f16796g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16796g - this.f16795f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            double[] dArr = this.f16794e;
            int i12 = this.f16795f;
            return new a(dArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 12);
            sb.append('[');
            sb.append(this.f16794e[this.f16795f]);
            int i10 = this.f16795f;
            while (true) {
                i10++;
                if (i10 >= this.f16796g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f16794e[i10]);
            }
        }
    }

    private static Pattern c() {
        return Pattern.compile(("[+-]?(?:NaN|Infinity|" + ("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?") + "|" + ("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?") + ")").replace("#", "+"));
    }

    public static int d(double d10) {
        return Double.valueOf(d10).hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(double[] dArr, double d10, int i10, int i11) {
        while (i10 < i11) {
            if (dArr[i10] == d10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(double[] dArr, double d10, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            if (dArr[i12] == d10) {
                return i12;
            }
        }
        return -1;
    }

    public static double[] g(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i10 = 0; i10 < length; i10++) {
            dArr[i10] = ((Number) y4.d.g(array[i10])).doubleValue();
        }
        return dArr;
    }
}
