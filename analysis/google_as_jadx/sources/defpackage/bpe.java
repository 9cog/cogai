package defpackage;
/* compiled from: PG */
/* renamed from: bpe  reason: default package */
/* loaded from: classes.dex */
public final class bpe {
    public final lgq a;
    public final String b;

    public bpe() {
        throw null;
    }

    public static bpe a() {
        bpd bpdVar = new bpd();
        int i = lgq.d;
        bpdVar.b(lmc.a);
        bpdVar.c("");
        return bpdVar.a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpe) {
            bpe bpeVar = (bpe) obj;
            if (hie.T(this.a, bpeVar.a) && this.b.equals(bpeVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "AiaiConversationActionsResponse{actions=" + valueOf + ", id=" + this.b + "}";
    }

    public bpe(lgq lgqVar, String str) {
        this.a = lgqVar;
        this.b = str;
    }
}
