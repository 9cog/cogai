package defpackage;
/* compiled from: PG */
/* renamed from: ngj  reason: default package */
/* loaded from: classes.dex */
public final class ngj {
    public final ngi a;
    public final nkf b;

    public ngj(ngi ngiVar, nkf nkfVar) {
        a.x(ngiVar, "state is null");
        this.a = ngiVar;
        a.x(nkfVar, "status is null");
        this.b = nkfVar;
    }

    public static ngj a(ngi ngiVar) {
        boolean z;
        if (ngiVar != ngi.TRANSIENT_FAILURE) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "state is TRANSIENT_ERROR. Use forError() instead");
        return new ngj(ngiVar, nkf.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ngj)) {
            return false;
        }
        ngj ngjVar = (ngj) obj;
        if (!this.a.equals(ngjVar.a) || !this.b.equals(ngjVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        nkf nkfVar = this.b;
        boolean h = nkfVar.h();
        ngi ngiVar = this.a;
        if (h) {
            return ngiVar.toString();
        }
        String obj = ngiVar.toString();
        String obj2 = nkfVar.toString();
        return obj + "(" + obj2 + ")";
    }
}
