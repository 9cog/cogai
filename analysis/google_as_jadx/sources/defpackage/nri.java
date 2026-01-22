package defpackage;

import java.util.Arrays;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nri  reason: default package */
/* loaded from: classes.dex */
public final class nri {
    final int a;
    final long b;
    final Set c;

    public nri(int i, long j, Set set) {
        this.a = i;
        this.b = j;
        this.c = lhz.G(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nri nriVar = (nri) obj;
            if (this.a == nriVar.a && this.b == nriVar.b && a.m(this.c, nriVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), this.c});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.e("maxAttempts", this.a);
        aA.f("hedgingDelayNanos", this.b);
        aA.b("nonFatalStatusCodes", this.c);
        return aA.toString();
    }
}
