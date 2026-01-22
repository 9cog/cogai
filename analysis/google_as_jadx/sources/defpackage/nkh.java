package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nkh  reason: default package */
/* loaded from: classes.dex */
public final class nkh {
    private final nkf a;
    private final Object b;

    public nkh(nkf nkfVar, Object obj) {
        this.a = nkfVar;
        this.b = obj;
    }

    public static nkh b(nkf nkfVar) {
        a.x(nkfVar, "status");
        nkh nkhVar = new nkh(nkfVar, null);
        hgz.af(!nkfVar.h(), "cannot use OK status: %s", nkfVar);
        return nkhVar;
    }

    public final nkf a() {
        nkf nkfVar = this.a;
        if (nkfVar == null) {
            return nkf.b;
        }
        return nkfVar;
    }

    public final Object c() {
        if (this.a == null) {
            return this.b;
        }
        throw new IllegalStateException("No value present.");
    }

    public final boolean d() {
        if (this.a == null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nkh) {
            nkh nkhVar = (nkh) obj;
            if (d() == nkhVar.d()) {
                if (d()) {
                    return a.m(this.b, nkhVar.b);
                }
                return a.m(this.a, nkhVar.a);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        nkf nkfVar = this.a;
        if (nkfVar == null) {
            aA.b("value", this.b);
        } else {
            aA.b("error", nkfVar);
        }
        return aA.toString();
    }
}
