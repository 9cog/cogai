package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bnz  reason: default package */
/* loaded from: classes.dex */
public final class bnz {
    public final String a;
    public final String b;
    public final Optional c;
    public final Optional d;
    private final Optional e;
    private final Optional f;

    public bnz() {
        throw null;
    }

    public static bnz a(String str, String str2) {
        bpo bpoVar = new bpo(null, null);
        bpoVar.g(str);
        bpoVar.h(str2);
        return bpoVar.f();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bnz) {
            bnz bnzVar = (bnz) obj;
            if (this.a.equals(bnzVar.a) && this.b.equals(bnzVar.b) && this.c.equals(bnzVar.c) && this.e.equals(bnzVar.e) && this.f.equals(bnzVar.f) && this.d.equals(bnzVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.e.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.d;
        Optional optional2 = this.f;
        Optional optional3 = this.e;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(optional3);
        String valueOf3 = String.valueOf(optional2);
        String valueOf4 = String.valueOf(optional);
        return "Entity{name=" + this.a + ", type=" + this.b + ", contentUri=" + valueOf + ", mimeType=" + valueOf2 + ", locusId=" + valueOf3 + ", webrefMid=" + valueOf4 + "}";
    }

    public bnz(String str, String str2, Optional optional, Optional optional2, Optional optional3, Optional optional4) {
        this.a = str;
        this.b = str2;
        this.c = optional;
        this.e = optional2;
        this.f = optional3;
        this.d = optional4;
    }
}
