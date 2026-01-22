package defpackage;
/* compiled from: PG */
/* renamed from: jdp  reason: default package */
/* loaded from: classes.dex */
final class jdp extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final jdp b = new jdp(1);
    public static final jdp a = new jdp(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdp(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            a.u((izc) obj);
            return ocn.a;
        }
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("packageName", izx.c);
        izcVar.l("sourceTag", izx.c);
        izcVar.l("searchQueryText", izx.c);
        izcVar.l("timestamp", izo.c);
        int i = ogx.a;
        izcVar.l("entities", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.context.Entity", new ogj(fwa.class), b)));
        return ocn.a;
    }
}
