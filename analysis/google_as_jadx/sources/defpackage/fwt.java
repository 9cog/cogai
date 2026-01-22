package defpackage;
/* compiled from: PG */
/* renamed from: fwt  reason: default package */
/* loaded from: classes.dex */
final class fwt extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final fwt b = new fwt(1);
    public static final fwt a = new fwt(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwt(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            return dor.H(obj);
        }
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("contactName", izx.c);
        izcVar.l("packageName", izx.c);
        izcVar.l("isSender", izg.c);
        int i = ogx.a;
        izcVar.l("conversationThreadIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), b)));
        return ocn.a;
    }
}
