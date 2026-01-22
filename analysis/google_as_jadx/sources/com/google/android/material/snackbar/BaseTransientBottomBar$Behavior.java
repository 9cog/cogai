package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
/* compiled from: PG */
/* loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior {
    public final ndp g = new ndp(this);

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean ae(View view) {
        return view instanceof kom;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, defpackage.ta
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        ndp ndpVar = this.g;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                kos.a().f((pac) ndpVar.a);
            }
        } else if (coordinatorLayout.k(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            kos.a().e((pac) ndpVar.a);
        }
        return super.d(coordinatorLayout, view, motionEvent);
    }
}
