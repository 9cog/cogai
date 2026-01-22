package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.WindowManager;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dkf  reason: default package */
/* loaded from: classes.dex */
public final class dkf {
    public static final lph a = flc.a;
    public final int b;
    public final View c;
    public final WindowManager d;
    public final View e;
    public final Optional f;
    public final int g;
    public final int h;
    public final jzm i;

    public dkf(Resources resources, View view, WindowManager windowManager, jzm jzmVar, View view2, Optional optional) {
        this.b = resources.getDimensionPixelSize(R.dimen.captions_status_bar_height);
        this.c = view;
        this.e = view2;
        this.f = optional;
        this.g = resources.getDimensionPixelSize(R.dimen.resize_drag_bar_extended_height);
        this.d = windowManager;
        this.i = jzmVar;
        this.h = (int) (jzmVar.i() * 0.25f);
    }

    public static int i(int i, int i2) {
        return Math.max(0, Math.min(i2, i));
    }

    public final int a() {
        return (int) (this.i.k() * 0.25f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.i.k() - this.c.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int c() {
        return this.i.i() - this.c.getHeight();
    }

    public final int d() {
        return ((WindowManager.LayoutParams) this.c.getLayoutParams()).x;
    }

    public final int e() {
        return ((WindowManager.LayoutParams) this.c.getLayoutParams()).y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i) {
        if (!this.c.isAttachedToWindow()) {
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.c.getLayoutParams();
        layoutParams.x = i(layoutParams.x + i, b());
        this.d.updateViewLayout(this.c, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i) {
        this.e.setTranslationY(i(i, this.e.getHeight()));
    }

    public final void h(int i) {
        if (!this.c.isAttachedToWindow()) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionViewPositionManager", "setYPosition", 92, "CaptionViewPositionManager.java")).s("Tried to set Y position of a detached view, ignoring");
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.c.getLayoutParams();
        layoutParams.y = i(i, c());
        this.d.updateViewLayout(this.c, layoutParams);
    }
}
