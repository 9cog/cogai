package defpackage;

import java.util.Arrays;
import java.util.Map;
/* compiled from: PG */
/* renamed from: nxj  reason: default package */
/* loaded from: classes.dex */
public final class nxj {
    public final String a;
    public final Map b;

    public nxj(String str, Map map) {
        a.x(str, "policyName");
        this.a = str;
        a.x(map, "rawConfigValue");
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nxj) {
            nxj nxjVar = (nxj) obj;
            if (this.a.equals(nxjVar.a) && this.b.equals(nxjVar.b)) {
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
        aA.b("policyName", this.a);
        aA.b("rawConfigValue", this.b);
        return aA.toString();
    }
}
