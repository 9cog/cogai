package defpackage;
/* compiled from: PG */
/* renamed from: dox  reason: default package */
/* loaded from: classes.dex */
final class dox extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final dox c = new dox(2);
    public static final dox b = new dox(1);
    public static final dox a = new dox(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dox(int i) {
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
                izcVar.l("sessionId", izx.c);
                izcVar.l("packageName", izx.c);
                izcVar.l("enteredTimestamp", izo.c);
                izcVar.l("exitedTimestamp", izo.c);
                int i2 = ogx.a;
                izcVar.l("messages", new izq(izcVar.k("com.google.android.apps.miphone.aiai.chronicle.data.hub.pecan.federation.conversationsessionevent.Message", new ogj(dov.class), a)));
                return ocn.a;
            }
            a.u((izc) obj);
            return ocn.a;
        }
        izc izcVar2 = (izc) obj;
        ogo.e(izcVar2, "$this$dataTypeDescriptor");
        izcVar2.l("signature", izx.c);
        izcVar2.l("contactName", izx.c);
        izcVar2.l("text", izx.c);
        izcVar2.l("isSent", izg.c);
        izcVar2.l("sentOrReceivedTimestamp", izx.c);
        izcVar2.l("lastSeenTimestamp", izo.c);
        int i3 = ogx.a;
        izcVar2.l("entities", new izq(izcVar2.k("com.google.android.apps.miphone.aiai.pecan.context.Entity", new ogj(fwa.class), b)));
        return ocn.a;
    }
}
