package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: luw  reason: default package */
/* loaded from: classes.dex */
public final class luw extends luy {
    final int a;
    final long b;
    final double c;

    public luw(long j, double d, int i) {
        boolean z;
        this.a = luy.i(i);
        this.b = j;
        if (d > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        hgz.ak(z, "%s (%s) must be > 0", "multiplier", Double.valueOf(d));
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof luw) {
            luw luwVar = (luw) obj;
            if (this.b == luwVar.b && this.c == luwVar.c && this.a == luwVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Double.valueOf(this.c)});
    }
}
