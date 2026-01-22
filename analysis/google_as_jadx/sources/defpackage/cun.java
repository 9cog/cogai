package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: cun  reason: default package */
/* loaded from: classes.dex */
public final class cun {
    public final Locale a;
    public final Locale b;
    public final boolean c;
    public final long d;

    public cun() {
        throw null;
    }

    public final boolean a(cun cunVar) {
        if (this.a.equals(cunVar.a) && this.b.equals(cunVar.b) && this.c == cunVar.c) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cun) {
            cun cunVar = (cun) obj;
            if (this.a.equals(cunVar.a) && this.b.equals(cunVar.b) && this.c == cunVar.c && this.d == cunVar.d) {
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
        long j = this.d;
        return ((int) (j ^ (j >>> 32))) ^ (((hashCode * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        Locale locale = this.b;
        String obj = this.a.toString();
        String obj2 = locale.toString();
        return "TranslationState{sourceLocale=" + obj + ", destinationLocale=" + obj2 + ", isTranslationActivated=" + this.c + ", timestampMillis=" + this.d + "}";
    }

    public cun(Locale locale, Locale locale2, boolean z, long j) {
        if (locale == null) {
            throw new NullPointerException("Null sourceLocale");
        }
        this.a = locale;
        if (locale2 != null) {
            this.b = locale2;
            this.c = z;
            this.d = j;
            return;
        }
        throw new NullPointerException("Null destinationLocale");
    }
}
