package defpackage;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: afa  reason: default package */
/* loaded from: classes.dex */
public final class afa extends vu {
    final /* synthetic */ afb a;

    public afa(afb afbVar) {
        this.a = afbVar;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        int i;
        this.a.e.c(view, xqVar);
        lk g = RecyclerView.g(view);
        if (g != null) {
            i = g.a();
        } else {
            i = -1;
        }
        kp kpVar = this.a.d.m;
        if (!(kpVar instanceof aeu)) {
            return;
        }
        ((aeu) kpVar).f(i);
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        return this.a.e.i(view, i, bundle);
    }
}
