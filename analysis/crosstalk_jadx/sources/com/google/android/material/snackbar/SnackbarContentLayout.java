package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.v0;
import m4.e;
import x3.d;
import x3.f;
/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements a {

    /* renamed from: e  reason: collision with root package name */
    private TextView f7886e;

    /* renamed from: f  reason: collision with root package name */
    private Button f7887f;

    /* renamed from: g  reason: collision with root package name */
    private final TimeInterpolator f7888g;

    /* renamed from: h  reason: collision with root package name */
    private int f7889h;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7888g = e.g(context, x3.b.motionEasingEmphasizedInterpolator, y3.a.f16475b);
    }

    private static void c(View view, int i10, int i11) {
        if (v0.X(view)) {
            v0.G0(view, v0.I(view), i10, v0.H(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    private boolean d(int i10, int i11, int i12) {
        boolean z9;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f7886e.getPaddingTop() == i11 && this.f7886e.getPaddingBottom() == i12) {
            return z9;
        }
        c(this.f7886e, i11, i12);
        return true;
    }

    @Override // com.google.android.material.snackbar.a
    public void a(int i10, int i11) {
        this.f7886e.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f7886e.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f7888g).setStartDelay(j11).start();
        if (this.f7887f.getVisibility() == 0) {
            this.f7887f.setAlpha(0.0f);
            this.f7887f.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f7888g).setStartDelay(j11).start();
        }
    }

    @Override // com.google.android.material.snackbar.a
    public void b(int i10, int i11) {
        this.f7886e.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f7886e.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f7888g).setStartDelay(j11).start();
        if (this.f7887f.getVisibility() == 0) {
            this.f7887f.setAlpha(1.0f);
            this.f7887f.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f7888g).setStartDelay(j11).start();
        }
    }

    public Button getActionView() {
        return this.f7887f;
    }

    public TextView getMessageView() {
        return this.f7886e;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f7886e = (TextView) findViewById(f.snackbar_text);
        this.f7887f = (Button) findViewById(f.snackbar_action);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (d(1, r0, r0 - r2) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (d(0, r0, r0) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
        if (r1 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        super.onMeasure(r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        boolean z9 = true;
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(d.design_snackbar_padding_vertical);
        Layout layout = this.f7886e.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f7889h <= 0 || this.f7887f.getMeasuredWidth() <= this.f7889h) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
        }
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f7889h = i10;
    }
}
