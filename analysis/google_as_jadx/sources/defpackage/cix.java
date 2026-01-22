package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cix  reason: default package */
/* loaded from: classes.dex */
public final class cix {
    public final boolean a;
    public final Optional b;

    public cix() {
        throw null;
    }

    public static cix a(String str) {
        return new cix(true, Optional.of(str));
    }

    public static cix b() {
        return new cix(false, Optional.empty());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cix) {
            cix cixVar = (cix) obj;
            if (this.a == cixVar.a && this.b.equals(cixVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.b.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "ComponentConditionResult{shouldDisable=" + this.a + ", reason=" + obj + "}";
    }

    public cix(boolean z, Optional optional) {
        this.a = z;
        if (optional == null) {
            throw new NullPointerException("Null reason");
        }
        this.b = optional;
    }
}
