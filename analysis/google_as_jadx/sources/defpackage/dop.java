package defpackage;
/* compiled from: PG */
/* renamed from: dop  reason: default package */
/* loaded from: classes.dex */
final class dop extends ogp implements oft {
    public static final dop a = new dop();

    public dop() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("serviceStatus", new izm("com.google.android.apps.miphone.aiai.chronicle.data.hub.ambientcontext.federation.statusevent.AmbientContextServiceStatus", obr.P("SERVICE_DISABLED", "QUERY_STATUS_SUCCESS", "START_DETECTION_STATUS_SUCCESS", "START_DETECTION_CHRE_UNAVAILABLE", "STATUS_CHRE_UNAVAILABLE", "STATUS_UNSUPPORTED_EVENT", "STATUS_ACCESS_DENIED", "AIAI_INTERNAL_ERROR", "DETECTION_RESULT_AVAILABLE", "STOP_DETECTION", "ONBOARDING_DISPLAYED", "ONBOARDING_ALLOWED", "ONBOARDING_DISALLOWED", "CONSENT_DISPLAYED", "CONSENT_GRANTED", "CONSENT_REVOKED", "COUGH_REPORTED", "SNORE_REPORTED")));
        izcVar.l("packageName", izx.c);
        izcVar.l("eventTypes", new izq(izp.c));
        return ocn.a;
    }
}
