package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
/* loaded from: classes.dex */
class s0 extends m0 {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f1348d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1349e;

    /* renamed from: f  reason: collision with root package name */
    private ColorStateList f1350f;

    /* renamed from: g  reason: collision with root package name */
    private PorterDuff.Mode f1351g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1352h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1353i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0(SeekBar seekBar) {
        super(seekBar);
        this.f1350f = null;
        this.f1351g = null;
        this.f1352h = false;
        this.f1353i = false;
        this.f1348d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1349e;
        if (drawable != null) {
            if (this.f1352h || this.f1353i) {
                Drawable r9 = androidx.core.graphics.drawable.a.r(drawable.mutate());
                this.f1349e = r9;
                if (this.f1352h) {
                    androidx.core.graphics.drawable.a.o(r9, this.f1350f);
                }
                if (this.f1353i) {
                    androidx.core.graphics.drawable.a.p(this.f1349e, this.f1351g);
                }
                if (this.f1349e.isStateful()) {
                    this.f1349e.setState(this.f1348d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.m0
    public void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        Context context = this.f1348d.getContext();
        int[] iArr = h.j.T;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.f1348d;
        androidx.core.view.v0.p0(seekBar, seekBar.getContext(), iArr, attributeSet, v9.r(), i10, 0);
        Drawable h10 = v9.h(h.j.U);
        if (h10 != null) {
            this.f1348d.setThumb(h10);
        }
        j(v9.g(h.j.V));
        int i11 = h.j.X;
        if (v9.s(i11)) {
            this.f1351g = m1.d(v9.k(i11, -1), this.f1351g);
            this.f1353i = true;
        }
        int i12 = h.j.W;
        if (v9.s(i12)) {
            this.f1350f = v9.c(i12);
            this.f1352h = true;
        }
        v9.w();
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Canvas canvas) {
        if (this.f1349e != null) {
            int max = this.f1348d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1349e.getIntrinsicWidth();
                int intrinsicHeight = this.f1349e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1349e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1348d.getWidth() - this.f1348d.getPaddingLeft()) - this.f1348d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1348d.getPaddingLeft(), this.f1348d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1349e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        Drawable drawable = this.f1349e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1348d.getDrawableState())) {
            this.f1348d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        Drawable drawable = this.f1349e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1349e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1349e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1348d);
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.view.v0.D(this.f1348d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1348d.getDrawableState());
            }
            f();
        }
        this.f1348d.invalidate();
    }
}
