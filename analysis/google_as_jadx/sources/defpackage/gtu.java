package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gtu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gtu implements Consumer {
    public final /* synthetic */ AutoTranslateSettingLanguageActivity a;
    private final /* synthetic */ int b;

    public /* synthetic */ gtu(AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity, int i) {
        this.b = i;
        this.a = autoTranslateSettingLanguageActivity;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.b) {
            case 0:
                gsf gsfVar = (gsf) obj;
                ((lpe) AutoTranslateSettingLanguageActivity.p.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onLanguageSelectedInPicker", 400, "AutoTranslateSettingLanguageActivity.java")).v("onLanguageSelectedInPicker %s", gsfVar.a);
                this.a.t(gsfVar);
                return;
            case 1:
                gsf gsfVar2 = (gsf) obj;
                this.a.u();
                return;
            case 2:
                gsf gsfVar3 = (gsf) obj;
                ((lpe) AutoTranslateSettingLanguageActivity.p.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onDeleteLanguage", 415, "AutoTranslateSettingLanguageActivity.java")).v("onDeleteLanguage %s", gsfVar3.a);
                this.a.w.l(gsfVar3.a);
                return;
            case 3:
                gsf gsfVar4 = (gsf) obj;
                this.a.f();
                return;
            case 4:
                gsf gsfVar5 = (gsf) obj;
                this.a.f();
                return;
            case Barcode.PRODUCT /* 5 */:
                gsf gsfVar6 = (gsf) obj;
                this.a.f();
                return;
            case Barcode.SMS /* 6 */:
                gsf gsfVar7 = (gsf) obj;
                this.a.f();
                return;
            case Barcode.TEXT /* 7 */:
                gsf gsfVar8 = (gsf) obj;
                ((lpe) AutoTranslateSettingLanguageActivity.p.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onDownloadLanguage", 420, "AutoTranslateSettingLanguageActivity.java")).v("onDownloadLanguage %s", gsfVar8.a);
                this.a.r(gsfVar8.a, 2, gsfVar8.c, gsfVar8.g);
                return;
            case 8:
                gsf gsfVar9 = (gsf) obj;
                this.a.f();
                return;
            case Barcode.WIFI /* 9 */:
                gsf gsfVar10 = (gsf) obj;
                this.a.f();
                return;
            case Barcode.GEO /* 10 */:
                gsf gsfVar11 = (gsf) obj;
                ((lpe) AutoTranslateSettingLanguageActivity.p.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onSetAsDefaultTargetLanguage", 405, "AutoTranslateSettingLanguageActivity.java")).v("onSetAsDefaultTargetLanguage %s", gsfVar11.a);
                this.a.r(gsfVar11.a, 1, gsfVar11.c, gsfVar11.g);
                return;
            default:
                gsf gsfVar12 = (gsf) obj;
                ((lpe) AutoTranslateSettingLanguageActivity.p.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onCancelDownloadLanguage", 410, "AutoTranslateSettingLanguageActivity.java")).v("onCancelDownloadLanguage %s", gsfVar12.a);
                this.a.w.a(gsfVar12.a);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.b) {
            case 0:
                return Consumer$CC.$default$andThen(this, consumer);
            case 1:
                return Consumer$CC.$default$andThen(this, consumer);
            case 2:
                return Consumer$CC.$default$andThen(this, consumer);
            case 3:
                return Consumer$CC.$default$andThen(this, consumer);
            case 4:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.PRODUCT /* 5 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.SMS /* 6 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.TEXT /* 7 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case 8:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.WIFI /* 9 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.GEO /* 10 */:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }
}
