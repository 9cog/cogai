package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
/* loaded from: classes.dex */
public class f extends ViewGroup {

    /* renamed from: e  reason: collision with root package name */
    e f2841e;

    /* loaded from: classes.dex */
    public static class a extends ConstraintLayout.b {
        public float A0;
        public float B0;

        /* renamed from: p0  reason: collision with root package name */
        public float f2842p0;

        /* renamed from: q0  reason: collision with root package name */
        public boolean f2843q0;

        /* renamed from: r0  reason: collision with root package name */
        public float f2844r0;

        /* renamed from: s0  reason: collision with root package name */
        public float f2845s0;

        /* renamed from: t0  reason: collision with root package name */
        public float f2846t0;

        /* renamed from: u0  reason: collision with root package name */
        public float f2847u0;

        /* renamed from: v0  reason: collision with root package name */
        public float f2848v0;

        /* renamed from: w0  reason: collision with root package name */
        public float f2849w0;

        /* renamed from: x0  reason: collision with root package name */
        public float f2850x0;

        /* renamed from: y0  reason: collision with root package name */
        public float f2851y0;

        /* renamed from: z0  reason: collision with root package name */
        public float f2852z0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f2842p0 = 1.0f;
            this.f2843q0 = false;
            this.f2844r0 = 0.0f;
            this.f2845s0 = 0.0f;
            this.f2846t0 = 0.0f;
            this.f2847u0 = 0.0f;
            this.f2848v0 = 1.0f;
            this.f2849w0 = 1.0f;
            this.f2850x0 = 0.0f;
            this.f2851y0 = 0.0f;
            this.f2852z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2842p0 = 1.0f;
            this.f2843q0 = false;
            this.f2844r0 = 0.0f;
            this.f2845s0 = 0.0f;
            this.f2846t0 = 0.0f;
            this.f2847u0 = 0.0f;
            this.f2848v0 = 1.0f;
            this.f2849w0 = 1.0f;
            this.f2850x0 = 0.0f;
            this.f2851y0 = 0.0f;
            this.f2852z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.N2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.O2) {
                    this.f2842p0 = obtainStyledAttributes.getFloat(index, this.f2842p0);
                } else if (index == k.Z2) {
                    this.f2844r0 = obtainStyledAttributes.getFloat(index, this.f2844r0);
                    this.f2843q0 = true;
                } else if (index == k.W2) {
                    this.f2846t0 = obtainStyledAttributes.getFloat(index, this.f2846t0);
                } else if (index == k.X2) {
                    this.f2847u0 = obtainStyledAttributes.getFloat(index, this.f2847u0);
                } else if (index == k.V2) {
                    this.f2845s0 = obtainStyledAttributes.getFloat(index, this.f2845s0);
                } else if (index == k.T2) {
                    this.f2848v0 = obtainStyledAttributes.getFloat(index, this.f2848v0);
                } else if (index == k.U2) {
                    this.f2849w0 = obtainStyledAttributes.getFloat(index, this.f2849w0);
                } else if (index == k.P2) {
                    this.f2850x0 = obtainStyledAttributes.getFloat(index, this.f2850x0);
                } else if (index == k.Q2) {
                    this.f2851y0 = obtainStyledAttributes.getFloat(index, this.f2851y0);
                } else if (index == k.R2) {
                    this.f2852z0 = obtainStyledAttributes.getFloat(index, this.f2852z0);
                } else if (index == k.S2) {
                    this.A0 = obtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == k.Y2) {
                    this.B0 = obtainStyledAttributes.getFloat(index, this.B0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: a */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public e getConstraintSet() {
        if (this.f2841e == null) {
            this.f2841e = new e();
        }
        this.f2841e.g(this);
        return this.f2841e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
    }
}
