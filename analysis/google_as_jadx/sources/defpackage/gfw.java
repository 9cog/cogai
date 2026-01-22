package defpackage;

import com.google.android.apps.miphone.aiai.settings.ui.user.AsiSettingsActivity;
/* compiled from: PG */
/* renamed from: gfw  reason: default package */
/* loaded from: classes.dex */
final class gfw implements oc {
    final /* synthetic */ gfx a;

    public gfw(gfx gfxVar) {
        this.a = gfxVar;
    }

    @Override // defpackage.oc
    public final void a() {
        gfx gfxVar = this.a;
        if (!gfxVar.r) {
            gfxVar.r = true;
            Object bh = gfxVar.bh();
            AsiSettingsActivity asiSettingsActivity = (AsiSettingsActivity) gfxVar;
            bjx bjxVar = (bjx) bh;
            ebm ebmVar = (ebm) bjxVar.d.q.a();
            asiSettingsActivity.p = (egr) bjxVar.d.o.a();
            asiSettingsActivity.q = (eqg) bjxVar.d.cb.a();
        }
    }
}
