package defpackage;

import j$.time.Instant;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: chs  reason: default package */
/* loaded from: classes.dex */
public final class chs extends chb {
    public final String a;
    public final Instant b;
    private final chq c;
    private final Locale d;

    public chs() {
        throw null;
    }

    @Override // defpackage.chb
    public final Instant a() {
        return this.b;
    }

    @Override // defpackage.chb
    public final Locale b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof chs) {
            chs chsVar = (chs) obj;
            if (this.c.equals(chsVar.c) && this.a.equals(chsVar.a) && this.b.equals(chsVar.b) && this.d.equals(chsVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.c.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    @Override // defpackage.chu
    public final chq j() {
        return this.c;
    }

    public final String toString() {
        Locale locale = this.d;
        Instant instant = this.b;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(instant);
        String valueOf3 = String.valueOf(locale);
        return "UserInputCaption{type=" + valueOf + ", text=" + this.a + ", timestamp=" + valueOf2 + ", language=" + valueOf3 + "}";
    }

    public chs(chq chqVar, String str, Instant instant, Locale locale) {
        this.c = chqVar;
        this.a = str;
        this.b = instant;
        this.d = locale;
    }
}
