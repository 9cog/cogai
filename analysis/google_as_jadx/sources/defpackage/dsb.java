package defpackage;
/* compiled from: PG */
/* renamed from: dsb  reason: default package */
/* loaded from: classes.dex */
final class dsb extends ogp implements oft {
    public static final dsb a = new dsb();

    public dsb() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("id", izx.c);
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("packageName", izx.c);
        izcVar.l("riskType", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.RiskType", obr.P("OTHER", "PHISHING", "PASSWORD_THEFT")));
        izcVar.l("verdict", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.Verdict", obr.P("NOT_APPLICABLE", "SAFE", "AMBIGUOUS", "HARMFUL")));
        izcVar.l("lastMessageSource", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.MessageSource", obr.P("NOTIFICATION", "SCREEN_CONTENTS")));
        izcVar.l("predictedValue", izk.c);
        izcVar.l("modelVersion", izx.c);
        return ocn.a;
    }
}
