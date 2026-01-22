package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ProgressBar;
/* compiled from: PG */
/* renamed from: kll  reason: default package */
/* loaded from: classes.dex */
public abstract class kll extends ProgressBar {
    public final klm a;
    public int b;
    public boolean c;
    public final int d;
    private final boolean e;
    private final int f;
    private final Runnable g;
    private final Runnable h;
    private final akr i;
    private final akr j;

    /* JADX INFO: Access modifiers changed from: protected */
    public kll(Context context, AttributeSet attributeSet, int i, int i2) {
        super(kpc.a(context, attributeSet, i, 2132019618), attributeSet, i);
        this.c = false;
        this.d = 4;
        this.g = new kli(this, 1);
        this.h = new kli(this, 0);
        this.i = new klj(this);
        this.j = new klk(this);
        Context context2 = getContext();
        this.a = a(context2, attributeSet);
        TypedArray b = kla.b(context2, attributeSet, kmu.a, i, i2);
        b.getInt(7, -1);
        this.f = Math.min(b.getInt(5, -1), 1000);
        b.recycle();
        this.e = true;
    }

    private final kmi i() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() != null) {
                return getIndeterminateDrawable().a;
            }
            return null;
        } else if (getProgressDrawable() != null) {
            return getProgressDrawable().a;
        } else {
            return null;
        }
    }

    public abstract klm a(Context context, AttributeSet attributeSet);

    @Override // android.widget.ProgressBar
    /* renamed from: b */
    public final kmc getProgressDrawable() {
        return (kmc) super.getProgressDrawable();
    }

    @Override // android.widget.ProgressBar
    /* renamed from: c */
    public final kmk getIndeterminateDrawable() {
        return (kmk) super.getIndeterminateDrawable();
    }

    protected final void d(boolean z) {
        if (!this.e) {
            return;
        }
        ((kmg) getCurrentDrawable()).m(g(), false, z);
    }

    public final void e() {
        if (this.f > 0) {
            SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    public final void f(int i) {
        klm klmVar = this.a;
        if (klmVar.d != i) {
            klmVar.d = i;
            invalidate();
        }
    }

    final boolean g() {
        if (isAttachedToWindow() && getWindowVisibility() == 0) {
            View view = this;
            while (view.getVisibility() == 0) {
                ViewParent parent = view.getParent();
                if (parent == null) {
                    if (getWindowVisibility() == 0) {
                        return true;
                    }
                    return false;
                } else if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public final Drawable getCurrentDrawable() {
        if (isIndeterminate()) {
            return getIndeterminateDrawable();
        }
        return getProgressDrawable();
    }

    public void h(int i) {
        if (isIndeterminate()) {
            if (getProgressDrawable() != null) {
                this.b = i;
                this.c = true;
                if (getIndeterminateDrawable().isVisible() && knj.r(getContext().getContentResolver()) != 0.0f) {
                    getIndeterminateDrawable().b.c();
                    return;
                } else {
                    this.i.b(getIndeterminateDrawable());
                    return;
                }
            }
            return;
        }
        super.setProgress(i);
        if (getProgressDrawable() != null) {
            getProgressDrawable().jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().b.b(this.i);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().b(this.j);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().b(this.j);
        }
        if (g()) {
            e();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected final void onDetachedFromWindow() {
        removeCallbacks(this.h);
        removeCallbacks(this.g);
        ((kmg) getCurrentDrawable()).o();
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().p(this.j);
            getIndeterminateDrawable().b.e();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().p(this.j);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected final synchronized void onDraw(Canvas canvas) {
        int save = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
        }
        getCurrentDrawable().draw(canvas);
        canvas.restoreToCount(save);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i().g();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected final synchronized void onMeasure(int i, int i2) {
        int b;
        int a;
        kmi i3 = i();
        if (i3 == null) {
            return;
        }
        if (i3.b() < 0) {
            b = getDefaultSize(getSuggestedMinimumWidth(), i);
        } else {
            b = i3.b() + getPaddingLeft() + getPaddingRight();
        }
        if (i3.a() < 0) {
            a = getDefaultSize(getSuggestedMinimumHeight(), i2);
        } else {
            a = i3.a() + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(b, a);
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        d(z);
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        d(false);
    }

    @Override // android.widget.ProgressBar
    public final synchronized void setIndeterminate(boolean z) {
        if (z == isIndeterminate()) {
            return;
        }
        Drawable currentDrawable = getCurrentDrawable();
        if (currentDrawable != null) {
            ((kmg) currentDrawable).o();
        }
        super.setIndeterminate(z);
        Drawable currentDrawable2 = getCurrentDrawable();
        if (currentDrawable2 != null) {
            ((kmg) currentDrawable2).m(g(), false, false);
        }
        if ((currentDrawable2 instanceof kmk) && g()) {
            ((kmk) currentDrawable2).b.d();
        }
        this.c = false;
    }

    @Override // android.widget.ProgressBar
    public final void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else if (drawable instanceof kmk) {
            ((kmg) drawable).o();
            super.setIndeterminateDrawable(drawable);
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
        }
    }

    @Override // android.widget.ProgressBar
    public final synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        h(i);
    }

    @Override // android.widget.ProgressBar
    public final void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else if (drawable instanceof kmc) {
            kmc kmcVar = (kmc) drawable;
            kmcVar.o();
            super.setProgressDrawable(kmcVar);
            kmcVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        } else {
            throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
        }
    }
}
