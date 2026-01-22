package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bnx  reason: default package */
/* loaded from: classes.dex */
public final class bnx {
    public final String a;
    public final Optional b;
    public final boolean c;

    public bnx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bnx) {
            bnx bnxVar = (bnx) obj;
            if (this.a.equals(bnxVar.a) && this.b.equals(bnxVar.b) && this.c == bnxVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ (hashCode * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "AiAiEventHistory{requestId=" + this.a + ", candidateId=" + obj + ", accepted=" + this.c + "}";
    }

    public bnx(String str, Optional optional, boolean z) {
        this.a = str;
        if (optional == null) {
            throw new NullPointerException("Null candidateId");
        }
        this.b = optional;
        this.c = z;
    }
}
