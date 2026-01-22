package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.v0;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.e;
import com.google.android.material.internal.q;
import j.d;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import r4.h;
import x3.j;
/* loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b {
    private static final int A = j.Widget_Material3_SearchView;

    /* renamed from: e  reason: collision with root package name */
    final ClippableRoundedCornerLayout f7771e;

    /* renamed from: f  reason: collision with root package name */
    final View f7772f;

    /* renamed from: g  reason: collision with root package name */
    final View f7773g;

    /* renamed from: h  reason: collision with root package name */
    final FrameLayout f7774h;

    /* renamed from: i  reason: collision with root package name */
    final MaterialToolbar f7775i;

    /* renamed from: j  reason: collision with root package name */
    final TextView f7776j;

    /* renamed from: k  reason: collision with root package name */
    final EditText f7777k;

    /* renamed from: l  reason: collision with root package name */
    final TouchObserverFrameLayout f7778l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f7779m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f7780n;

    /* renamed from: o  reason: collision with root package name */
    private final j4.a f7781o;

    /* renamed from: p  reason: collision with root package name */
    private final Set<b> f7782p;

    /* renamed from: q  reason: collision with root package name */
    private SearchBar f7783q;

    /* renamed from: r  reason: collision with root package name */
    private int f7784r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f7785s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f7786t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f7787u;

    /* renamed from: v  reason: collision with root package name */
    private final int f7788v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f7789w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f7790x;

    /* renamed from: y  reason: collision with root package name */
    private c f7791y;

    /* renamed from: z  reason: collision with root package name */
    private Map<View, Integer> f7792z;

    /* loaded from: classes.dex */
    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: E */
        public boolean h(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.b() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends c1.a {
        public static final Parcelable.Creator<a> CREATOR = new C0096a();

        /* renamed from: g  reason: collision with root package name */
        String f7793g;

        /* renamed from: h  reason: collision with root package name */
        int f7794h;

        /* renamed from: com.google.android.material.search.SearchView$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0096a implements Parcelable.ClassLoaderCreator<a> {
            C0096a() {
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
            this.f7793g = parcel.readString();
            this.f7794h = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f7793g);
            parcel.writeInt(this.f7794h);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(SearchView searchView, c cVar, c cVar2);
    }

    /* loaded from: classes.dex */
    public enum c {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    private void c(c cVar, boolean z9) {
        boolean z10;
        if (this.f7791y.equals(cVar)) {
            return;
        }
        if (z9) {
            if (cVar == c.SHOWN) {
                z10 = true;
            } else {
                z10 = cVar == c.HIDDEN ? false : false;
            }
            setModalForAccessibility(z10);
        }
        c cVar2 = this.f7791y;
        this.f7791y = cVar;
        for (b bVar : new LinkedHashSet(this.f7782p)) {
            bVar.a(this, cVar2, cVar);
        }
        e(cVar);
    }

    @SuppressLint({"InlinedApi"})
    private void d(ViewGroup viewGroup, boolean z9) {
        int intValue;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f7771e.getId()) != null) {
                    d((ViewGroup) childAt, z9);
                } else {
                    Map<View, Integer> map = this.f7792z;
                    if (z9) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    } else {
                        intValue = (map != null && map.containsKey(childAt)) ? this.f7792z.get(childAt).intValue() : 4;
                    }
                    v0.B0(childAt, intValue);
                }
            }
        }
    }

    private void e(c cVar) {
        if (this.f7783q == null || !this.f7780n) {
            return;
        }
        if (cVar.equals(c.SHOWN)) {
            throw null;
        }
        if (cVar.equals(c.HIDDEN)) {
            throw null;
        }
    }

    private void f() {
        ImageButton c10 = q.c(this.f7775i);
        if (c10 == null) {
            return;
        }
        int i10 = this.f7771e.getVisibility() == 0 ? 1 : 0;
        Drawable q10 = androidx.core.graphics.drawable.a.q(c10.getDrawable());
        if (q10 instanceof d) {
            ((d) q10).b(i10);
        }
        if (q10 instanceof e) {
            ((e) q10).a(i10);
        }
    }

    private Window getActivityWindow() {
        Activity a10 = com.google.android.material.internal.b.a(getContext());
        if (a10 == null) {
            return null;
        }
        return a10.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f7783q;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(x3.d.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z9) {
        this.f7773g.setVisibility(z9 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        j4.a aVar = this.f7781o;
        if (aVar == null || this.f7772f == null) {
            return;
        }
        this.f7772f.setBackgroundColor(aVar.c(this.f7788v, f10));
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            a(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f7774h, false));
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        if (this.f7773g.getLayoutParams().height != i10) {
            this.f7773g.getLayoutParams().height = i10;
            this.f7773g.requestLayout();
        }
    }

    public void a(View view) {
        this.f7774h.addView(view);
        this.f7774h.setVisibility(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f7779m) {
            this.f7778l.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public boolean b() {
        return this.f7783q != null;
    }

    public void g() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f7784r = activityWindow.getAttributes().softInputMode;
        }
    }

    m4.c getBackHelper() {
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    public c getCurrentTransitionState() {
        return this.f7791y;
    }

    protected int getDefaultNavigationIconResource() {
        return x3.e.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f7777k;
    }

    public CharSequence getHint() {
        return this.f7777k.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f7776j;
    }

    public CharSequence getSearchPrefixText() {
        return this.f7776j.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f7784r;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f7777k.getText();
    }

    public Toolbar getToolbar() {
        return this.f7775i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        g();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.a());
        setText(aVar.f7793g);
        setVisible(aVar.f7794h == 0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        aVar.f7793g = text == null ? null : text.toString();
        aVar.f7794h = this.f7771e.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z9) {
        this.f7785s = z9;
    }

    public void setAutoShowKeyboard(boolean z9) {
        this.f7787u = z9;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(int i10) {
        this.f7777k.setHint(i10);
    }

    public void setHint(CharSequence charSequence) {
        this.f7777k.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z9) {
        this.f7786t = z9;
    }

    public void setModalForAccessibility(boolean z9) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z9) {
            this.f7792z = new HashMap(viewGroup.getChildCount());
        }
        d(viewGroup, z9);
        if (z9) {
            return;
        }
        this.f7792z = null;
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f7775i.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f7776j.setText(charSequence);
        this.f7776j.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z9) {
        this.f7790x = true;
        setStatusBarSpacerEnabledInternal(z9);
    }

    public void setText(int i10) {
        this.f7777k.setText(i10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f7777k.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z9) {
        this.f7775i.setTouchscreenBlocksFocus(z9);
    }

    void setTransitionState(c cVar) {
        c(cVar, true);
    }

    public void setUseWindowInsetsController(boolean z9) {
        this.f7789w = z9;
    }

    public void setVisible(boolean z9) {
        boolean z10 = this.f7771e.getVisibility() == 0;
        this.f7771e.setVisibility(z9 ? 0 : 8);
        f();
        c(z9 ? c.SHOWN : c.HIDDEN, z10 != z9);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f7783q = searchBar;
        throw null;
    }
}
