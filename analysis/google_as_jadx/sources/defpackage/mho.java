package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: mho  reason: default package */
/* loaded from: classes.dex */
public final class mho {
    public final String a;
    public final String b;
    private final String c;

    public mho(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return String.format(Locale.US, "TextClassificationContext{packageName=%s, widgetType=%s, widgetVersion=%s}", this.a, this.b, this.c);
    }
}
