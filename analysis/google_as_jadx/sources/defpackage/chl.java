package defpackage;

import j$.time.Instant;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: chl  reason: default package */
/* loaded from: classes.dex */
public final class chl extends chb {
    public final String a;
    private final chq b;
    private final Instant c;
    private final Locale d;

    public chl() {
        throw null;
    }

    @Override // defpackage.chb
    public final Instant a() {
        return this.c;
    }

    @Override // defpackage.chb
    public final Locale b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof chl) {
            chl chlVar = (chl) obj;
            if (this.b.equals(chlVar.b) && this.a.equals(chlVar.a) && this.c.equals(chlVar.c) && this.d.equals(chlVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((this.b.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
        return this.d.hashCode() ^ (((hashCode * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    @Override // defpackage.chu
    public final chq j() {
        return this.b;
    }

    public final String toString() {
        Locale locale = this.d;
        Instant instant = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(instant);
        String valueOf3 = String.valueOf(locale);
        return "SystemMessageCaption{type=" + valueOf + ", text=" + this.a + ", timestamp=" + valueOf2 + ", language=" + valueOf3 + "}";
    }

    public chl(chq chqVar, String str, Instant instant, Locale locale) {
        this.b = chqVar;
        this.a = str;
        this.c = instant;
        this.d = locale;
    }
}
