package defpackage;
/* compiled from: PG */
/* renamed from: fxl  reason: default package */
/* loaded from: classes.dex */
final class fxl extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final fxl d = new fxl(3);
    public static final fxl c = new fxl(2);
    public static final fxl b = new fxl(1);
    public static final fxl a = new fxl(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxl(int i) {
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
                    izcVar.l("id", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), b));
                    izcVar.l("name", izx.c);
                    izcVar.l("packageName", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName", new ogj(fvu.class), a));
                    izcVar.l("isDeviceUser", izg.c);
                    izcVar.l("lastInteractionTimestamp", izo.c);
                    izcVar.l("conversationThreadIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), c)));
                    izcVar.l("creationSource", new izm("com.google.android.apps.miphone.aiai.pecan.api.ConversationDataSource", obr.P("UNKNOWN", "CONVERSATION_NOTIFICATION", "CONVERSATION_RECONSTRUCTION", "MY_VOICE", "TRANSCRIPTION_CAPTION", "AMBIENT_ASR")));
                    return ocn.a;
                }
                return dor.H(obj);
            }
            return dor.H(obj);
        }
        a.v((izc) obj);
        return ocn.a;
    }
}
