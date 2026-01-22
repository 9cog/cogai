package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: cum  reason: default package */
/* loaded from: classes.dex */
public final class cum {
    public final Locale a;
    public final Locale b;
    public final long c;

    public cum() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cum) {
            cum cumVar = (cum) obj;
            if (this.a.equals(cumVar.a) && this.b.equals(cumVar.b) && this.c == cumVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        long j = this.c;
        return ((int) (j ^ (j >>> 32))) ^ (hashCode * 1000003);
    }

    public final String toString() {
        Locale locale = this.b;
        String obj = this.a.toString();
        String obj2 = locale.toString();
        return "TranslationDuration{sourceLocale=" + obj + ", destinationLocale=" + obj2 + ", durationMillis=" + this.c + "}";
    }

    public cum(Locale locale, Locale locale2, long j) {
        this.a = locale;
        this.b = locale2;
        this.c = j;
    }
}
