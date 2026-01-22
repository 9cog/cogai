package o4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import androidx.core.content.res.h;
import x3.k;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final ColorStateList f12338a;

    /* renamed from: b  reason: collision with root package name */
    public final ColorStateList f12339b;

    /* renamed from: c  reason: collision with root package name */
    public final ColorStateList f12340c;

    /* renamed from: d  reason: collision with root package name */
    public final String f12341d;

    /* renamed from: e  reason: collision with root package name */
    public final int f12342e;

    /* renamed from: f  reason: collision with root package name */
    public final int f12343f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f12344g;

    /* renamed from: h  reason: collision with root package name */
    public final float f12345h;

    /* renamed from: i  reason: collision with root package name */
    public final float f12346i;

    /* renamed from: j  reason: collision with root package name */
    public final float f12347j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f12348k;

    /* renamed from: l  reason: collision with root package name */
    public final float f12349l;

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f12350m;

    /* renamed from: n  reason: collision with root package name */
    private float f12351n;

    /* renamed from: o  reason: collision with root package name */
    private final int f12352o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f12353p = false;

    /* renamed from: q  reason: collision with root package name */
    private Typeface f12354q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f12355a;

        a(f fVar) {
            this.f12355a = fVar;
        }

        @Override // androidx.core.content.res.h.e
        public void h(int i10) {
            d.this.f12353p = true;
            this.f12355a.a(i10);
        }

        @Override // androidx.core.content.res.h.e
        public void i(Typeface typeface) {
            d dVar = d.this;
            dVar.f12354q = Typeface.create(typeface, dVar.f12342e);
            d.this.f12353p = true;
            this.f12355a.b(d.this.f12354q, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f12357a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextPaint f12358b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f12359c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f12357a = context;
            this.f12358b = textPaint;
            this.f12359c = fVar;
        }

        @Override // o4.f
        public void a(int i10) {
            this.f12359c.a(i10);
        }

        @Override // o4.f
        public void b(Typeface typeface, boolean z9) {
            d.this.p(this.f12357a, this.f12358b, typeface);
            this.f12359c.b(typeface, z9);
        }
    }

    public d(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, k.f16130a5);
        l(obtainStyledAttributes.getDimension(k.f16138b5, 0.0f));
        k(c.a(context, obtainStyledAttributes, k.f16162e5));
        this.f12338a = c.a(context, obtainStyledAttributes, k.f16170f5);
        this.f12339b = c.a(context, obtainStyledAttributes, k.f16178g5);
        this.f12342e = obtainStyledAttributes.getInt(k.f16154d5, 0);
        this.f12343f = obtainStyledAttributes.getInt(k.f16146c5, 1);
        int e10 = c.e(obtainStyledAttributes, k.f16226m5, k.f16218l5);
        this.f12352o = obtainStyledAttributes.getResourceId(e10, 0);
        this.f12341d = obtainStyledAttributes.getString(e10);
        this.f12344g = obtainStyledAttributes.getBoolean(k.f16234n5, false);
        this.f12340c = c.a(context, obtainStyledAttributes, k.f16186h5);
        this.f12345h = obtainStyledAttributes.getFloat(k.f16194i5, 0.0f);
        this.f12346i = obtainStyledAttributes.getFloat(k.f16202j5, 0.0f);
        this.f12347j = obtainStyledAttributes.getFloat(k.f16210k5, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i10, k.f16288u3);
        int i11 = k.f16296v3;
        this.f12348k = obtainStyledAttributes2.hasValue(i11);
        this.f12349l = obtainStyledAttributes2.getFloat(i11, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f12354q == null && (str = this.f12341d) != null) {
            this.f12354q = Typeface.create(str, this.f12342e);
        }
        if (this.f12354q == null) {
            int i10 = this.f12343f;
            this.f12354q = i10 != 1 ? i10 != 2 ? i10 != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            this.f12354q = Typeface.create(this.f12354q, this.f12342e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i10 = this.f12352o;
        return (i10 != 0 ? androidx.core.content.res.h.c(context, i10) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f12354q;
    }

    public Typeface f(Context context) {
        if (this.f12353p) {
            return this.f12354q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g10 = androidx.core.content.res.h.g(context, this.f12352o);
                this.f12354q = g10;
                if (g10 != null) {
                    this.f12354q = Typeface.create(g10, this.f12342e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f12341d, e10);
            }
        }
        d();
        this.f12353p = true;
        return this.f12354q;
    }

    public void g(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i10 = this.f12352o;
        if (i10 == 0) {
            this.f12353p = true;
        }
        if (this.f12353p) {
            fVar.b(this.f12354q, true);
            return;
        }
        try {
            androidx.core.content.res.h.i(context, i10, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f12353p = true;
            fVar.a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f12341d, e10);
            this.f12353p = true;
            fVar.a(-3);
        }
    }

    public ColorStateList i() {
        return this.f12350m;
    }

    public float j() {
        return this.f12351n;
    }

    public void k(ColorStateList colorStateList) {
        this.f12350m = colorStateList;
    }

    public void l(float f10) {
        this.f12351n = f10;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f12350m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f12347j;
        float f11 = this.f12345h;
        float f12 = this.f12346i;
        ColorStateList colorStateList2 = this.f12340c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface a10 = h.a(context, typeface);
        if (a10 != null) {
            typeface = a10;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f12342e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f12351n);
        if (this.f12348k) {
            textPaint.setLetterSpacing(this.f12349l);
        }
    }
}
