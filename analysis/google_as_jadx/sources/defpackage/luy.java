package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: luy  reason: default package */
/* loaded from: classes.dex */
public class luy implements Serializable {
    public luy() {
    }

    public static int i(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aj(z, "%s (%s) must be > 0", "numAttempts", i);
        return Math.min(i, 131072);
    }

    public boolean bx(int i) {
        throw null;
    }

    public luy(byte[] bArr, byte[] bArr2) {
    }
}
