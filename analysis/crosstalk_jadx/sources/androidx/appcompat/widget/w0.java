package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.h;
import java.lang.ref.WeakReference;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class w0 {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1403a;

    /* renamed from: b  reason: collision with root package name */
    private j2 f1404b;

    /* renamed from: c  reason: collision with root package name */
    private j2 f1405c;

    /* renamed from: d  reason: collision with root package name */
    private j2 f1406d;

    /* renamed from: e  reason: collision with root package name */
    private j2 f1407e;

    /* renamed from: f  reason: collision with root package name */
    private j2 f1408f;

    /* renamed from: g  reason: collision with root package name */
    private j2 f1409g;

    /* renamed from: h  reason: collision with root package name */
    private j2 f1410h;

    /* renamed from: i  reason: collision with root package name */
    private final e1 f1411i;

    /* renamed from: j  reason: collision with root package name */
    private int f1412j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f1413k = -1;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f1414l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1415m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends h.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1416a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1417b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference f1418c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1416a = i10;
            this.f1417b = i11;
            this.f1418c = weakReference;
        }

        @Override // androidx.core.content.res.h.e
        public void h(int i10) {
        }

        @Override // androidx.core.content.res.h.e
        public void i(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1416a) != -1) {
                typeface = g.a(typeface, i10, (this.f1417b & 2) != 0);
            }
            w0.this.n(this.f1418c, typeface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TextView f1420e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Typeface f1421f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ int f1422g;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1420e = textView;
            this.f1421f = typeface;
            this.f1422g = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1420e.setTypeface(this.f1421f, this.f1422g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* loaded from: classes.dex */
    static class d {
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* loaded from: classes.dex */
    static class e {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* loaded from: classes.dex */
    static class f {
        static int a(TextView textView) {
            int autoSizeStepGranularity;
            autoSizeStepGranularity = textView.getAutoSizeStepGranularity();
            return autoSizeStepGranularity;
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            boolean fontVariationSettings;
            fontVariationSettings = textView.setFontVariationSettings(str);
            return fontVariationSettings;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g {
        static Typeface a(Typeface typeface, int i10, boolean z9) {
            Typeface create;
            create = Typeface.create(typeface, i10, z9);
            return create;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w0(TextView textView) {
        this.f1403a = textView;
        this.f1411i = new e1(textView);
    }

    private void B(int i10, float f10) {
        this.f1411i.t(i10, f10);
    }

    private void C(Context context, l2 l2Var) {
        String o10;
        Typeface create;
        Typeface typeface;
        this.f1412j = l2Var.k(h.j.H2, this.f1412j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int k10 = l2Var.k(h.j.M2, -1);
            this.f1413k = k10;
            if (k10 != -1) {
                this.f1412j = (this.f1412j & 2) | 0;
            }
        }
        int i11 = h.j.L2;
        if (!l2Var.s(i11) && !l2Var.s(h.j.N2)) {
            int i12 = h.j.G2;
            if (l2Var.s(i12)) {
                this.f1415m = false;
                int k11 = l2Var.k(i12, 1);
                if (k11 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (k11 == 2) {
                    typeface = Typeface.SERIF;
                } else if (k11 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1414l = typeface;
                return;
            }
            return;
        }
        this.f1414l = null;
        int i13 = h.j.N2;
        if (l2Var.s(i13)) {
            i11 = i13;
        }
        int i14 = this.f1413k;
        int i15 = this.f1412j;
        if (!context.isRestricted()) {
            try {
                Typeface j10 = l2Var.j(i11, this.f1412j, new a(i14, i15, new WeakReference(this.f1403a)));
                if (j10 != null) {
                    if (i10 >= 28 && this.f1413k != -1) {
                        j10 = g.a(Typeface.create(j10, 0), this.f1413k, (this.f1412j & 2) != 0);
                    }
                    this.f1414l = j10;
                }
                this.f1415m = this.f1414l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1414l != null || (o10 = l2Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1413k == -1) {
            create = Typeface.create(o10, this.f1412j);
        } else {
            create = g.a(Typeface.create(o10, 0), this.f1413k, (this.f1412j & 2) != 0);
        }
        this.f1414l = create;
    }

    private void a(Drawable drawable, j2 j2Var) {
        if (drawable == null || j2Var == null) {
            return;
        }
        k.i(drawable, j2Var, this.f1403a.getDrawableState());
    }

    private static j2 d(Context context, k kVar, int i10) {
        ColorStateList f10 = kVar.f(context, i10);
        if (f10 != null) {
            j2 j2Var = new j2();
            j2Var.f1196d = true;
            j2Var.f1193a = f10;
            return j2Var;
        }
        return null;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] a10 = c.a(this.f1403a);
            TextView textView = this.f1403a;
            if (drawable5 == null) {
                drawable5 = a10[0];
            }
            if (drawable2 == null) {
                drawable2 = a10[1];
            }
            if (drawable6 == null) {
                drawable6 = a10[2];
            }
            if (drawable4 == null) {
                drawable4 = a10[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
        } else if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
        } else {
            Drawable[] a11 = c.a(this.f1403a);
            Drawable drawable7 = a11[0];
            if (drawable7 != null || a11[2] != null) {
                TextView textView2 = this.f1403a;
                if (drawable2 == null) {
                    drawable2 = a11[1];
                }
                Drawable drawable8 = a11[2];
                if (drawable4 == null) {
                    drawable4 = a11[3];
                }
                c.b(textView2, drawable7, drawable2, drawable8, drawable4);
                return;
            }
            Drawable[] compoundDrawables = this.f1403a.getCompoundDrawables();
            TextView textView3 = this.f1403a;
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
            textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }

    private void z() {
        j2 j2Var = this.f1410h;
        this.f1404b = j2Var;
        this.f1405c = j2Var;
        this.f1406d = j2Var;
        this.f1407e = j2Var;
        this.f1408f = j2Var;
        this.f1409g = j2Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i10, float f10) {
        if (x2.f1427b || l()) {
            return;
        }
        B(i10, f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f1404b != null || this.f1405c != null || this.f1406d != null || this.f1407e != null) {
            Drawable[] compoundDrawables = this.f1403a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1404b);
            a(compoundDrawables[1], this.f1405c);
            a(compoundDrawables[2], this.f1406d);
            a(compoundDrawables[3], this.f1407e);
        }
        if (this.f1408f == null && this.f1409g == null) {
            return;
        }
        Drawable[] a10 = c.a(this.f1403a);
        a(a10[0], this.f1408f);
        a(a10[2], this.f1409g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f1411i.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f1411i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f1411i.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f1411i.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] h() {
        return this.f1411i.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f1411i.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        j2 j2Var = this.f1410h;
        if (j2Var != null) {
            return j2Var.f1193a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode k() {
        j2 j2Var = this.f1410h;
        if (j2Var != null) {
            return j2Var.f1194b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return this.f1411i.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca  */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(AttributeSet attributeSet, int i10) {
        String str;
        ColorStateList colorStateList;
        String str2;
        boolean z9;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        boolean z10;
        String str3;
        int i11;
        int i12;
        String str4;
        k kVar;
        Typeface typeface;
        l2 u9;
        int i13;
        int i14;
        int i15;
        int f10;
        int f11;
        int f12;
        int[] i16;
        Context context = this.f1403a.getContext();
        k b10 = k.b();
        int[] iArr = h.j.Y;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        TextView textView = this.f1403a;
        androidx.core.view.v0.p0(textView, textView.getContext(), iArr, attributeSet, v9.r(), i10, 0);
        int n10 = v9.n(h.j.Z, -1);
        int i17 = h.j.f9265c0;
        if (v9.s(i17)) {
            this.f1404b = d(context, b10, v9.n(i17, 0));
        }
        int i18 = h.j.f9255a0;
        if (v9.s(i18)) {
            this.f1405c = d(context, b10, v9.n(i18, 0));
        }
        int i19 = h.j.f9270d0;
        if (v9.s(i19)) {
            this.f1406d = d(context, b10, v9.n(i19, 0));
        }
        int i20 = h.j.f9260b0;
        if (v9.s(i20)) {
            this.f1407e = d(context, b10, v9.n(i20, 0));
        }
        int i21 = Build.VERSION.SDK_INT;
        int i22 = h.j.f9275e0;
        if (v9.s(i22)) {
            this.f1408f = d(context, b10, v9.n(i22, 0));
        }
        int i23 = h.j.f9280f0;
        if (v9.s(i23)) {
            this.f1409g = d(context, b10, v9.n(i23, 0));
        }
        v9.w();
        boolean z11 = this.f1403a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (n10 != -1) {
            l2 t9 = l2.t(context, n10, h.j.E2);
            if (!z11) {
                int i24 = h.j.P2;
                if (t9.s(i24)) {
                    z9 = t9.a(i24, false);
                    z10 = true;
                    C(context, t9);
                    if (i21 >= 23) {
                        int i25 = h.j.I2;
                        colorStateList = t9.s(i25) ? t9.c(i25) : null;
                        int i26 = h.j.J2;
                        colorStateList2 = t9.s(i26) ? t9.c(i26) : null;
                        int i27 = h.j.K2;
                        if (t9.s(i27)) {
                            colorStateList3 = t9.c(i27);
                            int i28 = h.j.Q2;
                            str2 = t9.s(i28) ? t9.o(i28) : null;
                            if (i21 >= 26) {
                                int i29 = h.j.O2;
                                if (t9.s(i29)) {
                                    str = t9.o(i29);
                                    t9.w();
                                }
                            }
                            str = null;
                            t9.w();
                        }
                    } else {
                        colorStateList = null;
                        colorStateList2 = null;
                    }
                    colorStateList3 = null;
                    int i282 = h.j.Q2;
                    if (t9.s(i282)) {
                    }
                    if (i21 >= 26) {
                    }
                    str = null;
                    t9.w();
                }
            }
            z9 = false;
            z10 = false;
            C(context, t9);
            if (i21 >= 23) {
            }
            colorStateList3 = null;
            int i2822 = h.j.Q2;
            if (t9.s(i2822)) {
            }
            if (i21 >= 26) {
            }
            str = null;
            t9.w();
        } else {
            str = null;
            colorStateList = null;
            str2 = null;
            z9 = false;
            colorStateList2 = null;
            colorStateList3 = null;
            z10 = false;
        }
        l2 v10 = l2.v(context, attributeSet, h.j.E2, i10, 0);
        if (!z11) {
            int i30 = h.j.P2;
            if (v10.s(i30)) {
                str3 = str;
                z9 = v10.a(i30, false);
                i11 = 23;
                z10 = true;
                if (i21 < i11) {
                    int i31 = h.j.I2;
                    if (v10.s(i31)) {
                        colorStateList = v10.c(i31);
                    }
                    int i32 = h.j.J2;
                    if (v10.s(i32)) {
                        colorStateList2 = v10.c(i32);
                    }
                    int i33 = h.j.K2;
                    if (v10.s(i33)) {
                        colorStateList3 = v10.c(i33);
                    }
                }
                i12 = h.j.Q2;
                if (v10.s(i12)) {
                    str2 = v10.o(i12);
                }
                if (i21 >= 26) {
                    int i34 = h.j.O2;
                    if (v10.s(i34)) {
                        str4 = v10.o(i34);
                        if (i21 >= 28) {
                            int i35 = h.j.F2;
                            if (v10.s(i35)) {
                                kVar = b10;
                                if (v10.f(i35, -1) == 0) {
                                    this.f1403a.setTextSize(0, 0.0f);
                                }
                                C(context, v10);
                                v10.w();
                                if (colorStateList != null) {
                                    this.f1403a.setTextColor(colorStateList);
                                }
                                if (colorStateList2 != null) {
                                    this.f1403a.setHintTextColor(colorStateList2);
                                }
                                if (colorStateList3 != null) {
                                    this.f1403a.setLinkTextColor(colorStateList3);
                                }
                                if (!z11 && z10) {
                                    s(z9);
                                }
                                typeface = this.f1414l;
                                if (typeface != null) {
                                    if (this.f1413k == -1) {
                                        this.f1403a.setTypeface(typeface, this.f1412j);
                                    } else {
                                        this.f1403a.setTypeface(typeface);
                                    }
                                }
                                if (str4 != null) {
                                    f.d(this.f1403a, str4);
                                }
                                if (str2 != null) {
                                    if (i21 >= 24) {
                                        e.b(this.f1403a, e.a(str2));
                                    } else {
                                        c.c(this.f1403a, d.a(str2.split(",")[0]));
                                    }
                                }
                                this.f1411i.o(attributeSet, i10);
                                if (x2.f1427b && this.f1411i.j() != 0) {
                                    i16 = this.f1411i.i();
                                    if (i16.length > 0) {
                                        if (f.a(this.f1403a) != -1.0f) {
                                            f.b(this.f1403a, this.f1411i.g(), this.f1411i.f(), this.f1411i.h(), 0);
                                        } else {
                                            f.c(this.f1403a, i16, 0);
                                        }
                                    }
                                }
                                u9 = l2.u(context, attributeSet, h.j.f9285g0);
                                int n11 = u9.n(h.j.f9325o0, -1);
                                k kVar2 = kVar;
                                Drawable c10 = n11 == -1 ? kVar2.c(context, n11) : null;
                                int n12 = u9.n(h.j.f9350t0, -1);
                                Drawable c11 = n12 == -1 ? kVar2.c(context, n12) : null;
                                int n13 = u9.n(h.j.f9330p0, -1);
                                Drawable c12 = n13 == -1 ? kVar2.c(context, n13) : null;
                                int n14 = u9.n(h.j.f9315m0, -1);
                                Drawable c13 = n14 == -1 ? kVar2.c(context, n14) : null;
                                int n15 = u9.n(h.j.f9335q0, -1);
                                Drawable c14 = n15 == -1 ? kVar2.c(context, n15) : null;
                                int n16 = u9.n(h.j.f9320n0, -1);
                                y(c10, c11, c12, c13, c14, n16 == -1 ? kVar2.c(context, n16) : null);
                                i13 = h.j.f9340r0;
                                if (u9.s(i13)) {
                                    androidx.core.widget.w.g(this.f1403a, u9.c(i13));
                                }
                                i14 = h.j.f9345s0;
                                if (u9.s(i14)) {
                                    i15 = -1;
                                } else {
                                    i15 = -1;
                                    androidx.core.widget.w.h(this.f1403a, m1.d(u9.k(i14, -1), null));
                                }
                                f10 = u9.f(h.j.f9360v0, i15);
                                f11 = u9.f(h.j.f9365w0, i15);
                                f12 = u9.f(h.j.f9370x0, i15);
                                u9.w();
                                if (f10 != i15) {
                                    androidx.core.widget.w.j(this.f1403a, f10);
                                }
                                if (f11 != i15) {
                                    androidx.core.widget.w.k(this.f1403a, f11);
                                }
                                if (f12 == i15) {
                                    androidx.core.widget.w.l(this.f1403a, f12);
                                    return;
                                }
                                return;
                            }
                        }
                        kVar = b10;
                        C(context, v10);
                        v10.w();
                        if (colorStateList != null) {
                        }
                        if (colorStateList2 != null) {
                        }
                        if (colorStateList3 != null) {
                        }
                        if (!z11) {
                            s(z9);
                        }
                        typeface = this.f1414l;
                        if (typeface != null) {
                        }
                        if (str4 != null) {
                        }
                        if (str2 != null) {
                        }
                        this.f1411i.o(attributeSet, i10);
                        if (x2.f1427b) {
                            i16 = this.f1411i.i();
                            if (i16.length > 0) {
                            }
                        }
                        u9 = l2.u(context, attributeSet, h.j.f9285g0);
                        int n112 = u9.n(h.j.f9325o0, -1);
                        k kVar22 = kVar;
                        if (n112 == -1) {
                        }
                        int n122 = u9.n(h.j.f9350t0, -1);
                        if (n122 == -1) {
                        }
                        int n132 = u9.n(h.j.f9330p0, -1);
                        if (n132 == -1) {
                        }
                        int n142 = u9.n(h.j.f9315m0, -1);
                        if (n142 == -1) {
                        }
                        int n152 = u9.n(h.j.f9335q0, -1);
                        if (n152 == -1) {
                        }
                        int n162 = u9.n(h.j.f9320n0, -1);
                        y(c10, c11, c12, c13, c14, n162 == -1 ? kVar22.c(context, n162) : null);
                        i13 = h.j.f9340r0;
                        if (u9.s(i13)) {
                        }
                        i14 = h.j.f9345s0;
                        if (u9.s(i14)) {
                        }
                        f10 = u9.f(h.j.f9360v0, i15);
                        f11 = u9.f(h.j.f9365w0, i15);
                        f12 = u9.f(h.j.f9370x0, i15);
                        u9.w();
                        if (f10 != i15) {
                        }
                        if (f11 != i15) {
                        }
                        if (f12 == i15) {
                        }
                    }
                }
                str4 = str3;
                if (i21 >= 28) {
                }
                kVar = b10;
                C(context, v10);
                v10.w();
                if (colorStateList != null) {
                }
                if (colorStateList2 != null) {
                }
                if (colorStateList3 != null) {
                }
                if (!z11) {
                }
                typeface = this.f1414l;
                if (typeface != null) {
                }
                if (str4 != null) {
                }
                if (str2 != null) {
                }
                this.f1411i.o(attributeSet, i10);
                if (x2.f1427b) {
                }
                u9 = l2.u(context, attributeSet, h.j.f9285g0);
                int n1122 = u9.n(h.j.f9325o0, -1);
                k kVar222 = kVar;
                if (n1122 == -1) {
                }
                int n1222 = u9.n(h.j.f9350t0, -1);
                if (n1222 == -1) {
                }
                int n1322 = u9.n(h.j.f9330p0, -1);
                if (n1322 == -1) {
                }
                int n1422 = u9.n(h.j.f9315m0, -1);
                if (n1422 == -1) {
                }
                int n1522 = u9.n(h.j.f9335q0, -1);
                if (n1522 == -1) {
                }
                int n1622 = u9.n(h.j.f9320n0, -1);
                y(c10, c11, c12, c13, c14, n1622 == -1 ? kVar222.c(context, n1622) : null);
                i13 = h.j.f9340r0;
                if (u9.s(i13)) {
                }
                i14 = h.j.f9345s0;
                if (u9.s(i14)) {
                }
                f10 = u9.f(h.j.f9360v0, i15);
                f11 = u9.f(h.j.f9365w0, i15);
                f12 = u9.f(h.j.f9370x0, i15);
                u9.w();
                if (f10 != i15) {
                }
                if (f11 != i15) {
                }
                if (f12 == i15) {
                }
            }
        }
        str3 = str;
        i11 = 23;
        if (i21 < i11) {
        }
        i12 = h.j.Q2;
        if (v10.s(i12)) {
        }
        if (i21 >= 26) {
        }
        str4 = str3;
        if (i21 >= 28) {
        }
        kVar = b10;
        C(context, v10);
        v10.w();
        if (colorStateList != null) {
        }
        if (colorStateList2 != null) {
        }
        if (colorStateList3 != null) {
        }
        if (!z11) {
        }
        typeface = this.f1414l;
        if (typeface != null) {
        }
        if (str4 != null) {
        }
        if (str2 != null) {
        }
        this.f1411i.o(attributeSet, i10);
        if (x2.f1427b) {
        }
        u9 = l2.u(context, attributeSet, h.j.f9285g0);
        int n11222 = u9.n(h.j.f9325o0, -1);
        k kVar2222 = kVar;
        if (n11222 == -1) {
        }
        int n12222 = u9.n(h.j.f9350t0, -1);
        if (n12222 == -1) {
        }
        int n13222 = u9.n(h.j.f9330p0, -1);
        if (n13222 == -1) {
        }
        int n14222 = u9.n(h.j.f9315m0, -1);
        if (n14222 == -1) {
        }
        int n15222 = u9.n(h.j.f9335q0, -1);
        if (n15222 == -1) {
        }
        int n16222 = u9.n(h.j.f9320n0, -1);
        y(c10, c11, c12, c13, c14, n16222 == -1 ? kVar2222.c(context, n16222) : null);
        i13 = h.j.f9340r0;
        if (u9.s(i13)) {
        }
        i14 = h.j.f9345s0;
        if (u9.s(i14)) {
        }
        f10 = u9.f(h.j.f9360v0, i15);
        f11 = u9.f(h.j.f9365w0, i15);
        f12 = u9.f(h.j.f9370x0, i15);
        u9.w();
        if (f10 != i15) {
        }
        if (f11 != i15) {
        }
        if (f12 == i15) {
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1415m) {
            this.f1414l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (androidx.core.view.v0.U(textView)) {
                    textView.post(new b(textView, typeface, this.f1412j));
                } else {
                    textView.setTypeface(typeface, this.f1412j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(boolean z9, int i10, int i11, int i12, int i13) {
        if (x2.f1427b) {
            return;
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Context context, int i10) {
        String o10;
        ColorStateList c10;
        ColorStateList c11;
        ColorStateList c12;
        l2 t9 = l2.t(context, i10, h.j.E2);
        int i11 = h.j.P2;
        if (t9.s(i11)) {
            s(t9.a(i11, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23) {
            int i13 = h.j.I2;
            if (t9.s(i13) && (c12 = t9.c(i13)) != null) {
                this.f1403a.setTextColor(c12);
            }
            int i14 = h.j.K2;
            if (t9.s(i14) && (c11 = t9.c(i14)) != null) {
                this.f1403a.setLinkTextColor(c11);
            }
            int i15 = h.j.J2;
            if (t9.s(i15) && (c10 = t9.c(i15)) != null) {
                this.f1403a.setHintTextColor(c10);
            }
        }
        int i16 = h.j.F2;
        if (t9.s(i16) && t9.f(i16, -1) == 0) {
            this.f1403a.setTextSize(0, 0.0f);
        }
        C(context, t9);
        if (i12 >= 26) {
            int i17 = h.j.O2;
            if (t9.s(i17) && (o10 = t9.o(i17)) != null) {
                f.d(this.f1403a, o10);
            }
        }
        t9.w();
        Typeface typeface = this.f1414l;
        if (typeface != null) {
            this.f1403a.setTypeface(typeface, this.f1412j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        a1.b.f(editorInfo, textView.getText());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z9) {
        this.f1403a.setAllCaps(z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(int i10, int i11, int i12, int i13) {
        this.f1411i.p(i10, i11, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(int[] iArr, int i10) {
        this.f1411i.q(iArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i10) {
        this.f1411i.r(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(ColorStateList colorStateList) {
        if (this.f1410h == null) {
            this.f1410h = new j2();
        }
        j2 j2Var = this.f1410h;
        j2Var.f1193a = colorStateList;
        j2Var.f1196d = colorStateList != null;
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(PorterDuff.Mode mode) {
        if (this.f1410h == null) {
            this.f1410h = new j2();
        }
        j2 j2Var = this.f1410h;
        j2Var.f1194b = mode;
        j2Var.f1195c = mode != null;
        z();
    }
}
