package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import java.util.List;
@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a  reason: collision with root package name */
    private int f8132a;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f8133e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f8134f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ k4.a f8135g;

        a(View view, int i10, k4.a aVar) {
            this.f8133e = view;
            this.f8134f = i10;
            this.f8135g = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f8133e.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f8132a == this.f8134f) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                k4.a aVar = this.f8135g;
                expandableBehavior.H((View) aVar, this.f8133e, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f8132a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8132a = 0;
    }

    private boolean F(boolean z9) {
        if (!z9) {
            return this.f8132a == 1;
        }
        int i10 = this.f8132a;
        return i10 == 0 || i10 == 2;
    }

    protected k4.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> l10 = coordinatorLayout.l(view);
        int size = l10.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = l10.get(i10);
            if (e(coordinatorLayout, view, view2)) {
                return (k4.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z9, boolean z10);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        k4.a aVar = (k4.a) view2;
        if (F(aVar.a())) {
            this.f8132a = aVar.a() ? 1 : 2;
            return H((View) aVar, view, aVar.a(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        k4.a G;
        if (v0.V(view) || (G = G(coordinatorLayout, view)) == null || !F(G.a())) {
            return false;
        }
        int i11 = G.a() ? 1 : 2;
        this.f8132a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, G));
        return false;
    }
}
