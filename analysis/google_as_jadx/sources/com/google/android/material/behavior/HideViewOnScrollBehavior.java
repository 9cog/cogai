package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.as.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* loaded from: classes.dex */
public class HideViewOnScrollBehavior extends ta {
    public ViewPropertyAnimator a;
    private kik b;
    private final LinkedHashSet c;
    private int d;
    private int e;
    private TimeInterpolator f;
    private TimeInterpolator g;
    private int h;
    private int i;

    public HideViewOnScrollBehavior() {
        this.c = new LinkedHashSet();
        this.h = 0;
        this.i = 2;
    }

    private final void af(View view, int i, long j, TimeInterpolator timeInterpolator) {
        this.a = this.b.c(view, i).setInterpolator(timeInterpolator).setDuration(j).setListener(new kii(this));
    }

    private final void ag(int i) {
        this.i = i;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((kij) it.next()).a();
        }
    }

    public final void ae(int i) {
        kik kihVar;
        kik kikVar = this.b;
        if (kikVar != null && kikVar.b() == i) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                kihVar = new kig();
            } else {
                kihVar = new kif();
            }
        } else {
            kihVar = new kih();
        }
        this.b = kihVar;
    }

    @Override // defpackage.ta
    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i2 = ((td) view.getLayoutParams()).c;
        if (i2 != 80 && i2 != 81) {
            int absoluteGravity = Gravity.getAbsoluteGravity(i2, i);
            int i3 = 2;
            if (absoluteGravity != 3 && absoluteGravity != 19) {
                i3 = 0;
            }
            ae(i3);
        } else {
            ae(1);
        }
        this.h = this.b.a(view, marginLayoutParams);
        this.d = knj.n(view.getContext(), R.attr.motionDurationLong2, 225);
        this.e = knj.n(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f = kjt.l(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, khf.d);
        this.g = kjt.l(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, khf.c);
        return false;
    }

    @Override // defpackage.ta
    public final void n(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i > 0) {
            if (this.i != 1) {
                ViewPropertyAnimator viewPropertyAnimator = this.a;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    view.clearAnimation();
                }
                ag(1);
                af(view, this.h, this.e, this.g);
            }
        } else if (i < 0 && this.i != 2) {
            ViewPropertyAnimator viewPropertyAnimator2 = this.a;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                view.clearAnimation();
            }
            ag(2);
            this.b.d();
            af(view, 0, this.d, this.f);
        }
    }

    @Override // defpackage.ta
    public final boolean q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        if (i == 2) {
            return true;
        }
        return false;
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new LinkedHashSet();
        this.h = 0;
        this.i = 2;
    }
}
