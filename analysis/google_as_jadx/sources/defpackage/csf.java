package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: csf  reason: default package */
/* loaded from: classes.dex */
final class csf {
    public final Locale a;
    public final boolean b;

    public csf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof csf) {
            csf csfVar = (csf) obj;
            if (this.a.equals(csfVar.a) && this.b == csfVar.b) {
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
        return "LocaleAvailability{locale=" + obj + ", isAvailable=" + this.b + "}";
    }

    public csf(Locale locale, boolean z) {
        if (locale == null) {
            throw new NullPointerException("Null locale");
        }
        this.a = locale;
        this.b = z;
    }
}
