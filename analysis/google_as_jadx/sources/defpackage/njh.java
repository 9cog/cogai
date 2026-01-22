package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: njh  reason: default package */
/* loaded from: classes.dex */
public final class njh {
    public final nkh a;
    public final nfs b;
    public final nje c;

    public njh(nkh nkhVar, nfs nfsVar, nje njeVar) {
        this.a = nkhVar;
        a.x(nfsVar, "attributes");
        this.b = nfsVar;
        this.c = njeVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof njh)) {
            return false;
        }
        njh njhVar = (njh) obj;
        if (!a.m(this.a, njhVar.a) || !a.m(this.b, njhVar.b) || !a.m(this.c, njhVar.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("addressesOrError", this.a.toString());
        aA.b("attributes", this.b);
        aA.b("serviceConfigOrError", this.c);
        return aA.toString();
    }
}
