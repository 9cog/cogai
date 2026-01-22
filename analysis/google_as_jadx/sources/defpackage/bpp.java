package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpp  reason: default package */
/* loaded from: classes.dex */
public final class bpp {
    public final CharSequence a;
    public final Bundle b;
    public final lgq c;
    public final lgq d;
    public final String e;
    private final Object f;

    public bpp() {
        throw null;
    }

    public static bpo a() {
        bpo bpoVar = new bpo();
        bpoVar.d(Bundle.EMPTY);
        return bpoVar;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpp) {
            bpp bppVar = (bpp) obj;
            CharSequence charSequence = this.a;
            if (charSequence != null ? charSequence.equals(bppVar.a) : bppVar.a == null) {
                if (this.b.equals(bppVar.b) && hie.T(this.c, bppVar.c) && hie.T(this.d, bppVar.d) && this.e.equals(bppVar.e) && ((obj2 = this.f) != null ? obj2.equals(bppVar.f) : bppVar.f == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        CharSequence charSequence = this.a;
        int i = 0;
        if (charSequence == null) {
            hashCode = 0;
        } else {
            hashCode = charSequence.hashCode();
        }
        int hashCode2 = ((((((((hashCode ^ 1000003) * (-429739981)) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        Object obj = this.f;
        if (obj != null) {
            i = obj.hashCode();
        }
        return (hashCode2 * 1000003) ^ i;
    }

    public final String toString() {
        Object obj = this.f;
        lgq lgqVar = this.d;
        lgq lgqVar2 = this.c;
        Bundle bundle = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bundle);
        String valueOf3 = String.valueOf(lgqVar2);
        String valueOf4 = String.valueOf(lgqVar);
        String valueOf5 = String.valueOf(obj);
        return "AiaiTextClassificationResponse{text=" + valueOf + ", legacyIcon=null, legacyLabel=null, legacyIntent=null, legacyOnClickListener=null, extras=" + valueOf2 + ", actions=" + valueOf3 + ", entityConfidence=" + valueOf4 + ", id=" + this.e + ", systemRepresentation=" + valueOf5 + "}";
    }

    public bpp(CharSequence charSequence, Bundle bundle, lgq lgqVar, lgq lgqVar2, String str, Object obj) {
        this.a = charSequence;
        this.b = bundle;
        this.c = lgqVar;
        this.d = lgqVar2;
        this.e = str;
        this.f = obj;
    }
}
