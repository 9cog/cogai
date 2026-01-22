package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: ic  reason: default package */
/* loaded from: classes.dex */
public final class ic {
    public Typeface b;
    public boolean c;
    private final TextView d;
    private mb e;
    private mb f;
    private mb g;
    private mb h;
    private mb i;
    private mb j;
    private final ih k;
    public int a = 0;
    private int l = -1;
    private String m = null;

    public ic(TextView textView) {
        this.d = textView;
        this.k = new ih(textView);
    }

    public static void b(TextView textView, Typeface typeface, int i) {
        pz pzVar = ib.a;
        String fontVariationSettings = textView.getFontVariationSettings();
        if (!TextUtils.isEmpty(fontVariationSettings)) {
            ib.a(textView, null);
        }
        textView.setTypeface(typeface, i);
        if (!TextUtils.isEmpty(fontVariationSettings)) {
            ib.a(textView, fontVariationSettings);
        }
    }

    private static mb f(Context context, hd hdVar, int i) {
        ColorStateList a = hdVar.a(context, i);
        if (a != null) {
            mb mbVar = new mb();
            mbVar.d = true;
            mbVar.a = a;
            return mbVar;
        }
        return null;
    }

    private final void g(Drawable drawable, mb mbVar) {
        if (drawable != null && mbVar != null) {
            ln.g(drawable, mbVar, this.d.getDrawableState());
        }
    }

    private final void h(boolean z) {
        Typeface typeface = this.b;
        if (typeface != null) {
            if (this.l == -1) {
                this.d.setTypeface(typeface, this.a);
            } else {
                this.d.setTypeface(typeface);
            }
        } else if (z) {
            this.d.setTypeface(null);
        }
        String str = this.m;
        if (str != null) {
            ib.a(this.d, str);
        }
    }

    private final boolean i(Context context, iru iruVar) {
        String n;
        boolean z;
        boolean z2;
        Typeface typeface;
        Typeface typeface2;
        int[] iArr = ed.a;
        this.a = iruVar.f(2, this.a);
        int f = iruVar.f(11, -1);
        this.l = f;
        if (f != -1) {
            this.a &= 2;
        }
        if (iruVar.q(13)) {
            this.m = iruVar.n(13);
        }
        int i = 10;
        boolean z3 = false;
        if (!iruVar.q(10) && !iruVar.q(12)) {
            if (iruVar.q(1)) {
                this.c = false;
                int f2 = iruVar.f(1, 1);
                if (f2 != 1) {
                    if (f2 != 2) {
                        if (f2 == 3) {
                            typeface2 = Typeface.MONOSPACE;
                        }
                        return true;
                    }
                    typeface2 = Typeface.SERIF;
                } else {
                    typeface2 = Typeface.SANS_SERIF;
                }
                this.b = typeface2;
                return true;
            }
            int i2 = this.l;
            if (i2 == -1 || (typeface = this.b) == null) {
                return false;
            }
            if ((2 & this.a) != 0) {
                z3 = true;
            }
            this.b = Typeface.create(typeface, i2, z3);
            return true;
        }
        Typeface typeface3 = null;
        this.b = null;
        if (true == iruVar.q(12)) {
            i = 12;
        }
        int i3 = this.l;
        int i4 = this.a;
        if (!context.isRestricted()) {
            hz hzVar = new hz(this, i3, i4, new WeakReference(this.d));
            try {
                int i5 = this.a;
                int resourceId = ((TypedArray) iruVar.a).getResourceId(i, 0);
                if (resourceId != 0) {
                    if (iruVar.b == null) {
                        iruVar.b = new TypedValue();
                    }
                    Object obj = iruVar.c;
                    Object obj2 = iruVar.b;
                    ThreadLocal threadLocal = uj.a;
                    if (!((Context) obj).isRestricted()) {
                        typeface3 = uj.a((Context) obj, resourceId, (TypedValue) obj2, i5, hzVar, true, false);
                    }
                }
                if (typeface3 != null) {
                    if (this.l != -1) {
                        Typeface create = Typeface.create(typeface3, 0);
                        int i6 = this.l;
                        if ((this.a & 2) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.b = Typeface.create(create, i6, z2);
                    } else {
                        this.b = typeface3;
                    }
                }
                if (this.b == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.c = z;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.b == null && (n = iruVar.n(i)) != null) {
            if (this.l != -1) {
                Typeface create2 = Typeface.create(n, 0);
                int i7 = this.l;
                if ((2 & this.a) != 0) {
                    z3 = true;
                }
                this.b = Typeface.create(create2, i7, z3);
            } else {
                this.b = Typeface.create(n, this.a);
            }
        }
        return true;
    }

    public final void a() {
        if (this.e != null || this.f != null || this.g != null || this.h != null) {
            Drawable[] compoundDrawables = this.d.getCompoundDrawables();
            g(compoundDrawables[0], this.e);
            g(compoundDrawables[1], this.f);
            g(compoundDrawables[2], this.g);
            g(compoundDrawables[3], this.h);
        }
        if (this.i == null && this.j == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.d.getCompoundDrawablesRelative();
        g(compoundDrawablesRelative[0], this.i);
        g(compoundDrawablesRelative[2], this.j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0351, code lost:
        if (r5 != null) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x039a, code lost:
        if (r5 != null) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x039c, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x039e, code lost:
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(AttributeSet attributeSet, int i) {
        String str;
        boolean z;
        boolean z2;
        float f;
        float f2;
        float f3;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        boolean z3;
        int i2;
        int e;
        int e2;
        int i3;
        int i4;
        float f4;
        int i5;
        int i6;
        int resourceId;
        int[] iArr;
        int length;
        boolean z4;
        Context context = this.d.getContext();
        hd d = hd.d();
        iru t = iru.t(context, attributeSet, ed.h, i, 0);
        Object obj = t.a;
        TextView textView = this.d;
        Context context2 = textView.getContext();
        int[] iArr2 = ed.h;
        int i7 = wt.a;
        wr.b(textView, context2, iArr2, attributeSet, (TypedArray) obj, i, 0);
        int i8 = t.i(0, -1);
        if (t.q(3)) {
            this.e = f(context, d, t.i(3, 0));
        }
        if (t.q(1)) {
            this.f = f(context, d, t.i(1, 0));
        }
        if (t.q(4)) {
            this.g = f(context, d, t.i(4, 0));
        }
        if (t.q(2)) {
            this.h = f(context, d, t.i(2, 0));
        }
        if (t.q(5)) {
            this.i = f(context, d, t.i(5, 0));
        }
        if (t.q(6)) {
            this.j = f(context, d, t.i(6, 0));
        }
        t.o();
        boolean z5 = this.d.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (i8 != -1) {
            iru r = iru.r(context, i8, ed.w);
            if (!z5 && r.q(14)) {
                z = r.p(14, false);
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            i(context, r);
            if (r.q(15)) {
                str = r.n(15);
            } else {
                str = null;
            }
            r.o();
        } else {
            str = null;
            z = false;
            z2 = false;
        }
        iru t2 = iru.t(context, attributeSet, ed.w, i, 0);
        if (!z5 && t2.q(14)) {
            z = t2.p(14, false);
            z2 = true;
        }
        if (t2.q(15)) {
            str = t2.n(15);
        }
        if (t2.q(0) && t2.e(0, -1) == 0) {
            this.d.setTextSize(0, 0.0f);
        }
        i(context, t2);
        t2.o();
        if (!z5 && z2) {
            e(z);
        }
        h(false);
        if (str != null) {
            this.d.setTextLocales(LocaleList.forLanguageTags(str));
        }
        ih ihVar = this.k;
        TypedArray obtainStyledAttributes = ihVar.h.obtainStyledAttributes(attributeSet, ed.i, i, 0);
        TextView textView2 = ihVar.g;
        wr.b(textView2, textView2.getContext(), ed.i, attributeSet, obtainStyledAttributes, i, 0);
        if (obtainStyledAttributes.hasValue(5)) {
            ihVar.a = obtainStyledAttributes.getInt(5, 0);
        }
        if (obtainStyledAttributes.hasValue(4)) {
            f = obtainStyledAttributes.getDimension(4, -1.0f);
        } else {
            f = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(2)) {
            f2 = obtainStyledAttributes.getDimension(2, -1.0f);
        } else {
            f2 = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(1)) {
            f3 = obtainStyledAttributes.getDimension(1, -1.0f);
        } else {
            f3 = -1.0f;
        }
        if (obtainStyledAttributes.hasValue(3) && (resourceId = obtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length2 = obtainTypedArray.length();
            int[] iArr3 = new int[length2];
            if (length2 > 0) {
                for (int i9 = 0; i9 < length2; i9++) {
                    iArr3[i9] = obtainTypedArray.getDimensionPixelSize(i9, -1);
                }
                ihVar.e = ih.b(iArr3);
                if (ihVar.e.length > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ihVar.f = z4;
                if (z4) {
                    ihVar.a = 1;
                    ihVar.c = iArr[0];
                    ihVar.d = iArr[length - 1];
                    ihVar.b = -1.0f;
                }
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (ihVar.a()) {
            if (ihVar.a == 1) {
                boolean z6 = ihVar.f;
                if (!z6) {
                    DisplayMetrics displayMetrics = ihVar.h.getResources().getDisplayMetrics();
                    if (f2 == -1.0f) {
                        i6 = 2;
                        f2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                    } else {
                        i6 = 2;
                    }
                    if (f3 == -1.0f) {
                        f3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                    }
                    if (f == -1.0f) {
                        f = 1.0f;
                    }
                    if (f2 > 0.0f) {
                        if (f3 > f2) {
                            if (f > 0.0f) {
                                ihVar.a = 1;
                                ihVar.c = f2;
                                ihVar.d = f3;
                                ihVar.b = f;
                                ihVar.f = false;
                                z6 = false;
                            } else {
                                throw new IllegalArgumentException("The auto-size step granularity (" + f + "px) is less or equal to (0px)");
                            }
                        } else {
                            throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
                        }
                    } else {
                        throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
                    }
                }
                if (ihVar.a() && (!z6 || ihVar.e.length == 0)) {
                    int floor = ((int) Math.floor((ihVar.d - ihVar.c) / ihVar.b)) + 1;
                    int[] iArr4 = new int[floor];
                    for (int i10 = 0; i10 < floor; i10++) {
                        iArr4[i10] = Math.round(ihVar.c + (i10 * ihVar.b));
                    }
                    ihVar.e = ih.b(iArr4);
                }
            }
        } else {
            ihVar.a = 0;
        }
        ih ihVar2 = this.k;
        if (ihVar2.a != 0) {
            int[] iArr5 = ihVar2.e;
            if (iArr5.length > 0) {
                TextView textView3 = this.d;
                pz pzVar = ib.a;
                if (textView3.getAutoSizeStepGranularity() != -1.0f) {
                    this.d.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.k.c), Math.round(this.k.d), Math.round(this.k.b), 0);
                } else {
                    this.d.setAutoSizeTextTypeUniformWithPresetSizes(iArr5, 0);
                }
            }
        }
        iru s = iru.s(context, attributeSet, ed.i);
        int i11 = s.i(8, -1);
        if (i11 != -1) {
            drawable = d.c(context, i11);
        } else {
            drawable = null;
        }
        int i12 = s.i(13, -1);
        if (i12 != -1) {
            drawable2 = d.c(context, i12);
        } else {
            drawable2 = null;
        }
        int i13 = s.i(9, -1);
        if (i13 != -1) {
            drawable3 = d.c(context, i13);
        } else {
            drawable3 = null;
        }
        int i14 = s.i(6, -1);
        if (i14 != -1) {
            drawable4 = d.c(context, i14);
        } else {
            drawable4 = null;
        }
        int i15 = s.i(10, -1);
        if (i15 != -1) {
            drawable5 = d.c(context, i15);
        } else {
            drawable5 = null;
        }
        int i16 = s.i(7, -1);
        if (i16 != -1) {
            drawable6 = d.c(context, i16);
        } else {
            drawable6 = null;
        }
        if (drawable5 == null) {
            if (drawable6 == null) {
                if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                    Drawable[] compoundDrawablesRelative = this.d.getCompoundDrawablesRelative();
                    Drawable drawable7 = compoundDrawablesRelative[0];
                    if (drawable7 == null && compoundDrawablesRelative[2] == null) {
                        TextView textView4 = this.d;
                        Drawable[] compoundDrawables = textView4.getCompoundDrawables();
                        if (drawable == null) {
                            drawable = compoundDrawables[0];
                        }
                        if (drawable2 == null) {
                            drawable2 = compoundDrawables[1];
                        }
                        if (drawable3 == null) {
                            drawable3 = compoundDrawables[2];
                        }
                        if (drawable4 == null) {
                            drawable4 = compoundDrawables[3];
                        }
                        textView4.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                    } else {
                        if (drawable2 == null) {
                            drawable2 = compoundDrawablesRelative[1];
                        }
                        if (drawable4 == null) {
                            drawable4 = compoundDrawablesRelative[3];
                        }
                        this.d.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative[2], drawable4);
                    }
                }
                if (s.q(11)) {
                    this.d.setCompoundDrawableTintList(s.j(11));
                }
                if (!s.q(12)) {
                    i2 = -1;
                    int f5 = s.f(12, -1);
                    Rect rect = ja.a;
                    this.d.setCompoundDrawableTintMode(a.f(f5, null));
                } else {
                    i2 = -1;
                }
                e = s.e(15, i2);
                e2 = s.e(18, i2);
                if (!s.q(19)) {
                    TypedValue peekValue = ((TypedArray) s.a).peekValue(19);
                    if (peekValue != null && peekValue.type == 5) {
                        i4 = peekValue.data & 15;
                        f4 = TypedValue.complexToFloat(peekValue.data);
                        i3 = -1;
                    } else {
                        i3 = -1;
                        f4 = s.e(19, -1);
                        i4 = -1;
                    }
                } else {
                    i3 = -1;
                    i4 = -1;
                    f4 = -1.0f;
                }
                s.o();
                if (e != i3) {
                    TextView textView5 = this.d;
                    wl.r(e);
                    textView5.setFirstBaselineToTopHeight(e);
                }
                if (e2 != i3) {
                    TextView textView6 = this.d;
                    wl.r(e2);
                    Paint.FontMetricsInt fontMetricsInt = textView6.getPaint().getFontMetricsInt();
                    if (textView6.getIncludeFontPadding()) {
                        i5 = fontMetricsInt.bottom;
                    } else {
                        i5 = fontMetricsInt.descent;
                    }
                    if (e2 > Math.abs(i5)) {
                        textView6.setPadding(textView6.getPaddingLeft(), textView6.getPaddingTop(), textView6.getPaddingRight(), e2 - i5);
                    }
                }
                if (f4 == -1.0f) {
                    if (i4 == -1) {
                        wr.c(this.d, (int) f4);
                        return;
                    } else {
                        this.d.setLineHeight(i4, f4);
                        return;
                    }
                }
                return;
            }
        }
        Drawable[] compoundDrawablesRelative2 = this.d.getCompoundDrawablesRelative();
        if (drawable5 == null) {
            drawable5 = compoundDrawablesRelative2[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawablesRelative2[1];
        }
        if (drawable6 == null) {
            drawable6 = compoundDrawablesRelative2[2];
        }
        TextView textView7 = this.d;
        if (true == z3) {
            drawable4 = compoundDrawablesRelative2[3];
        }
        textView7.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        if (s.q(11)) {
        }
        if (!s.q(12)) {
        }
        e = s.e(15, i2);
        e2 = s.e(18, i2);
        if (!s.q(19)) {
        }
        s.o();
        if (e != i3) {
        }
        if (e2 != i3) {
        }
        if (f4 == -1.0f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d(Context context, int i) {
        iru r = iru.r(context, i, ed.w);
        if (r.q(14)) {
            e(r.p(14, false));
        }
        if (r.q(0) && r.e(0, -1) == 0) {
            this.d.setTextSize(0, 0.0f);
        }
        boolean i2 = i(context, r);
        r.o();
        h(i2);
    }

    final void e(boolean z) {
        this.d.setAllCaps(z);
    }
}
