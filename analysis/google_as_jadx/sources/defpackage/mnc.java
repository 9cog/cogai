package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: mnc  reason: default package */
/* loaded from: classes.dex */
public abstract class mnc {
    public static final /* synthetic */ int e = 0;
    private static volatile int f = 100;
    int a;
    final int b = f;
    public int c = Integer.MAX_VALUE;
    mnd d;

    public static int F(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long G(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static mnc H(InputStream inputStream) {
        if (inputStream == null) {
            return I(mop.b);
        }
        return new mnb(inputStream);
    }

    public static mnc I(byte[] bArr) {
        int length = bArr.length;
        return K(bArr, 0);
    }

    public static mnc K(byte[] bArr, int i) {
        return L(bArr, 0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static mnc L(byte[] bArr, int i, int i2) {
        mmz mmzVar = new mmz(bArr, i, i2);
        try {
            mmzVar.e(i2);
            return mmzVar;
        } catch (mor e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract void A(int i);

    public abstract boolean C();

    public abstract boolean D();

    public abstract boolean E(int i);

    public final void J() {
        int m;
        do {
            m = m();
            if (m != 0) {
                int i = this.a;
                if (i < this.b) {
                    this.a = i + 1;
                    this.a--;
                } else {
                    throw new mor("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
            } else {
                return;
            }
        } while (E(m));
    }

    public abstract double b();

    public abstract float c();

    public abstract int d();

    public abstract int e(int i);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract long p();

    public abstract long t();

    public abstract long u();

    public abstract long v();

    public abstract mmy w();

    public abstract String x();

    public abstract String y();

    public abstract void z(int i);
}
