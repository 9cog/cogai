package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dyz  reason: default package */
/* loaded from: classes.dex */
public final class dyz {
    public final String a;
    public final boolean b;
    public final Optional c;

    public dyz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyz) {
            dyz dyzVar = (dyz) obj;
            if (this.a.equals(dyzVar.a) && Float.floatToIntBits(0.0f) == Float.floatToIntBits(0.0f) && this.b == dyzVar.b && this.c.equals(dyzVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(0.0f);
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        return this.c.hashCode() ^ (((hashCode * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        String obj = this.c.toString();
        return "AsrResult{text=" + this.a + ", confidence=0.0, isPartial=" + this.b + ", latencyMillis=" + obj + "}";
    }

    public dyz(String str, boolean z, Optional optional) {
        if (str == null) {
            throw new NullPointerException("Null text");
        }
        this.a = str;
        this.b = z;
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null latencyMillis");
    }
}
