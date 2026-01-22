package defpackage;

import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* compiled from: PG */
/* renamed from: khx  reason: default package */
/* loaded from: classes.dex */
final class khx implements Runnable {
    final /* synthetic */ khy a;
    private final CoordinatorLayout b;
    private final View c;

    public khx(khy khyVar, CoordinatorLayout coordinatorLayout, View view) {
        this.a = khyVar;
        this.b = coordinatorLayout;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OverScroller overScroller;
        if (this.c != null && (overScroller = this.a.c) != null) {
            if (overScroller.computeScrollOffset()) {
                khy khyVar = this.a;
                khyVar.ap(this.b, this.c, khyVar.c.getCurrY());
                this.c.postOnAnimation(this);
                return;
            }
            this.a.aj(this.b, this.c);
        }
    }
}
