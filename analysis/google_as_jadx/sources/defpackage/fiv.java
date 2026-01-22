package defpackage;

import com.google.android.apps.miphone.aiai.echo.settings.ui.legacy.SettingsActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fiv  reason: default package */
/* loaded from: classes.dex */
public final class fiv implements oc {
    final /* synthetic */ fiw a;

    public fiv(fiw fiwVar) {
        this.a = fiwVar;
    }

    @Override // defpackage.oc
    public final void a() {
        fiw fiwVar = this.a;
        if (!fiwVar.p) {
            fiwVar.p = true;
            ((SettingsActivity) fiwVar).q = (ebm) ((bjx) fiwVar.bh()).d.q.a();
        }
    }
}
