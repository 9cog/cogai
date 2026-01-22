package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: ixi  reason: default package */
/* loaded from: classes.dex */
final class ixi {
    public final mao a;
    private final Optional b;

    public ixi() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ixi) {
            ixi ixiVar = (ixi) obj;
            if (this.b.equals(ixiVar.b) && this.a.equals(ixiVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        mao maoVar = this.a;
        String obj = this.b.toString();
        String obj2 = maoVar.toString();
        return "TaskHolder{tag=" + obj + ", task=" + obj2 + "}";
    }

    public ixi(Optional optional, mao maoVar) {
        if (optional == null) {
            throw new NullPointerException("Null tag");
        }
        this.b = optional;
        this.a = maoVar;
    }
}
