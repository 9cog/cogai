package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nxk  reason: default package */
/* loaded from: classes.dex */
public final class nxk {
    final nij a;
    final Object b;

    public nxk(nij nijVar, Object obj) {
        this.a = nijVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nxk nxkVar = (nxk) obj;
            if (a.m(this.a, nxkVar.a) && a.m(this.b, nxkVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("provider", this.a);
        aA.b("config", this.b);
        return aA.toString();
    }
}
