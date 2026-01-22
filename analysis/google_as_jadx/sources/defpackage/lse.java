package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lse  reason: default package */
/* loaded from: classes.dex */
public final class lse implements Comparable, Serializable {
    public static final lse[] b;
    public static final kyt c;
    public final long d;
    private static final int[] e = new int[1024];
    private static final int[] f = new int[1024];
    public static final lse a = new lse(0);

    static {
        e(0, 0, 0, 0, 0, 0);
        e(0, 0, 0, 1, 0, 1);
        e(0, 0, 0, 2, 0, 2);
        e(0, 0, 0, 3, 0, 3);
        b = new lse[6];
        for (int i = 0; i < 6; i++) {
            b[i] = new lse((i << 61) + c(0));
        }
        c = new kyn('0');
    }

    public lse(long j) {
        this.d = j;
    }

    public static final int a(int i, int i2, int i3, int i4) {
        int i5 = i3 * 4;
        return e[i4 + (((i >> i5) & 15) << 6) + (((i2 >> i5) & 15) << 2)];
    }

    public static final int b(int i) {
        return i & 3;
    }

    public static long c(int i) {
        int i2 = 30 - i;
        return 1 << (i2 + i2);
    }

    public static final long d(long j, int i, int i2) {
        int i3 = i & 3;
        return j | ((i2 >> 2) << ((i3 + i3) * 4));
    }

    private static void e(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean z;
        int i7 = i5 << 2;
        if (i == 4) {
            int i8 = ((i2 << 4) + i3) << 2;
            e[i8 + i4] = i7 + i6;
            f[i7 + i4] = i8 + i6;
            return;
        }
        int i9 = i + 1;
        int i10 = i2 + i2;
        int i11 = i3 + i3;
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = lsd.c[i6][i12];
            if (i12 >= 0 && i12 < 4) {
                z = true;
            } else {
                z = false;
            }
            hgz.aa(z);
            e(i9, (i13 >>> 1) + i10, i11 + (i13 & 1), i4, i7 + i12, i6 ^ lsd.b[i12]);
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int i = ((this.d - Long.MIN_VALUE) > (((lse) obj).d - Long.MIN_VALUE) ? 1 : ((this.d - Long.MIN_VALUE) == (((lse) obj).d - Long.MIN_VALUE) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i <= 0) {
            return 0;
        }
        return 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lse) || this.d != ((lse) obj).d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.d;
        return (int) ((j >>> 32) + j);
    }

    public final String toString() {
        long j = this.d;
        int i = ((int) j) & 1;
        String hexString = Long.toHexString(j & 2305843009213693951L);
        int i2 = 30;
        if (i == 0) {
            i2 = 30 - (Long.numberOfTrailingZeros(this.d) >> 1);
        }
        long j2 = this.d;
        return "(face=" + ((int) (j2 >>> 61)) + ", pos=" + hexString + ", level=" + i2 + ")";
    }

    public lse() {
        this(0L);
    }
}
