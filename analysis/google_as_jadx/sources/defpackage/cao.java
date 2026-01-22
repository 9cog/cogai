package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cao  reason: default package */
/* loaded from: classes.dex */
public final class cao {
    public final lgq a;
    public final Optional b;
    private final boq c;
    private final String d;

    public cao() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cao) {
            cao caoVar = (cao) obj;
            if (this.c.equals(caoVar.c) && this.d.equals(caoVar.d) && hie.T(this.a, caoVar.a) && this.b.equals(caoVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d.hashCode();
        return this.b.hashCode() ^ (((hashCode * 1000003) ^ this.a.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.b;
        lgq lgqVar = this.a;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(lgqVar);
        String valueOf3 = String.valueOf(optional);
        return "InputSessionData{targetSlot=" + valueOf + ", autofillId=" + this.d + ", fillRequests=" + valueOf2 + ", inputSession=" + valueOf3 + "}";
    }

    public cao(boq boqVar, String str, lgq lgqVar, Optional optional) {
        this.c = boqVar;
        this.d = str;
        this.a = lgqVar;
        this.b = optional;
    }
}
