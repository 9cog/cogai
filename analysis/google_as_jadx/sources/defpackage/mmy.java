package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mmy  reason: default package */
/* loaded from: classes.dex */
public abstract class mmy implements Iterable, Serializable {
    public static final mmy b = new mmx(mop.b);
    private static final long serialVersionUID = 1;
    public int c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int n(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    throw new IndexOutOfBoundsException(bfn.d(i2, i, "Beginning index larger than ending index: ", ", "));
                }
                throw new IndexOutOfBoundsException(bfn.d(i3, i2, "End index: ", " >= "));
            }
            throw new IndexOutOfBoundsException(a.ar(i, "Beginning index: ", " < 0"));
        }
        return i4;
    }

    public static mmy p(Iterator it, int i) {
        mpy mpyVar;
        if (i > 0) {
            if (i == 1) {
                return (mmy) it.next();
            }
            int i2 = i >>> 1;
            mmy p = p(it, i2);
            mmy p2 = p(it, i - i2);
            if (Integer.MAX_VALUE - p.d() >= p2.d()) {
                int[] iArr = mpy.a;
                if (p2.d() != 0) {
                    if (p.d() != 0) {
                        int d = p.d() + p2.d();
                        if (d < 128) {
                            return mpy.g(p, p2);
                        }
                        if (p instanceof mpy) {
                            mpy mpyVar2 = (mpy) p;
                            if (mpyVar2.f.d() + p2.d() < 128) {
                                mpyVar = new mpy(mpyVar2.e, mpy.g(mpyVar2.f, p2));
                                return mpyVar;
                            }
                            if (mpyVar2.e.f() > mpyVar2.f.f() && mpyVar2.g > p2.f()) {
                                return new mpy(mpyVar2.e, new mpy(mpyVar2.f, p2));
                            }
                        }
                        if (d >= mpy.c(Math.max(p.f(), p2.f()) + 1)) {
                            mpyVar = new mpy(p, p2);
                            return mpyVar;
                        }
                        ArrayDeque arrayDeque = new ArrayDeque();
                        mic.ac(p, arrayDeque);
                        mic.ac(p2, arrayDeque);
                        mmy mmyVar = (mmy) arrayDeque.pop();
                        while (!arrayDeque.isEmpty()) {
                            mmyVar = new mpy((mmy) arrayDeque.pop(), mmyVar);
                        }
                        return mmyVar;
                    }
                    return p2;
                }
                return p;
            }
            int d2 = p.d();
            int d3 = p2.d();
            throw new IllegalArgumentException("ByteString would be too long: " + d2 + "+" + d3);
        }
        throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i)));
    }

    public static mmy q(byte[] bArr) {
        return r(bArr, 0, bArr.length);
    }

    public static mmy r(byte[] bArr, int i, int i2) {
        n(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new mmx(bArr2);
    }

    public static mmy s(String str) {
        return new mmx(str.getBytes(mop.a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void t(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(a.ak(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(bfn.d(i2, i, "Index > length: ", ", "));
        }
    }

    public abstract byte a(int i);

    public abstract byte b(int i);

    public abstract int d();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void e(byte[] bArr, int i, int i2, int i3);

    public abstract boolean equals(Object obj);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int f();

    public abstract boolean h();

    public final int hashCode() {
        int i = this.c;
        if (i == 0) {
            int d = d();
            i = i(d, 0, d);
            if (i == 0) {
                i = 1;
            }
            this.c = i;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int i(int i, int i2, int i3);

    public abstract mmy j(int i, int i2);

    public abstract mnc k();

    public abstract ByteBuffer l();

    public abstract void m(mmr mmrVar);

    @Override // java.lang.Iterable
    /* renamed from: o */
    public mmv iterator() {
        return new mms(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer valueOf = Integer.valueOf(d());
        if (d() <= 50) {
            concat = mic.ab(this);
        } else {
            concat = mic.ab(j(0, 47)).concat("...");
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, valueOf, concat);
    }

    public final boolean u() {
        if (d() == 0) {
            return true;
        }
        return false;
    }

    public final byte[] v() {
        int d = d();
        if (d == 0) {
            return mop.b;
        }
        byte[] bArr = new byte[d];
        e(bArr, 0, 0, d);
        return bArr;
    }

    @Deprecated
    public final void w(byte[] bArr, int i, int i2) {
        n(0, i2, d());
        n(i, i + i2, bArr.length);
        if (i2 > 0) {
            e(bArr, 0, i, i2);
        }
    }
}
