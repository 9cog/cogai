package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ntr  reason: default package */
/* loaded from: classes.dex */
public final class ntr {
    public final nvx a;
    public final Object b;
    public final Map c;
    private final ntp d;
    private final Map e;
    private final Map f;

    public ntr(ntp ntpVar, Map map, Map map2, nvx nvxVar, Object obj, Map map3) {
        Map map4;
        this.d = ntpVar;
        this.e = DesugarCollections.unmodifiableMap(new HashMap(map));
        this.f = DesugarCollections.unmodifiableMap(new HashMap(map2));
        this.a = nvxVar;
        this.b = obj;
        if (map3 != null) {
            map4 = DesugarCollections.unmodifiableMap(new HashMap(map3));
        } else {
            map4 = null;
        }
        this.c = map4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final nhm a() {
        if (this.f.isEmpty() && this.e.isEmpty() && this.d == null) {
            return null;
        }
        return new ntq(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ntp b(njc njcVar) {
        ntp ntpVar = (ntp) this.e.get(njcVar.b);
        if (ntpVar == null) {
            ntpVar = (ntp) this.f.get(njcVar.c);
        }
        if (ntpVar == null) {
            return this.d;
        }
        return ntpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ntr ntrVar = (ntr) obj;
            if (a.m(this.d, ntrVar.d) && a.m(this.e, ntrVar.e) && a.m(this.f, ntrVar.f) && a.m(this.a, ntrVar.a) && a.m(this.b, ntrVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.e, this.f, this.a, this.b});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("defaultMethodConfig", this.d);
        aA.b("serviceMethodMap", this.e);
        aA.b("serviceMap", this.f);
        aA.b("retryThrottling", this.a);
        aA.b("loadBalancingConfig", this.b);
        return aA.toString();
    }
}
