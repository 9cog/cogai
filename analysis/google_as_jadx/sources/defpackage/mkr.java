package defpackage;
/* compiled from: PG */
/* renamed from: mkr  reason: default package */
/* loaded from: classes.dex */
public final class mkr {
    public final mjb a;
    public final lgq b;
    public final mju c;
    public final mju d;
    public final mju e;
    public final mju f;
    public final mju g;
    public final mju h;
    public final mju i;
    public final mju j;
    private final mkq k;

    public mkr() {
        throw null;
    }

    public static mkp a() {
        mkp mkpVar = new mkp();
        mkpVar.d(new mju(null));
        mkpVar.f(new mju(null));
        mkpVar.c(new mju(null));
        mkpVar.d = new mju(null);
        mkpVar.e = new mju(null);
        mkpVar.h = new mju(null);
        mkpVar.f = new mju(null);
        mkpVar.g = new mju(null);
        mkpVar.e();
        mkpVar.c = (byte) (mkpVar.c | 6);
        mkpVar.a = mjb.a;
        int i = lgq.d;
        mkpVar.b(lmc.a);
        mkpVar.b = new mkq();
        return mkpVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mkr) {
            mkr mkrVar = (mkr) obj;
            if (this.c.equals(mkrVar.c) && this.d.equals(mkrVar.d) && this.e.equals(mkrVar.e) && this.f.equals(mkrVar.f) && this.g.equals(mkrVar.g) && this.h.equals(mkrVar.h) && this.i.equals(mkrVar.i) && this.j.equals(mkrVar.j) && this.a.equals(mkrVar.a) && hie.T(this.b, mkrVar.b) && this.k.equals(mkrVar.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((((((this.c.hashCode() ^ 1000003) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
        return ((this.b.hashCode() ^ (((((((((((hashCode * 1000003) ^ this.j.hashCode()) * 1000003) ^ 1237) * (-721379959)) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ this.a.hashCode()) * 1000003)) * 1000003) ^ 385622423;
    }

    public final String toString() {
        mkq mkqVar = this.k;
        lgq lgqVar = this.b;
        mjb mjbVar = this.a;
        mju mjuVar = this.j;
        mju mjuVar2 = this.i;
        mju mjuVar3 = this.h;
        mju mjuVar4 = this.g;
        mju mjuVar5 = this.f;
        mju mjuVar6 = this.e;
        mju mjuVar7 = this.d;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(mjuVar7);
        String valueOf3 = String.valueOf(mjuVar6);
        String valueOf4 = String.valueOf(mjuVar5);
        String valueOf5 = String.valueOf(mjuVar4);
        String valueOf6 = String.valueOf(mjuVar3);
        String valueOf7 = String.valueOf(mjuVar2);
        String valueOf8 = String.valueOf(mjuVar);
        String valueOf9 = String.valueOf(mjbVar);
        String valueOf10 = String.valueOf(lgqVar);
        String valueOf11 = String.valueOf(mkqVar);
        return "TextClassifierOptions{coreModelProvider=" + valueOf + ", langIdModelProvider=" + valueOf2 + ", actionsSuggestionsModelProvider=" + valueOf3 + ", webrefModelProvider=" + valueOf4 + ", personNameModelProvider=" + valueOf5 + ", alternateContactModelProvider=" + valueOf6 + ", neuralMatchingEncoderProvider=" + valueOf7 + ", deepCluModelProvider=" + valueOf8 + ", enableFallback=false, contactOptions=null, enableInstalledApps=false, enableTranslationInClassifier=false, eventLogger=" + valueOf9 + ", actionsSuggestionsLocales=" + valueOf10 + ", intentGenerationOptions=" + valueOf11 + "}";
    }

    public mkr(mju mjuVar, mju mjuVar2, mju mjuVar3, mju mjuVar4, mju mjuVar5, mju mjuVar6, mju mjuVar7, mju mjuVar8, mjb mjbVar, lgq lgqVar, mkq mkqVar) {
        this.c = mjuVar;
        this.d = mjuVar2;
        this.e = mjuVar3;
        this.f = mjuVar4;
        this.g = mjuVar5;
        this.h = mjuVar6;
        this.i = mjuVar7;
        this.j = mjuVar8;
        this.a = mjbVar;
        this.b = lgqVar;
        this.k = mkqVar;
    }
}
