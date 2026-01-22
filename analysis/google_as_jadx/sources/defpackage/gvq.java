package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gvq  reason: default package */
/* loaded from: classes.dex */
public final class gvq {
    public static final gvq a = a("UNKNOWN");
    public final Optional b;
    public final String c;
    public final Optional d;

    public gvq() {
        throw null;
    }

    public static gvq a(String str) {
        nqj nqjVar = new nqj(null, null, null);
        nqjVar.i(Optional.empty());
        nqjVar.k(str);
        return nqjVar.h();
    }

    public final gvq b(String str) {
        nqj nqjVar = new nqj(null, null, null);
        nqjVar.i(this.b);
        nqjVar.k(str);
        nqjVar.j(this.d);
        return nqjVar.h();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gvq) {
            gvq gvqVar = (gvq) obj;
            if (this.b.equals(gvqVar.b) && this.c.equals(gvqVar.c) && this.d.equals(gvqVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.d;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(optional);
        return "MessageElement{node=" + valueOf + ", value=" + this.c + ", normalizedBoundingBox=" + valueOf2 + "}";
    }

    public gvq(Optional optional, String str, Optional optional2) {
        this.b = optional;
        this.c = str;
        this.d = optional2;
    }
}
