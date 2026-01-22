package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nic  reason: default package */
/* loaded from: classes.dex */
public final class nic {
    public static final nic a = new nic(null, nkf.b, false);
    public final nif b;
    public final nkf c;
    public final boolean d;
    private final ogl e = null;

    private nic(nif nifVar, nkf nkfVar, boolean z) {
        this.b = nifVar;
        a.x(nkfVar, "status");
        this.c = nkfVar;
        this.d = z;
    }

    public static nic a(nkf nkfVar) {
        hgz.ab(!nkfVar.h(), "drop status shouldn't be OK");
        return new nic(null, nkfVar, true);
    }

    public static nic b(nkf nkfVar) {
        hgz.ab(!nkfVar.h(), "error status shouldn't be OK");
        return new nic(null, nkfVar, false);
    }

    public static nic c(nif nifVar) {
        return new nic(nifVar, nkf.b, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nic)) {
            return false;
        }
        nic nicVar = (nic) obj;
        if (a.m(this.b, nicVar.b) && a.m(this.c, nicVar.c)) {
            ogl oglVar = nicVar.e;
            if (a.m(null, null) && this.d == nicVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, null, Boolean.valueOf(this.d)});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("subchannel", this.b);
        aA.b("streamTracerFactory", null);
        aA.b("status", this.c);
        aA.g("drop", this.d);
        aA.b("authority-override", null);
        return aA.toString();
    }
}
