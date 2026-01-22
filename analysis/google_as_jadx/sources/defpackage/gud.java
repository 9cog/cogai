package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gud  reason: default package */
/* loaded from: classes.dex */
public final class gud implements oc {
    final /* synthetic */ gue a;

    public gud(gue gueVar) {
        this.a = gueVar;
    }

    @Override // defpackage.oc
    public final void a() {
        gue gueVar = this.a;
        if (!gueVar.p) {
            gueVar.p = true;
            Object bh = gueVar.bh();
            LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = (LiveCaptionLanguagePortalActivity) gueVar;
            bjx bjxVar = (bjx) bh;
            liveCaptionLanguagePortalActivity.r = (acg) bjxVar.d.eh.a();
            liveCaptionLanguagePortalActivity.s = Optional.empty();
            liveCaptionLanguagePortalActivity.t = Optional.of((cji) bjxVar.d.ay.a());
            liveCaptionLanguagePortalActivity.w = new ggp((cji) bjxVar.d.ay.a());
        }
    }
}
