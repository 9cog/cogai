package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nid  reason: default package */
/* loaded from: classes.dex */
public final class nid {
    public final nfw a;
    public final niy b;
    public final njc c;
    private final nib d;

    public nid() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nid nidVar = (nid) obj;
            if (a.m(this.a, nidVar.a) && a.m(this.b, nidVar.b) && a.m(this.c, nidVar.c) && a.m(this.d, nidVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        nfw nfwVar = this.a;
        niy niyVar = this.b;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(niyVar);
        String valueOf3 = String.valueOf(nfwVar);
        return "[method=" + valueOf + " headers=" + valueOf2 + " callOptions=" + valueOf3 + "]";
    }

    public nid(njc njcVar, niy niyVar, nfw nfwVar, nib nibVar) {
        a.x(njcVar, "method");
        this.c = njcVar;
        a.x(niyVar, "headers");
        this.b = niyVar;
        a.x(nfwVar, "callOptions");
        this.a = nfwVar;
        a.x(nibVar, "pickDetailsConsumer");
        this.d = nibVar;
    }
}
