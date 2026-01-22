package defpackage;

import android.widget.AbsListView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kb  reason: default package */
/* loaded from: classes.dex */
public final class kb implements AbsListView.OnScrollListener {
    final /* synthetic */ ke a;

    public kb(ke keVar) {
        this.a = keVar;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1 && !this.a.w() && this.a.r.getContentView() != null) {
            ke keVar = this.a;
            keVar.p.removeCallbacks(keVar.o);
            this.a.o.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
