package c4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.l2;
import androidx.vectordrawable.graphics.drawable.e;
import com.google.android.material.internal.p;
import com.google.android.material.internal.s;
import java.util.Iterator;
import java.util.LinkedHashSet;
import x3.f;
import x3.i;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class a extends g {
    private static final int C = j.Widget_MaterialComponents_CompoundButton_CheckBox;
    private static final int[] D = {x3.b.state_indeterminate};
    private static final int[] E;
    private static final int[][] F;
    @SuppressLint({"DiscouragedApi"})
    private static final int G;
    private final e A;
    private final androidx.vectordrawable.graphics.drawable.b B;

    /* renamed from: i  reason: collision with root package name */
    private final LinkedHashSet<c> f5825i;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashSet<b> f5826j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f5827k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5828l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f5829m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f5830n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f5831o;

    /* renamed from: p  reason: collision with root package name */
    private Drawable f5832p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f5833q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f5834r;

    /* renamed from: s  reason: collision with root package name */
    ColorStateList f5835s;

    /* renamed from: t  reason: collision with root package name */
    ColorStateList f5836t;

    /* renamed from: u  reason: collision with root package name */
    private PorterDuff.Mode f5837u;

    /* renamed from: v  reason: collision with root package name */
    private int f5838v;

    /* renamed from: w  reason: collision with root package name */
    private int[] f5839w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f5840x;

    /* renamed from: y  reason: collision with root package name */
    private CharSequence f5841y;

    /* renamed from: z  reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f5842z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0082a extends androidx.vectordrawable.graphics.drawable.b {
        C0082a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = a.this.f5835s;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            a aVar = a.this;
            ColorStateList colorStateList = aVar.f5835s;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.n(drawable, colorStateList.getColorForState(aVar.f5839w, a.this.f5835s.getDefaultColor()));
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(a aVar, int i10);
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(a aVar, boolean z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new C0083a();

        /* renamed from: e  reason: collision with root package name */
        int f5844e;

        /* renamed from: c4.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0083a implements Parcelable.Creator<d> {
            C0083a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        private d(Parcel parcel) {
            super(parcel);
            this.f5844e = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }

        /* synthetic */ d(Parcel parcel, C0082a c0082a) {
            this(parcel);
        }

        d(Parcelable parcelable) {
            super(parcelable);
        }

        private String a() {
            int i10 = this.f5844e;
            return i10 != 1 ? i10 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f5844e));
        }
    }

    static {
        int i10 = x3.b.state_error;
        E = new int[]{i10};
        F = new int[][]{new int[]{16842910, i10}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
        G = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.f16115c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r4), attributeSet, i10);
        int i11 = C;
        this.f5825i = new LinkedHashSet<>();
        this.f5826j = new LinkedHashSet<>();
        this.A = e.a(getContext(), x3.e.mtrl_checkbox_button_checked_unchecked);
        this.B = new C0082a();
        Context context2 = getContext();
        this.f5832p = androidx.core.widget.c.a(this);
        this.f5835s = getSuperButtonTintList();
        setSupportButtonTintList(null);
        l2 j10 = p.j(context2, attributeSet, k.f16128a3, i10, i11, new int[0]);
        this.f5833q = j10.g(k.f16152d3);
        if (this.f5832p != null && p.g(context2) && c(j10)) {
            super.setButtonDrawable((Drawable) null);
            this.f5832p = i.a.b(context2, x3.e.mtrl_checkbox_button);
            this.f5834r = true;
            if (this.f5833q == null) {
                this.f5833q = i.a.b(context2, x3.e.mtrl_checkbox_button_icon);
            }
        }
        this.f5836t = o4.c.b(context2, j10, k.f16160e3);
        this.f5837u = s.i(j10.k(k.f16168f3, -1), PorterDuff.Mode.SRC_IN);
        this.f5828l = j10.a(k.f16208k3, false);
        this.f5829m = j10.a(k.f16176g3, true);
        this.f5830n = j10.a(k.f16200j3, false);
        this.f5831o = j10.p(k.f16192i3);
        int i12 = k.f16184h3;
        if (j10.s(i12)) {
            setCheckedState(j10.k(i12, 0));
        }
        j10.w();
        e();
    }

    private boolean c(l2 l2Var) {
        return l2Var.n(k.f16136b3, 0) == G && l2Var.n(k.f16144c3, 0) == 0;
    }

    private void e() {
        this.f5832p = i4.c.c(this.f5832p, this.f5835s, androidx.core.widget.c.c(this));
        this.f5833q = i4.c.c(this.f5833q, this.f5836t, this.f5837u);
        g();
        h();
        super.setButtonDrawable(i4.c.a(this.f5832p, this.f5833q));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT < 30 || this.f5841y != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void g() {
        e eVar;
        if (this.f5834r) {
            e eVar2 = this.A;
            if (eVar2 != null) {
                eVar2.g(this.B);
                this.A.c(this.B);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f5832p;
                if (!(drawable instanceof AnimatedStateListDrawable) || (eVar = this.A) == null) {
                    return;
                }
                int i10 = f.f16121b;
                int i11 = f.T;
                ((AnimatedStateListDrawable) drawable).addTransition(i10, i11, eVar, false);
                ((AnimatedStateListDrawable) this.f5832p).addTransition(f.indeterminate, i11, this.A, false);
            }
        }
    }

    private String getButtonStateDescription() {
        Resources resources;
        int i10;
        int i11 = this.f5838v;
        if (i11 == 1) {
            resources = getResources();
            i10 = i.mtrl_checkbox_state_description_checked;
        } else if (i11 == 0) {
            resources = getResources();
            i10 = i.mtrl_checkbox_state_description_unchecked;
        } else {
            resources = getResources();
            i10 = i.mtrl_checkbox_state_description_indeterminate;
        }
        return resources.getString(i10);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f5827k == null) {
            int[][] iArr = F;
            int[] iArr2 = new int[iArr.length];
            int d10 = g4.a.d(this, x3.b.f16116e);
            int d11 = g4.a.d(this, x3.b.f16118g);
            int d12 = g4.a.d(this, x3.b.colorSurface);
            int d13 = g4.a.d(this, x3.b.colorOnSurface);
            iArr2[0] = g4.a.k(d12, d11, 1.0f);
            iArr2[1] = g4.a.k(d12, d10, 1.0f);
            iArr2[2] = g4.a.k(d12, d13, 0.54f);
            iArr2[3] = g4.a.k(d12, d13, 0.38f);
            iArr2[4] = g4.a.k(d12, d13, 0.38f);
            this.f5827k = new ColorStateList(iArr, iArr2);
        }
        return this.f5827k;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f5835s;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f5832p;
        if (drawable != null && (colorStateList2 = this.f5835s) != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f5833q;
        if (drawable2 == null || (colorStateList = this.f5836t) == null) {
            return;
        }
        androidx.core.graphics.drawable.a.o(drawable2, colorStateList);
    }

    private void i() {
    }

    public boolean d() {
        return this.f5830n;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f5832p;
    }

    public Drawable getButtonIconDrawable() {
        return this.f5833q;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f5836t;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f5837u;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f5835s;
    }

    public int getCheckedState() {
        return this.f5838v;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f5831o;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f5838v == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5828l && this.f5835s == null && this.f5836t == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, D);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, E);
        }
        this.f5839w = i4.c.e(onCreateDrawableState);
        i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable a10;
        if (!this.f5829m || !TextUtils.isEmpty(getText()) || (a10 = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - a10.getIntrinsicWidth()) / 2) * (s.g(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a10.getBounds();
            androidx.core.graphics.drawable.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f5831o));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f5844e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f5844e = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(i.a.b(getContext(), i10));
    }

    @Override // androidx.appcompat.widget.g, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f5832p = drawable;
        this.f5834r = false;
        e();
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f5833q = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(i.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f5836t == colorStateList) {
            return;
        }
        this.f5836t = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f5837u == mode) {
            return;
        }
        this.f5837u = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f5835s == colorStateList) {
            return;
        }
        this.f5835s = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z9) {
        this.f5829m = z9;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z9) {
        setCheckedState(z9 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        Object systemService;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f5838v != i10) {
            this.f5838v = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            f();
            if (this.f5840x) {
                return;
            }
            this.f5840x = true;
            LinkedHashSet<b> linkedHashSet = this.f5826j;
            if (linkedHashSet != null) {
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f5838v);
                }
            }
            if (this.f5838v != 2 && (onCheckedChangeListener = this.f5842z) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                systemService = getContext().getSystemService(AutofillManager.class);
                AutofillManager autofillManager = (AutofillManager) systemService;
                if (autofillManager != null) {
                    autofillManager.notifyValueChanged(this);
                }
            }
            this.f5840x = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f5831o = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z9) {
        if (this.f5830n == z9) {
            return;
        }
        this.f5830n = z9;
        refreshDrawableState();
        Iterator<c> it = this.f5825i.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f5830n);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f5842z = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f5841y = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f5828l = z9;
        androidx.core.widget.c.d(this, z9 ? getMaterialThemeColorsTintList() : null);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }
}
