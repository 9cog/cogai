package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: der  reason: default package */
/* loaded from: classes.dex */
public final class der {
    public final deq a;
    public final Optional b;
    public final Optional c;

    public der() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof der) {
            der derVar = (der) obj;
            if (this.a.equals(derVar.a) && this.b.equals(derVar.b) && this.c.equals(derVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.c;
        Optional optional2 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(optional2);
        String valueOf3 = String.valueOf(optional);
        return "TextPlaybackResult{request=" + valueOf + ", duration=" + valueOf2 + ", progress=" + valueOf3 + "}";
    }

    public der(deq deqVar, Optional optional, Optional optional2) {
        this.a = deqVar;
        this.b = optional;
        this.c = optional2;
    }
}
