package defpackage;

import android.support.v7.widget.RecyclerView;
/* compiled from: PG */
/* renamed from: lc  reason: default package */
/* loaded from: classes.dex */
public final class lc extends kr {
    final /* synthetic */ RecyclerView a;

    public lc(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // defpackage.kr
    public final void F() {
        this.a.r(null);
        RecyclerView recyclerView = this.a;
        recyclerView.K.f = true;
        recyclerView.Q(true);
        if (!this.a.g.l()) {
            this.a.requestLayout();
        }
    }

    @Override // defpackage.kr
    public final void G(int i, int i2) {
        this.a.r(null);
        gw gwVar = this.a.g;
        if (i2 > 0) {
            gwVar.a.add(gwVar.c(1, i, i2, null));
            gwVar.c |= 1;
            if (gwVar.a.size() == 1) {
                k();
            }
        }
    }

    @Override // defpackage.kr
    public final void H(int i, int i2) {
        this.a.r(null);
        gw gwVar = this.a.g;
        if (i2 > 0) {
            gwVar.a.add(gwVar.c(2, i, i2, null));
            gwVar.c |= 2;
            if (gwVar.a.size() == 1) {
                k();
            }
        }
    }

    @Override // defpackage.kr
    public final void I() {
        kp kpVar;
        RecyclerView recyclerView = this.a;
        if (recyclerView.f != null && (kpVar = recyclerView.m) != null && kpVar.t()) {
            this.a.requestLayout();
        }
    }

    @Override // defpackage.kr
    public final void K(int i, Object obj) {
        this.a.r(null);
        gw gwVar = this.a.g;
        gwVar.a.add(gwVar.c(4, i, 1, obj));
        gwVar.c |= 4;
        if (gwVar.a.size() == 1) {
            k();
        }
    }

    final void k() {
        RecyclerView recyclerView = this.a;
        if (recyclerView.t && recyclerView.s) {
            Runnable runnable = recyclerView.j;
            int i = wt.a;
            recyclerView.postOnAnimation(runnable);
            return;
        }
        recyclerView.x = true;
        recyclerView.requestLayout();
    }
}
