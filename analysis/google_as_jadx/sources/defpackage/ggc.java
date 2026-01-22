package defpackage;

import com.google.android.apps.miphone.aiai.settings.ui.user.UserSettingsActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ggc  reason: default package */
/* loaded from: classes.dex */
public final class ggc implements oc {
    final /* synthetic */ ggd a;

    public ggc(ggd ggdVar) {
        this.a = ggdVar;
    }

    @Override // defpackage.oc
    public final void a() {
        ggd ggdVar = this.a;
        if (!ggdVar.p) {
            ggdVar.p = true;
            Object bh = ggdVar.bh();
            UserSettingsActivity userSettingsActivity = (UserSettingsActivity) ggdVar;
            ((bjx) bh).d.cp();
        }
    }
}
