package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: dg  reason: default package */
/* loaded from: classes.dex */
final class dg extends xa {
    final /* synthetic */ ds a;

    public dg(ds dsVar) {
        this.a = dsVar;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void a() {
        this.a.n.setAlpha(1.0f);
        this.a.I.y(null);
        this.a.I = null;
    }

    @Override // defpackage.xa, defpackage.wz
    public final void b() {
        this.a.n.setVisibility(0);
        if (this.a.n.getParent() instanceof View) {
            int i = wt.a;
            wl.i((View) this.a.n.getParent());
        }
    }
}
