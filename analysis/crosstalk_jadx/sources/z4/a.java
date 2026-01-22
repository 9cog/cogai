package z4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: z4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0234a extends AbstractList<Byte> implements RandomAccess, Serializable {

        /* renamed from: e  reason: collision with root package name */
        final byte[] f16790e;

        /* renamed from: f  reason: collision with root package name */
        final int f16791f;

        /* renamed from: g  reason: collision with root package name */
        final int f16792g;

        C0234a(byte[] bArr, int i10, int i11) {
            this.f16790e = bArr;
            this.f16791f = i10;
            this.f16792g = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Byte) && a.d(this.f16790e, ((Byte) obj).byteValue(), this.f16791f, this.f16792g) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof C0234a) {
                C0234a c0234a = (C0234a) obj;
                int size = size();
                if (c0234a.size() != size) {
                    return false;
                }
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f16790e[this.f16791f + i10] != c0234a.f16790e[c0234a.f16791f + i10]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: g */
        public Byte get(int i10) {
            y4.d.e(i10, size());
            return Byte.valueOf(this.f16790e[this.f16791f + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f16791f; i11 < this.f16792g; i11++) {
                i10 = (i10 * 31) + a.c(this.f16790e[i11]);
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int d10;
            if (!(obj instanceof Byte) || (d10 = a.d(this.f16790e, ((Byte) obj).byteValue(), this.f16791f, this.f16792g)) < 0) {
                return -1;
            }
            return d10 - this.f16791f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int e10;
            if (!(obj instanceof Byte) || (e10 = a.e(this.f16790e, ((Byte) obj).byteValue(), this.f16791f, this.f16792g)) < 0) {
                return -1;
            }
            return e10 - this.f16791f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: m */
        public Byte set(int i10, Byte b10) {
            y4.d.e(i10, size());
            byte[] bArr = this.f16790e;
            int i11 = this.f16791f;
            byte b11 = bArr[i11 + i10];
            bArr[i11 + i10] = ((Byte) y4.d.g(b10)).byteValue();
            return Byte.valueOf(b11);
        }

        byte[] o() {
            return Arrays.copyOfRange(this.f16790e, this.f16791f, this.f16792g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f16792g - this.f16791f;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Byte> subList(int i10, int i11) {
            y4.d.i(i10, i11, size());
            if (i10 == i11) {
                return Collections.emptyList();
            }
            byte[] bArr = this.f16790e;
            int i12 = this.f16791f;
            return new C0234a(bArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append('[');
            sb.append((int) this.f16790e[this.f16791f]);
            int i10 = this.f16791f;
            while (true) {
                i10++;
                if (i10 >= this.f16792g) {
                    sb.append(']');
                    return sb.toString();
                }
                sb.append(", ");
                sb.append((int) this.f16790e[i10]);
            }
        }
    }

    public static int c(byte b10) {
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(byte[] bArr, byte b10, int i10, int i11) {
        while (i10 < i11) {
            if (bArr[i10] == b10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(byte[] bArr, byte b10, int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            if (bArr[i12] == b10) {
                return i12;
            }
        }
        return -1;
    }

    public static byte[] f(Collection<? extends Number> collection) {
        if (collection instanceof C0234a) {
            return ((C0234a) collection).o();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = ((Number) y4.d.g(array[i10])).byteValue();
        }
        return bArr;
    }
}
