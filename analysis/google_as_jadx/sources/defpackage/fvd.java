package defpackage;
/* compiled from: PG */
/* renamed from: fvd  reason: default package */
/* loaded from: classes.dex */
final class fvd extends ogp implements oft {
    private final /* synthetic */ int f;
    public static final fvd e = new fvd(4);
    public static final fvd d = new fvd(3);
    public static final fvd c = new fvd(2);
    public static final fvd b = new fvd(1);
    public static final fvd a = new fvd(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fvd(int i) {
        super(1);
        this.f = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        izc izcVar = (izc) obj;
                        ogo.e(izcVar, "$this$dataTypeDescriptor");
                        izcVar.l("dataSource", new izm("com.google.android.apps.miphone.aiai.pecan.api.ConversationDataSource", obr.P("UNKNOWN", "CONVERSATION_NOTIFICATION", "CONVERSATION_RECONSTRUCTION", "MY_VOICE", "TRANSCRIPTION_CAPTION", "AMBIENT_ASR")));
                        izcVar.l("hasNewMessage", izg.c);
                        izcVar.l("userActivity", new izm("com.google.android.apps.miphone.aiai.pecan.api.UserActivity", obr.P("UNKNOWN", "CONVERSATION_ENTERED", "CONVERSATION_ZERO_STATE", "CONVERSATION_SENT", "CONVERSATION_RECEIVED", "CONVERSATION_DELETED", "CONVERSATION_EXITED", "CONVERSATION_ON_SCREEN_PAUSED", "CONVERSATION_ON_SCREEN_RESUMED", "NOTIFICATION_RECEIVED", "NOTIFICATION_SEEN", "NOTIFICATION_DIRECT_REPLIED", "NOTIFICATION_SUGGESTED_REPLY_SENT", "NOTIFICATION_REPLIED_MESSAGE", "NOTIFICATION_REMOVED")));
                        int i2 = ogx.a;
                        izcVar.l("conversationFragmentId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationFragmentId", new ogj(fvk.class), b));
                        izcVar.l("conversationThreadId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), a));
                        izcVar.l("deviceUserId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), c));
                        izcVar.l("participantIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), d)));
                        izcVar.l("processingTimestamp", izo.c);
                        return ocn.a;
                    }
                    return dor.H(obj);
                }
                return dor.H(obj);
            }
            return dor.H(obj);
        }
        return dor.H(obj);
    }
}
