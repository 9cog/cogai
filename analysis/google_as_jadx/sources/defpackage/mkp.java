package defpackage;
/* compiled from: PG */
/* renamed from: mkp  reason: default package */
/* loaded from: classes.dex */
public final class mkp {
    public mjb a;
    public mkq b;
    public byte c;
    public mju d;
    public mju e;
    public mju f;
    public mju g;
    public mju h;
    private lgq i;
    private mju j;
    private mju k;
    private mju l;

    public final mkr a() {
        mju mjuVar;
        mju mjuVar2;
        mju mjuVar3;
        mju mjuVar4;
        mju mjuVar5;
        mju mjuVar6;
        mju mjuVar7;
        mju mjuVar8;
        mjb mjbVar;
        lgq lgqVar;
        mkq mkqVar;
        if (this.c == 7 && (mjuVar = this.j) != null && (mjuVar2 = this.k) != null && (mjuVar3 = this.l) != null && (mjuVar4 = this.d) != null && (mjuVar5 = this.e) != null && (mjuVar6 = this.f) != null && (mjuVar7 = this.g) != null && (mjuVar8 = this.h) != null && (mjbVar = this.a) != null && (lgqVar = this.i) != null && (mkqVar = this.b) != null) {
            return new mkr(mjuVar, mjuVar2, mjuVar3, mjuVar4, mjuVar5, mjuVar6, mjuVar7, mjuVar8, mjbVar, lgqVar, mkqVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.j == null) {
            sb.append(" coreModelProvider");
        }
        if (this.k == null) {
            sb.append(" langIdModelProvider");
        }
        if (this.l == null) {
            sb.append(" actionsSuggestionsModelProvider");
        }
        if (this.d == null) {
            sb.append(" webrefModelProvider");
        }
        if (this.e == null) {
            sb.append(" personNameModelProvider");
        }
        if (this.f == null) {
            sb.append(" alternateContactModelProvider");
        }
        if (this.g == null) {
            sb.append(" neuralMatchingEncoderProvider");
        }
        if (this.h == null) {
            sb.append(" deepCluModelProvider");
        }
        if ((this.c & 1) == 0) {
            sb.append(" enableFallback");
        }
        if ((this.c & 2) == 0) {
            sb.append(" enableInstalledApps");
        }
        if ((this.c & 4) == 0) {
            sb.append(" enableTranslationInClassifier");
        }
        if (this.a == null) {
            sb.append(" eventLogger");
        }
        if (this.i == null) {
            sb.append(" actionsSuggestionsLocales");
        }
        if (this.b == null) {
            sb.append(" intentGenerationOptions");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.i = lgqVar;
            return;
        }
        throw new NullPointerException("Null actionsSuggestionsLocales");
    }

    public final void c(mju mjuVar) {
        if (mjuVar != null) {
            this.l = mjuVar;
            return;
        }
        throw new NullPointerException("Null actionsSuggestionsModelProvider");
    }

    public final void d(mju mjuVar) {
        if (mjuVar != null) {
            this.j = mjuVar;
            return;
        }
        throw new NullPointerException("Null coreModelProvider");
    }

    public final void e() {
        this.c = (byte) (this.c | 1);
    }

    public final void f(mju mjuVar) {
        if (mjuVar != null) {
            this.k = mjuVar;
            return;
        }
        throw new NullPointerException("Null langIdModelProvider");
    }
}
