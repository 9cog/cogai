package defpackage;

import java.util.Locale;
/* compiled from: PG */
/* renamed from: dzj  reason: default package */
/* loaded from: classes.dex */
public final class dzj {
    public final Locale a;
    public final dzi b;

    public dzj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dzj) {
            dzj dzjVar = (dzj) obj;
            if (this.a.equals(dzjVar.a) && this.b.equals(dzjVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        dzi dziVar = this.b;
        String obj = this.a.toString();
        String obj2 = dziVar.toString();
        return "LangIdResult{locale=" + obj + ", asrSwitchResult=" + obj2 + "}";
    }

    public dzj(Locale locale, dzi dziVar) {
        if (locale == null) {
            throw new NullPointerException("Null locale");
        }
        this.a = locale;
        if (dziVar != null) {
            this.b = dziVar;
            return;
        }
        throw new NullPointerException("Null asrSwitchResult");
    }
}
