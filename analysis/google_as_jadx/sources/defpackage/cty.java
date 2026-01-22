package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: cty  reason: default package */
/* loaded from: classes.dex */
public final class cty {
    public final Locale a;
    public final long b;

    public cty() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cty) {
            cty ctyVar = (cty) obj;
            if (this.a.equals(ctyVar.a) && this.b == ctyVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        return ((int) (j ^ (j >>> 32))) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "AsrDuration{locale=" + obj + ", durationMillis=" + this.b + "}";
    }

    public cty(Locale locale, long j) {
        this.a = locale;
        this.b = j;
    }
}
