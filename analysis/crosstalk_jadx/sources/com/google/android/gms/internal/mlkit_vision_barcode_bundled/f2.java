package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class f2 implements Iterable, Serializable {

    /* renamed from: f  reason: collision with root package name */
    public static final f2 f6535f = new b2(q3.f6641d);

    /* renamed from: g  reason: collision with root package name */
    private static final Comparator f6536g;

    /* renamed from: h  reason: collision with root package name */
    private static final e2 f6537h;

    /* renamed from: e  reason: collision with root package name */
    private int f6538e = 0;

    static {
        int i10 = q1.f6637a;
        f6537h = new e2(null);
        f6536g = new w1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int D(int i10, int i11, int i12) {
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

    public static f2 G(byte[] bArr, int i10, int i11) {
        D(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new b2(bArr2);
    }

    public static f2 H(InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        int i10 = RecognitionOptions.QR_CODE;
        while (true) {
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int read = inputStream.read(bArr, i11, i10 - i11);
                if (read == -1) {
                    break;
                }
                i11 += read;
            }
            f2 G = i11 == 0 ? null : G(bArr, 0, i11);
            if (G == null) {
                break;
            }
            arrayList.add(G);
            i10 = Math.min(i10 + i10, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? f6535f : o(arrayList.iterator(), size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void K(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    private static f2 o(Iterator it, int i10) {
        if (i10 > 0) {
            if (i10 == 1) {
                return (f2) it.next();
            }
            int i11 = i10 >>> 1;
            f2 o10 = o(it, i11);
            f2 o11 = o(it, i10 - i11);
            if (Integer.MAX_VALUE - o10.s() >= o11.s()) {
                return m5.R(o10, o11);
            }
            int s9 = o10.s();
            int s10 = o11.s();
            throw new IllegalArgumentException("ByteString would be too long: " + s9 + "+" + s10);
        }
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i10)));
    }

    protected abstract String A(Charset charset);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void B(u1 u1Var);

    public abstract boolean C();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int E() {
        return this.f6538e;
    }

    @Override // java.lang.Iterable
    /* renamed from: F */
    public z1 iterator() {
        return new v1(this);
    }

    public final String I(Charset charset) {
        return s() == 0 ? "" : A(charset);
    }

    public final String J() {
        return I(q3.f6639b);
    }

    @Deprecated
    public final void L(byte[] bArr, int i10, int i11, int i12) {
        D(0, i12, s());
        D(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            u(bArr, 0, i11, i12);
        }
    }

    public final byte[] M() {
        int s9 = s();
        if (s9 == 0) {
            return q3.f6641d;
        }
        byte[] bArr = new byte[s9];
        u(bArr, 0, 0, s9);
        return bArr;
    }

    public abstract boolean equals(Object obj);

    public abstract byte g(int i10);

    public final int hashCode() {
        int i10 = this.f6538e;
        if (i10 == 0) {
            int s9 = s();
            i10 = x(s9, 0, s9);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f6538e = i10;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte m(int i10);

    public abstract int s();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(s());
        objArr[2] = s() <= 50 ? c6.a(this) : c6.a(z(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void u(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int v();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean w();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int x(int i10, int i11, int i12);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int y(int i10, int i11, int i12);

    public abstract f2 z(int i10, int i11);
}
