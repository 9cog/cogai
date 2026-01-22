package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;
import android.support.v7.widget.ActionBarContextView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dd  reason: default package */
/* loaded from: classes.dex */
public final class dd implements wd {
    final /* synthetic */ ds a;

    public dd(ds dsVar) {
        this.a = dsVar;
    }

    @Override // defpackage.wd
    public final xn a(View view, xn xnVar) {
        boolean z;
        boolean z2;
        int b;
        int c;
        int color;
        ds dsVar = this.a;
        int d = xnVar.d();
        int d2 = xnVar.d();
        ActionBarContextView actionBarContextView = dsVar.n;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dsVar.n.getLayoutParams();
            if (dsVar.n.isShown()) {
                if (dsVar.G == null) {
                    dsVar.G = new Rect();
                    dsVar.H = new Rect();
                }
                Rect rect = dsVar.G;
                Rect rect2 = dsVar.H;
                rect.set(xnVar.b(), xnVar.d(), xnVar.c(), xnVar.a());
                Insets systemWindowInsets = dsVar.s.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
                rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup = dsVar.s;
                int i5 = wt.a;
                xn a = wo.a(viewGroup);
                if (a == null) {
                    b = 0;
                } else {
                    b = a.b();
                }
                if (a == null) {
                    c = 0;
                } else {
                    c = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && dsVar.t == null) {
                    dsVar.t = new View(dsVar.h);
                    dsVar.t.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c;
                    dsVar.s.addView(dsVar.t, -1, layoutParams);
                } else {
                    View view2 = dsVar.t;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        if (marginLayoutParams2.height != marginLayoutParams.topMargin || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c;
                            dsVar.t.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view3 = dsVar.t;
                if (view3 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && view3.getVisibility() != 0) {
                    View view4 = dsVar.t;
                    if ((view4.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = dsVar.h.getColor(R.color.abc_decor_view_status_guard_light);
                    } else {
                        color = dsVar.h.getColor(R.color.abc_decor_view_status_guard);
                    }
                    view4.setBackgroundColor(color);
                }
                if (!dsVar.w && z) {
                    d2 = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = true;
                z = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z2) {
                dsVar.n.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view5 = dsVar.t;
        if (view5 != null) {
            if (true == z) {
                i = 0;
            }
            view5.setVisibility(i);
        }
        if (d != d2) {
            int b2 = xnVar.b();
            int c2 = xnVar.c();
            int a2 = xnVar.a();
            xe xeVar = new xe(xnVar);
            xeVar.c(um.b(b2, d2, c2, a2));
            xnVar = xeVar.a();
        }
        return wt.d(view, xnVar);
    }
}
