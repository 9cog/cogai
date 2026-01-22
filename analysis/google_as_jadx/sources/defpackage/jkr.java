package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jkr  reason: default package */
/* loaded from: classes.dex */
public final class jkr {
    public final Optional a;

    public jkr() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jkr) {
            return this.a.equals(((jkr) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "ForegroundDownloadParams{downloadConditions=" + obj + "}";
    }

    public jkr(Optional optional) {
        if (optional == null) {
            throw new NullPointerException("Null downloadConditions");
        }
        this.a = optional;
    }
}
