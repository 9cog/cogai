package defpackage;
/* compiled from: PG */
/* renamed from: fxs  reason: default package */
/* loaded from: classes.dex */
final class fxs extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final fxs d = new fxs(3);
    public static final fxs c = new fxs(2);
    public static final fxs b = new fxs(1);
    public static final fxs a = new fxs(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxs(int i) {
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
                    izcVar.l("id", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.RelationshipId", new ogj(fvp.class), b));
                    izcVar.l("personOneId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.PersonId", new ogj(fvo.class), a));
                    izcVar.l("personTwoId", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.EntityId.PersonId", new ogj(fvo.class), c));
                    izcVar.l("lastInteractionTimestamp", izo.c);
                    return ocn.a;
                }
                return dor.H(obj);
            }
            return dor.H(obj);
        }
        return dor.H(obj);
    }
}
