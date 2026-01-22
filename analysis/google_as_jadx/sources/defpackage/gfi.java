package defpackage;

import android.content.Intent;
import com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService;
import com.google.android.apps.miphone.aiai.settings.ui.quicksettings.QuickSettingsTileDispatchActivity;
/* compiled from: PG */
/* renamed from: gfi  reason: default package */
/* loaded from: classes.dex */
final class gfi implements oc {
    final /* synthetic */ gfj a;

    public gfi(gfj gfjVar) {
        this.a = gfjVar;
    }

    @Override // defpackage.oc
    public final void a() {
        gfj gfjVar = this.a;
        if (!gfjVar.p) {
            gfjVar.p = true;
            gfjVar.bh();
            ((QuickSettingsTileDispatchActivity) gfjVar).q = lgy.j(CaptionsTileService.class, new Intent("com.android.settings.action.live_caption_from_qs"));
        }
    }
}
