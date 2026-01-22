package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ext  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ext extends ogn implements oft {
    private final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ext(Object obj, int i) {
        super(1, obj, exo.class, "postPredictionTargets", "postPredictionTargets(Lcom/google/android/apps/miphone/aiai/echo/commons/PredictionUpdate;)V");
        this.a = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.a != 0) {
            ewx ewxVar = (ewx) obj;
            ogo.e(ewxVar, "p0");
            ((exo) this.c).d(ewxVar);
            return ocn.a;
        }
        ewx ewxVar2 = (ewx) obj;
        ogo.e(ewxVar2, "p0");
        ((exo) this.c).c(ewxVar2);
        return ocn.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ext(Object obj, int i, byte[] bArr) {
        super(1, obj, exo.class, "postSharesheetPredictionTargets", "postSharesheetPredictionTargets(Lcom/google/android/apps/miphone/aiai/echo/commons/PredictionUpdate;)V");
        this.a = i;
    }
}
