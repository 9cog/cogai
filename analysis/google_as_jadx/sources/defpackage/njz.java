package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: njz  reason: default package */
/* loaded from: classes.dex */
public final class njz {
    public final String a;
    public final Collection b;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection, java.lang.Object] */
    public njz(par parVar) {
        String str = (String) parVar.b;
        this.a = str;
        ?? r1 = parVar.a;
        HashSet hashSet = new HashSet(r1.size());
        for (njc njcVar : r1) {
            a.x(njcVar, "method");
            String str2 = njcVar.c;
            hgz.ak(str.equals(str2), "service names %s != %s", str2, str);
            hgz.af(hashSet.add(njcVar.b), "duplicate name %s", njcVar.b);
        }
        this.b = DesugarCollections.unmodifiableList(new ArrayList((Collection) parVar.a));
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("name", this.a);
        aA.b("schemaDescriptor", null);
        aA.b("methods", this.b);
        aA.d();
        return aA.toString();
    }
}
