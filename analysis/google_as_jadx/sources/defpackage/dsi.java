package defpackage;
/* compiled from: PG */
/* renamed from: dsi  reason: default package */
/* loaded from: classes.dex */
final class dsi extends ogp implements oft {
    public static final dsi a = new dsi();

    public dsi() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("timestampInMillis", izr.c);
        izcVar.l("conversationEntityId", izx.c);
        izcVar.l("uiScreen", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.UiScreen", obr.P("ONBOARDING", "SUBTLE", "WARNING", "FULL_MESSAGE", "PERMISSIONS_NEEDED", "REPORT_CONFIRMATION", "NOTIFICATION_SMART_ACTION", "REPORT_SAFE_CONFIRMATION")));
        izcVar.l("uiEvent", new izm("com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.UiEvent", obr.P("IMPRESSION", "DISMISS_BUTTON_CLICK", "SETTINGS_BUTTON_CLICK", "EXPAND_CLICK", "LEARN_MORE_BUTTON_CLICK", "VIEW_FULL_MESSAGE_BUTTON_CLICK", "REPORT_BUTTON_CLICK", "DISMISS_UI_CLICK", "BACK_BUTTON_CLICK", "REPORT_SAFE_BUTTON_CLICK")));
        return ocn.a;
    }
}
