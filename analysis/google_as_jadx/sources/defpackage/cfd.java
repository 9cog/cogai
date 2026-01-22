package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cfd  reason: default package */
/* loaded from: classes.dex */
public final class cfd {
    public final int a;
    public final chv b;
    public final int c;
    public final Optional d;

    public cfd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cfd) {
            cfd cfdVar = (cfd) obj;
            if (this.a == cfdVar.a && this.b.equals(cfdVar.b) && this.c == cfdVar.c && this.d.equals(cfdVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
        Optional optional = this.d;
        return ((this.c ^ (hashCode * 1000003)) * 1000003) ^ optional.hashCode();
    }

    public final String toString() {
        Optional optional = this.d;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(optional);
        return "AudioStreamAttributes{clientUid=" + this.a + ", audioSource=" + valueOf + ", initialVolume=" + this.c + ", packageName=" + valueOf2 + "}";
    }

    public cfd(int i, chv chvVar, int i2, Optional optional) {
        this.a = i;
        this.b = chvVar;
        this.c = i2;
        this.d = optional;
    }
}
