package defpackage;
/* compiled from: PG */
/* renamed from: fxp  reason: default package */
/* loaded from: classes.dex */
final class fxp extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final fxp c = new fxp(2);
    public static final fxp b = new fxp(1);
    public static final fxp a = new fxp(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxp(int i) {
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
                int i2 = ogx.a;
                izcVar.l("id", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.PersonId", new ogj(fvo.class), b));
                izcVar.l("firstName", izx.c);
                izcVar.l("middleName", izx.c);
                izcVar.l("lastName", izx.c);
                izcVar.l("participantIds", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.ParticipantId", new ogj(fvn.class), a)));
                izcVar.l("lastInteractionTimestamp", izo.c);
                izcVar.l("isDeviceUser", izg.c);
                return ocn.a;
            }
            return dor.H(obj);
        }
        return dor.H(obj);
    }
}
