package defpackage;

import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: nhx  reason: default package */
/* loaded from: classes.dex */
public final class nhx {
    public final List a;
    public final nfs b;
    public final Object[][] c;

    public nhx(List list, nfs nfsVar, Object[][] objArr) {
        a.x(list, "addresses are not set");
        this.a = list;
        a.x(nfsVar, "attrs");
        this.b = nfsVar;
        a.x(objArr, "customOptions");
        this.c = objArr;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("addrs", this.a);
        aA.b("attrs", this.b);
        aA.b("customOptions", Arrays.deepToString(this.c));
        return aA.toString();
    }
}
