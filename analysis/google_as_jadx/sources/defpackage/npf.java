package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: npf  reason: default package */
/* loaded from: classes.dex */
public final class npf {
    public String a = "unknown-authority";
    public nfs b = nfs.a;
    public String c;
    public nhg d;

    public final boolean equals(Object obj) {
        if (!(obj instanceof npf)) {
            return false;
        }
        npf npfVar = (npf) obj;
        if (this.a.equals(npfVar.a) && this.b.equals(npfVar.b)) {
            String str = npfVar.c;
            if (a.m(null, null) && a.m(this.d, npfVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.d});
    }
}
