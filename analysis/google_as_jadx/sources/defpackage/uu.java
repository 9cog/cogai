package defpackage;

import android.os.LocaleList;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: uu  reason: default package */
/* loaded from: classes.dex */
public final class uu {
    public static final uu a = a(new Locale[0]);
    public final uv b;

    private uu(uv uvVar) {
        this.b = uvVar;
    }

    public static uu a(Locale... localeArr) {
        return c(new LocaleList(localeArr));
    }

    public static uu b() {
        return c(LocaleList.getDefault());
    }

    public static uu c(LocaleList localeList) {
        return new uu(new uv(localeList));
    }

    public final String d() {
        return this.b.a.toLanguageTags();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof uu) && this.b.equals(((uu) obj).b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return this.b.toString();
    }
}
