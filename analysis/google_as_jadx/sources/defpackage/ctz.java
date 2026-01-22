package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: ctz  reason: default package */
/* loaded from: classes.dex */
public final class ctz {
    public final Locale a;
    public final long b;

    public ctz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ctz) {
            ctz ctzVar = (ctz) obj;
            if (this.a.equals(ctzVar.a) && this.b == ctzVar.b) {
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
        return "AsrLocaleHistoryEntry{locale=" + obj + ", timestampMillis=" + this.b + "}";
    }

    public ctz(Locale locale, long j) {
        if (locale == null) {
            throw new NullPointerException("Null locale");
        }
        this.a = locale;
        this.b = j;
    }
}
