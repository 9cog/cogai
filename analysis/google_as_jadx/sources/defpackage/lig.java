package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lig  reason: default package */
/* loaded from: classes.dex */
final class lig implements Serializable {
    private static final long serialVersionUID = 0;
    private final Object[] a;
    private final Object[] b;
    private final Object[] c;
    private final int[] d;
    private final int[] e;

    private lig(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
        this.a = objArr;
        this.b = objArr2;
        this.c = objArr3;
        this.d = iArr;
        this.e = iArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static lig a(lih lihVar, int[] iArr, int[] iArr2) {
        return new lig(lihVar.s().toArray(), lihVar.r().toArray(), lihVar.o().toArray(), iArr, iArr2);
    }

    Object readResolve() {
        Object[] objArr = this.c;
        int length = objArr.length;
        if (length == 0) {
            return lnb.b;
        }
        int i = 0;
        if (length == 1) {
            return new lmz(this.a[0], this.b[0], objArr[0]);
        }
        lgl lglVar = new lgl(length);
        while (true) {
            Object[] objArr2 = this.c;
            if (i < objArr2.length) {
                lglVar.h(lih.t(this.a[this.d[i]], this.b[this.e[i]], objArr2[i]));
                i++;
            } else {
                return lmm.u(lglVar.f(), lhz.H(this.a), lhz.H(this.b));
            }
        }
    }
}
