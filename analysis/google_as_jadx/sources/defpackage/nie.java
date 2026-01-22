package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: nie  reason: default package */
/* loaded from: classes.dex */
public final class nie {
    public final List a;
    public final nfs b;
    public final Object c;

    public nie(List list, nfs nfsVar, Object obj) {
        a.x(list, "addresses");
        this.a = DesugarCollections.unmodifiableList(new ArrayList(list));
        a.x(nfsVar, "attributes");
        this.b = nfsVar;
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nie)) {
            return false;
        }
        nie nieVar = (nie) obj;
        if (!a.m(this.a, nieVar.a) || !a.m(this.b, nieVar.b) || !a.m(this.c, nieVar.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("addresses", this.a);
        aA.b("attributes", this.b);
        aA.b("loadBalancingPolicyConfig", this.c);
        return aA.toString();
    }
}
