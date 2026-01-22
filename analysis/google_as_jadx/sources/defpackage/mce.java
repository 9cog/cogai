package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: mce  reason: default package */
/* loaded from: classes.dex */
public final class mce {
    public static final mce a = new mce("", "", false);
    public final String b;
    public final String c;
    public final boolean d;

    static {
        new mce("\n", "  ", true);
    }

    private mce(String str, String str2, boolean z) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (str.matches("[\r\n]*")) {
            if (str2.matches("[ \t]*")) {
                this.b = str;
                this.c = str2;
                this.d = z;
                return;
            }
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
    }
}
