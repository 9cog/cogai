package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: chp  reason: default package */
/* loaded from: classes.dex */
public final class chp extends chn {
    public final String a;
    public final int b;
    public final boolean c;
    public final Optional d;
    public final Optional e;
    public final Optional f;
    private final chq g;

    public chp() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof chp) {
            chp chpVar = (chp) obj;
            if (this.g.equals(chpVar.g) && this.a.equals(chpVar.a) && this.b == chpVar.b && this.c == chpVar.c && this.d.equals(chpVar.d) && this.e.equals(chpVar.e) && this.f.equals(chpVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((this.g.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i2 = hashCode * 1000003;
        return this.f.hashCode() ^ ((((((((i2 ^ this.b) * 1000003) ^ i) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003);
    }

    @Override // defpackage.chu
    public final chq j() {
        return this.g;
    }

    public final String toString() {
        Optional optional = this.f;
        Optional optional2 = this.e;
        Optional optional3 = this.d;
        String valueOf = String.valueOf(this.g);
        String valueOf2 = String.valueOf(optional3);
        String valueOf3 = String.valueOf(optional2);
        String valueOf4 = String.valueOf(optional);
        return "TranscriptionCaption{type=" + valueOf + ", text=" + this.a + ", id=" + this.b + ", isPartial=" + this.c + ", captionStyleSegments=" + valueOf2 + ", vocalBurstPositions=" + valueOf3 + ", language=" + valueOf4 + "}";
    }

    public chp(chq chqVar, String str, int i, boolean z, Optional optional, Optional optional2, Optional optional3) {
        this.g = chqVar;
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = optional;
        this.e = optional2;
        this.f = optional3;
    }
}
