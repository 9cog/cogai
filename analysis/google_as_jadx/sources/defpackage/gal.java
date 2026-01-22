package defpackage;
/* compiled from: PG */
/* renamed from: gal  reason: default package */
/* loaded from: classes.dex */
final class gal extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final gal b = new gal(1);
    public static final gal a = new gal(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gal(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            izc izcVar = (izc) obj;
            ogo.e(izcVar, "$this$dataTypeDescriptor");
            izcVar.l("eventType", new izm("com.google.android.apps.miphone.aiai.people.common.pecan.PeopleSuggestLabel.EventType", obr.P("TYPE_UNKNOWN", "SENT_MSG", "RECEIVED_MSG")));
            izcVar.l("eventTime", izo.c);
            return ocn.a;
        }
        izc izcVar2 = (izc) obj;
        ogo.e(izcVar2, "$this$dataTypeDescriptor");
        izcVar2.l("version", izr.c);
        izcVar2.l("packageName", izx.c);
        izcVar2.l("conversationTitle", izx.c);
        int i = ogx.a;
        izcVar2.l("events", new izq(izcVar2.k("com.google.android.apps.miphone.aiai.people.common.pecan.PeopleSuggestLabel.Event", new ogj(gai.class), b)));
        return ocn.a;
    }
}
