package defpackage;
/* compiled from: PG */
/* renamed from: oaj  reason: default package */
/* loaded from: classes.dex */
public final class oaj {
    public final String a;
    public final int b;
    private final String c;

    public oaj(oai oaiVar) {
        this.a = oaiVar.b;
        this.b = oaiVar.a();
        this.c = oaiVar.toString();
    }

    public static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        return -1;
    }

    public static int b(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof oaj) && ((oaj) obj).c.equals(this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return this.c;
    }
}
