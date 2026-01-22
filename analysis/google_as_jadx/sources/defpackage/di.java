package defpackage;

import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: di  reason: default package */
/* loaded from: classes.dex */
public final class di implements eh {
    final /* synthetic */ ds a;
    private final eh b;

    public di(ds dsVar, eh ehVar) {
        this.a = dsVar;
        this.b = ehVar;
    }

    @Override // defpackage.eh
    public final void a(ei eiVar) {
        ek ekVar = (ek) this.b;
        ekVar.a.onDestroyActionMode(ekVar.e(eiVar));
        ds dsVar = this.a;
        if (dsVar.o != null) {
            dsVar.i.getDecorView().removeCallbacks(this.a.p);
        }
        ds dsVar2 = this.a;
        if (dsVar2.n != null) {
            dsVar2.z();
            ds dsVar3 = this.a;
            bdx j = wt.j(dsVar3.n);
            j.w(0.0f);
            dsVar3.I = j;
            this.a.I.y(new dh(this));
        }
        ds dsVar4 = this.a;
        dsVar4.m = null;
        ViewGroup viewGroup = dsVar4.s;
        int i = wt.a;
        wl.i(viewGroup);
        this.a.D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eh
    public final boolean b(ei eiVar, MenuItem menuItem) {
        ek ekVar = (ek) this.b;
        return ekVar.a.onActionItemClicked(ekVar.e(eiVar), new fn(ekVar.b, menuItem));
    }

    @Override // defpackage.eh
    public final boolean c(ei eiVar, Menu menu) {
        ek ekVar = (ek) this.b;
        return ekVar.a.onCreateActionMode(ekVar.e(eiVar), ekVar.f(menu));
    }

    @Override // defpackage.eh
    public final void d(ei eiVar, Menu menu) {
        ViewGroup viewGroup = this.a.s;
        int i = wt.a;
        wl.i(viewGroup);
        ek ekVar = (ek) this.b;
        ekVar.a.onPrepareActionMode(ekVar.e(eiVar), ekVar.f(menu));
    }
}
