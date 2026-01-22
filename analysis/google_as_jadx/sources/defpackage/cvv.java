package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cvv  reason: default package */
/* loaded from: classes.dex */
public final class cvv {
    public final String a;
    public final Optional b;
    public final Optional c;

    public cvv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cvv) {
            cvv cvvVar = (cvv) obj;
            if (this.a.equals(cvvVar.a) && this.b.equals(cvvVar.b) && this.c.equals(cvvVar.c)) {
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
        String obj = this.b.toString();
        String obj2 = optional.toString();
        return "FusedCaptionResult{asrText=" + this.a + ", vocalBurstPositions=" + obj + ", segmentStyles=" + obj2 + "}";
    }

    public cvv(String str, Optional optional, Optional optional2) {
        if (str == null) {
            throw new NullPointerException("Null asrText");
        }
        this.a = str;
        if (optional != null) {
            this.b = optional;
            if (optional2 != null) {
                this.c = optional2;
                return;
            }
            throw new NullPointerException("Null segmentStyles");
        }
        throw new NullPointerException("Null vocalBurstPositions");
    }
}
