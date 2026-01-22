package defpackage;
/* compiled from: PG */
/* renamed from: dom  reason: default package */
/* loaded from: classes.dex */
final class dom extends ogp implements oft {
    public static final dom a = new dom();

    public dom() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("resultType", izp.c);
        izcVar.l("durationMillis", izr.c);
        izcVar.l("confidenceBucket", izp.c);
        izcVar.l("densityBucket", izp.c);
        izcVar.l("modelId", izp.c);
        izcVar.l("packageName", izx.c);
        return ocn.a;
    }
}
