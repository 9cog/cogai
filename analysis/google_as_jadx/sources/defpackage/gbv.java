package defpackage;
/* compiled from: PG */
/* renamed from: gbv  reason: default package */
/* loaded from: classes.dex */
final class gbv extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final gbv d = new gbv(3);
    public static final gbv c = new gbv(2);
    public static final gbv b = new gbv(1);
    public static final gbv a = new gbv(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbv(int i) {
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
                    izcVar.l("riskType", new izm("com.google.android.apps.miphone.aiai.safecomms.common.ConversationAnalysisResult.RiskType", obr.P("OTHER", "PHISHING", "PASSWORD_THEFT")));
                    izcVar.l("verdict", new izm("com.google.android.apps.miphone.aiai.safecomms.common.ConversationAnalysisResult.Verdict", obr.P("NOT_APPLICABLE", "SAFE", "AMBIGUOUS", "HARMFUL")));
                    int i2 = ogx.a;
                    izcVar.l("harmfulMessages", new izq(izcVar.k("com.google.android.apps.miphone.aiai.safecomms.common.Message", new ogj(gbs.class), a)));
                    izcVar.l("conversationContext", izcVar.k("com.google.android.apps.miphone.aiai.safecomms.common.ConversationContext", new ogj(gbr.class), c));
                    izcVar.l("version", izr.c);
                    return ocn.a;
                }
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                izcVar2.l("appPackageName", izx.c);
                izcVar2.l("lastSource", new izm("com.google.android.apps.miphone.aiai.safecomms.common.ConversationContext.Source", obr.P("NOTIFICATION", "SCREEN_CONTENTS")));
                izcVar2.l("notificationKey", new izt(izx.c));
                izcVar2.l("conversationThreadId", new izt(izx.c));
                return ocn.a;
            }
            izc izcVar3 = (izc) obj;
            ogo.e(izcVar3, "$this$dataTypeDescriptor");
            izcVar3.l("rawText", izx.c);
            return ocn.a;
        }
        izc izcVar4 = (izc) obj;
        ogo.e(izcVar4, "$this$dataTypeDescriptor");
        izcVar4.l("rawText", izx.c);
        int i3 = ogx.a;
        izcVar4.l("sender", izcVar4.k("com.google.android.apps.miphone.aiai.safecomms.common.Sender", new ogj(gbt.class), b));
        return ocn.a;
    }
}
