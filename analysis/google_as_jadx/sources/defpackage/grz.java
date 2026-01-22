package defpackage;
/* compiled from: PG */
/* renamed from: grz  reason: default package */
/* loaded from: classes.dex */
final class grz extends ogp implements oft {
    public static final grz a = new grz();

    public grz() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        izc izcVar = (izc) obj;
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("version", izr.c);
        izcVar.l("chipsState", new izm("com.google.android.apps.miphone.aiai.translate.pecan.TranslateUserStateLabel.ChipsState", obr.P("UNKNOWN", "AUTO_DISMISSED", "USER_DISMISSED", "FIRST_TIME_USE_DIALOG", "SKIP_OFFER_CHIP", "DOWNLOAD_COPY_TRANSLATE_LANGUAGE", "DOWNLOAD_FULL_TRANSLATE_LANGUAGE", "DOWNLOAD_COPY_TRANSLATE_LANGUAGE_COMPLETED", "DOWNLOAD_FULL_TRANSLATE_LANGUAGE_COMPLETED", "DOWNLOAD_FAILED", "CHANGE_FULL_TRANSLATE_LANGUAGE_IN_LANGUAGE_PICKER", "CHANGE_COPY_TRANSLATE_LANGUAGE_IN_LANGUAGE_PICKER", "FULL_TRANSLATE_LANGUAGE_NO_CHANGED", "CHANGE_FULL_TRANSLATE_TARGET_LANGUAGE", "CHANGE_FULL_TRANSLATE_SOURCE_LANGUAGE", "COPY_TRANSLATE_LANGUAGE_NO_CHANGED", "CHANGE_COPY_TRANSLATE_TARGET_LANGUAGE", "CHANGE_COPY_TRANSLATE_SOURCE_LANGUAGE", "CANCEL_DOWNLOAD_REQUIRED", "SHOW_FULL_PAGE_TRANSLATE_CHIP", "SHOW_COPIED_TEXT_TRANSLATE_CHIP", "FULL_TRANSLATE_FIRST_TIME_USE_CONFIRMED", "SHOW_OFFER_CHIP", "COPY_TRANSLATE_FIRST_TIME_USE_CONFIRMED")));
        izcVar.l("selectedSourceLanguage", new izt(izx.c));
        izcVar.l("version", izr.c);
        return ocn.a;
    }
}
