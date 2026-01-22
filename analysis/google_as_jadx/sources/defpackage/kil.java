package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
/* compiled from: PG */
/* renamed from: kil  reason: default package */
/* loaded from: classes.dex */
public final class kil extends yt {
    final /* synthetic */ SwipeDismissBehavior a;
    private int b;
    private int c = -1;

    public kil(SwipeDismissBehavior swipeDismissBehavior) {
        this.a = swipeDismissBehavior;
    }

    @Override // defpackage.yt
    public final int a(View view) {
        return view.getWidth();
    }

    @Override // defpackage.yt
    public final void b(View view, int i) {
        this.c = i;
        this.b = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            this.a.b = true;
            parent.requestDisallowInterceptTouchEvent(true);
            this.a.b = false;
        }
    }

    @Override // defpackage.yt
    public final void c(int i) {
        pac pacVar = this.a.f;
        if (pacVar != null) {
            if (i != 0) {
                kos.a().e(((kon) pacVar.a).s);
                return;
            }
            kos.a().f(((kon) pacVar.a).s);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
        if (java.lang.Math.abs(r7.getLeft() - r6.b) >= java.lang.Math.round(r7.getWidth() * 0.5f)) goto L27;
     */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view, float f, float f2) {
        int i;
        pac pacVar;
        this.c = -1;
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        int width = view.getWidth();
        boolean z = true;
        if (i2 != 0) {
            int layoutDirection = view.getLayoutDirection();
            int i3 = this.a.c;
            if (i3 != 2) {
                if (i3 == 0) {
                    i = this.b;
                    z = false;
                } else {
                    i = this.b;
                    z = false;
                }
            }
            if (f >= 0.0f) {
                int left = view.getLeft();
                int i4 = this.b;
                if (left >= i4) {
                    i = i4 + width;
                }
            }
            i = this.b - width;
        }
        if (this.a.a.i(i, view.getTop())) {
            view.postOnAnimation(new kin(this.a, view, z));
        } else if (z && (pacVar = this.a.f) != null) {
            pacVar.d(view);
        }
    }

    @Override // defpackage.yt
    public final boolean e(View view, int i) {
        int i2 = this.c;
        if ((i2 == -1 || i2 == i) && this.a.ae(view)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.yt
    public final int f(View view, int i) {
        int width;
        int width2;
        int width3;
        int layoutDirection = view.getLayoutDirection();
        int i2 = this.a.c;
        if (i2 == 0) {
            if (layoutDirection == 1) {
                width = this.b - view.getWidth();
                width2 = this.b;
            } else {
                width = this.b;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i2 == 1) {
            if (layoutDirection == 1) {
                width = this.b;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.b - view.getWidth();
                width2 = this.b;
            }
        } else {
            width = this.b - view.getWidth();
            width2 = this.b + view.getWidth();
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // defpackage.yt
    public final int g(View view, int i) {
        return view.getTop();
    }

    @Override // defpackage.yt
    public final void i(View view, int i, int i2) {
        float width = view.getWidth() * this.a.d;
        float width2 = view.getWidth() * this.a.e;
        float abs = Math.abs(i - this.b);
        if (abs <= width) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(SwipeDismissBehavior.af(1.0f - ((abs - width) / (width2 - width))));
        }
    }
}
