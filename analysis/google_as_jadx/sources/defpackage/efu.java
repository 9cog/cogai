package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: efu  reason: default package */
/* loaded from: classes.dex */
public final class efu {
    public final String a;
    private final String b;

    public efu() {
        throw null;
    }

    public static efu a(Locale locale) {
        return new efu(locale.getLanguage().toLowerCase(Locale.ENGLISH), locale.getCountry().toLowerCase(Locale.ENGLISH));
    }

    public final String b() {
        String str = efx.a;
        String str2 = this.a;
        String str3 = this.b;
        if (str3.isEmpty()) {
            return str2;
        }
        return (str2 + "-" + str3).toLowerCase(Locale.ENGLISH);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof efu) {
            efu efuVar = (efu) obj;
            if (this.a.equals(efuVar.a) && this.b.equals(efuVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "LocaleData{language=" + this.a + ", region=" + this.b + "}";
    }

    public efu(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null language");
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
            return;
        }
        throw new NullPointerException("Null region");
    }
}
