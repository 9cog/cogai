package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.q;
import r4.g;
import r4.h;
import x3.b;
import x3.d;
import x3.e;
import x3.j;
/* loaded from: classes.dex */
public class SearchBar extends Toolbar {

    /* renamed from: n0  reason: collision with root package name */
    private static final int f7756n0 = j.Widget_Material3_SearchBar;

    /* renamed from: b0  reason: collision with root package name */
    private final TextView f7757b0;

    /* renamed from: c0  reason: collision with root package name */
    private final boolean f7758c0;

    /* renamed from: d0  reason: collision with root package name */
    private final boolean f7759d0;

    /* renamed from: e0  reason: collision with root package name */
    private final Drawable f7760e0;

    /* renamed from: f0  reason: collision with root package name */
    private final boolean f7761f0;

    /* renamed from: g0  reason: collision with root package name */
    private final boolean f7762g0;

    /* renamed from: h0  reason: collision with root package name */
    private View f7763h0;

    /* renamed from: i0  reason: collision with root package name */
    private Integer f7764i0;

    /* renamed from: j0  reason: collision with root package name */
    private Drawable f7765j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f7766k0;

    /* renamed from: l0  reason: collision with root package name */
    private boolean f7767l0;

    /* renamed from: m0  reason: collision with root package name */
    private g f7768m0;

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: h  reason: collision with root package name */
        private boolean f7769h;

        public ScrollingViewBehavior() {
            this.f7769h = false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7769h = false;
        }

        private void U(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT == 21) {
                appBarLayout.setOutlineProvider(null);
            } else {
                appBarLayout.setTargetElevation(0.0f);
            }
        }

        @Override // com.google.android.material.appbar.b
        protected boolean P() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean h10 = super.h(coordinatorLayout, view, view2);
            if (!this.f7769h && (view2 instanceof AppBarLayout)) {
                this.f7769h = true;
                U((AppBarLayout) view2);
            }
            return h10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends c1.a {
        public static final Parcelable.Creator<a> CREATOR = new C0095a();

        /* renamed from: g  reason: collision with root package name */
        String f7770g;

        /* renamed from: com.google.android.material.search.SearchBar$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0095a implements Parcelable.ClassLoaderCreator<a> {
            C0095a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            this(parcel, null);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f7770g = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f7770g);
        }
    }

    private int S(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    private void T() {
        View view = this.f7763h0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f7763h0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        U(this.f7763h0, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    private void U(View view, int i10, int i11, int i12, int i13) {
        if (v0.D(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    private Drawable V(Drawable drawable) {
        int d10;
        if (!this.f7761f0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f7764i0;
        if (num != null) {
            d10 = num.intValue();
        } else {
            d10 = g4.a.d(this, drawable == this.f7760e0 ? b.colorOnSurfaceVariant : b.colorOnSurface);
        }
        Drawable r9 = androidx.core.graphics.drawable.a.r(drawable.mutate());
        androidx.core.graphics.drawable.a.n(r9, d10);
        return r9;
    }

    private void W(int i10, int i11) {
        View view = this.f7763h0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    private void X() {
        if (this.f7759d0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(d.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = S(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = S(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = S(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = S(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    private void Y() {
        if (getLayoutParams() instanceof AppBarLayout.d) {
            AppBarLayout.d dVar = (AppBarLayout.d) getLayoutParams();
            if (this.f7767l0) {
                if (dVar.c() == 0) {
                    dVar.g(53);
                }
            } else if (dVar.c() == 53) {
                dVar.g(0);
            }
        }
    }

    private void setNavigationIconDecorative(boolean z9) {
        ImageButton c10 = q.c(this);
        if (c10 == null) {
            return;
        }
        c10.setClickable(!z9);
        c10.setFocusable(!z9);
        Drawable background = c10.getBackground();
        if (background != null) {
            this.f7765j0 = background;
        }
        c10.setBackgroundDrawable(z9 ? null : this.f7765j0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f7758c0 && this.f7763h0 == null && !(view instanceof ActionMenuView)) {
            this.f7763h0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f7763h0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getCompatElevation() {
        g gVar = this.f7768m0;
        return gVar != null ? gVar.u() : v0.x(this);
    }

    public float getCornerSize() {
        return this.f7768m0.H();
    }

    protected int getDefaultMarginVerticalResource() {
        return d.m3_searchbar_margin_vertical;
    }

    protected int getDefaultNavigationIconResource() {
        return e.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f7757b0.getHint();
    }

    int getMenuResId() {
        return this.f7766k0;
    }

    public int getStrokeColor() {
        return this.f7768m0.D().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f7768m0.F();
    }

    public CharSequence getText() {
        return this.f7757b0.getText();
    }

    public TextView getTextView() {
        return this.f7757b0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.f(this, this.f7768m0);
        X();
        Y();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i10 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        if (i10 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (isEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        T();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        W(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setText(aVar.f7770g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        CharSequence text = getText();
        aVar.f7770g = text == null ? null : text.toString();
        return aVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f7763h0;
        if (view2 != null) {
            removeView(view2);
            this.f7763h0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z9) {
        this.f7767l0 = z9;
        Y();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = this.f7768m0;
        if (gVar != null) {
            gVar.X(f10);
        }
    }

    public void setHint(int i10) {
        this.f7757b0.setHint(i10);
    }

    public void setHint(CharSequence charSequence) {
        this.f7757b0.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(V(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f7762g0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z9) {
        throw null;
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f7768m0.e0(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            this.f7768m0.f0(f10);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(int i10) {
        this.f7757b0.setText(i10);
    }

    public void setText(CharSequence charSequence) {
        this.f7757b0.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void x(int i10) {
        Menu menu = getMenu();
        boolean z9 = menu instanceof androidx.appcompat.view.menu.g;
        if (z9) {
            ((androidx.appcompat.view.menu.g) menu).e0();
        }
        super.x(i10);
        this.f7766k0 = i10;
        if (z9) {
            ((androidx.appcompat.view.menu.g) menu).d0();
        }
    }
}
