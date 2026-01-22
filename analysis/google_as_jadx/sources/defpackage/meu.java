package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: meu  reason: default package */
/* loaded from: classes.dex */
public final class meu {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;

    public meu() {
        throw null;
    }

    public static meu a(String str, String str2, String str3, int i, String str4, String str5, int i2) {
        String lowerCase = str2.toLowerCase(Locale.US);
        if (i < 0) {
            i = 443;
        }
        return new meu(str, lowerCase, str3, i, str4, str5, i2);
    }

    public final String b() {
        String str = this.b;
        if (str.hashCode() == 111001 && str.equals("pir")) {
            if (!hgz.ay(this.c)) {
                int i = this.d;
                if (i > 0 && i <= 65535) {
                    if (!hgz.ay(this.e)) {
                        if (!hgz.ay(this.f)) {
                            if (this.g < 0) {
                                return "PIR Uri had negative entry index";
                            }
                            return null;
                        }
                        return "PIR Uri had empty database version";
                    }
                    return "PIR Uri had empty database name";
                }
                return "PIR Uri lacked valid port";
            }
            return "PIR Uri lacked valid host";
        }
        return "Not a valid PIR scheme.";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof meu) {
            meu meuVar = (meu) obj;
            String str = this.a;
            if (str != null ? str.equals(meuVar.a) : meuVar.a == null) {
                if (this.b.equals(meuVar.b) && this.c.equals(meuVar.c) && this.d == meuVar.d && this.e.equals(meuVar.e) && this.f.equals(meuVar.f) && this.g == meuVar.g) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode2 = ((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode();
        int hashCode3 = (((((hashCode2 * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
        return this.g ^ (((hashCode3 * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PirUri{unparsedUri=" + this.a + ", scheme=" + this.b + ", host=" + this.c + ", port=" + this.d + ", databaseName=" + this.e + ", databaseVersion=" + this.f + ", entry=" + this.g + "}";
    }

    public meu(String str, String str2, String str3, int i, String str4, String str5, int i2) {
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null scheme");
        }
        this.b = str2;
        this.c = str3;
        this.d = i;
        if (str4 != null) {
            this.e = str4;
            if (str5 != null) {
                this.f = str5;
                this.g = i2;
                return;
            }
            throw new NullPointerException("Null databaseVersion");
        }
        throw new NullPointerException("Null databaseName");
    }
}
