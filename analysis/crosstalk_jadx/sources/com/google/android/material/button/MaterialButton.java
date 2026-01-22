package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import androidx.core.view.v0;
import androidx.core.widget.w;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import java.util.Iterator;
import java.util.LinkedHashSet;
import r4.h;
import r4.n;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, n {

    /* renamed from: v  reason: collision with root package name */
    private static final int[] f7248v = {16842911};

    /* renamed from: w  reason: collision with root package name */
    private static final int[] f7249w = {16842912};

    /* renamed from: x  reason: collision with root package name */
    private static final int f7250x = j.Widget_MaterialComponents_Button;

    /* renamed from: h  reason: collision with root package name */
    private final com.google.android.material.button.a f7251h;

    /* renamed from: i  reason: collision with root package name */
    private final LinkedHashSet<a> f7252i;

    /* renamed from: j  reason: collision with root package name */
    private b f7253j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f7254k;

    /* renamed from: l  reason: collision with root package name */
    private ColorStateList f7255l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f7256m;

    /* renamed from: n  reason: collision with root package name */
    private String f7257n;

    /* renamed from: o  reason: collision with root package name */
    private int f7258o;

    /* renamed from: p  reason: collision with root package name */
    private int f7259p;

    /* renamed from: q  reason: collision with root package name */
    private int f7260q;

    /* renamed from: r  reason: collision with root package name */
    private int f7261r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f7262s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f7263t;

    /* renamed from: u  reason: collision with root package name */
    private int f7264u;

    /* loaded from: classes.dex */
    public interface a {
        void a(MaterialButton materialButton, boolean z9);
    }

    /* loaded from: classes.dex */
    interface b {
        void a(MaterialButton materialButton, boolean z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends c1.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        boolean f7265g;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<c> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(Parcel parcel) {
            this.f7265g = parcel.readInt() == 1;
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f7265g ? 1 : 0);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r6), attributeSet, i10);
        int i11 = f7250x;
        this.f7252i = new LinkedHashSet<>();
        this.f7262s = false;
        this.f7263t = false;
        Context context2 = getContext();
        TypedArray i12 = p.i(context2, attributeSet, k.f16159e2, i10, i11, new int[0]);
        this.f7261r = i12.getDimensionPixelSize(k.f16263r2, 0);
        this.f7254k = s.i(i12.getInt(k.f16287u2, -1), PorterDuff.Mode.SRC_IN);
        this.f7255l = o4.c.a(getContext(), i12, k.f16279t2);
        this.f7256m = o4.c.d(getContext(), i12, k.f16247p2);
        this.f7264u = i12.getInteger(k.f16255q2, 1);
        this.f7258o = i12.getDimensionPixelSize(k.f16271s2, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, r4.k.e(context2, attributeSet, i10, i11).m());
        this.f7251h = aVar;
        aVar.r(i12);
        i12.recycle();
        setCompoundDrawablePadding(this.f7261r);
        h(this.f7256m != null);
    }

    private boolean b() {
        int i10 = this.f7264u;
        return i10 == 3 || i10 == 4;
    }

    private boolean c() {
        int i10 = this.f7264u;
        return i10 == 1 || i10 == 2;
    }

    private boolean d() {
        int i10 = this.f7264u;
        return i10 == 16 || i10 == 32;
    }

    private boolean e() {
        return v0.D(this) == 1;
    }

    private boolean f() {
        com.google.android.material.button.a aVar = this.f7251h;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private void g() {
        if (c()) {
            w.i(this, this.f7256m, null, null, null);
        } else if (b()) {
            w.i(this, null, null, this.f7256m, null);
        } else if (d()) {
            w.i(this, null, this.f7256m, null, null);
        }
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            f10 = Math.max(f10, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(f10);
    }

    private void h(boolean z9) {
        Drawable drawable = this.f7256m;
        boolean z10 = true;
        if (drawable != null) {
            Drawable mutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
            this.f7256m = mutate;
            androidx.core.graphics.drawable.a.o(mutate, this.f7255l);
            PorterDuff.Mode mode = this.f7254k;
            if (mode != null) {
                androidx.core.graphics.drawable.a.p(this.f7256m, mode);
            }
            int i10 = this.f7258o;
            if (i10 == 0) {
                i10 = this.f7256m.getIntrinsicWidth();
            }
            int i11 = this.f7258o;
            if (i11 == 0) {
                i11 = this.f7256m.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f7256m;
            int i12 = this.f7259p;
            int i13 = this.f7260q;
            drawable2.setBounds(i12, i13, i10 + i12, i11 + i13);
            this.f7256m.setVisible(true, z9);
        }
        if (z9) {
            g();
            return;
        }
        Drawable[] a10 = w.a(this);
        Drawable drawable3 = a10[0];
        Drawable drawable4 = a10[1];
        Drawable drawable5 = a10[2];
        if ((!c() || drawable3 == this.f7256m) && ((!b() || drawable5 == this.f7256m) && (!d() || drawable4 == this.f7256m))) {
            z10 = false;
        }
        if (z10) {
            g();
        }
    }

    private void i(int i10, int i11) {
        if (this.f7256m == null || getLayout() == null) {
            return;
        }
        if (!c() && !b()) {
            if (d()) {
                this.f7259p = 0;
                if (this.f7264u == 16) {
                    this.f7260q = 0;
                    h(false);
                    return;
                }
                int i12 = this.f7258o;
                if (i12 == 0) {
                    i12 = this.f7256m.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - i12) - this.f7261r) - getPaddingBottom()) / 2);
                if (this.f7260q != max) {
                    this.f7260q = max;
                    h(false);
                }
                return;
            }
            return;
        }
        this.f7260q = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f7264u;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f7259p = 0;
            h(false);
            return;
        }
        int i14 = this.f7258o;
        if (i14 == 0) {
            i14 = this.f7256m.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - v0.H(this)) - i14) - this.f7261r) - v0.I(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (e() != (this.f7264u == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f7259p != textLayoutWidth) {
            this.f7259p = textLayoutWidth;
            h(false);
        }
    }

    public boolean a() {
        com.google.android.material.button.a aVar = this.f7251h;
        return aVar != null && aVar.p();
    }

    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f7257n)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f7257n;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (f()) {
            return this.f7251h.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f7256m;
    }

    public int getIconGravity() {
        return this.f7264u;
    }

    public int getIconPadding() {
        return this.f7261r;
    }

    public int getIconSize() {
        return this.f7258o;
    }

    public ColorStateList getIconTint() {
        return this.f7255l;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f7254k;
    }

    public int getInsetBottom() {
        return this.f7251h.c();
    }

    public int getInsetTop() {
        return this.f7251h.d();
    }

    public ColorStateList getRippleColor() {
        if (f()) {
            return this.f7251h.h();
        }
        return null;
    }

    public r4.k getShapeAppearanceModel() {
        if (f()) {
            return this.f7251h.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (f()) {
            return this.f7251h.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (f()) {
            return this.f7251h.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f
    public ColorStateList getSupportBackgroundTintList() {
        return f() ? this.f7251h.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return f() ? this.f7251h.m() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f7262s;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (f()) {
            h.f(this, this.f7251h.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (a()) {
            View.mergeDrawableStates(onCreateDrawableState, f7248v);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7249w);
        }
        return onCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        com.google.android.material.button.a aVar;
        super.onLayout(z9, i10, i11, i12, i13);
        if (Build.VERSION.SDK_INT == 21 && (aVar = this.f7251h) != null) {
            aVar.J(i13 - i11, i12 - i10);
        }
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.a());
        setChecked(cVar.f7265g);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f7265g = this.f7262s;
        return cVar;
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f7251h.q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f7256m != null) {
            if (this.f7256m.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setA11yClassName(String str) {
        this.f7257n = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (f()) {
            this.f7251h.s(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (f()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f7251h.t();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z9) {
        if (f()) {
            this.f7251h.u(z9);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z9) {
        if (a() && isEnabled() && this.f7262s != z9) {
            this.f7262s = z9;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m(this, this.f7262s);
            }
            if (this.f7263t) {
                return;
            }
            this.f7263t = true;
            Iterator<a> it = this.f7252i.iterator();
            while (it.hasNext()) {
                it.next().a(this, this.f7262s);
            }
            this.f7263t = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (f()) {
            this.f7251h.v(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (f()) {
            this.f7251h.f().X(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f7256m != drawable) {
            this.f7256m = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.f7264u != i10) {
            this.f7264u = i10;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.f7261r != i10) {
            this.f7261r = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? i.a.b(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f7258o != i10) {
            this.f7258o = i10;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f7255l != colorStateList) {
            this.f7255l = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f7254k != mode) {
            this.f7254k = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(i.a.a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.f7251h.w(i10);
    }

    public void setInsetTop(int i10) {
        this.f7251h.x(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnPressedChangeListenerInternal(b bVar) {
        this.f7253j = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z9) {
        b bVar = this.f7253j;
        if (bVar != null) {
            bVar.a(this, z9);
        }
        super.setPressed(z9);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (f()) {
            this.f7251h.y(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (f()) {
            setRippleColor(i.a.a(getContext(), i10));
        }
    }

    @Override // r4.n
    public void setShapeAppearanceModel(r4.k kVar) {
        if (!f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f7251h.z(kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShouldDrawSurfaceColorStroke(boolean z9) {
        if (f()) {
            this.f7251h.A(z9);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (f()) {
            this.f7251h.B(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (f()) {
            setStrokeColor(i.a.a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (f()) {
            this.f7251h.C(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (f()) {
            this.f7251h.D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (f()) {
            this.f7251h.E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z9) {
        this.f7251h.F(z9);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f7262s);
    }
}
