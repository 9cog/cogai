package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bpc  reason: default package */
/* loaded from: classes.dex */
public final class bpc {
    public final lgq a;
    public final lgq b;
    public final int c;
    public final Object d;
    private final bpj e;
    private final String f;
    private final Bundle g;

    public bpc() {
        throw null;
    }

    public static iji a() {
        iji ijiVar = new iji();
        ijiVar.l(Bundle.EMPTY);
        return ijiVar;
    }

    public final boolean equals(Object obj) {
        bpj bpjVar;
        lgq lgqVar;
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpc) {
            bpc bpcVar = (bpc) obj;
            if (hie.T(this.a, bpcVar.a) && ((bpjVar = this.e) != null ? bpjVar.equals(bpcVar.e) : bpcVar.e == null) && ((lgqVar = this.b) != null ? hie.T(lgqVar, bpcVar.b) : bpcVar.b == null) && this.c == bpcVar.c && this.f.equals(bpcVar.f) && ((obj2 = this.d) != null ? obj2.equals(bpcVar.d) : bpcVar.d == null) && this.g.equals(bpcVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.a.hashCode() ^ 1000003;
        bpj bpjVar = this.e;
        int i = 0;
        if (bpjVar == null) {
            hashCode = 0;
        } else {
            hashCode = bpjVar.hashCode();
        }
        int i2 = ((hashCode3 * 1000003) ^ hashCode) * 1000003;
        lgq lgqVar = this.b;
        if (lgqVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = lgqVar.hashCode();
        }
        int hashCode4 = (((((i2 ^ hashCode2) * 1000003) ^ this.c) * 1000003) ^ this.f.hashCode()) * 1000003;
        Object obj = this.d;
        if (obj != null) {
            i = obj.hashCode();
        }
        return this.g.hashCode() ^ ((hashCode4 ^ i) * 1000003);
    }

    public final String toString() {
        Bundle bundle = this.g;
        Object obj = this.d;
        lgq lgqVar = this.b;
        bpj bpjVar = this.e;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(bpjVar);
        String valueOf3 = String.valueOf(lgqVar);
        String valueOf4 = String.valueOf(obj);
        String valueOf5 = String.valueOf(bundle);
        return "AiaiConversationActionsRequest{messages=" + valueOf + ", typeConfig=" + valueOf2 + ", hints=" + valueOf3 + ", maxSuggestions=" + this.c + ", callingPackageName=" + this.f + ", systemRepresentation=" + valueOf4 + ", extras=" + valueOf5 + "}";
    }

    public bpc(lgq lgqVar, bpj bpjVar, lgq lgqVar2, int i, String str, Object obj, Bundle bundle) {
        this.a = lgqVar;
        this.e = bpjVar;
        this.b = lgqVar2;
        this.c = i;
        this.f = str;
        this.d = obj;
        this.g = bundle;
    }
}
