package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: chj  reason: default package */
/* loaded from: classes.dex */
public final class chj extends chu {
    public final chz a;
    public final Locale b;
    public final Optional c;
    public final Optional d;
    private final chq e;

    public chj() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof chj) {
            chj chjVar = (chj) obj;
            if (this.e.equals(chjVar.e) && this.a.equals(chjVar.a) && this.b.equals(chjVar.b) && this.c.equals(chjVar.c) && this.d.equals(chjVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.e.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    @Override // defpackage.chu
    public final chq j() {
        return this.e;
    }

    public final String toString() {
        Optional optional = this.d;
        Optional optional2 = this.c;
        Locale locale = this.b;
        chz chzVar = this.a;
        String valueOf = String.valueOf(this.e);
        String valueOf2 = String.valueOf(chzVar);
        String valueOf3 = String.valueOf(locale);
        String valueOf4 = String.valueOf(optional2);
        String valueOf5 = String.valueOf(optional);
        return "SoundEventCaption{type=" + valueOf + ", label=" + valueOf2 + ", language=" + valueOf3 + ", secondaryLabel=" + valueOf4 + ", startTime=" + valueOf5 + "}";
    }

    public chj(chq chqVar, chz chzVar, Locale locale, Optional optional, Optional optional2) {
        this.e = chqVar;
        this.a = chzVar;
        this.b = locale;
        this.c = optional;
        this.d = optional2;
    }
}
