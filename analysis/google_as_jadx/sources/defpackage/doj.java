package defpackage;
/* compiled from: PG */
/* renamed from: doj  reason: default package */
/* loaded from: classes.dex */
final class doj extends ogp implements oft {
    public static final doj a = new doj();

    public doj() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampMillis", izr.c);
        izcVar.l("eventType", new izm("com.google.android.apps.miphone.aiai.chronicle.data.hub.ambientcontext.federation.internalevent.InternalEventType", obr.P("QUICKTAP_DOUBLE_TAP", "QUICKTAP_SINGLE_TAP", "QUICKTAP_POTENTIAL_TAP", "QUICKTAP_NANOAPP_GATING", "QUICKTAP_NANOAPP_HIGH_IMU_ODR", "QUICKTAP_ML_PREDICTION")));
        izcVar.l("durationMillis", izr.c);
        izcVar.l("modelId", izp.c);
        izcVar.l("packageName", izx.c);
        return ocn.a;
    }
}
