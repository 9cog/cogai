package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.view.v0;
import com.google.android.material.internal.s;
import o4.c;
import r4.g;
import r4.k;
import r4.n;
import x3.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f7285u;

    /* renamed from: v  reason: collision with root package name */
    private static final boolean f7286v;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialButton f7287a;

    /* renamed from: b  reason: collision with root package name */
    private k f7288b;

    /* renamed from: c  reason: collision with root package name */
    private int f7289c;

    /* renamed from: d  reason: collision with root package name */
    private int f7290d;

    /* renamed from: e  reason: collision with root package name */
    private int f7291e;

    /* renamed from: f  reason: collision with root package name */
    private int f7292f;

    /* renamed from: g  reason: collision with root package name */
    private int f7293g;

    /* renamed from: h  reason: collision with root package name */
    private int f7294h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuff.Mode f7295i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f7296j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f7297k;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f7298l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f7299m;

    /* renamed from: q  reason: collision with root package name */
    private boolean f7303q;

    /* renamed from: s  reason: collision with root package name */
    private LayerDrawable f7305s;

    /* renamed from: t  reason: collision with root package name */
    private int f7306t;

    /* renamed from: n  reason: collision with root package name */
    private boolean f7300n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f7301o = false;

    /* renamed from: p  reason: collision with root package name */
    private boolean f7302p = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7304r = true;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f7285u = true;
        f7286v = i10 <= 22;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(MaterialButton materialButton, k kVar) {
        this.f7287a = materialButton;
        this.f7288b = kVar;
    }

    private void G(int i10, int i11) {
        int I = v0.I(this.f7287a);
        int paddingTop = this.f7287a.getPaddingTop();
        int H = v0.H(this.f7287a);
        int paddingBottom = this.f7287a.getPaddingBottom();
        int i12 = this.f7291e;
        int i13 = this.f7292f;
        this.f7292f = i11;
        this.f7291e = i10;
        if (!this.f7301o) {
            H();
        }
        v0.G0(this.f7287a, I, (paddingTop + i10) - i12, H, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f7287a.setInternalBackground(a());
        g f10 = f();
        if (f10 != null) {
            f10.X(this.f7306t);
            f10.setState(this.f7287a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f7286v && !this.f7301o) {
            int I = v0.I(this.f7287a);
            int paddingTop = this.f7287a.getPaddingTop();
            int H = v0.H(this.f7287a);
            int paddingBottom = this.f7287a.getPaddingBottom();
            H();
            v0.G0(this.f7287a, I, paddingTop, H, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void K() {
        g f10 = f();
        g n10 = n();
        if (f10 != null) {
            f10.d0(this.f7294h, this.f7297k);
            if (n10 != null) {
                n10.c0(this.f7294h, this.f7300n ? g4.a.d(this.f7287a, b.colorSurface) : 0);
            }
        }
    }

    private InsetDrawable L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f7289c, this.f7291e, this.f7290d, this.f7292f);
    }

    private Drawable a() {
        g gVar = new g(this.f7288b);
        gVar.O(this.f7287a.getContext());
        androidx.core.graphics.drawable.a.o(gVar, this.f7296j);
        PorterDuff.Mode mode = this.f7295i;
        if (mode != null) {
            androidx.core.graphics.drawable.a.p(gVar, mode);
        }
        gVar.d0(this.f7294h, this.f7297k);
        g gVar2 = new g(this.f7288b);
        gVar2.setTint(0);
        gVar2.c0(this.f7294h, this.f7300n ? g4.a.d(this.f7287a, b.colorSurface) : 0);
        if (f7285u) {
            g gVar3 = new g(this.f7288b);
            this.f7299m = gVar3;
            androidx.core.graphics.drawable.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(p4.b.b(this.f7298l), L(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f7299m);
            this.f7305s = rippleDrawable;
            return rippleDrawable;
        }
        p4.a aVar = new p4.a(this.f7288b);
        this.f7299m = aVar;
        androidx.core.graphics.drawable.a.o(aVar, p4.b.b(this.f7298l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f7299m});
        this.f7305s = layerDrawable;
        return L(layerDrawable);
    }

    private g g(boolean z9) {
        LayerDrawable layerDrawable = this.f7305s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) (f7285u ? (LayerDrawable) ((InsetDrawable) this.f7305s.getDrawable(0)).getDrawable() : this.f7305s).getDrawable(!z9 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(boolean z9) {
        this.f7300n = z9;
        K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(ColorStateList colorStateList) {
        if (this.f7297k != colorStateList) {
            this.f7297k = colorStateList;
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(int i10) {
        if (this.f7294h != i10) {
            this.f7294h = i10;
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(ColorStateList colorStateList) {
        if (this.f7296j != colorStateList) {
            this.f7296j = colorStateList;
            if (f() != null) {
                androidx.core.graphics.drawable.a.o(f(), this.f7296j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(PorterDuff.Mode mode) {
        if (this.f7295i != mode) {
            this.f7295i = mode;
            if (f() == null || this.f7295i == null) {
                return;
            }
            androidx.core.graphics.drawable.a.p(f(), this.f7295i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(boolean z9) {
        this.f7304r = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(int i10, int i11) {
        Drawable drawable = this.f7299m;
        if (drawable != null) {
            drawable.setBounds(this.f7289c, this.f7291e, i11 - this.f7290d, i10 - this.f7292f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f7293g;
    }

    public int c() {
        return this.f7292f;
    }

    public int d() {
        return this.f7291e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f7305s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (n) (this.f7305s.getNumberOfLayers() > 2 ? this.f7305s.getDrawable(2) : this.f7305s.getDrawable(1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g f() {
        return g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList h() {
        return this.f7298l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k i() {
        return this.f7288b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList j() {
        return this.f7297k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f7294h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList l() {
        return this.f7296j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode m() {
        return this.f7295i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f7301o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f7303q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return this.f7304r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(TypedArray typedArray) {
        this.f7289c = typedArray.getDimensionPixelOffset(x3.k.f16175g2, 0);
        this.f7290d = typedArray.getDimensionPixelOffset(x3.k.f16183h2, 0);
        this.f7291e = typedArray.getDimensionPixelOffset(x3.k.f16191i2, 0);
        this.f7292f = typedArray.getDimensionPixelOffset(x3.k.f16199j2, 0);
        int i10 = x3.k.f16231n2;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.f7293g = dimensionPixelSize;
            z(this.f7288b.w(dimensionPixelSize));
            this.f7302p = true;
        }
        this.f7294h = typedArray.getDimensionPixelSize(x3.k.f16311x2, 0);
        this.f7295i = s.i(typedArray.getInt(x3.k.f16223m2, -1), PorterDuff.Mode.SRC_IN);
        this.f7296j = c.a(this.f7287a.getContext(), typedArray, x3.k.f16215l2);
        this.f7297k = c.a(this.f7287a.getContext(), typedArray, x3.k.f16303w2);
        this.f7298l = c.a(this.f7287a.getContext(), typedArray, x3.k.f16295v2);
        this.f7303q = typedArray.getBoolean(x3.k.f16207k2, false);
        this.f7306t = typedArray.getDimensionPixelSize(x3.k.f16239o2, 0);
        this.f7304r = typedArray.getBoolean(x3.k.f16319y2, true);
        int I = v0.I(this.f7287a);
        int paddingTop = this.f7287a.getPaddingTop();
        int H = v0.H(this.f7287a);
        int paddingBottom = this.f7287a.getPaddingBottom();
        if (typedArray.hasValue(x3.k.f16167f2)) {
            t();
        } else {
            H();
        }
        v0.G0(this.f7287a, I + this.f7289c, paddingTop + this.f7291e, H + this.f7290d, paddingBottom + this.f7292f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        this.f7301o = true;
        this.f7287a.setSupportBackgroundTintList(this.f7296j);
        this.f7287a.setSupportBackgroundTintMode(this.f7295i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(boolean z9) {
        this.f7303q = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(int i10) {
        if (this.f7302p && this.f7293g == i10) {
            return;
        }
        this.f7293g = i10;
        this.f7302p = true;
        z(this.f7288b.w(i10));
    }

    public void w(int i10) {
        G(this.f7291e, i10);
    }

    public void x(int i10) {
        G(i10, this.f7292f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(ColorStateList colorStateList) {
        if (this.f7298l != colorStateList) {
            this.f7298l = colorStateList;
            boolean z9 = f7285u;
            if (z9 && (this.f7287a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f7287a.getBackground()).setColor(p4.b.b(colorStateList));
            } else if (z9 || !(this.f7287a.getBackground() instanceof p4.a)) {
            } else {
                ((p4.a) this.f7287a.getBackground()).setTintList(p4.b.b(colorStateList));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(k kVar) {
        this.f7288b = kVar;
        I(kVar);
    }
}
