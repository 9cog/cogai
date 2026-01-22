package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ful  reason: default package */
/* loaded from: classes.dex */
public final class ful {
    public final String a;
    public final fpy b;
    public final fpy c;
    public final List d;

    public ful() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ful) {
            ful fulVar = (ful) obj;
            if (this.a.equals(fulVar.a) && this.b.equals(fulVar.b) && this.c.equals(fulVar.c) && hie.T(this.d, fulVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        List list = this.d;
        fpy fpyVar = this.c;
        String obj = this.b.toString();
        String obj2 = fpyVar.toString();
        String obj3 = list.toString();
        return "CachedSpanState{sessionId=" + this.a + ", screenTextSpan=" + obj + ", suggestedTextSpan=" + obj2 + ", screenTexts=" + obj3 + "}";
    }

    public ful(String str, fpy fpyVar, fpy fpyVar2, List list) {
        this.a = str;
        this.b = fpyVar;
        this.c = fpyVar2;
        if (list == null) {
            throw new NullPointerException("Null screenTexts");
        }
        this.d = list;
    }
}
