package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior extends ta {
    private Rect a;
    private final boolean b;
    private final boolean c;

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior() {
        this.b = false;
        this.c = true;
    }

    private static boolean ae(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof td) {
            return ((td) layoutParams).a instanceof BottomSheetBehavior;
        }
        return false;
    }

    private final boolean af(View view, kkb kkbVar) {
        td tdVar = (td) kkbVar.getLayoutParams();
        if ((!this.b && !this.c) || tdVar.f != view.getId()) {
            return false;
        }
        return true;
    }

    private final void ag(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, kkb kkbVar) {
        if (!af(appBarLayout, kkbVar)) {
            return;
        }
        if (this.a == null) {
            this.a = new Rect();
        }
        Rect rect = this.a;
        kku.a(coordinatorLayout, appBarLayout, rect);
        if (rect.bottom <= appBarLayout.d()) {
            int i = kkb.g;
            throw null;
        } else {
            int i2 = kkb.g;
            throw null;
        }
    }

    private final void ah(View view, kkb kkbVar) {
        if (!af(view, kkbVar)) {
            return;
        }
        if (view.getTop() < (kkbVar.getHeight() / 2) + ((td) kkbVar.getLayoutParams()).topMargin) {
            throw null;
        }
        throw null;
    }

    @Override // defpackage.ta
    public final void a(td tdVar) {
        if (tdVar.h == 0) {
            tdVar.h = 80;
        }
    }

    @Override // defpackage.ta
    public final /* bridge */ /* synthetic */ boolean e(CoordinatorLayout coordinatorLayout, View view, int i) {
        kkb kkbVar = (kkb) view;
        List a = coordinatorLayout.a(kkbVar);
        int size = a.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view2 = (View) a.get(i2);
            if (view2 instanceof AppBarLayout) {
                ag(coordinatorLayout, (AppBarLayout) view2, kkbVar);
            } else if (ae(view2)) {
                ah(view2, kkbVar);
            }
        }
        coordinatorLayout.j(kkbVar, i);
        return true;
    }

    @Override // defpackage.ta
    public final /* bridge */ /* synthetic */ void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        kkb kkbVar = (kkb) view;
        if (view2 instanceof AppBarLayout) {
            ag(coordinatorLayout, (AppBarLayout) view2, kkbVar);
        } else if (ae(view2)) {
            ah(view2, kkbVar);
        }
    }

    @Override // defpackage.ta
    public final /* bridge */ /* synthetic */ boolean r(View view, Rect rect) {
        kkb kkbVar = (kkb) view;
        return false;
    }

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kko.a);
        this.b = obtainStyledAttributes.getBoolean(0, false);
        this.c = obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }
}
