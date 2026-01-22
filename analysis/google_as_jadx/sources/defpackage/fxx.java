package defpackage;
/* compiled from: PG */
/* renamed from: fxx  reason: default package */
/* loaded from: classes.dex */
final class fxx extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final fxx d = new fxx(3);
    public static final fxx c = new fxx(2);
    public static final fxx b = new fxx(1);
    public static final fxx a = new fxx(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxx(int i) {
        super(1);
        this.e = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    izc izcVar = (izc) obj;
                    ogo.e(izcVar, "$this$dataTypeDescriptor");
                    izcVar.l("version", izr.c);
                    int i2 = ogx.a;
                    izcVar.l("conversationThreadId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), b));
                    izcVar.l("entityPredictions", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.labelers.entityextraction.ScoredEntityPrediction", new ogj(fya.class), c)));
                    return ocn.a;
                }
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                int i3 = ogx.a;
                izcVar2.l("prediction", izcVar2.k("com.google.android.apps.miphone.aiai.pecan.labelers.entityextraction.EntityPrediction", new ogj(fxz.class), a));
                izcVar2.l("score", izn.c);
                return ocn.a;
            }
            return dor.H(obj);
        }
        izc izcVar3 = (izc) obj;
        ogo.e(izcVar3, "$this$dataTypeDescriptor");
        izcVar3.l("entityString", izx.c);
        izcVar3.l("entityClass", izx.c);
        return ocn.a;
    }
}
