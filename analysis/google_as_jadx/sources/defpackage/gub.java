package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gub  reason: default package */
/* loaded from: classes.dex */
public final class gub implements oc {
    final /* synthetic */ guc a;

    public gub(guc gucVar) {
        this.a = gucVar;
    }

    @Override // defpackage.oc
    public final void a() {
        guc gucVar = this.a;
        if (!gucVar.C) {
            gucVar.C = true;
            Object bh = gucVar.bh();
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = (AutoTranslateSettingLanguageActivity) gucVar;
            bjx bjxVar = (bjx) bh;
            autoTranslateSettingLanguageActivity.q = (acg) bjxVar.d.eh.a();
            autoTranslateSettingLanguageActivity.r = Optional.empty();
            autoTranslateSettingLanguageActivity.s = (grr) bjxVar.d.ei.a();
            autoTranslateSettingLanguageActivity.t = Optional.of((cji) bjxVar.d.ay.a());
            autoTranslateSettingLanguageActivity.u = (eqg) bjxVar.d.cb.a();
        }
    }
}
