package defpackage;
/* compiled from: PG */
/* renamed from: dry  reason: default package */
/* loaded from: classes.dex */
final class dry extends ogp implements oft {
    public static final dry a = new dry();

    public dry() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("conversationEntityId", izx.c);
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("packageName", izx.c);
        izcVar.l("verdict", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.Verdict", obr.P("NOT_APPLICABLE", "SAFE", "AMBIGUOUS", "HARMFUL")));
        izcVar.l("predictedValue", izk.c);
        izcVar.l("modelVersion", izx.c);
        return ocn.a;
    }
}
