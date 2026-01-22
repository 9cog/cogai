package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpr  reason: default package */
/* loaded from: classes.dex */
public final class bpr {
    public final CharSequence a;
    private final Object b;
    private final Bundle c;

    public bpr() {
        throw null;
    }

    public static nqj a() {
        nqj nqjVar = new nqj();
        nqjVar.u(Bundle.EMPTY);
        return nqjVar;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpr) {
            bpr bprVar = (bpr) obj;
            if (this.a.equals(bprVar.a) && ((obj2 = this.b) != null ? obj2.equals(bprVar.b) : bprVar.b == null) && this.c.equals(bprVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        Object obj = this.b;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.c.hashCode() ^ (((hashCode2 * (-721379959)) ^ hashCode) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.c;
        Object obj = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(obj);
        String valueOf3 = String.valueOf(bundle);
        return "AiaiTextLanguageRequest{text=" + valueOf + ", defaultLocales=null, systemRepresentation=" + valueOf2 + ", extras=" + valueOf3 + "}";
    }

    public bpr(CharSequence charSequence, Object obj, Bundle bundle) {
        this.a = charSequence;
        this.b = obj;
        this.c = bundle;
    }
}
