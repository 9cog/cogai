package defpackage;
/* compiled from: PG */
/* renamed from: fxb  reason: default package */
/* loaded from: classes.dex */
final class fxb extends ogp implements oft {
    private final /* synthetic */ int f;
    public static final fxb e = new fxb(4);
    public static final fxb d = new fxb(3);
    public static final fxb c = new fxb(2);
    public static final fxb b = new fxb(1);
    public static final fxb a = new fxb(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxb(int i) {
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
                        int i2 = ogx.a;
                        izcVar.l("id", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ConversationThreadId", new ogj(fvl.class), b));
                        izcVar.l("title", izx.c);
                        izcVar.l("packageName", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName", new ogj(fvu.class), a));
                        izcVar.l("conversationScopedIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.ConversationScopedId", new ogj(fvj.class), c)));
                        izcVar.l("participantIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), d)));
                        izcVar.l("lastUpdateTimestamp", izo.c);
                        return ocn.a;
                    }
                    return dor.H(obj);
                }
                izc izcVar2 = (izc) obj;
                ogo.e(izcVar2, "$this$dataTypeDescriptor");
                izcVar2.l("id", izx.c);
                izcVar2.l("isStatic", izg.c);
                return ocn.a;
            }
            return dor.H(obj);
        }
        a.v((izc) obj);
        return ocn.a;
    }
}
