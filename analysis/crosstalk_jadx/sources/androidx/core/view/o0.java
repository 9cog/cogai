package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
/* loaded from: classes.dex */
public final class o0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: e  reason: collision with root package name */
    private final View f3652e;

    /* renamed from: f  reason: collision with root package name */
    private ViewTreeObserver f3653f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f3654g;

    private o0(View view, Runnable runnable) {
        this.f3652e = view;
        this.f3653f = view.getViewTreeObserver();
        this.f3654g = runnable;
    }

    public static o0 a(View view, Runnable runnable) {
        if (view != null) {
            if (runnable != null) {
                o0 o0Var = new o0(view, runnable);
                view.getViewTreeObserver().addOnPreDrawListener(o0Var);
                view.addOnAttachStateChangeListener(o0Var);
                return o0Var;
            }
            throw new NullPointerException("runnable == null");
        }
        throw new NullPointerException("view == null");
    }

    public void b() {
        (this.f3653f.isAlive() ? this.f3653f : this.f3652e.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.f3652e.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f3654g.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f3653f = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
