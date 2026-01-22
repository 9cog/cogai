package defpackage;
/* compiled from: PG */
/* renamed from: jdt  reason: default package */
/* loaded from: classes.dex */
final class jdt extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final jdt c = new jdt(2);
    public static final jdt b = new jdt(1);
    public static final jdt a = new jdt(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdt(int i) {
        super(1);
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                izc izcVar = (izc) obj;
                ogo.e(izcVar, "$this$dataTypeDescriptor");
                izcVar.l("version", izr.c);
                izcVar.l("packageName", izx.c);
                izcVar.l("conversationTitle", izx.c);
                int i2 = ogx.a;
                izcVar.l("events", new izq(izcVar.k("com.google.android.libraries.pcc.chronicle.datahub.people.PeopleSuggestLabel.Event", new ogj(jdr.class), a)));
                return ocn.a;
            }
            izc izcVar2 = (izc) obj;
            ogo.e(izcVar2, "$this$dataTypeDescriptor");
            izcVar2.l("seconds", izr.c);
            izcVar2.l("nanos", izp.c);
            return ocn.a;
        }
        izc izcVar3 = (izc) obj;
        ogo.e(izcVar3, "$this$dataTypeDescriptor");
        izcVar3.l("eventType", new izm("com.google.android.libraries.pcc.chronicle.datahub.people.PeopleSuggestLabel.Event.EventType", obr.P("EVENT_TYPE_UNKNOWN", "SENT_MSG", "RECEIVED_MSG")));
        int i3 = ogx.a;
        izcVar3.l("eventTime", izcVar3.k("google.protobuf.Timestamp", new ogj(mqg.class), b));
        return ocn.a;
    }
}
