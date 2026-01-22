package defpackage;
/* compiled from: PG */
/* renamed from: fuz  reason: default package */
/* loaded from: classes.dex */
final class fuz extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final fuz d = new fuz(3);
    public static final fuz c = new fuz(2);
    public static final fuz b = new fuz(1);
    public static final fuz a = new fuz(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fuz(int i) {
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
                    int i2 = ogx.a;
                    izcVar.l("candidateConversations", new izq(izcVar.k("com.google.android.apps.miphone.aiai.nextconversation.data.ScoredCandidateConversation", new ogj(fvb.class), c)));
                    izcVar.l("version", izp.c);
                    return ocn.a;
                }
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                int i3 = ogx.a;
                izcVar2.l("candidateConversation", izcVar2.k("com.google.android.apps.miphone.aiai.nextconversation.data.CandidateConversation", new ogj(fux.class), a));
                izcVar2.l("modelPredictions", new izq(izk.c));
                return ocn.a;
            }
            return dor.H(obj);
        }
        izc izcVar3 = (izc) obj;
        ogo.e(izcVar3, "$this$dataTypeDescriptor");
        int i4 = ogx.a;
        izcVar3.l("participantId", izcVar3.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), b));
        izcVar3.l("isNext", izg.c);
        izcVar3.l("dailyLogFrequency", new izq(izk.c));
        izcVar3.l("conversationRelativeLocation", new izq(izk.c));
        izcVar3.l("logRecency", izk.c);
        izcVar3.l("timingMatch", new izq(izk.c));
        return ocn.a;
    }
}
