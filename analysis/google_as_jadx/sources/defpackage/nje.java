package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nje  reason: default package */
/* loaded from: classes.dex */
public final class nje {
    public final nkf a;
    public final Object b;

    public nje(Object obj) {
        this.b = obj;
        this.a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nje njeVar = (nje) obj;
            if (a.m(this.a, njeVar.a) && a.m(this.b, njeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        if (this.b != null) {
            kzh aA = hgz.aA(this);
            aA.b("config", this.b);
            return aA.toString();
        }
        kzh aA2 = hgz.aA(this);
        aA2.b("error", this.a);
        return aA2.toString();
    }

    public nje(nkf nkfVar) {
        this.b = null;
        this.a = nkfVar;
        hgz.af(!nkfVar.h(), "cannot use OK status: %s", nkfVar);
    }
}
