package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gpe  reason: default package */
/* loaded from: classes.dex */
public final class gpe {
    public final Optional a;
    public final boolean b;

    public gpe() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gpe) {
            gpe gpeVar = (gpe) obj;
            if (this.a.equals(gpeVar.a) && this.b == gpeVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ (hashCode * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "PackSetAndProgress{packSet=" + obj + ", isInProgress=" + this.b + "}";
    }

    public gpe(Optional optional, boolean z) {
        if (optional == null) {
            throw new NullPointerException("Null packSet");
        }
        this.a = optional;
        this.b = z;
    }
}
