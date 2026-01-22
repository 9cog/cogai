package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.v0;
import com.google.android.material.internal.l;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import o4.a;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: u0  reason: collision with root package name */
    private static final boolean f7646u0 = false;

    /* renamed from: v0  reason: collision with root package name */
    private static final Paint f7647v0 = null;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private o4.a D;
    private o4.a E;
    private CharSequence G;
    private CharSequence H;
    private boolean I;
    private boolean K;
    private Bitmap L;
    private Paint M;
    private float N;
    private float O;
    private float P;
    private float Q;
    private float R;
    private int S;
    private int[] T;
    private boolean U;
    private final TextPaint V;
    private final TextPaint W;
    private TimeInterpolator X;
    private TimeInterpolator Y;
    private float Z;

    /* renamed from: a  reason: collision with root package name */
    private final View f7648a;

    /* renamed from: a0  reason: collision with root package name */
    private float f7649a0;

    /* renamed from: b  reason: collision with root package name */
    private float f7650b;

    /* renamed from: b0  reason: collision with root package name */
    private float f7651b0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7652c;

    /* renamed from: c0  reason: collision with root package name */
    private ColorStateList f7653c0;

    /* renamed from: d  reason: collision with root package name */
    private float f7654d;

    /* renamed from: d0  reason: collision with root package name */
    private float f7655d0;

    /* renamed from: e  reason: collision with root package name */
    private float f7656e;

    /* renamed from: e0  reason: collision with root package name */
    private float f7657e0;

    /* renamed from: f  reason: collision with root package name */
    private int f7658f;

    /* renamed from: f0  reason: collision with root package name */
    private float f7659f0;

    /* renamed from: g  reason: collision with root package name */
    private final Rect f7660g;

    /* renamed from: g0  reason: collision with root package name */
    private ColorStateList f7661g0;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f7662h;

    /* renamed from: h0  reason: collision with root package name */
    private float f7663h0;

    /* renamed from: i  reason: collision with root package name */
    private final RectF f7664i;

    /* renamed from: i0  reason: collision with root package name */
    private float f7665i0;

    /* renamed from: j0  reason: collision with root package name */
    private float f7667j0;

    /* renamed from: k0  reason: collision with root package name */
    private StaticLayout f7669k0;

    /* renamed from: l0  reason: collision with root package name */
    private float f7671l0;

    /* renamed from: m0  reason: collision with root package name */
    private float f7673m0;

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f7674n;

    /* renamed from: n0  reason: collision with root package name */
    private float f7675n0;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f7676o;

    /* renamed from: o0  reason: collision with root package name */
    private CharSequence f7677o0;

    /* renamed from: p  reason: collision with root package name */
    private int f7678p;

    /* renamed from: q  reason: collision with root package name */
    private float f7680q;

    /* renamed from: r  reason: collision with root package name */
    private float f7682r;

    /* renamed from: s  reason: collision with root package name */
    private float f7684s;

    /* renamed from: t  reason: collision with root package name */
    private float f7686t;

    /* renamed from: t0  reason: collision with root package name */
    private m f7687t0;

    /* renamed from: u  reason: collision with root package name */
    private float f7688u;

    /* renamed from: v  reason: collision with root package name */
    private float f7689v;

    /* renamed from: w  reason: collision with root package name */
    private Typeface f7690w;

    /* renamed from: x  reason: collision with root package name */
    private Typeface f7691x;

    /* renamed from: y  reason: collision with root package name */
    private Typeface f7692y;

    /* renamed from: z  reason: collision with root package name */
    private Typeface f7693z;

    /* renamed from: j  reason: collision with root package name */
    private int f7666j = 16;

    /* renamed from: k  reason: collision with root package name */
    private int f7668k = 16;

    /* renamed from: l  reason: collision with root package name */
    private float f7670l = 15.0f;

    /* renamed from: m  reason: collision with root package name */
    private float f7672m = 15.0f;
    private TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    private boolean J = true;

    /* renamed from: p0  reason: collision with root package name */
    private int f7679p0 = 1;

    /* renamed from: q0  reason: collision with root package name */
    private float f7681q0 = 0.0f;

    /* renamed from: r0  reason: collision with root package name */
    private float f7683r0 = 1.0f;

    /* renamed from: s0  reason: collision with root package name */
    private int f7685s0 = l.f7718o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0094a implements a.InterfaceC0186a {
        C0094a() {
        }

        @Override // o4.a.InterfaceC0186a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f7648a = view;
        TextPaint textPaint = new TextPaint(129);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.f7662h = new Rect();
        this.f7660g = new Rect();
        this.f7664i = new RectF();
        this.f7656e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f7670l);
        textPaint.setTypeface(this.f7693z);
        textPaint.setLetterSpacing(this.f7665i0);
    }

    private void B(float f10) {
        if (this.f7652c) {
            this.f7664i.set(f10 < this.f7656e ? this.f7660g : this.f7662h);
            return;
        }
        this.f7664i.left = G(this.f7660g.left, this.f7662h.left, f10, this.X);
        this.f7664i.top = G(this.f7680q, this.f7682r, f10, this.X);
        this.f7664i.right = G(this.f7660g.right, this.f7662h.right, f10, this.X);
        this.f7664i.bottom = G(this.f7660g.bottom, this.f7662h.bottom, f10, this.X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return v0.D(this.f7648a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z9) {
        return (z9 ? androidx.core.text.k.f3529d : androidx.core.text.k.f3528c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return y3.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f7673m0 = f10;
        v0.i0(this.f7648a);
    }

    private boolean U(Typeface typeface) {
        o4.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f7692y != typeface) {
            this.f7692y = typeface;
            Typeface b10 = o4.h.b(this.f7648a.getContext().getResources().getConfiguration(), typeface);
            this.f7691x = b10;
            if (b10 == null) {
                b10 = this.f7692y;
            }
            this.f7690w = b10;
            return true;
        }
        return false;
    }

    private void Y(float f10) {
        this.f7675n0 = f10;
        v0.i0(this.f7648a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(boolean z9) {
        float f10;
        int i10;
        float centerX;
        float f11;
        float f12;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        CharSequence charSequence;
        int i11;
        int i12;
        float centerX2;
        float f13;
        StaticLayout staticLayout3;
        i(1.0f, z9);
        CharSequence charSequence2 = this.H;
        if (charSequence2 != null && (staticLayout3 = this.f7669k0) != null) {
            this.f7677o0 = TextUtils.ellipsize(charSequence2, this.V, staticLayout3.getWidth(), this.F);
        }
        CharSequence charSequence3 = this.f7677o0;
        float f14 = 0.0f;
        if (charSequence3 != null) {
            this.f7671l0 = I(this.V, charSequence3);
        } else {
            this.f7671l0 = 0.0f;
        }
        int b10 = androidx.core.view.i.b(this.f7668k, this.I ? 1 : 0);
        int i13 = b10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i13 == 48) {
            f10 = this.f7662h.top;
        } else if (i13 != 80) {
            this.f7682r = this.f7662h.centerY() - ((this.V.descent() - this.V.ascent()) / 2.0f);
            i10 = b10 & 8388615;
            if (i10 != 1) {
                centerX = this.f7662h.centerX();
                f11 = this.f7671l0 / 2.0f;
            } else if (i10 != 5) {
                f12 = this.f7662h.left;
                this.f7686t = f12;
                i(0.0f, z9);
                float height = this.f7669k0 != null ? staticLayout.getHeight() : 0.0f;
                staticLayout2 = this.f7669k0;
                if (staticLayout2 != null || this.f7679p0 <= 1) {
                    charSequence = this.H;
                    if (charSequence != null) {
                        f14 = I(this.V, charSequence);
                    }
                } else {
                    f14 = staticLayout2.getWidth();
                }
                StaticLayout staticLayout4 = this.f7669k0;
                this.f7678p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
                int b11 = androidx.core.view.i.b(this.f7666j, this.I ? 1 : 0);
                i11 = b11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                if (i11 != 48) {
                    this.f7680q = i11 != 80 ? this.f7660g.centerY() - (height / 2.0f) : (this.f7660g.bottom - height) + this.V.descent();
                } else {
                    this.f7680q = this.f7660g.top;
                }
                i12 = b11 & 8388615;
                if (i12 == 1) {
                    centerX2 = this.f7660g.centerX();
                    f14 /= 2.0f;
                } else if (i12 != 5) {
                    f13 = this.f7660g.left;
                    this.f7684s = f13;
                    j();
                    d0(this.f7650b);
                } else {
                    centerX2 = this.f7660g.right;
                }
                f13 = centerX2 - f14;
                this.f7684s = f13;
                j();
                d0(this.f7650b);
            } else {
                centerX = this.f7662h.right;
                f11 = this.f7671l0;
            }
            f12 = centerX - f11;
            this.f7686t = f12;
            i(0.0f, z9);
            if (this.f7669k0 != null) {
            }
            staticLayout2 = this.f7669k0;
            if (staticLayout2 != null) {
            }
            charSequence = this.H;
            if (charSequence != null) {
            }
            StaticLayout staticLayout42 = this.f7669k0;
            this.f7678p = staticLayout42 != null ? staticLayout42.getLineCount() : 0;
            int b112 = androidx.core.view.i.b(this.f7666j, this.I ? 1 : 0);
            i11 = b112 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
            if (i11 != 48) {
            }
            i12 = b112 & 8388615;
            if (i12 == 1) {
            }
            f13 = centerX2 - f14;
            this.f7684s = f13;
            j();
            d0(this.f7650b);
        } else {
            f10 = this.f7662h.bottom + this.V.ascent();
        }
        this.f7682r = f10;
        i10 = b10 & 8388615;
        if (i10 != 1) {
        }
        f12 = centerX - f11;
        this.f7686t = f12;
        i(0.0f, z9);
        if (this.f7669k0 != null) {
        }
        staticLayout2 = this.f7669k0;
        if (staticLayout2 != null) {
        }
        charSequence = this.H;
        if (charSequence != null) {
        }
        StaticLayout staticLayout422 = this.f7669k0;
        this.f7678p = staticLayout422 != null ? staticLayout422.getLineCount() : 0;
        int b1122 = androidx.core.view.i.b(this.f7666j, this.I ? 1 : 0);
        i11 = b1122 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        if (i11 != 48) {
        }
        i12 = b1122 & 8388615;
        if (i12 == 1) {
        }
        f13 = centerX2 - f14;
        this.f7684s = f13;
        j();
        d0(this.f7650b);
    }

    private boolean b0(Typeface typeface) {
        o4.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.B != typeface) {
            this.B = typeface;
            Typeface b10 = o4.h.b(this.f7648a.getContext().getResources().getConfiguration(), typeface);
            this.A = b10;
            if (b10 == null) {
                b10 = this.B;
            }
            this.f7693z = b10;
            return true;
        }
        return false;
    }

    private void c() {
        g(this.f7650b);
    }

    private float d(float f10) {
        float f11 = this.f7656e;
        return f10 <= f11 ? y3.a.b(1.0f, 0.0f, this.f7654d, f11, f10) : y3.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        h(f10);
        boolean z9 = f7646u0 && this.N != 1.0f;
        this.K = z9;
        if (z9) {
            n();
        }
        v0.i0(this.f7648a);
    }

    private float e() {
        float f10 = this.f7654d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean D = D();
        return this.J ? F(charSequence, D) : D;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f7652c) {
            this.f7688u = G(this.f7684s, this.f7686t, f10, this.X);
            this.f7689v = G(this.f7680q, this.f7682r, f10, this.X);
            d0(f10);
            f11 = f10;
        } else if (f10 < this.f7656e) {
            this.f7688u = this.f7684s;
            this.f7689v = this.f7680q;
            d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f7688u = this.f7686t;
            this.f7689v = this.f7682r - Math.max(0, this.f7658f);
            d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = y3.a.f16475b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f7676o != this.f7674n) {
            this.V.setColor(a(v(), t(), f11));
        } else {
            this.V.setColor(t());
        }
        float f12 = this.f7663h0;
        float f13 = this.f7665i0;
        if (f12 != f13) {
            this.V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f12);
        }
        this.P = G(this.f7655d0, this.Z, f10, null);
        this.Q = G(this.f7657e0, this.f7649a0, f10, null);
        this.R = G(this.f7659f0, this.f7651b0, f10, null);
        int a10 = a(u(this.f7661g0), u(this.f7653c0), f10);
        this.S = a10;
        this.V.setShadowLayer(this.P, this.Q, this.R, a10);
        if (this.f7652c) {
            int alpha = this.V.getAlpha();
            this.V.setAlpha((int) (d(f10) * alpha));
        }
        v0.i0(this.f7648a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z9) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.G == null) {
            return;
        }
        float width = this.f7662h.width();
        float width2 = this.f7660g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f7672m;
            f12 = this.f7663h0;
            this.N = 1.0f;
            typeface = this.f7690w;
        } else {
            float f13 = this.f7670l;
            float f14 = this.f7665i0;
            Typeface typeface2 = this.f7693z;
            if (C(f10, 0.0f)) {
                this.N = 1.0f;
            } else {
                this.N = G(this.f7670l, this.f7672m, f10, this.Y) / this.f7670l;
            }
            float f15 = this.f7672m / this.f7670l;
            width = (z9 || this.f7652c || width2 * f15 <= width) ? width2 : Math.min(width / f15, width2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        if (width > 0.0f) {
            boolean z10 = this.O != f11;
            boolean z11 = this.f7667j0 != f12;
            boolean z12 = this.C != typeface;
            StaticLayout staticLayout = this.f7669k0;
            boolean z13 = z10 || z11 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z12 || this.U;
            this.O = f11;
            this.f7667j0 = f12;
            this.C = typeface;
            this.U = false;
            this.V.setLinearText(this.N != 1.0f);
            r5 = z13;
        }
        if (this.H == null || r5) {
            this.V.setTextSize(this.O);
            this.V.setTypeface(this.C);
            this.V.setLetterSpacing(this.f7667j0);
            this.I = f(this.G);
            StaticLayout k10 = k(j0() ? this.f7679p0 : 1, width, this.I);
            this.f7669k0 = k10;
            this.H = k10.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private boolean j0() {
        return this.f7679p0 > 1 && (!this.I || this.f7652c) && !this.K;
    }

    private StaticLayout k(int i10, float f10, boolean z9) {
        StaticLayout staticLayout;
        try {
            staticLayout = l.c(this.G, this.V, (int) f10).e(this.F).h(z9).d(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).g(false).j(i10).i(this.f7681q0, this.f7683r0).f(this.f7685s0).k(this.f7687t0).a();
        } catch (l.a e10) {
            Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
            staticLayout = null;
        }
        return (StaticLayout) w0.h.k(staticLayout);
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f7652c) {
            this.V.setAlpha((int) (this.f7675n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.V;
                textPaint.setShadowLayer(this.P, this.Q, this.R, g4.a.a(this.S, textPaint.getAlpha()));
            }
            this.f7669k0.draw(canvas);
        }
        if (!this.f7652c) {
            this.V.setAlpha((int) (this.f7673m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, g4.a.a(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f7669k0.getLineBaseline(0);
        CharSequence charSequence = this.f7677o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.V);
        if (i10 >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (this.f7652c) {
            return;
        }
        String trim = this.f7677o0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f7669k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.V);
    }

    private void n() {
        if (this.L != null || this.f7660g.isEmpty() || TextUtils.isEmpty(this.H)) {
            return;
        }
        g(0.0f);
        int width = this.f7669k0.getWidth();
        int height = this.f7669k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f7669k0.draw(new Canvas(this.L));
        if (this.M == null) {
            this.M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        return (i11 == 17 || (i11 & 7) == 1) ? (i10 / 2.0f) - (this.f7671l0 / 2.0f) : ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) ? this.I ? this.f7662h.left : this.f7662h.right - this.f7671l0 : this.I ? this.f7662h.right - this.f7671l0 : this.f7662h.left;
    }

    private float s(RectF rectF, int i10, int i11) {
        return (i11 == 17 || (i11 & 7) == 1) ? (i10 / 2.0f) + (this.f7671l0 / 2.0f) : ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) ? this.I ? rectF.left + this.f7671l0 : this.f7662h.right : this.I ? this.f7662h.right : rectF.left + this.f7671l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f7674n);
    }

    private Layout.Alignment y() {
        int b10 = androidx.core.view.i.b(this.f7666j, this.I ? 1 : 0) & 7;
        return b10 != 1 ? b10 != 5 ? this.I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f7672m);
        textPaint.setTypeface(this.f7690w);
        textPaint.setLetterSpacing(this.f7663h0);
    }

    public final boolean E() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f7676o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f7674n) != null && colorStateList.isStateful());
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f7692y;
            if (typeface != null) {
                this.f7691x = o4.h.b(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = o4.h.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f7691x;
            if (typeface3 == null) {
                typeface3 = this.f7692y;
            }
            this.f7690w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f7693z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z9) {
        if ((this.f7648a.getHeight() <= 0 || this.f7648a.getWidth() <= 0) && !z9) {
            return;
        }
        b(z9);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f7676o == colorStateList && this.f7674n == colorStateList) {
            return;
        }
        this.f7676o = colorStateList;
        this.f7674n = colorStateList;
        J();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (L(this.f7662h, i10, i11, i12, i13)) {
            return;
        }
        this.f7662h.set(i10, i11, i12, i13);
        this.U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        o4.d dVar = new o4.d(this.f7648a.getContext(), i10);
        if (dVar.i() != null) {
            this.f7676o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f7672m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f12340c;
        if (colorStateList != null) {
            this.f7653c0 = colorStateList;
        }
        this.f7649a0 = dVar.f12345h;
        this.f7651b0 = dVar.f12346i;
        this.Z = dVar.f12347j;
        this.f7663h0 = dVar.f12349l;
        o4.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new o4.a(new C0094a(), dVar.e());
        dVar.h(this.f7648a.getContext(), this.E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f7676o != colorStateList) {
            this.f7676o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f7668k != i10) {
            this.f7668k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (L(this.f7660g, i10, i11, i12, i13)) {
            return;
        }
        this.f7660g.set(i10, i11, i12, i13);
        this.U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f7665i0 != f10) {
            this.f7665i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f7666j != i10) {
            this.f7666j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f7670l != f10) {
            this.f7670l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float b10 = u0.a.b(f10, 0.0f, 1.0f);
        if (b10 != this.f7650b) {
            this.f7650b = b10;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.T = iArr;
        if (E()) {
            J();
            return true;
        }
        return false;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean U = U(typeface);
        boolean b02 = b0(typeface);
        if (U || b02) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int save = canvas.save();
        if (this.H == null || this.f7664i.width() <= 0.0f || this.f7664i.height() <= 0.0f) {
            return;
        }
        this.V.setTextSize(this.O);
        float f10 = this.f7688u;
        float f11 = this.f7689v;
        boolean z9 = this.K && this.L != null;
        float f12 = this.N;
        if (f12 != 1.0f && !this.f7652c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z9) {
            canvas.drawBitmap(this.L, f10, f11, this.M);
            canvas.restoreToCount(save);
            return;
        }
        if (!j0() || (this.f7652c && this.f7650b <= this.f7656e)) {
            canvas.translate(f10, f11);
            this.f7669k0.draw(canvas);
        } else {
            m(canvas, this.f7688u - this.f7669k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(save);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.I = f(this.G);
        rectF.left = Math.max(r(i10, i11), this.f7662h.left);
        rectF.top = this.f7662h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f7662h.right);
        rectF.bottom = this.f7662h.top + q();
    }

    public ColorStateList p() {
        return this.f7676o;
    }

    public float q() {
        z(this.W);
        return -this.W.ascent();
    }

    public int t() {
        return u(this.f7676o);
    }

    public float w() {
        A(this.W);
        return -this.W.ascent();
    }

    public float x() {
        return this.f7650b;
    }
}
