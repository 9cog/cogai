package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public abstract class h implements Iterable<Byte>, Serializable {

    /* renamed from: f  reason: collision with root package name */
    public static final h f3818f = new j(a0.f3778c);

    /* renamed from: g  reason: collision with root package name */
    private static final f f3819g;

    /* renamed from: h  reason: collision with root package name */
    private static final Comparator<h> f3820h;

    /* renamed from: e  reason: collision with root package name */
    private int f3821e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: e  reason: collision with root package name */
        private int f3822e = 0;

        /* renamed from: f  reason: collision with root package name */
        private final int f3823f;

        a() {
            this.f3823f = h.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.h.g
        public byte a() {
            int i10 = this.f3822e;
            if (i10 < this.f3823f) {
                this.f3822e = i10 + 1;
                return h.this.y(i10);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3822e < this.f3823f;
        }
    }

    /* loaded from: classes.dex */
    static class b implements Comparator<h> {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(h hVar, h hVar2) {
            g it = hVar.iterator();
            g it2 = hVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int compare = Integer.compare(h.H(it.a()), h.H(it2.a()));
                if (compare != 0) {
                    return compare;
                }
            }
            return Integer.compare(hVar.size(), hVar2.size());
        }
    }

    /* loaded from: classes.dex */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public final Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    private static final class d implements f {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.h.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e extends j {

        /* renamed from: j  reason: collision with root package name */
        private final int f3825j;

        /* renamed from: k  reason: collision with root package name */
        private final int f3826k;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            h.s(i10, i10 + i11, bArr.length);
            this.f3825j = i10;
            this.f3826k = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.h.j
        protected int P() {
            return this.f3825j;
        }

        @Override // androidx.datastore.preferences.protobuf.h.j, androidx.datastore.preferences.protobuf.h
        public byte m(int i10) {
            h.o(i10, size());
            return this.f3829i[this.f3825j + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.h.j, androidx.datastore.preferences.protobuf.h
        public int size() {
            return this.f3826k;
        }

        @Override // androidx.datastore.preferences.protobuf.h.j, androidx.datastore.preferences.protobuf.h
        protected void x(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f3829i, P() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.h.j, androidx.datastore.preferences.protobuf.h
        byte y(int i10) {
            return this.f3829i[this.f3825j + i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface f {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* loaded from: classes.dex */
    public interface g extends Iterator<Byte> {
        byte a();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0045h {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.datastore.preferences.protobuf.k f3827a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f3828b;

        private C0045h(int i10) {
            byte[] bArr = new byte[i10];
            this.f3828b = bArr;
            this.f3827a = androidx.datastore.preferences.protobuf.k.g0(bArr);
        }

        /* synthetic */ C0045h(int i10, a aVar) {
            this(i10);
        }

        public h a() {
            this.f3827a.c();
            return new j(this.f3828b);
        }

        public androidx.datastore.preferences.protobuf.k b() {
            return this.f3827a;
        }
    }

    /* loaded from: classes.dex */
    static abstract class i extends h {
        i() {
        }

        @Override // androidx.datastore.preferences.protobuf.h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class j extends i {

        /* renamed from: i  reason: collision with root package name */
        protected final byte[] f3829i;

        j(byte[] bArr) {
            bArr.getClass();
            this.f3829i = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final androidx.datastore.preferences.protobuf.i C() {
            return androidx.datastore.preferences.protobuf.i.j(this.f3829i, P(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        protected final int D(int i10, int i11, int i12) {
            return a0.i(i10, this.f3829i, P() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final h F(int i10, int i11) {
            int s9 = h.s(i10, i11, size());
            return s9 == 0 ? h.f3818f : new e(this.f3829i, P() + i10, s9);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        protected final String J(Charset charset) {
            return new String(this.f3829i, P(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        final void N(androidx.datastore.preferences.protobuf.g gVar) {
            gVar.a(this.f3829i, P(), size());
        }

        final boolean O(h hVar, int i10, int i11) {
            if (i11 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + hVar.size());
            } else if (hVar instanceof j) {
                j jVar = (j) hVar;
                byte[] bArr = this.f3829i;
                byte[] bArr2 = jVar.f3829i;
                int P = P() + i11;
                int P2 = P();
                int P3 = jVar.P() + i10;
                while (P2 < P) {
                    if (bArr[P2] != bArr2[P3]) {
                        return false;
                    }
                    P2++;
                    P3++;
                }
                return true;
            } else {
                return hVar.F(i10, i12).equals(F(0, i11));
            }
        }

        protected int P() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if ((obj instanceof h) && size() == ((h) obj).size()) {
                if (size() == 0) {
                    return true;
                }
                if (obj instanceof j) {
                    j jVar = (j) obj;
                    int E = E();
                    int E2 = jVar.E();
                    if (E == 0 || E2 == 0 || E == E2) {
                        return O(jVar, 0, size());
                    }
                    return false;
                }
                return obj.equals(this);
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public byte m(int i10) {
            return this.f3829i[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public int size() {
            return this.f3829i.length;
        }

        @Override // androidx.datastore.preferences.protobuf.h
        protected void x(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f3829i, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.h
        byte y(int i10) {
            return this.f3829i[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.h
        public final boolean z() {
            int P = P();
            return s1.n(this.f3829i, P, size() + P);
        }
    }

    /* loaded from: classes.dex */
    private static final class k implements f {
        private k() {
        }

        /* synthetic */ k(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.h.f
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f3819g = androidx.datastore.preferences.protobuf.d.c() ? new k(null) : new d(null);
        f3820h = new b();
    }

    h() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static C0045h B(int i10) {
        return new C0045h(i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int H(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h L(byte[] bArr) {
        return new j(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h M(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    static void o(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    static int s(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) < 0) {
            if (i10 < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
            } else if (i11 < i10) {
                throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
            } else {
                throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
            }
        }
        return i13;
    }

    public static h u(byte[] bArr) {
        return v(bArr, 0, bArr.length);
    }

    public static h v(byte[] bArr, int i10, int i11) {
        s(i10, i10 + i11, bArr.length);
        return new j(f3819g.a(bArr, i10, i11));
    }

    public static h w(String str) {
        return new j(str.getBytes(a0.f3776a));
    }

    @Override // java.lang.Iterable
    /* renamed from: A */
    public g iterator() {
        return new a();
    }

    public abstract androidx.datastore.preferences.protobuf.i C();

    protected abstract int D(int i10, int i11, int i12);

    protected final int E() {
        return this.f3821e;
    }

    public abstract h F(int i10, int i11);

    public final byte[] G() {
        int size = size();
        if (size == 0) {
            return a0.f3778c;
        }
        byte[] bArr = new byte[size];
        x(bArr, 0, 0, size);
        return bArr;
    }

    public final String I(Charset charset) {
        return size() == 0 ? "" : J(charset);
    }

    protected abstract String J(Charset charset);

    public final String K() {
        return I(a0.f3776a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void N(androidx.datastore.preferences.protobuf.g gVar);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.f3821e;
        if (i10 == 0) {
            int size = size();
            i10 = D(size, 0, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f3821e = i10;
        }
        return i10;
    }

    public abstract byte m(int i10);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    protected abstract void x(byte[] bArr, int i10, int i11, int i12);

    abstract byte y(int i10);

    public abstract boolean z();
}
