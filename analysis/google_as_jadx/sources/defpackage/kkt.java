package defpackage;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.text.LineBreakConfig;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
/* compiled from: PG */
/* renamed from: kkt  reason: default package */
/* loaded from: classes.dex */
public final class kkt {
    private final RectF A;
    private float F;
    private float G;
    private float H;
    private float I;
    private float J;
    private float K;
    private Typeface L;
    private CharSequence M;
    private boolean N;
    private float P;
    private float Q;
    private float R;
    private float S;
    private float T;
    private int U;
    private int V;
    private boolean W;
    private final TextPaint X;
    private final TextPaint Y;
    private TimeInterpolator Z;
    public final View a;
    private TimeInterpolator aa;
    private float ab;
    private float ac;
    private float ad;
    private ColorStateList ae;
    private float af;
    private float ag;
    private float ah;
    private ColorStateList ai;
    private float aj;
    private float ak;
    private float al;
    private StaticLayout am;
    private float an;
    private float ao;
    private float ap;
    private CharSequence aq;
    public float b;
    public boolean c;
    public float d;
    public int e;
    public ColorStateList f;
    public ColorStateList g;
    public int h;
    public Typeface i;
    public Typeface j;
    public Typeface k;
    public Typeface l;
    public Typeface m;
    public Typeface n;
    public CharSequence p;
    public int[] q;
    public knb u;
    public knb v;
    public wp w;
    private float x;
    private final Rect y;
    private final Rect z;
    private int B = 16;
    private int C = 16;
    private float D = 15.0f;
    private float E = 15.0f;
    public TextUtils.TruncateAt o = TextUtils.TruncateAt.END;
    private boolean O = true;
    public int r = 1;
    public float s = 1.0f;
    public int t = 1;

    public kkt(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(129);
        this.X = textPaint;
        this.Y = new TextPaint(textPaint);
        this.z = new Rect();
        this.y = new Rect();
        this.A = new RectF();
        this.d = v();
        e(view.getContext().getResources().getConfiguration());
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0154, code lost:
        if (r16.N != false) goto L113;
     */
    /* JADX WARN: Type inference failed for: r5v11, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        int i;
        boolean z2;
        boolean z3;
        StaticLayout staticLayout;
        Layout.Alignment alignment;
        TextDirectionHeuristic textDirectionHeuristic;
        doe doeVar;
        StaticLayout staticLayout2;
        boolean z4;
        boolean z5;
        if (this.p != null) {
            float width = this.z.width();
            float width2 = this.y.width();
            if (C(f, 1.0f)) {
                f2 = this.E;
                f3 = this.aj;
                this.P = 1.0f;
                typeface = this.i;
            } else {
                float f4 = this.D;
                float f5 = this.ak;
                Typeface typeface2 = this.l;
                if (C(f, 0.0f)) {
                    this.P = 1.0f;
                } else {
                    this.P = w(this.D, this.E, f, this.aa) / this.D;
                }
                float f6 = this.E / this.D;
                float f7 = width2 * f6;
                if (!z && !this.c && f7 > width) {
                    width = Math.min(width / f6, width2);
                } else {
                    width = width2;
                }
                f2 = f4;
                f3 = f5;
                typeface = typeface2;
            }
            if (f < 0.5f) {
                i = this.r;
            } else {
                i = 1;
            }
            if (width > 0.0f) {
                float f8 = this.Q;
                float f9 = this.al;
                Typeface typeface3 = this.L;
                if (this.am != null && width != staticLayout2.getWidth()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                int i2 = this.V;
                if (f8 == f2 && f9 == f3 && !z4 && typeface3 == typeface && i2 == i && !this.W) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.Q = f2;
                this.al = f3;
                this.L = typeface;
                this.W = false;
                this.V = i;
                TextPaint textPaint = this.X;
                if (this.P != 1.0f) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                textPaint.setLinearText(z5);
            } else {
                z2 = false;
            }
            if (this.M != null && !z2) {
                return;
            }
            this.X.setTextSize(this.Q);
            this.X.setTypeface(this.L);
            this.X.setLetterSpacing(this.al);
            CharSequence charSequence = this.p;
            if (this.a.getLayoutDirection() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            ?? r5 = z3;
            if (this.O) {
                if (z3) {
                    doeVar = vo.b;
                } else {
                    doeVar = vo.a;
                }
                int length = charSequence.length();
                if (charSequence != null && length >= 0 && charSequence.length() - length >= 0) {
                    boolean z6 = true;
                    for (int i3 = 0; i3 < length && z6; i3++) {
                        byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                        if (directionality != 0) {
                            if (directionality != 1 && directionality != 2) {
                                switch (directionality) {
                                    case 14:
                                    case 15:
                                        break;
                                    case 16:
                                    case 17:
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            }
                            z6 = false;
                        }
                        z6 = true;
                    }
                    if (z6) {
                        if (!z6) {
                            r5 = doeVar.a;
                        } else {
                            r5 = 0;
                        }
                    } else {
                        r5 = 1;
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            this.N = r5;
            if (true != E()) {
                i = 1;
            }
            TextPaint textPaint2 = this.X;
            CharSequence charSequence2 = this.p;
            try {
                if (i == 1) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    i = 1;
                } else {
                    int absoluteGravity = Gravity.getAbsoluteGravity(this.B, r5) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity == 5) {
                            if (this.N) {
                                alignment = Layout.Alignment.ALIGN_NORMAL;
                            }
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        }
                    } else {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    }
                }
                int i4 = (int) width;
                int length2 = charSequence2.length();
                TextUtils.TruncateAt truncateAt = this.o;
                float f10 = this.s;
                int i5 = this.t;
                wp wpVar = this.w;
                if (charSequence2 == null) {
                    charSequence2 = "";
                }
                int max = Math.max(0, i4);
                if (i == 1) {
                    charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, max, truncateAt);
                    i = 1;
                }
                int min = Math.min(charSequence2.length(), length2);
                if (r5 != 0 && i == 1) {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
                StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence2, 0, min, textPaint2, max);
                obtain.setAlignment(alignment);
                obtain.setIncludePad(false);
                if (r5 != 0) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
                obtain.setTextDirection(textDirectionHeuristic);
                if (truncateAt != null) {
                    obtain.setEllipsize(truncateAt);
                }
                obtain.setMaxLines(i);
                if (f10 != 1.0f) {
                    obtain.setLineSpacing(0.0f, f10);
                }
                if (i > 1) {
                    obtain.setHyphenationFrequency(i5);
                }
                if (wpVar != null) {
                    obtain.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakWordStyle(1).build());
                }
                staticLayout = obtain.build();
            } catch (kkz e) {
                Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
                staticLayout = null;
            }
            wl.s(staticLayout);
            this.am = staticLayout;
            this.M = staticLayout.getText();
        }
    }

    private final void B(float f) {
        A(f, false);
        this.a.postInvalidateOnAnimation();
    }

    private static boolean C(float f, float f2) {
        if (Math.abs(f - f2) < 1.0E-5f) {
            return true;
        }
        return false;
    }

    private static boolean D(Rect rect, int i, int i2, int i3, int i4) {
        if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
            return true;
        }
        return false;
    }

    private final boolean E() {
        if (this.r <= 1) {
            return false;
        }
        if (this.N && !this.c) {
            return false;
        }
        return true;
    }

    private static final float F(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private final float v() {
        float f = this.x;
        return f + ((1.0f - f) * 0.5f);
    }

    private static float w(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        TimeInterpolator timeInterpolator2 = khf.a;
        return f + (f3 * (f2 - f));
    }

    private static int x(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), Math.round((Color.red(i) * f2) + (Color.red(i2) * f)), Math.round((Color.green(i) * f2) + (Color.green(i2) * f)), Math.round((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private final int y(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.q;
        if (iArr != null) {
            return colorStateList.getColorForState(iArr, 0);
        }
        return colorStateList.getDefaultColor();
    }

    private final void z() {
        float f;
        float a;
        Rect rect;
        float f2 = this.b;
        if (this.c) {
            RectF rectF = this.A;
            if (f2 < this.d) {
                rect = this.y;
            } else {
                rect = this.z;
            }
            rectF.set(rect);
        } else {
            this.A.left = w(this.y.left, this.z.left, f2, this.Z);
            this.A.top = w(this.F, this.G, f2, this.Z);
            this.A.right = w(this.y.right, this.z.right, f2, this.Z);
            this.A.bottom = w(this.y.bottom, this.z.bottom, f2, this.Z);
        }
        if (this.c) {
            if (f2 < this.d) {
                this.J = this.H;
                this.K = this.F;
                B(0.0f);
                f = 0.0f;
            } else {
                this.J = this.I;
                this.K = this.G - Math.max(0, this.e);
                B(1.0f);
                f = 1.0f;
            }
        } else {
            this.J = w(this.H, this.I, f2, this.Z);
            this.K = w(this.F, this.G, f2, this.Z);
            B(f2);
            f = f2;
        }
        this.ao = 1.0f - w(0.0f, 1.0f, 1.0f - f2, khf.b);
        this.a.postInvalidateOnAnimation();
        this.ap = w(1.0f, 0.0f, f2, khf.b);
        this.a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.g;
        ColorStateList colorStateList2 = this.f;
        if (colorStateList != colorStateList2) {
            this.X.setColor(x(y(colorStateList2), c(), f));
        } else {
            this.X.setColor(c());
        }
        float f3 = this.aj;
        float f4 = this.ak;
        if (f3 != f4) {
            this.X.setLetterSpacing(w(f4, f3, f2, khf.b));
        } else {
            this.X.setLetterSpacing(f3);
        }
        this.R = w(this.af, this.ab, f2, null);
        this.S = w(this.ag, this.ac, f2, null);
        this.T = w(this.ah, this.ad, f2, null);
        int x = x(y(this.ai), y(this.ae), f2);
        this.U = x;
        this.X.setShadowLayer(this.R, this.S, this.T, x);
        if (this.c) {
            int alpha = this.X.getAlpha();
            float f5 = this.d;
            if (f2 <= f5) {
                a = khf.a(1.0f, 0.0f, this.x, f5, f2);
            } else {
                a = khf.a(0.0f, 1.0f, f5, 1.0f, f2);
            }
            this.X.setAlpha((int) (a * alpha));
            TextPaint textPaint = this.X;
            textPaint.setShadowLayer(this.R, this.S, this.T, kjt.f(this.U, textPaint.getAlpha()));
        }
        this.a.postInvalidateOnAnimation();
    }

    public final float a() {
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(this.E);
        textPaint.setTypeface(this.i);
        textPaint.setLetterSpacing(this.aj);
        return (-this.Y.ascent()) + this.Y.descent();
    }

    public final float b() {
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(this.D);
        textPaint.setTypeface(this.l);
        textPaint.setLetterSpacing(this.ak);
        return (-this.Y.ascent()) + this.Y.descent();
    }

    public final int c() {
        return y(this.g);
    }

    public final void d(Canvas canvas) {
        int save = canvas.save();
        if (this.M != null && this.A.width() > 0.0f && this.A.height() > 0.0f) {
            this.X.setTextSize(this.Q);
            float f = this.J;
            float f2 = this.K;
            float f3 = this.P;
            if (f3 != 1.0f && !this.c) {
                canvas.scale(f3, f3, f, f2);
            }
            if (E() && (!this.c || this.b > this.d)) {
                float lineStart = this.J - this.am.getLineStart(0);
                int alpha = this.X.getAlpha();
                canvas.translate(lineStart, f2);
                if (!this.c) {
                    this.X.setAlpha((int) (this.ap * alpha));
                    TextPaint textPaint = this.X;
                    textPaint.setShadowLayer(this.R, this.S, this.T, kjt.f(this.U, textPaint.getAlpha()));
                    this.am.draw(canvas);
                }
                if (!this.c) {
                    this.X.setAlpha((int) (this.ao * alpha));
                }
                TextPaint textPaint2 = this.X;
                textPaint2.setShadowLayer(this.R, this.S, this.T, kjt.f(this.U, textPaint2.getAlpha()));
                int lineBaseline = this.am.getLineBaseline(0);
                CharSequence charSequence = this.aq;
                float f4 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.X);
                this.X.setShadowLayer(this.R, this.S, this.T, this.U);
                if (!this.c) {
                    String trim = this.aq.toString().trim();
                    if (trim.endsWith("…")) {
                        trim = trim.substring(0, trim.length() - 1);
                    }
                    this.X.setAlpha(alpha);
                    canvas.drawText(trim, 0, Math.min(this.am.getLineEnd(0), trim.length()), 0.0f, f4, (Paint) this.X);
                }
            } else {
                canvas.translate(f, f2);
                this.am.draw(canvas);
            }
            canvas.restoreToCount(save);
        }
    }

    public final void e(Configuration configuration) {
        Typeface typeface = this.k;
        if (typeface != null) {
            this.j = knj.i(configuration, typeface);
        }
        Typeface typeface2 = this.n;
        if (typeface2 != null) {
            this.m = knj.i(configuration, typeface2);
        }
        Typeface typeface3 = this.j;
        if (typeface3 == null) {
            typeface3 = this.k;
        }
        this.i = typeface3;
        Typeface typeface4 = this.m;
        if (typeface4 == null) {
            typeface4 = this.n;
        }
        this.l = typeface4;
        g(true);
    }

    public final void f() {
        g(false);
    }

    public final void g(boolean z) {
        float f;
        int i;
        StaticLayout staticLayout;
        if (this.a.getHeight() <= 0 || this.a.getWidth() <= 0) {
            if (z) {
                z = true;
            } else {
                return;
            }
        }
        A(1.0f, z);
        CharSequence charSequence = this.M;
        if (charSequence != null && (staticLayout = this.am) != null) {
            this.aq = TextUtils.ellipsize(charSequence, this.X, staticLayout.getWidth(), this.o);
        }
        CharSequence charSequence2 = this.aq;
        float f2 = 0.0f;
        if (charSequence2 != null) {
            this.an = F(this.X, charSequence2);
        } else {
            this.an = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.C, this.N ? 1 : 0);
        int i2 = absoluteGravity & 112;
        if (i2 != 48) {
            if (i2 != 80) {
                TextPaint textPaint = this.X;
                this.G = this.z.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
            } else {
                this.G = this.z.bottom + this.X.ascent();
            }
        } else {
            this.G = this.z.top;
        }
        int i3 = absoluteGravity & 8388615;
        if (i3 != 1) {
            if (i3 != 5) {
                this.I = this.z.left;
            } else {
                this.I = this.z.right - this.an;
            }
        } else {
            this.I = this.z.centerX() - (this.an / 2.0f);
        }
        A(0.0f, z);
        StaticLayout staticLayout2 = this.am;
        if (staticLayout2 != null) {
            f = staticLayout2.getHeight();
        } else {
            f = 0.0f;
        }
        StaticLayout staticLayout3 = this.am;
        if (staticLayout3 != null && this.r > 1) {
            f2 = staticLayout3.getWidth();
        } else {
            CharSequence charSequence3 = this.M;
            if (charSequence3 != null) {
                f2 = F(this.X, charSequence3);
            }
        }
        StaticLayout staticLayout4 = this.am;
        if (staticLayout4 != null) {
            i = staticLayout4.getLineCount();
        } else {
            i = 0;
        }
        this.h = i;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.B, this.N ? 1 : 0);
        int i4 = absoluteGravity2 & 112;
        if (i4 != 48) {
            if (i4 != 80) {
                this.F = this.y.centerY() - (f / 2.0f);
            } else {
                this.F = (this.y.bottom - f) + this.X.descent();
            }
        } else {
            this.F = this.y.top;
        }
        int i5 = absoluteGravity2 & 8388615;
        if (i5 != 1) {
            if (i5 != 5) {
                this.H = this.y.left;
            } else {
                this.H = this.y.right - f2;
            }
        } else {
            this.H = this.y.centerX() - (f2 / 2.0f);
        }
        B(this.b);
        z();
    }

    public final void h(int i, int i2, int i3, int i4) {
        if (!D(this.z, i, i2, i3, i4)) {
            this.z.set(i, i2, i3, i4);
            this.W = true;
        }
    }

    public final void i(int i) {
        kna knaVar = new kna(this.a.getContext(), i);
        ColorStateList colorStateList = knaVar.i;
        if (colorStateList != null) {
            this.g = colorStateList;
        }
        float f = knaVar.j;
        if (f != 0.0f) {
            this.E = f;
        }
        ColorStateList colorStateList2 = knaVar.a;
        if (colorStateList2 != null) {
            this.ae = colorStateList2;
        }
        this.ac = knaVar.e;
        this.ad = knaVar.f;
        this.ab = knaVar.g;
        this.aj = knaVar.h;
        knb knbVar = this.v;
        if (knbVar != null) {
            knbVar.a();
        }
        this.v = new knb(new kks(this, 1), knaVar.a());
        knaVar.b(this.a.getContext(), this.v);
        f();
    }

    public final void j(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            f();
        }
    }

    public final void k(int i) {
        if (this.C != i) {
            this.C = i;
            f();
        }
    }

    public final void l(int i, int i2, int i3, int i4) {
        if (!D(this.y, i, i2, i3, i4)) {
            this.y.set(i, i2, i3, i4);
            this.W = true;
        }
    }

    public final void m(int i) {
        kna knaVar = new kna(this.a.getContext(), i);
        ColorStateList colorStateList = knaVar.i;
        if (colorStateList != null) {
            this.f = colorStateList;
        }
        float f = knaVar.j;
        if (f != 0.0f) {
            this.D = f;
        }
        ColorStateList colorStateList2 = knaVar.a;
        if (colorStateList2 != null) {
            this.ai = colorStateList2;
        }
        this.ag = knaVar.e;
        this.ah = knaVar.f;
        this.af = knaVar.g;
        this.ak = knaVar.h;
        knb knbVar = this.u;
        if (knbVar != null) {
            knbVar.a();
        }
        this.u = new knb(new kks(this, 0), knaVar.a());
        knaVar.b(this.a.getContext(), this.u);
        f();
    }

    public final void n(ColorStateList colorStateList) {
        if (this.f != colorStateList) {
            this.f = colorStateList;
            f();
        }
    }

    public final void o(int i) {
        if (this.B != i) {
            this.B = i;
            f();
        }
    }

    public final void p(float f) {
        float C = ta.C(f, 0.0f, 1.0f);
        if (C != this.b) {
            this.b = C;
            z();
        }
    }

    public final void q(float f) {
        this.x = f;
        this.d = v();
    }

    public final void r(TimeInterpolator timeInterpolator) {
        this.Z = timeInterpolator;
        f();
    }

    public final void s(CharSequence charSequence) {
        if (charSequence != null && TextUtils.equals(this.p, charSequence)) {
            return;
        }
        this.p = charSequence;
        this.M = null;
        f();
    }

    public final void t(TimeInterpolator timeInterpolator) {
        this.aa = timeInterpolator;
        f();
    }

    public final void u() {
        this.O = false;
    }
}
