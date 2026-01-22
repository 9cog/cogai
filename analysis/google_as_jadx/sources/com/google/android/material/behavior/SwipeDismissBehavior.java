package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SwipeDismissBehavior extends ta {
    public yu a;
    public boolean b;
    public pac f;
    private boolean g;
    public int c = 2;
    public float d = 0.0f;
    public float e = 0.5f;
    private final yt h = new kil(this);

    public static float af(float f) {
        return Math.min(Math.max(0.0f, f), 1.0f);
    }

    public boolean ae(View view) {
        return true;
    }

    @Override // defpackage.ta
    public boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.g;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.g = false;
            }
        } else {
            z = coordinatorLayout.k(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.g = z;
        }
        if (z) {
            if (this.a == null) {
                this.a = yu.b(coordinatorLayout, this.h);
            }
            if (!this.b && this.a.j(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ta
    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            wt.e(view, 1048576);
            if (ae(view)) {
                wt.f(view, xp.f, null, new kim(this));
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.ta
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.a != null) {
            if (!this.b || motionEvent.getActionMasked() != 3) {
                this.a.e(motionEvent);
                return true;
            }
            return true;
        }
        return false;
    }
}
