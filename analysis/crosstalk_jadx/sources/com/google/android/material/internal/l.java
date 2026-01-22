package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.StaticLayout$Builder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
/* loaded from: classes.dex */
final class l {

    /* renamed from: o  reason: collision with root package name */
    static final int f7718o;

    /* renamed from: p  reason: collision with root package name */
    private static boolean f7719p;

    /* renamed from: q  reason: collision with root package name */
    private static Constructor<StaticLayout> f7720q;

    /* renamed from: r  reason: collision with root package name */
    private static Object f7721r;

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f7722a;

    /* renamed from: b  reason: collision with root package name */
    private final TextPaint f7723b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7724c;

    /* renamed from: e  reason: collision with root package name */
    private int f7726e;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7733l;

    /* renamed from: n  reason: collision with root package name */
    private m f7735n;

    /* renamed from: d  reason: collision with root package name */
    private int f7725d = 0;

    /* renamed from: f  reason: collision with root package name */
    private Layout.Alignment f7727f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g  reason: collision with root package name */
    private int f7728g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    private float f7729h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f7730i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f7731j = f7718o;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7732k = true;

    /* renamed from: m  reason: collision with root package name */
    private TextUtils.TruncateAt f7734m = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f7718o = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private l(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f7722a = charSequence;
        this.f7723b = textPaint;
        this.f7724c = i10;
        this.f7726e = charSequence.length();
    }

    private void b() {
        if (f7719p) {
            return;
        }
        try {
            f7721r = this.f7733l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f7720q = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f7719p = true;
        } catch (Exception e10) {
            throw new a(e10);
        }
    }

    public static l c(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new l(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        if (this.f7722a == null) {
            this.f7722a = "";
        }
        int max = Math.max(0, this.f7724c);
        CharSequence charSequence = this.f7722a;
        if (this.f7728g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f7723b, max, this.f7734m);
        }
        int min = Math.min(charSequence.length(), this.f7726e);
        this.f7726e = min;
        if (Build.VERSION.SDK_INT < 23) {
            b();
            try {
                return (StaticLayout) ((Constructor) w0.h.k(f7720q)).newInstance(charSequence, Integer.valueOf(this.f7725d), Integer.valueOf(this.f7726e), this.f7723b, Integer.valueOf(max), this.f7727f, w0.h.k(f7721r), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f7732k), null, Integer.valueOf(max), Integer.valueOf(this.f7728g));
            } catch (Exception e10) {
                throw new a(e10);
            }
        }
        if (this.f7733l && this.f7728g == 1) {
            this.f7727f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout$Builder obtain = StaticLayout$Builder.obtain(charSequence, this.f7725d, min, this.f7723b, max);
        obtain.setAlignment(this.f7727f);
        obtain.setIncludePad(this.f7732k);
        obtain.setTextDirection(this.f7733l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f7734m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f7728g);
        float f10 = this.f7729h;
        if (f10 != 0.0f || this.f7730i != 1.0f) {
            obtain.setLineSpacing(f10, this.f7730i);
        }
        if (this.f7728g > 1) {
            obtain.setHyphenationFrequency(this.f7731j);
        }
        m mVar = this.f7735n;
        if (mVar != null) {
            mVar.a(obtain);
        }
        return obtain.build();
    }

    public l d(Layout.Alignment alignment) {
        this.f7727f = alignment;
        return this;
    }

    public l e(TextUtils.TruncateAt truncateAt) {
        this.f7734m = truncateAt;
        return this;
    }

    public l f(int i10) {
        this.f7731j = i10;
        return this;
    }

    public l g(boolean z9) {
        this.f7732k = z9;
        return this;
    }

    public l h(boolean z9) {
        this.f7733l = z9;
        return this;
    }

    public l i(float f10, float f11) {
        this.f7729h = f10;
        this.f7730i = f11;
        return this;
    }

    public l j(int i10) {
        this.f7728g = i10;
        return this;
    }

    public l k(m mVar) {
        this.f7735n = mVar;
        return this;
    }
}
