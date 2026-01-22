package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
/* compiled from: PG */
/* renamed from: gtv  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gtv implements Runnable {
    public final /* synthetic */ AutoTranslateSettingLanguageActivity a;
    private final /* synthetic */ int b;

    public /* synthetic */ gtv(AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity, int i) {
        this.b = i;
        this.a = autoTranslateSettingLanguageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = this.a;
        if (i != 0) {
            autoTranslateSettingLanguageActivity.g();
        } else {
            autoTranslateSettingLanguageActivity.h();
        }
    }
}
