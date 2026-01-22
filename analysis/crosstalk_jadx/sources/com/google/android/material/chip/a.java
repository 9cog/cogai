package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.n;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import o4.c;
import o4.d;
import r4.g;
import x3.k;
import y3.h;
/* loaded from: classes.dex */
public class a extends g implements Drawable.Callback, n.b {
    private static final int[] N0 = {16842910};
    private static final ShapeDrawable O0 = new ShapeDrawable(new OvalShape());
    private int A0;
    private ColorFilter B0;
    private PorterDuffColorFilter C0;
    private ColorStateList D;
    private ColorStateList D0;
    private ColorStateList E;
    private PorterDuff.Mode E0;
    private float F;
    private int[] F0;
    private float G;
    private boolean G0;
    private ColorStateList H;
    private ColorStateList H0;
    private float I;
    private WeakReference<InterfaceC0089a> I0;
    private ColorStateList J;
    private TextUtils.TruncateAt J0;
    private CharSequence K;
    private boolean K0;
    private boolean L;
    private int L0;
    private Drawable M;
    private boolean M0;
    private ColorStateList N;
    private float O;
    private boolean P;
    private boolean Q;
    private Drawable R;
    private Drawable S;
    private ColorStateList T;
    private float U;
    private CharSequence V;
    private boolean W;
    private boolean X;
    private Drawable Y;
    private ColorStateList Z;

    /* renamed from: a0  reason: collision with root package name */
    private h f7393a0;

    /* renamed from: b0  reason: collision with root package name */
    private h f7394b0;

    /* renamed from: c0  reason: collision with root package name */
    private float f7395c0;

    /* renamed from: d0  reason: collision with root package name */
    private float f7396d0;

    /* renamed from: e0  reason: collision with root package name */
    private float f7397e0;

    /* renamed from: f0  reason: collision with root package name */
    private float f7398f0;

    /* renamed from: g0  reason: collision with root package name */
    private float f7399g0;

    /* renamed from: h0  reason: collision with root package name */
    private float f7400h0;

    /* renamed from: i0  reason: collision with root package name */
    private float f7401i0;

    /* renamed from: j0  reason: collision with root package name */
    private float f7402j0;

    /* renamed from: k0  reason: collision with root package name */
    private final Context f7403k0;

    /* renamed from: l0  reason: collision with root package name */
    private final Paint f7404l0;

    /* renamed from: m0  reason: collision with root package name */
    private final Paint f7405m0;

    /* renamed from: n0  reason: collision with root package name */
    private final Paint.FontMetrics f7406n0;

    /* renamed from: o0  reason: collision with root package name */
    private final RectF f7407o0;

    /* renamed from: p0  reason: collision with root package name */
    private final PointF f7408p0;

    /* renamed from: q0  reason: collision with root package name */
    private final Path f7409q0;

    /* renamed from: r0  reason: collision with root package name */
    private final n f7410r0;

    /* renamed from: s0  reason: collision with root package name */
    private int f7411s0;

    /* renamed from: t0  reason: collision with root package name */
    private int f7412t0;

    /* renamed from: u0  reason: collision with root package name */
    private int f7413u0;

    /* renamed from: v0  reason: collision with root package name */
    private int f7414v0;

    /* renamed from: w0  reason: collision with root package name */
    private int f7415w0;

    /* renamed from: x0  reason: collision with root package name */
    private int f7416x0;

    /* renamed from: y0  reason: collision with root package name */
    private boolean f7417y0;

    /* renamed from: z0  reason: collision with root package name */
    private int f7418z0;

    /* renamed from: com.google.android.material.chip.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0089a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.G = -1.0f;
        this.f7404l0 = new Paint(1);
        this.f7406n0 = new Paint.FontMetrics();
        this.f7407o0 = new RectF();
        this.f7408p0 = new PointF();
        this.f7409q0 = new Path();
        this.A0 = 255;
        this.E0 = PorterDuff.Mode.SRC_IN;
        this.I0 = new WeakReference<>(null);
        O(context);
        this.f7403k0 = context;
        n nVar = new n(this);
        this.f7410r0 = nVar;
        this.K = "";
        nVar.f().density = context.getResources().getDisplayMetrics().density;
        this.f7405m0 = null;
        int[] iArr = N0;
        setState(iArr);
        k2(iArr);
        this.K0 = true;
        if (p4.b.f12598a) {
            O0.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (O2()) {
            n0(rect, this.f7407o0);
            RectF rectF = this.f7407o0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.R.setBounds(0, 0, (int) this.f7407o0.width(), (int) this.f7407o0.height());
            if (p4.b.f12598a) {
                this.S.setBounds(this.R.getBounds());
                this.S.jumpToCurrentState();
                drawable = this.S;
            } else {
                drawable = this.R;
            }
            drawable.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void B0(Canvas canvas, Rect rect) {
        this.f7404l0.setColor(this.f7415w0);
        this.f7404l0.setStyle(Paint.Style.FILL);
        this.f7407o0.set(rect);
        if (!this.M0) {
            canvas.drawRoundRect(this.f7407o0, H0(), H0(), this.f7404l0);
            return;
        }
        h(new RectF(rect), this.f7409q0);
        super.p(canvas, this.f7404l0, this.f7409q0, s());
    }

    private void C0(Canvas canvas, Rect rect) {
        Paint paint = this.f7405m0;
        if (paint != null) {
            paint.setColor(androidx.core.graphics.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f7405m0);
            if (N2() || M2()) {
                k0(rect, this.f7407o0);
                canvas.drawRect(this.f7407o0, this.f7405m0);
            }
            if (this.K != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f7405m0);
            }
            if (O2()) {
                n0(rect, this.f7407o0);
                canvas.drawRect(this.f7407o0, this.f7405m0);
            }
            this.f7405m0.setColor(androidx.core.graphics.a.k(-65536, 127));
            m0(rect, this.f7407o0);
            canvas.drawRect(this.f7407o0, this.f7405m0);
            this.f7405m0.setColor(androidx.core.graphics.a.k(-16711936, 127));
            o0(rect, this.f7407o0);
            canvas.drawRect(this.f7407o0, this.f7405m0);
        }
    }

    private void D0(Canvas canvas, Rect rect) {
        if (this.K != null) {
            Paint.Align s02 = s0(rect, this.f7408p0);
            q0(rect, this.f7407o0);
            if (this.f7410r0.e() != null) {
                this.f7410r0.f().drawableState = getState();
                this.f7410r0.l(this.f7403k0);
            }
            this.f7410r0.f().setTextAlign(s02);
            int i10 = 0;
            boolean z9 = Math.round(this.f7410r0.g(g1().toString())) > Math.round(this.f7407o0.width());
            if (z9) {
                i10 = canvas.save();
                canvas.clipRect(this.f7407o0);
            }
            CharSequence charSequence = this.K;
            if (z9 && this.J0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f7410r0.f(), this.f7407o0.width(), this.J0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f7408p0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f7410r0.f());
            if (z9) {
                canvas.restoreToCount(i10);
            }
        }
    }

    private boolean M2() {
        return this.X && this.Y != null && this.f7417y0;
    }

    private boolean N2() {
        return this.L && this.M != null;
    }

    private boolean O2() {
        return this.Q && this.R != null;
    }

    private void P2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void Q2() {
        this.H0 = this.G0 ? p4.b.b(this.J) : null;
    }

    @TargetApi(21)
    private void R2() {
        this.S = new RippleDrawable(p4.b.b(e1()), this.R, O0);
    }

    private float Y0() {
        Drawable drawable = this.f7417y0 ? this.Y : this.M;
        float f10 = this.O;
        if (f10 <= 0.0f && drawable != null) {
            f10 = (float) Math.ceil(s.c(this.f7403k0, 24));
            if (drawable.getIntrinsicHeight() <= f10) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f10;
    }

    private float Z0() {
        Drawable drawable = this.f7417y0 ? this.Y : this.M;
        float f10 = this.O;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void a2(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            onStateChange(getState());
        }
    }

    private void j0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.R) {
            if (drawable.isStateful()) {
                drawable.setState(V0());
            }
            androidx.core.graphics.drawable.a.o(drawable, this.T);
            return;
        }
        Drawable drawable2 = this.M;
        if (drawable == drawable2 && this.P) {
            androidx.core.graphics.drawable.a.o(drawable2, this.N);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (N2() || M2()) {
            float f10 = this.f7395c0 + this.f7396d0;
            float Z0 = Z0();
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + Z0;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - Z0;
            }
            float Y0 = Y0();
            float exactCenterY = rect.exactCenterY() - (Y0 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + Y0;
        }
    }

    private ColorFilter k1() {
        ColorFilter colorFilter = this.B0;
        return colorFilter != null ? colorFilter : this.C0;
    }

    private void m0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (O2()) {
            float f10 = this.f7402j0 + this.f7401i0 + this.U + this.f7400h0 + this.f7399g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean m1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (O2()) {
            float f10 = this.f7402j0 + this.f7401i0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.U;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.U;
            }
            float exactCenterY = rect.exactCenterY();
            float f13 = this.U;
            float f14 = exactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void o0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (O2()) {
            float f10 = this.f7402j0 + this.f7401i0 + this.U + this.f7400h0 + this.f7399g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void q0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.K != null) {
            float l02 = this.f7395c0 + l0() + this.f7398f0;
            float p02 = this.f7402j0 + p0() + this.f7399g0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                rectF.left = rect.left + l02;
                rectF.right = rect.right - p02;
            } else {
                rectF.left = rect.left + p02;
                rectF.right = rect.right - l02;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean q1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float r0() {
        this.f7410r0.f().getFontMetrics(this.f7406n0);
        Paint.FontMetrics fontMetrics = this.f7406n0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean r1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean s1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private boolean t0() {
        return this.X && this.Y != null && this.W;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t1(AttributeSet attributeSet, int i10, int i11) {
        TextUtils.TruncateAt truncateAt;
        int i12;
        int i13;
        TypedArray i14 = p.i(this.f7403k0, attributeSet, k.f16157e0, i10, i11, new int[0]);
        this.M0 = i14.hasValue(k.Q0);
        a2(c.a(this.f7403k0, i14, k.D0));
        E1(c.a(this.f7403k0, i14, k.f16253q0));
        S1(i14.getDimension(k.f16317y0, 0.0f));
        int i15 = k.f16261r0;
        if (i14.hasValue(i15)) {
            G1(i14.getDimension(i15, 0.0f));
        }
        W1(c.a(this.f7403k0, i14, k.B0));
        Y1(i14.getDimension(k.C0, 0.0f));
        x2(c.a(this.f7403k0, i14, k.P0));
        C2(i14.getText(k.f16205k0));
        d f10 = c.f(this.f7403k0, i14, k.f16165f0);
        f10.l(i14.getDimension(k.f16173g0, f10.j()));
        if (Build.VERSION.SDK_INT < 23) {
            f10.k(c.a(this.f7403k0, i14, k.f16181h0));
        }
        D2(f10);
        int i16 = i14.getInt(k.f16189i0, 0);
        if (i16 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else if (i16 != 2) {
            if (i16 == 3) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            R1(i14.getBoolean(k.f16309x0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                R1(i14.getBoolean(k.f16285u0, false));
            }
            K1(c.d(this.f7403k0, i14, k.f16277t0));
            i12 = k.f16301w0;
            if (i14.hasValue(i12)) {
                O1(c.a(this.f7403k0, i14, i12));
            }
            M1(i14.getDimension(k.f16293v0, -1.0f));
            n2(i14.getBoolean(k.K0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                n2(i14.getBoolean(k.F0, false));
            }
            b2(c.d(this.f7403k0, i14, k.E0));
            l2(c.a(this.f7403k0, i14, k.J0));
            g2(i14.getDimension(k.H0, 0.0f));
            w1(i14.getBoolean(k.f16213l0, false));
            D1(i14.getBoolean(k.f16245p0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                D1(i14.getBoolean(k.f16229n0, false));
            }
            y1(c.d(this.f7403k0, i14, k.f16221m0));
            i13 = k.f16237o0;
            if (i14.hasValue(i13)) {
                A1(c.a(this.f7403k0, i14, i13));
            }
            A2(h.b(this.f7403k0, i14, k.R0));
            q2(h.b(this.f7403k0, i14, k.M0));
            U1(i14.getDimension(k.A0, 0.0f));
            u2(i14.getDimension(k.O0, 0.0f));
            s2(i14.getDimension(k.N0, 0.0f));
            I2(i14.getDimension(k.T0, 0.0f));
            F2(i14.getDimension(k.S0, 0.0f));
            i2(i14.getDimension(k.I0, 0.0f));
            d2(i14.getDimension(k.G0, 0.0f));
            I1(i14.getDimension(k.f16269s0, 0.0f));
            w2(i14.getDimensionPixelSize(k.f16197j0, Integer.MAX_VALUE));
            i14.recycle();
        } else {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        p2(truncateAt);
        R1(i14.getBoolean(k.f16309x0, false));
        if (attributeSet != null) {
            R1(i14.getBoolean(k.f16285u0, false));
        }
        K1(c.d(this.f7403k0, i14, k.f16277t0));
        i12 = k.f16301w0;
        if (i14.hasValue(i12)) {
        }
        M1(i14.getDimension(k.f16293v0, -1.0f));
        n2(i14.getBoolean(k.K0, false));
        if (attributeSet != null) {
            n2(i14.getBoolean(k.F0, false));
        }
        b2(c.d(this.f7403k0, i14, k.E0));
        l2(c.a(this.f7403k0, i14, k.J0));
        g2(i14.getDimension(k.H0, 0.0f));
        w1(i14.getBoolean(k.f16213l0, false));
        D1(i14.getBoolean(k.f16245p0, false));
        if (attributeSet != null) {
            D1(i14.getBoolean(k.f16229n0, false));
        }
        y1(c.d(this.f7403k0, i14, k.f16221m0));
        i13 = k.f16237o0;
        if (i14.hasValue(i13)) {
        }
        A2(h.b(this.f7403k0, i14, k.R0));
        q2(h.b(this.f7403k0, i14, k.M0));
        U1(i14.getDimension(k.A0, 0.0f));
        u2(i14.getDimension(k.O0, 0.0f));
        s2(i14.getDimension(k.N0, 0.0f));
        I2(i14.getDimension(k.T0, 0.0f));
        F2(i14.getDimension(k.S0, 0.0f));
        i2(i14.getDimension(k.I0, 0.0f));
        d2(i14.getDimension(k.G0, 0.0f));
        I1(i14.getDimension(k.f16269s0, 0.0f));
        w2(i14.getDimensionPixelSize(k.f16197j0, Integer.MAX_VALUE));
        i14.recycle();
    }

    public static a u0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.t1(attributeSet, i10, i11);
        return aVar;
    }

    private void v0(Canvas canvas, Rect rect) {
        if (M2()) {
            k0(rect, this.f7407o0);
            RectF rectF = this.f7407o0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.Y.setBounds(0, 0, (int) this.f7407o0.width(), (int) this.f7407o0.height());
            this.Y.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean v1(int[] iArr, int[] iArr2) {
        boolean z9;
        int colorForState;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.D;
        int l10 = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f7411s0) : 0);
        boolean z10 = true;
        if (this.f7411s0 != l10) {
            this.f7411s0 = l10;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.E;
        int l11 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f7412t0) : 0);
        if (this.f7412t0 != l11) {
            this.f7412t0 = l11;
            onStateChange = true;
        }
        int j10 = g4.a.j(l10, l11);
        if ((this.f7413u0 != j10) | (v() == null)) {
            this.f7413u0 = j10;
            Y(ColorStateList.valueOf(j10));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.H;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f7414v0) : 0;
        if (this.f7414v0 != colorForState2) {
            this.f7414v0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.H0 == null || !p4.b.c(iArr)) ? 0 : this.H0.getColorForState(iArr, this.f7415w0);
        if (this.f7415w0 != colorForState3) {
            this.f7415w0 = colorForState3;
            if (this.G0) {
                onStateChange = true;
            }
        }
        int colorForState4 = (this.f7410r0.e() == null || this.f7410r0.e().i() == null) ? 0 : this.f7410r0.e().i().getColorForState(iArr, this.f7416x0);
        if (this.f7416x0 != colorForState4) {
            this.f7416x0 = colorForState4;
            onStateChange = true;
        }
        boolean z11 = m1(getState(), 16842912) && this.W;
        if (this.f7417y0 != z11 && this.Y != null) {
            float l02 = l0();
            this.f7417y0 = z11;
            if (l02 != l0()) {
                onStateChange = true;
                z9 = true;
                ColorStateList colorStateList4 = this.D0;
                colorForState = colorStateList4 == null ? colorStateList4.getColorForState(iArr, this.f7418z0) : 0;
                if (this.f7418z0 == colorForState) {
                    this.f7418z0 = colorForState;
                    this.C0 = i4.c.j(this, this.D0, this.E0);
                } else {
                    z10 = onStateChange;
                }
                if (r1(this.M)) {
                    z10 |= this.M.setState(iArr);
                }
                if (r1(this.Y)) {
                    z10 |= this.Y.setState(iArr);
                }
                if (r1(this.R)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z10 |= this.R.setState(iArr3);
                }
                if (p4.b.f12598a && r1(this.S)) {
                    z10 |= this.S.setState(iArr2);
                }
                if (z10) {
                    invalidateSelf();
                }
                if (z9) {
                    u1();
                }
                return z10;
            }
            onStateChange = true;
        }
        z9 = false;
        ColorStateList colorStateList42 = this.D0;
        if (colorStateList42 == null) {
        }
        if (this.f7418z0 == colorForState) {
        }
        if (r1(this.M)) {
        }
        if (r1(this.Y)) {
        }
        if (r1(this.R)) {
        }
        if (p4.b.f12598a) {
            z10 |= this.S.setState(iArr2);
        }
        if (z10) {
        }
        if (z9) {
        }
        return z10;
    }

    private void w0(Canvas canvas, Rect rect) {
        if (this.M0) {
            return;
        }
        this.f7404l0.setColor(this.f7412t0);
        this.f7404l0.setStyle(Paint.Style.FILL);
        this.f7404l0.setColorFilter(k1());
        this.f7407o0.set(rect);
        canvas.drawRoundRect(this.f7407o0, H0(), H0(), this.f7404l0);
    }

    private void x0(Canvas canvas, Rect rect) {
        if (N2()) {
            k0(rect, this.f7407o0);
            RectF rectF = this.f7407o0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.M.setBounds(0, 0, (int) this.f7407o0.width(), (int) this.f7407o0.height());
            this.M.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        if (this.I <= 0.0f || this.M0) {
            return;
        }
        this.f7404l0.setColor(this.f7414v0);
        this.f7404l0.setStyle(Paint.Style.STROKE);
        if (!this.M0) {
            this.f7404l0.setColorFilter(k1());
        }
        RectF rectF = this.f7407o0;
        float f10 = this.I;
        rectF.set(rect.left + (f10 / 2.0f), rect.top + (f10 / 2.0f), rect.right - (f10 / 2.0f), rect.bottom - (f10 / 2.0f));
        float f11 = this.G - (this.I / 2.0f);
        canvas.drawRoundRect(this.f7407o0, f11, f11, this.f7404l0);
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.M0) {
            return;
        }
        this.f7404l0.setColor(this.f7411s0);
        this.f7404l0.setStyle(Paint.Style.FILL);
        this.f7407o0.set(rect);
        canvas.drawRoundRect(this.f7407o0, H0(), H0(), this.f7404l0);
    }

    public void A1(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (t0()) {
                androidx.core.graphics.drawable.a.o(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void A2(h hVar) {
        this.f7393a0 = hVar;
    }

    public void B1(int i10) {
        A1(i.a.a(this.f7403k0, i10));
    }

    public void B2(int i10) {
        A2(h.c(this.f7403k0, i10));
    }

    public void C1(int i10) {
        D1(this.f7403k0.getResources().getBoolean(i10));
    }

    public void C2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.K, charSequence)) {
            return;
        }
        this.K = charSequence;
        this.f7410r0.k(true);
        invalidateSelf();
        u1();
    }

    public void D1(boolean z9) {
        if (this.X != z9) {
            boolean M2 = M2();
            this.X = z9;
            boolean M22 = M2();
            if (M2 != M22) {
                if (M22) {
                    j0(this.Y);
                } else {
                    P2(this.Y);
                }
                invalidateSelf();
                u1();
            }
        }
    }

    public void D2(d dVar) {
        this.f7410r0.j(dVar, this.f7403k0);
    }

    public Drawable E0() {
        return this.Y;
    }

    public void E1(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    public void E2(int i10) {
        D2(new d(this.f7403k0, i10));
    }

    public ColorStateList F0() {
        return this.Z;
    }

    public void F1(int i10) {
        E1(i.a.a(this.f7403k0, i10));
    }

    public void F2(float f10) {
        if (this.f7399g0 != f10) {
            this.f7399g0 = f10;
            invalidateSelf();
            u1();
        }
    }

    public ColorStateList G0() {
        return this.E;
    }

    @Deprecated
    public void G1(float f10) {
        if (this.G != f10) {
            this.G = f10;
            setShapeAppearanceModel(C().w(f10));
        }
    }

    public void G2(int i10) {
        F2(this.f7403k0.getResources().getDimension(i10));
    }

    public float H0() {
        return this.M0 ? H() : this.G;
    }

    @Deprecated
    public void H1(int i10) {
        G1(this.f7403k0.getResources().getDimension(i10));
    }

    public void H2(float f10) {
        d h12 = h1();
        if (h12 != null) {
            h12.l(f10);
            this.f7410r0.f().setTextSize(f10);
            a();
        }
    }

    public float I0() {
        return this.f7402j0;
    }

    public void I1(float f10) {
        if (this.f7402j0 != f10) {
            this.f7402j0 = f10;
            invalidateSelf();
            u1();
        }
    }

    public void I2(float f10) {
        if (this.f7398f0 != f10) {
            this.f7398f0 = f10;
            invalidateSelf();
            u1();
        }
    }

    public Drawable J0() {
        Drawable drawable = this.M;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void J1(int i10) {
        I1(this.f7403k0.getResources().getDimension(i10));
    }

    public void J2(int i10) {
        I2(this.f7403k0.getResources().getDimension(i10));
    }

    public float K0() {
        return this.O;
    }

    public void K1(Drawable drawable) {
        Drawable J0 = J0();
        if (J0 != drawable) {
            float l02 = l0();
            this.M = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            float l03 = l0();
            P2(J0);
            if (N2()) {
                j0(this.M);
            }
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    public void K2(boolean z9) {
        if (this.G0 != z9) {
            this.G0 = z9;
            Q2();
            onStateChange(getState());
        }
    }

    public ColorStateList L0() {
        return this.N;
    }

    public void L1(int i10) {
        K1(i.a.b(this.f7403k0, i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean L2() {
        return this.K0;
    }

    public float M0() {
        return this.F;
    }

    public void M1(float f10) {
        if (this.O != f10) {
            float l02 = l0();
            this.O = f10;
            float l03 = l0();
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    public float N0() {
        return this.f7395c0;
    }

    public void N1(int i10) {
        M1(this.f7403k0.getResources().getDimension(i10));
    }

    public ColorStateList O0() {
        return this.H;
    }

    public void O1(ColorStateList colorStateList) {
        this.P = true;
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (N2()) {
                androidx.core.graphics.drawable.a.o(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float P0() {
        return this.I;
    }

    public void P1(int i10) {
        O1(i.a.a(this.f7403k0, i10));
    }

    public Drawable Q0() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.q(drawable);
        }
        return null;
    }

    public void Q1(int i10) {
        R1(this.f7403k0.getResources().getBoolean(i10));
    }

    public CharSequence R0() {
        return this.V;
    }

    public void R1(boolean z9) {
        if (this.L != z9) {
            boolean N2 = N2();
            this.L = z9;
            boolean N22 = N2();
            if (N2 != N22) {
                if (N22) {
                    j0(this.M);
                } else {
                    P2(this.M);
                }
                invalidateSelf();
                u1();
            }
        }
    }

    public float S0() {
        return this.f7401i0;
    }

    public void S1(float f10) {
        if (this.F != f10) {
            this.F = f10;
            invalidateSelf();
            u1();
        }
    }

    public float T0() {
        return this.U;
    }

    public void T1(int i10) {
        S1(this.f7403k0.getResources().getDimension(i10));
    }

    public float U0() {
        return this.f7400h0;
    }

    public void U1(float f10) {
        if (this.f7395c0 != f10) {
            this.f7395c0 = f10;
            invalidateSelf();
            u1();
        }
    }

    public int[] V0() {
        return this.F0;
    }

    public void V1(int i10) {
        U1(this.f7403k0.getResources().getDimension(i10));
    }

    public ColorStateList W0() {
        return this.T;
    }

    public void W1(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (this.M0) {
                e0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void X0(RectF rectF) {
        o0(getBounds(), rectF);
    }

    public void X1(int i10) {
        W1(i.a.a(this.f7403k0, i10));
    }

    public void Y1(float f10) {
        if (this.I != f10) {
            this.I = f10;
            this.f7404l0.setStrokeWidth(f10);
            if (this.M0) {
                super.f0(f10);
            }
            invalidateSelf();
        }
    }

    public void Z1(int i10) {
        Y1(this.f7403k0.getResources().getDimension(i10));
    }

    @Override // com.google.android.material.internal.n.b
    public void a() {
        u1();
        invalidateSelf();
    }

    public TextUtils.TruncateAt a1() {
        return this.J0;
    }

    public h b1() {
        return this.f7394b0;
    }

    public void b2(Drawable drawable) {
        Drawable Q0 = Q0();
        if (Q0 != drawable) {
            float p02 = p0();
            this.R = drawable != null ? androidx.core.graphics.drawable.a.r(drawable).mutate() : null;
            if (p4.b.f12598a) {
                R2();
            }
            float p03 = p0();
            P2(Q0);
            if (O2()) {
                j0(this.R);
            }
            invalidateSelf();
            if (p02 != p03) {
                u1();
            }
        }
    }

    public float c1() {
        return this.f7397e0;
    }

    public void c2(CharSequence charSequence) {
        if (this.V != charSequence) {
            this.V = androidx.core.text.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float d1() {
        return this.f7396d0;
    }

    public void d2(float f10) {
        if (this.f7401i0 != f10) {
            this.f7401i0 = f10;
            invalidateSelf();
            if (O2()) {
                u1();
            }
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.A0;
        int a10 = i10 < 255 ? a4.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i10) : 0;
        z0(canvas, bounds);
        w0(canvas, bounds);
        if (this.M0) {
            super.draw(canvas);
        }
        y0(canvas, bounds);
        B0(canvas, bounds);
        x0(canvas, bounds);
        v0(canvas, bounds);
        if (this.K0) {
            D0(canvas, bounds);
        }
        A0(canvas, bounds);
        C0(canvas, bounds);
        if (this.A0 < 255) {
            canvas.restoreToCount(a10);
        }
    }

    public ColorStateList e1() {
        return this.J;
    }

    public void e2(int i10) {
        d2(this.f7403k0.getResources().getDimension(i10));
    }

    public h f1() {
        return this.f7393a0;
    }

    public void f2(int i10) {
        b2(i.a.b(this.f7403k0, i10));
    }

    public CharSequence g1() {
        return this.K;
    }

    public void g2(float f10) {
        if (this.U != f10) {
            this.U = f10;
            invalidateSelf();
            if (O2()) {
                u1();
            }
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.F;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f7395c0 + l0() + this.f7398f0 + this.f7410r0.g(g1().toString()) + this.f7399g0 + p0() + this.f7402j0), this.L0);
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.M0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.G);
        } else {
            outline.setRoundRect(bounds, this.G);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public d h1() {
        return this.f7410r0.e();
    }

    public void h2(int i10) {
        g2(this.f7403k0.getResources().getDimension(i10));
    }

    public float i1() {
        return this.f7399g0;
    }

    public void i2(float f10) {
        if (this.f7400h0 != f10) {
            this.f7400h0 = f10;
            invalidateSelf();
            if (O2()) {
                u1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return q1(this.D) || q1(this.E) || q1(this.H) || (this.G0 && q1(this.H0)) || s1(this.f7410r0.e()) || t0() || r1(this.M) || r1(this.Y) || q1(this.D0);
    }

    public float j1() {
        return this.f7398f0;
    }

    public void j2(int i10) {
        i2(this.f7403k0.getResources().getDimension(i10));
    }

    public boolean k2(int[] iArr) {
        if (Arrays.equals(this.F0, iArr)) {
            return false;
        }
        this.F0 = iArr;
        if (O2()) {
            return v1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l0() {
        if (N2() || M2()) {
            return this.f7396d0 + Z0() + this.f7397e0;
        }
        return 0.0f;
    }

    public boolean l1() {
        return this.G0;
    }

    public void l2(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (O2()) {
                androidx.core.graphics.drawable.a.o(this.R, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void m2(int i10) {
        l2(i.a.a(this.f7403k0, i10));
    }

    public boolean n1() {
        return this.W;
    }

    public void n2(boolean z9) {
        if (this.Q != z9) {
            boolean O2 = O2();
            this.Q = z9;
            boolean O22 = O2();
            if (O2 != O22) {
                if (O22) {
                    j0(this.R);
                } else {
                    P2(this.R);
                }
                invalidateSelf();
                u1();
            }
        }
    }

    public boolean o1() {
        return r1(this.R);
    }

    public void o2(InterfaceC0089a interfaceC0089a) {
        this.I0 = new WeakReference<>(interfaceC0089a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (N2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.M, i10);
        }
        if (M2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.Y, i10);
        }
        if (O2()) {
            onLayoutDirectionChanged |= androidx.core.graphics.drawable.a.m(this.R, i10);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean onLevelChange = super.onLevelChange(i10);
        if (N2()) {
            onLevelChange |= this.M.setLevel(i10);
        }
        if (M2()) {
            onLevelChange |= this.Y.setLevel(i10);
        }
        if (O2()) {
            onLevelChange |= this.R.setLevel(i10);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // r4.g, android.graphics.drawable.Drawable, com.google.android.material.internal.n.b
    public boolean onStateChange(int[] iArr) {
        if (this.M0) {
            super.onStateChange(iArr);
        }
        return v1(iArr, V0());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float p0() {
        if (O2()) {
            return this.f7400h0 + this.U + this.f7401i0;
        }
        return 0.0f;
    }

    public boolean p1() {
        return this.Q;
    }

    public void p2(TextUtils.TruncateAt truncateAt) {
        this.J0 = truncateAt;
    }

    public void q2(h hVar) {
        this.f7394b0 = hVar;
    }

    public void r2(int i10) {
        q2(h.c(this.f7403k0, i10));
    }

    Paint.Align s0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.K != null) {
            float l02 = this.f7395c0 + l0() + this.f7398f0;
            if (androidx.core.graphics.drawable.a.f(this) == 0) {
                pointF.x = rect.left + l02;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - l02;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - r0();
        }
        return align;
    }

    public void s2(float f10) {
        if (this.f7397e0 != f10) {
            float l02 = l0();
            this.f7397e0 = f10;
            float l03 = l0();
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.A0 != i10) {
            this.A0 = i10;
            invalidateSelf();
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.B0 != colorFilter) {
            this.B0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // r4.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.E0 != mode) {
            this.E0 = mode;
            this.C0 = i4.c.j(this, this.D0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        if (N2()) {
            visible |= this.M.setVisible(z9, z10);
        }
        if (M2()) {
            visible |= this.Y.setVisible(z9, z10);
        }
        if (O2()) {
            visible |= this.R.setVisible(z9, z10);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(int i10) {
        s2(this.f7403k0.getResources().getDimension(i10));
    }

    protected void u1() {
        InterfaceC0089a interfaceC0089a = this.I0.get();
        if (interfaceC0089a != null) {
            interfaceC0089a.a();
        }
    }

    public void u2(float f10) {
        if (this.f7396d0 != f10) {
            float l02 = l0();
            this.f7396d0 = f10;
            float l03 = l0();
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v2(int i10) {
        u2(this.f7403k0.getResources().getDimension(i10));
    }

    public void w1(boolean z9) {
        if (this.W != z9) {
            this.W = z9;
            float l02 = l0();
            if (!z9 && this.f7417y0) {
                this.f7417y0 = false;
            }
            float l03 = l0();
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    public void w2(int i10) {
        this.L0 = i10;
    }

    public void x1(int i10) {
        w1(this.f7403k0.getResources().getBoolean(i10));
    }

    public void x2(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            Q2();
            onStateChange(getState());
        }
    }

    public void y1(Drawable drawable) {
        if (this.Y != drawable) {
            float l02 = l0();
            this.Y = drawable;
            float l03 = l0();
            P2(this.Y);
            j0(this.Y);
            invalidateSelf();
            if (l02 != l03) {
                u1();
            }
        }
    }

    public void y2(int i10) {
        x2(i.a.a(this.f7403k0, i10));
    }

    public void z1(int i10) {
        y1(i.a.b(this.f7403k0, i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z2(boolean z9) {
        this.K0 = z9;
    }
}
