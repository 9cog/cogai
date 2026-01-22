package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: jgc  reason: default package */
/* loaded from: classes.dex */
public final class jgc {
    private final String a;
    private final Map b;

    public jgc(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final jay a(jga jgaVar) {
        ogo.e(jgaVar, "flavor");
        return (jay) this.b.get(jgaVar);
    }

    public final jay b(csx csxVar) {
        ogo.e(csxVar, "chronicleHost");
        jga jgaVar = (jga) csxVar.b;
        jay a = a(jgaVar);
        if (a != null) {
            return a;
        }
        String str = this.a;
        String name = jgaVar.name();
        throw new jaq(str + " not allowed for use on build flavor=" + name + ". Missing flavor() block?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jgc)) {
            return false;
        }
        jgc jgcVar = (jgc) obj;
        if (ogo.i(this.a, jgcVar.a) && ogo.i(this.b, jgcVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "FlavoredPolicies(name=" + this.a + ", flavorPolicies=" + this.b + ")";
    }
}
