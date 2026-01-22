package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: deq  reason: default package */
/* loaded from: classes.dex */
public final class deq {
    public final Instant a;
    public final chq b;
    public final String c;

    public deq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof deq) {
            deq deqVar = (deq) obj;
            if (this.a.equals(deqVar.a) && this.b.equals(deqVar.b) && this.c.equals(deqVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        chq chqVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(chqVar);
        return "UserInputTextPlaybackRequest{timestamp=" + valueOf + ", captionType=" + valueOf2 + ", text=" + this.c + "}";
    }

    public deq(Instant instant, chq chqVar, String str) {
        this.a = instant;
        this.b = chqVar;
        this.c = str;
    }
}
