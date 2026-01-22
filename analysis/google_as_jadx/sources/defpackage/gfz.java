package defpackage;

import com.google.android.apps.miphone.aiai.settings.ui.user.ClearDataActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gfz  reason: default package */
/* loaded from: classes.dex */
public final class gfz implements oc {
    final /* synthetic */ gga a;

    public gfz(gga ggaVar) {
        this.a = ggaVar;
    }

    @Override // defpackage.oc
    public final void a() {
        gga ggaVar = this.a;
        if (!ggaVar.r) {
            ggaVar.r = true;
            Object bh = ggaVar.bh();
            ClearDataActivity clearDataActivity = (ClearDataActivity) ggaVar;
            bjx bjxVar = (bjx) bh;
            clearDataActivity.q = (hnd) bjxVar.d.F.a();
            ebm ebmVar = (ebm) bjxVar.d.q.a();
            clearDataActivity.p = bjxVar.d();
        }
    }
}
