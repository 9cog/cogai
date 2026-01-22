package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cgh  reason: default package */
/* loaded from: classes.dex */
final class cgh {
    public final int a;
    public final chv b;
    public final int c;
    public final Optional d;
    public final cgj e;

    public cgh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cgh) {
            cgh cghVar = (cgh) obj;
            if (this.a == cghVar.a && this.b.equals(cghVar.b) && this.c == cghVar.c && this.d.equals(cghVar.d) && this.e.equals(cghVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
        Optional optional = this.d;
        return this.e.hashCode() ^ (((((hashCode * 1000003) ^ this.c) * 1000003) ^ optional.hashCode()) * 1000003);
    }

    public final String toString() {
        cgj cgjVar = this.e;
        Optional optional = this.d;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(optional);
        String valueOf3 = String.valueOf(cgjVar);
        return "AudioSourceData{clientUid=" + this.a + ", audioSource=" + valueOf + ", volumeLevel=" + this.c + ", packageName=" + valueOf2 + ", observerHandler=" + valueOf3 + "}";
    }

    public cgh(int i, chv chvVar, int i2, Optional optional, cgj cgjVar) {
        this.a = i;
        this.b = chvVar;
        this.c = i2;
        this.d = optional;
        this.e = cgjVar;
    }
}
