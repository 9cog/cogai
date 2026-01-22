package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lto  reason: default package */
/* loaded from: classes.dex */
public final class lto extends lsq implements Serializable {
    public static final /* synthetic */ int a = 0;
    private static final long serialVersionUID = 0;

    static {
        int i = ltd.b;
    }

    public static int d(int i, int i2) {
        return (Integer.rotateLeft(i ^ i2, 13) * 5) - 430675100;
    }

    public static int e(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    public static lsz f(int i, int i2) {
        int i3 = lsz.b;
        int i4 = i ^ i2;
        int i5 = (i4 ^ (i4 >>> 16)) * (-2048144789);
        int i6 = (i5 ^ (i5 >>> 13)) * (-1028477387);
        return new lsx(i6 ^ (i6 >>> 16));
    }

    @Override // defpackage.lsq, defpackage.lta
    public final ltb c() {
        throw null;
    }

    public final boolean equals(Object obj) {
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
