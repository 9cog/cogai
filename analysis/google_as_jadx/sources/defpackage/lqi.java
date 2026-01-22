package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: lqi  reason: default package */
/* loaded from: classes.dex */
public final class lqi extends lqk {
    public final int[] a;
    public final int b;
    private final lpt d;
    private final lpt e;

    public lqi(lpt lptVar, lpt lptVar2) {
        boolean z;
        int i;
        this.d = lptVar;
        this.e = lptVar2;
        int b = lptVar2.b();
        if (b <= 28) {
            z = true;
        } else {
            z = false;
        }
        lre.j(z, "metadata size too large");
        int[] iArr = new int[b];
        this.a = iArr;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            lot d = d(i2);
            long j2 = d.d | j;
            if (j2 == j) {
                int i4 = 0;
                while (true) {
                    if (i4 < i3) {
                        if (d.equals(d(iArr[i4] & 31))) {
                            break;
                        }
                        i4++;
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                if (i4 != -1) {
                    if (d.b) {
                        i = iArr[i4] | (1 << (i2 + 4));
                    } else {
                        i = i2;
                    }
                    iArr[i4] = i;
                    i2++;
                    j = j2;
                }
            }
            iArr[i3] = i2;
            i3++;
            i2++;
            j = j2;
        }
        this.b = i3;
    }

    @Override // defpackage.lqk
    public final int a() {
        return this.b;
    }

    @Override // defpackage.lqk
    public final Set b() {
        return new lqg(this);
    }

    @Override // defpackage.lqk
    public final void c(lqa lqaVar, Object obj) {
        for (int i = 0; i < this.b; i++) {
            int i2 = this.a[i];
            lot d = d(i2 & 31);
            if (!d.b) {
                lqaVar.a(d, d.c(e(i2)), obj);
            } else {
                lqaVar.b(d, new lqh(this, d, i2), obj);
            }
        }
    }

    public final lot d(int i) {
        lpt lptVar;
        if (i >= 0) {
            lptVar = this.e;
        } else {
            lptVar = this.d;
        }
        return lptVar.c(i);
    }

    public final Object e(int i) {
        lpt lptVar;
        if (i >= 0) {
            lptVar = this.e;
        } else {
            lptVar = this.d;
        }
        return lptVar.e(i);
    }
}
