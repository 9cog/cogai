package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpt  reason: default package */
/* loaded from: classes.dex */
public final class bpt {
    public final String a;
    public final lgq b;
    public final Bundle c;
    private final Object d;

    public bpt() {
        throw null;
    }

    public static bps a() {
        bps bpsVar = new bps();
        bpsVar.c(Bundle.EMPTY);
        return bpsVar;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpt) {
            bpt bptVar = (bpt) obj;
            if (this.a.equals(bptVar.a) && hie.T(this.b, bptVar.b) && ((obj2 = this.d) != null ? obj2.equals(bptVar.d) : bptVar.d == null) && this.c.equals(bptVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        Object obj = this.d;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.c.hashCode() ^ (((hashCode2 * 1000003) ^ hashCode) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.c;
        Object obj = this.d;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(obj);
        String valueOf3 = String.valueOf(bundle);
        return "AiaiTextLanguageResponse{id=" + this.a + ", entityConfidence=" + valueOf + ", systemRepresentation=" + valueOf2 + ", extras=" + valueOf3 + "}";
    }

    public bpt(String str, lgq lgqVar, Object obj, Bundle bundle) {
        this.a = str;
        this.b = lgqVar;
        this.d = obj;
        this.c = bundle;
    }
}
