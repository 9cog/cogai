package defpackage;
/* compiled from: PG */
/* renamed from: dsf  reason: default package */
/* loaded from: classes.dex */
final class dsf extends ogp implements oft {
    public static final dsf a = new dsf();

    public dsf() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("featureEnabled", izg.c);
        izcVar.l("featureDisableReason", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.FeatureDisableReason", obr.P("UNKNOWN", "NOT_INITIALIZED", "DISABLED_IN_CONFIG", "DISABLED_IN_SETTINGS", "CONTENT_CAPTURE_DISABLED", "NOT_CURRENT_NAS", "RESOURCES_NOT_LOADED", "USER_NOTICE_NOTIFICATION_NOT_SEEN")));
        return ocn.a;
    }
}
