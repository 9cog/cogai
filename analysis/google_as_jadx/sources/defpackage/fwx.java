package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: fwx  reason: default package */
/* loaded from: classes.dex */
final class fwx extends ogp implements oft {
    private final /* synthetic */ int i;
    public static final fwx h = new fwx(7);
    public static final fwx g = new fwx(6);
    public static final fwx f = new fwx(5);
    public static final fwx e = new fwx(4);
    public static final fwx d = new fwx(3);
    public static final fwx c = new fwx(2);
    public static final fwx b = new fwx(1);
    public static final fwx a = new fwx(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwx(int i) {
        super(1);
        this.i = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.i) {
            case 0:
                a.v((izc) obj);
                return ocn.a;
            case 1:
                return dor.H(obj);
            case 2:
                return dor.H(obj);
            case 3:
                ogo.e((izc) obj, "$this$dataTypeDescriptor");
                return ocn.a;
            case 4:
                izc izcVar = (izc) obj;
                ogo.e(izcVar, "$this$dataTypeDescriptor");
                int i = ogx.a;
                izcVar.l("id", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.MessageId", new ogj(fvm.class), c));
                izcVar.l("title", izx.c);
                izcVar.l("contactName", izx.c);
                izcVar.l("text", izx.c);
                izcVar.l("isSent", izg.c);
                izcVar.l("isNewMessage", izg.c);
                izcVar.l("timestamp", izx.c);
                izcVar.l("renderingTimestamp", izo.c);
                izcVar.l("signatureOverride", izx.c);
                izcVar.l("autofillId", izcVar.k("com.google.android.apps.miphone.aiai.api.visualcortex.AiAiAutofillId", new ogj(bqi.class), d));
                izcVar.l("messageActivity", new izm("com.google.android.apps.miphone.aiai.pecan.internal.MessageActivity", obr.P("UNKNOWN", "DEFAULT", "SENT", "RECEIVED")));
                izcVar.l("signature", izx.c);
                return ocn.a;
            case Barcode.PRODUCT /* 5 */:
                return dor.H(obj);
            case Barcode.SMS /* 6 */:
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                izcVar2.l("id", izx.c);
                izcVar2.l("isStatic", izg.c);
                return ocn.a;
            default:
                izc izcVar3 = (izc) obj;
                ogo.e(izcVar3, "$this$dataTypeDescriptor");
                int i2 = ogx.a;
                izcVar3.l("id", izcVar3.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationFragmentId", new ogj(fvk.class), b));
                izcVar3.l("packageName", izcVar3.k("com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName", new ogj(fvu.class), a));
                izcVar3.l("messages", new izq(izcVar3.k("com.google.android.apps.miphone.aiai.pecan.internal.Message", new ogj(fxj.class), e)));
                izcVar3.l("isScroll", izg.c);
                izcVar3.l("conversationThreadId", izcVar3.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), f));
                izcVar3.l("dataSource", new izm("com.google.android.apps.miphone.aiai.pecan.api.ConversationDataSource", obr.P("UNKNOWN", "CONVERSATION_NOTIFICATION", "CONVERSATION_RECONSTRUCTION", "MY_VOICE", "TRANSCRIPTION_CAPTION", "AMBIENT_ASR")));
                izcVar3.l("conversationScopedIds", new izq(izcVar3.k("com.google.android.apps.miphone.aiai.pecan.api.ConversationScopedId", new ogj(fvj.class), g)));
                izcVar3.l("userActivity", new izm("com.google.android.apps.miphone.aiai.pecan.api.UserActivity", obr.P("UNKNOWN", "CONVERSATION_ENTERED", "CONVERSATION_ZERO_STATE", "CONVERSATION_SENT", "CONVERSATION_RECEIVED", "CONVERSATION_DELETED", "CONVERSATION_EXITED", "CONVERSATION_ON_SCREEN_PAUSED", "CONVERSATION_ON_SCREEN_RESUMED", "NOTIFICATION_RECEIVED", "NOTIFICATION_SEEN", "NOTIFICATION_DIRECT_REPLIED", "NOTIFICATION_SUGGESTED_REPLY_SENT", "NOTIFICATION_REPLIED_MESSAGE", "NOTIFICATION_REMOVED")));
                izcVar3.l("captureTimestamp", izo.c);
                izcVar3.l("hasNewMessage", izg.c);
                return ocn.a;
        }
    }
}
