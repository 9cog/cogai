package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.r1;
import androidx.core.view.v0;
/* loaded from: classes.dex */
public class w extends androidx.appcompat.widget.d {

    /* renamed from: i  reason: collision with root package name */
    private final r1 f8071i;

    /* renamed from: j  reason: collision with root package name */
    private final AccessibilityManager f8072j;

    /* renamed from: k  reason: collision with root package name */
    private final Rect f8073k;

    /* renamed from: l  reason: collision with root package name */
    private final int f8074l;

    /* renamed from: m  reason: collision with root package name */
    private final float f8075m;

    /* renamed from: n  reason: collision with root package name */
    private ColorStateList f8076n;

    /* renamed from: o  reason: collision with root package name */
    private int f8077o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f8078p;

    /* loaded from: classes.dex */
    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            w wVar = w.this;
            w.this.j(i10 < 0 ? wVar.f8071i.v() : wVar.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = w.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = w.this.f8071i.y();
                    i10 = w.this.f8071i.x();
                    j10 = w.this.f8071i.w();
                }
                onItemClickListener.onItemClick(w.this.f8071i.j(), view, i10, j10);
            }
            w.this.f8071i.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b<T> extends ArrayAdapter<String> {

        /* renamed from: e  reason: collision with root package name */
        private ColorStateList f8080e;

        /* renamed from: f  reason: collision with root package name */
        private ColorStateList f8081f;

        b(Context context, int i10, String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        private ColorStateList a() {
            if (c() && d()) {
                int[] iArr = {16843623, -16842919};
                int[] iArr2 = {16842913, -16842919};
                return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{g4.a.j(w.this.f8077o, w.this.f8078p.getColorForState(iArr2, 0)), g4.a.j(w.this.f8077o, w.this.f8078p.getColorForState(iArr, 0)), w.this.f8077o});
            }
            return null;
        }

        private Drawable b() {
            if (c()) {
                ColorDrawable colorDrawable = new ColorDrawable(w.this.f8077o);
                if (this.f8081f != null) {
                    androidx.core.graphics.drawable.a.o(colorDrawable, this.f8080e);
                    return new RippleDrawable(this.f8081f, colorDrawable, null);
                }
                return colorDrawable;
            }
            return null;
        }

        private boolean c() {
            return w.this.f8077o != 0;
        }

        private boolean d() {
            return w.this.f8078p != null;
        }

        private ColorStateList e() {
            if (d()) {
                int[] iArr = {16842919};
                return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{w.this.f8078p.getColorForState(iArr, 0), 0});
            }
            return null;
        }

        void f() {
            this.f8081f = e();
            this.f8080e = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                v0.v0(textView, w.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, x3.b.f16114a);
    }

    public w(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f8073k = new Rect();
        Context context2 = getContext();
        TypedArray i11 = com.google.android.material.internal.p.i(context2, attributeSet, x3.k.W1, i10, x3.j.f16123b, new int[0]);
        int i12 = x3.k.X1;
        if (i11.hasValue(i12) && i11.getInt(i12, 0) == 0) {
            setKeyListener(null);
        }
        this.f8074l = i11.getResourceId(x3.k.f16127a2, x3.h.mtrl_auto_complete_simple_item);
        this.f8075m = i11.getDimensionPixelOffset(x3.k.Y1, x3.d.mtrl_exposed_dropdown_menu_popup_elevation);
        int i13 = x3.k.Z1;
        if (i11.hasValue(i13)) {
            this.f8076n = ColorStateList.valueOf(i11.getColor(i13, 0));
        }
        this.f8077o = i11.getColor(x3.k.f16135b2, 0);
        this.f8078p = o4.c.a(context2, i11, x3.k.f16143c2);
        this.f8072j = (AccessibilityManager) context2.getSystemService("accessibility");
        r1 r1Var = new r1(context2);
        this.f8071i = r1Var;
        r1Var.J(true);
        r1Var.D(this);
        r1Var.I(2);
        r1Var.p(getAdapter());
        r1Var.L(new a());
        int i14 = x3.k.f16151d2;
        if (i11.hasValue(i14)) {
            setSimpleItems(i11.getResourceId(i14, 0));
        }
        i11.recycle();
    }

    private TextInputLayout f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean g() {
        AccessibilityManager accessibilityManager = this.f8072j;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout f10 = f();
        int i10 = 0;
        if (adapter == null || f10 == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int min = Math.min(adapter.getCount(), Math.max(0, this.f8071i.x()) + 15);
        View view = null;
        int i11 = 0;
        for (int max = Math.max(0, min - 15); max < min; max++) {
            int itemViewType = adapter.getItemViewType(max);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(max, view, f10);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        Drawable i12 = this.f8071i.i();
        if (i12 != null) {
            i12.getPadding(this.f8073k);
            Rect rect = this.f8073k;
            i11 += rect.left + rect.right;
        }
        return i11 + f10.getEndIconView().getMeasuredWidth();
    }

    private void i() {
        TextInputLayout f10 = f();
        if (f10 != null) {
            f10.r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T extends ListAdapter & Filterable> void j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (g()) {
            this.f8071i.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f8076n;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout f10 = f();
        return (f10 == null || !f10.R()) ? super.getHint() : f10.getHint();
    }

    public float getPopupElevation() {
        return this.f8075m;
    }

    public int getSimpleItemSelectedColor() {
        return this.f8077o;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f8078p;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout f10 = f();
        if (f10 != null && f10.R() && super.getHint() == null && com.google.android.material.internal.i.b()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8071i.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), h()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z9) {
        if (g()) {
            return;
        }
        super.onWindowFocusChanged(z9);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t9) {
        super.setAdapter(t9);
        this.f8071i.p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        r1 r1Var = this.f8071i;
        if (r1Var != null) {
            r1Var.b(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f8076n = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof r4.g) {
            ((r4.g) dropDownBackground).Y(this.f8076n);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f8071i.M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        i();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f8077o = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f8078p = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new b(getContext(), this.f8074l, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (g()) {
            this.f8071i.a();
        } else {
            super.showDropDown();
        }
    }
}
