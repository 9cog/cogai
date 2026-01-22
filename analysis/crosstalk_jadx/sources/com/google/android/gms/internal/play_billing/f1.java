package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class f1 implements Iterable, Serializable {

    /* renamed from: f  reason: collision with root package name */
    public static final f1 f6798f = new b1(o2.f6865d);

    /* renamed from: g  reason: collision with root package name */
    private static final Comparator f6799g;

    /* renamed from: h  reason: collision with root package name */
    private static final e1 f6800h;

    /* renamed from: e  reason: collision with root package name */
    private int f6801e = 0;

    static {
        int i10 = q0.f6898a;
        f6800h = new e1(null);
        f6799g = new w0();
    }

    public static f1 A(byte[] bArr, int i10, int i11) {
        y(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new b1(bArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(int i10, int i11, int i12) {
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

    public final String B(Charset charset) {
        return o() == 0 ? "" : v(charset);
    }

    public abstract boolean equals(Object obj);

    public abstract byte g(int i10);

    public final int hashCode() {
        int i10 = this.f6801e;
        if (i10 == 0) {
            int o10 = o();
            i10 = s(o10, 0, o10);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f6801e = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new v0(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte m(int i10);

    public abstract int o();

    protected abstract int s(int i10, int i11, int i12);

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(o());
        objArr[2] = o() <= 50 ? m4.a(this) : m4.a(u(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract f1 u(int i10, int i11);

    protected abstract String v(Charset charset);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void w(u0 u0Var);

    public abstract boolean x();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int z() {
        return this.f6801e;
    }
}
