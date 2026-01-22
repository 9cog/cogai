package com.google.android.material.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.google.android.as.R;
import j$.util.Objects;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MaterialButton extends gz implements Checkable, koa {
    private static final int[] g = {16842911};
    private static final int[] h = {16842912};
    public final kjd b;
    public float c;
    public int d;
    public int e;
    int f;
    private final LinkedHashSet i;
    private PorterDuff.Mode j;
    private ColorStateList k;
    private Drawable l;
    private int m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private int t;

    public MaterialButton(Context context) {
        this(context, null);
    }

    private final int a() {
        int lineCount = getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f);
    }

    private final void h() {
        if (l()) {
            setCompoundDrawablesRelative(this.l, null, null, null);
        } else if (k()) {
            setCompoundDrawablesRelative(null, null, this.l, null);
        } else if (m()) {
            setCompoundDrawablesRelative(null, this.l, null, null);
        }
    }

    private final void i(boolean z) {
        Drawable drawable = this.l;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.l = mutate;
            mutate.setTintList(this.k);
            PorterDuff.Mode mode = this.j;
            if (mode != null) {
                this.l.setTintMode(mode);
            }
            int i = this.m;
            if (i == 0) {
                i = this.l.getIntrinsicWidth();
            }
            int i2 = this.m;
            if (i2 == 0) {
                i2 = this.l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.l;
            int i3 = this.n;
            int i4 = this.o;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.l.setVisible(true, z);
        }
        if (z) {
            h();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((l() && drawable3 != this.l) || ((k() && drawable5 != this.l) || (m() && drawable4 != this.l))) {
            h();
        }
    }

    private final void j(int i, int i2) {
        Layout.Alignment alignment;
        boolean z;
        int min;
        if (this.l != null && getLayout() != null) {
            boolean z2 = true;
            if (!l() && !k()) {
                if (m()) {
                    this.n = 0;
                    if (this.s == 16) {
                        this.o = 0;
                        i(false);
                        return;
                    }
                    int i3 = this.m;
                    if (i3 == 0) {
                        i3 = this.l.getIntrinsicHeight();
                    }
                    if (getLineCount() > 1) {
                        min = getLayout().getHeight();
                    } else {
                        TextPaint paint = getPaint();
                        String charSequence = getText().toString();
                        if (getTransformationMethod() != null) {
                            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
                        }
                        Rect rect = new Rect();
                        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
                        min = Math.min(rect.height(), getLayout().getHeight());
                    }
                    int max = Math.max(0, (((((i2 - min) - getPaddingTop()) - i3) - this.p) - getPaddingBottom()) / 2);
                    if (this.o != max) {
                        this.o = max;
                        i(false);
                        return;
                    }
                    return;
                }
                return;
            }
            this.o = 0;
            int textAlignment = getTextAlignment();
            if (textAlignment != 1) {
                if (textAlignment != 6 && textAlignment != 3) {
                    if (textAlignment != 4) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    }
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                int gravity = getGravity() & 8388615;
                if (gravity != 1) {
                    if (gravity != 5 && gravity != 8388613) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    }
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            int i4 = this.s;
            if (i4 != 1 && i4 != 3 && ((i4 != 2 || alignment != Layout.Alignment.ALIGN_NORMAL) && (this.s != 4 || alignment != Layout.Alignment.ALIGN_OPPOSITE))) {
                int i5 = this.m;
                if (i5 == 0) {
                    i5 = this.l.getIntrinsicWidth();
                }
                int a = ((((i - a()) - getPaddingEnd()) - i5) - this.p) - getPaddingStart();
                if (alignment == Layout.Alignment.ALIGN_CENTER) {
                    a /= 2;
                }
                if (getLayoutDirection() != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.s != 4) {
                    z2 = false;
                }
                if (z != z2) {
                    a = -a;
                }
                if (this.n != a) {
                    this.n = a;
                    i(false);
                    return;
                }
                return;
            }
            this.n = 0;
            i(false);
        }
    }

    private final boolean k() {
        int i = this.s;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    private final boolean l() {
        int i = this.s;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    private final boolean m() {
        int i = this.s;
        if (i != 16 && i != 32) {
            return false;
        }
        return true;
    }

    final String b() {
        Class cls;
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        if (true != f()) {
            cls = Button.class;
        } else {
            cls = CompoundButton.class;
        }
        return cls.getName();
    }

    @Override // defpackage.koa
    public final void c(knr knrVar) {
        if (g()) {
            this.b.c(knrVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public final void d(ColorStateList colorStateList) {
        if (g()) {
            kjd kjdVar = this.b;
            if (kjdVar.k != colorStateList) {
                kjdVar.k = colorStateList;
                if (kjdVar.a() != null) {
                    kjdVar.a().setTintList(kjdVar.k);
                    return;
                }
                return;
            }
            return;
        }
        gy gyVar = this.a;
        if (gyVar != null) {
            if (gyVar.a == null) {
                gyVar.a = new mb();
            }
            mb mbVar = gyVar.a;
            mbVar.a = colorStateList;
            mbVar.d = true;
            gyVar.a();
        }
    }

    public final void e(PorterDuff.Mode mode) {
        if (g()) {
            kjd kjdVar = this.b;
            if (kjdVar.j != mode) {
                kjdVar.j = mode;
                if (kjdVar.a() != null && kjdVar.j != null) {
                    kjdVar.a().setTintMode(kjdVar.j);
                    return;
                }
                return;
            }
            return;
        }
        gy gyVar = this.a;
        if (gyVar != null) {
            if (gyVar.a == null) {
                gyVar.a = new mb();
            }
            mb mbVar = gyVar.a;
            mbVar.b = mode;
            mbVar.c = true;
            gyVar.a();
        }
    }

    public final boolean f() {
        kjd kjdVar = this.b;
        if (kjdVar != null && kjdVar.q) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        kjd kjdVar = this.b;
        if (kjdVar != null && !kjdVar.o) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final ColorStateList getBackgroundTintList() {
        mb mbVar;
        if (g()) {
            return this.b.k;
        }
        gy gyVar = this.a;
        if (gyVar == null || (mbVar = gyVar.a) == null) {
            return null;
        }
        return mbVar.a;
    }

    @Override // android.view.View
    public final PorterDuff.Mode getBackgroundTintMode() {
        mb mbVar;
        if (g()) {
            return this.b.j;
        }
        gy gyVar = this.a;
        if (gyVar == null || (mbVar = gyVar.a) == null) {
            return null;
        }
        return mbVar.b;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.q;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            knj.g(this, this.b.a());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (f()) {
            mergeDrawableStates(onCreateDrawableState, g);
        }
        if (this.q) {
            mergeDrawableStates(onCreateDrawableState, h);
        }
        return onCreateDrawableState;
    }

    @Override // defpackage.gz, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(b());
        accessibilityEvent.setChecked(this.q);
    }

    @Override // defpackage.gz, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(b());
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setChecked(this.q);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        j(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.t != i6) {
            this.t = i6;
            this.c = -1.0f;
        }
        if (this.c == -1.0f) {
            this.c = i3 - i;
        }
        if (this.f == -1) {
            Drawable drawable = this.l;
            if (drawable == null) {
                i5 = 0;
            } else {
                int i7 = this.p;
                int i8 = this.m;
                if (i8 == 0) {
                    i8 = drawable.getIntrinsicWidth();
                }
                i5 = i7 + i8;
            }
            this.f = (getMeasuredWidth() - a()) - i5;
        }
        if (this.d == -1) {
            this.d = getPaddingStart();
        }
        if (this.e == -1) {
            this.e = getPaddingEnd();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof kjb)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kjb kjbVar = (kjb) parcelable;
        super.onRestoreInstanceState(kjbVar.d);
        setChecked(kjbVar.a);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        kjb kjbVar = new kjb(super.onSaveInstanceState());
        kjbVar.a = this.q;
        return kjbVar;
    }

    @Override // android.widget.TextView
    protected final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        j(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.b.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.l != null) {
            if (this.l.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        if (g()) {
            kjd kjdVar = this.b;
            if (kjdVar.a() != null) {
                kjdVar.a().setTint(i);
                return;
            }
            return;
        }
        super.setBackgroundColor(i);
    }

    @Override // defpackage.gz, android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (g()) {
            if (drawable != getBackground()) {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.b.b();
                super.setBackgroundDrawable(drawable);
                return;
            }
            getBackground().setState(drawable.getState());
            return;
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.gz, android.view.View
    public final void setBackgroundResource(int i) {
        Drawable drawable;
        if (i != 0) {
            drawable = a.T(getContext(), i);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundTintList(ColorStateList colorStateList) {
        d(colorStateList);
    }

    @Override // android.view.View
    public final void setBackgroundTintMode(PorterDuff.Mode mode) {
        e(mode);
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        if (f() && this.q != z) {
            this.q = z;
            refreshDrawableState();
            if (!(getParent() instanceof kje)) {
                if (!this.r) {
                    this.r = true;
                    Iterator it = this.i.iterator();
                    while (it.hasNext()) {
                        ((kiz) it.next()).a();
                    }
                    this.r = false;
                    return;
                }
                return;
            }
            kje kjeVar = (kje) getParent();
            throw null;
        }
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        if (g()) {
            this.b.a().l(f);
        }
    }

    @Override // android.view.View
    public final void setTextAlignment(int i) {
        super.setTextAlignment(i);
        j(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView
    public final void setWidth(int i) {
        this.c = -1.0f;
        super.setWidth(i);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.q);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        super(kpc.b(context, attributeSet, i, 2132019550, new int[]{R.attr.materialSizeOverlay}), attributeSet, i);
        Object knrVar;
        this.i = new LinkedHashSet();
        this.q = false;
        this.r = false;
        this.t = -1;
        this.c = -1.0f;
        this.d = -1;
        this.e = -1;
        this.f = -1;
        Context context2 = getContext();
        TypedArray b = kla.b(context2, attributeSet, kjf.a, i, 2132019550);
        this.p = b.getDimensionPixelSize(12, 0);
        this.j = a.f(b.getInt(15, -1), PorterDuff.Mode.SRC_IN);
        this.k = knj.l(getContext(), b, 14);
        this.l = knj.m(getContext(), b, 10);
        this.s = b.getInteger(11, 1);
        this.m = b.getDimensionPixelSize(13, 0);
        int resourceId = b.getResourceId(17, 0);
        nls nlsVar = null;
        if (resourceId != 0 && Objects.equals(context2.getResources().getResourceTypeName(resourceId), "xml")) {
            kob kobVar = new kob(context2, resourceId);
            if (kobVar.a != 0) {
                nlsVar = new nls(kobVar);
            }
        }
        if (nlsVar != null) {
            knrVar = nlsVar.d;
        } else {
            knrVar = new knr(knr.c(context2, attributeSet, i, 2132019550));
        }
        kjd kjdVar = new kjd(this, (knr) knrVar);
        this.b = kjdVar;
        kjdVar.d = b.getDimensionPixelOffset(1, 0);
        kjdVar.e = b.getDimensionPixelOffset(2, 0);
        kjdVar.f = b.getDimensionPixelOffset(3, 0);
        kjdVar.g = b.getDimensionPixelOffset(4, 0);
        if (b.hasValue(8)) {
            int dimensionPixelSize = b.getDimensionPixelSize(8, -1);
            kjdVar.h = dimensionPixelSize;
            kjdVar.c(kjdVar.b.e(dimensionPixelSize));
            kjdVar.p = true;
        }
        kjdVar.i = b.getDimensionPixelSize(20, 0);
        kjdVar.j = a.f(b.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        kjdVar.k = knj.l(kjdVar.a.getContext(), b, 6);
        kjdVar.l = knj.l(kjdVar.a.getContext(), b, 19);
        kjdVar.m = knj.l(kjdVar.a.getContext(), b, 16);
        kjdVar.q = b.getBoolean(5, false);
        kjdVar.t = b.getDimensionPixelSize(9, 0);
        kjdVar.r = b.getBoolean(21, true);
        int paddingStart = kjdVar.a.getPaddingStart();
        int paddingTop = kjdVar.a.getPaddingTop();
        int paddingEnd = kjdVar.a.getPaddingEnd();
        int paddingBottom = kjdVar.a.getPaddingBottom();
        if (b.hasValue(0)) {
            kjdVar.b();
        } else {
            MaterialButton materialButton = kjdVar.a;
            knm knmVar = new knm(kjdVar.b);
            nls nlsVar2 = kjdVar.u;
            if (nlsVar2 != null) {
                knmVar.u(nlsVar2);
            }
            zk zkVar = kjdVar.c;
            if (zkVar != null) {
                knmVar.k(zkVar);
            }
            knmVar.j(kjdVar.a.getContext());
            knmVar.setTintList(kjdVar.k);
            PorterDuff.Mode mode = kjdVar.j;
            if (mode != null) {
                knmVar.setTintMode(mode);
            }
            knmVar.o(kjdVar.i, kjdVar.l);
            knm knmVar2 = new knm(kjdVar.b);
            nls nlsVar3 = kjdVar.u;
            if (nlsVar3 != null) {
                knmVar2.u(nlsVar3);
            }
            zk zkVar2 = kjdVar.c;
            if (zkVar2 != null) {
                knmVar2.k(zkVar2);
            }
            knmVar2.setTint(0);
            knmVar2.q(kjdVar.i);
            knmVar2.p(ColorStateList.valueOf(0));
            kjdVar.n = new knm(kjdVar.b);
            nls nlsVar4 = kjdVar.u;
            if (nlsVar4 != null) {
                ((knm) kjdVar.n).u(nlsVar4);
            }
            zk zkVar3 = kjdVar.c;
            if (zkVar3 != null) {
                ((knm) kjdVar.n).k(zkVar3);
            }
            kjdVar.n.setTint(-1);
            kjdVar.s = new RippleDrawable(knc.a(kjdVar.m), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{knmVar2, knmVar}), kjdVar.d, kjdVar.f, kjdVar.e, kjdVar.g), kjdVar.n);
            super.setBackgroundDrawable(kjdVar.s);
            knm a = kjdVar.a();
            if (a != null) {
                a.l(kjdVar.t);
                a.setState(kjdVar.a.getDrawableState());
            }
        }
        kjdVar.a.setPaddingRelative(paddingStart + kjdVar.d, paddingTop + kjdVar.f, paddingEnd + kjdVar.e, paddingBottom + kjdVar.g);
        if (nlsVar != null) {
            zk zkVar4 = new zk();
            zkVar4.c(0.6f);
            zkVar4.e(800.0f);
            kjdVar.c = zkVar4;
            if (kjdVar.u != null) {
                kjdVar.d();
            }
            kjdVar.u = nlsVar;
            kjdVar.d();
        }
        b.recycle();
        setCompoundDrawablePadding(this.p);
        i(this.l != null);
    }
}
