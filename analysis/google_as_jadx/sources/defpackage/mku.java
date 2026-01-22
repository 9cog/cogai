package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: mku  reason: default package */
/* loaded from: classes.dex */
public final class mku {
    private final lgq a;

    public mku() {
        throw null;
    }

    public final float a(int i) {
        hgz.as(i, ((lmc) this.a).c);
        return ((mks) this.a.get(i)).b;
    }

    public final int b() {
        return ((lmc) this.a).c;
    }

    public final Locale c(int i) {
        hgz.as(i, ((lmc) this.a).c);
        return ((mks) this.a.get(i)).a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mku) {
            return hie.T(this.a, ((mku) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "TextLanguage{locales=" + valueOf + "}";
    }

    public mku(lgq lgqVar) {
        this.a = lgqVar;
    }
}
