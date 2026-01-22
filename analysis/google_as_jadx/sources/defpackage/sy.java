package defpackage;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: sy  reason: default package */
/* loaded from: classes.dex */
public final class sy implements wd {
    final /* synthetic */ CoordinatorLayout a;

    public sy(CoordinatorLayout coordinatorLayout) {
        this.a = coordinatorLayout;
    }

    @Override // defpackage.wd
    public final xn a(View view, xn xnVar) {
        boolean z;
        CoordinatorLayout coordinatorLayout = this.a;
        if (!Objects.equals(coordinatorLayout.e, xnVar)) {
            coordinatorLayout.e = xnVar;
            boolean z2 = true;
            if (xnVar.d() > 0) {
                z = true;
            } else {
                z = false;
            }
            coordinatorLayout.f = z;
            coordinatorLayout.setWillNotDraw((z || coordinatorLayout.getBackground() != null) ? false : false);
            if (!xnVar.q()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    int i2 = wt.a;
                    if (childAt.getFitsSystemWindows() && ((td) childAt.getLayoutParams()).a != null && xnVar.q()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return xnVar;
    }
}
