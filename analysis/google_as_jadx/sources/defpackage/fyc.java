package defpackage;
/* compiled from: PG */
/* renamed from: fyc  reason: default package */
/* loaded from: classes.dex */
final class fyc extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final fyc c = new fyc(2);
    public static final fyc b = new fyc(1);
    public static final fyc a = new fyc(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyc(int i) {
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
                int i2 = ogx.a;
                izcVar.l("entities", new izq(izcVar.k("com.google.android.apps.miphone.aiai.pecan.labelers.kgentityextraction.PecanKgEntity", new ogj(fye.class), b)));
                izcVar.l("isSent", izg.c);
                izcVar.l("appPackageName", izcVar.k("com.google.android.apps.miphone.aiai.pecan.api.SemanticName.PackageName", new ogj(fvu.class), a));
                izcVar.l("version", izr.c);
                return ocn.a;
            }
            izc izcVar2 = (izc) obj;
            ogo.e(izcVar2, "$this$dataTypeDescriptor");
            izcVar2.l("canonicalName", new izt(izx.c));
            izcVar2.l("mid", izx.c);
            izcVar2.l("collections", new izq(izx.c));
            izcVar2.l("topicalityScore", new izt(izn.c));
            return ocn.a;
        }
        a.v((izc) obj);
        return ocn.a;
    }
}
