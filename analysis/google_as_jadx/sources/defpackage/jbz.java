package defpackage;
/* compiled from: PG */
/* renamed from: jbz  reason: default package */
/* loaded from: classes.dex */
final class jbz extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final jbz c = new jbz(2);
    public static final jbz b = new jbz(1);
    public static final jbz a = new jbz(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jbz(int i) {
        super(1);
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                hnd.T((izc) obj);
                return ocn.a;
            }
            hnd.T((izc) obj);
            return ocn.a;
        }
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        int i2 = ogx.a;
        izcVar.l("source", new izt(izcVar.k("com.google.android.libraries.pcc.chronicle.datahub.autofill.ViewId", new ogj(jcn.class), b)));
        izcVar.l("timestampMs", new izt(izr.c));
        izcVar.l("entityName", new izt(izx.c));
        izcVar.l("entityType", new izt(izx.c));
        izcVar.l("entityWebrefMid", new izt(izx.c));
        return ocn.a;
    }
}
