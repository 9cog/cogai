package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpy  reason: default package */
/* loaded from: classes.dex */
public final class bpy {
    public final CharSequence a;
    public final lgq b;
    public final lgq c;
    public final Object d;
    public final Bundle e;

    public bpy() {
        throw null;
    }

    public static bpy a(CharSequence charSequence, lgq lgqVar) {
        oto c = c();
        c.c = charSequence;
        c.v(lgqVar);
        return c.t();
    }

    public static bpy b(String str) {
        int i = lgq.d;
        return a(str, lmc.a);
    }

    public static oto c() {
        oto otoVar = new oto((byte[]) null);
        int i = lgq.d;
        lgq lgqVar = lmc.a;
        if (lgqVar != null) {
            otoVar.d = lgqVar;
            otoVar.u(Bundle.EMPTY);
            return otoVar;
        }
        throw new NullPointerException("Null hiddenLinks");
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpy) {
            bpy bpyVar = (bpy) obj;
            CharSequence charSequence = this.a;
            if (charSequence != null ? charSequence.equals(bpyVar.a) : bpyVar.a == null) {
                if (hie.T(this.b, bpyVar.b) && hie.T(this.c, bpyVar.c) && ((obj2 = this.d) != null ? obj2.equals(bpyVar.d) : bpyVar.d == null) && this.e.equals(bpyVar.e)) {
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
        int hashCode2 = ((((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        Object obj = this.d;
        if (obj != null) {
            i = obj.hashCode();
        }
        return this.e.hashCode() ^ (((hashCode2 * 1000003) ^ i) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.e;
        Object obj = this.d;
        lgq lgqVar = this.c;
        lgq lgqVar2 = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(lgqVar2);
        String valueOf3 = String.valueOf(lgqVar);
        String valueOf4 = String.valueOf(obj);
        String valueOf5 = String.valueOf(bundle);
        return "AiaiTextLinksResponse{fullText=" + valueOf + ", links=" + valueOf2 + ", hiddenLinks=" + valueOf3 + ", systemRepresentation=" + valueOf4 + ", extras=" + valueOf5 + "}";
    }

    public bpy(CharSequence charSequence, lgq lgqVar, lgq lgqVar2, Object obj, Bundle bundle) {
        this.a = charSequence;
        this.b = lgqVar;
        this.c = lgqVar2;
        this.d = obj;
        this.e = bundle;
    }
}
