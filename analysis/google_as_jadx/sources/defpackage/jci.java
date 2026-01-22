package defpackage;
/* compiled from: PG */
/* renamed from: jci  reason: default package */
/* loaded from: classes.dex */
final class jci extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final jci b = new jci(1);
    public static final jci a = new jci(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jci(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            hnd.T((izc) obj);
            return ocn.a;
        }
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        int i = ogx.a;
        izcVar.l("componentName", new izt(izcVar.k("com.google.android.libraries.pcc.chronicle.datahub.autofill.ViewId", new ogj(jcn.class), b)));
        izcVar.l("autofillId", new izq(izx.c));
        izcVar.l("eventType", new izt(new izm("com.google.android.libraries.pcc.chronicle.datahub.autofill.ScreenContextEvent.EventType", obr.P("AUTOFILL_REQUEST", "INPUT_FIELD_OBSERVED", "INPUT_FIELD_TEXT_CHANGED", "INPUT_FIELD_REMOVED", "ACTIVITY_REMOVED"))));
        izcVar.l("eventTimestampMs", new izt(izr.c));
        izcVar.l("textOnScreen", new izq(izx.c));
        izcVar.l("typedText", new izt(izx.c));
        return ocn.a;
    }
}
