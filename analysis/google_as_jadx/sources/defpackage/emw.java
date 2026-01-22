package defpackage;

import android.support.v7.widget.RecyclerView;
/* compiled from: PG */
/* renamed from: emw  reason: default package */
/* loaded from: classes.dex */
public final class emw implements Runnable {
    final /* synthetic */ RecyclerView a;
    final /* synthetic */ int b;
    final /* synthetic */ ofi c;

    public emw(RecyclerView recyclerView, int i, ofi ofiVar) {
        this.a = recyclerView;
        this.b = i;
        this.c = ofiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ogl.s(ogy.U(new olo()), null, null, new emx(this.a, this.b, this.c, null), 3);
    }
}
