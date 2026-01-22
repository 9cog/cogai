package defpackage;

import android.support.v7.widget.StaggeredGridLayoutManager;
/* compiled from: PG */
/* renamed from: lq  reason: default package */
/* loaded from: classes.dex */
public final class lq implements Runnable {
    final /* synthetic */ StaggeredGridLayoutManager a;

    public lq(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.a = staggeredGridLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.L();
    }
}
