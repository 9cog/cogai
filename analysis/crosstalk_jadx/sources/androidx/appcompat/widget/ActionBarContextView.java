package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: m  reason: collision with root package name */
    private CharSequence f874m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f875n;

    /* renamed from: o  reason: collision with root package name */
    private View f876o;

    /* renamed from: p  reason: collision with root package name */
    private View f877p;

    /* renamed from: q  reason: collision with root package name */
    private View f878q;

    /* renamed from: r  reason: collision with root package name */
    private LinearLayout f879r;

    /* renamed from: s  reason: collision with root package name */
    private TextView f880s;

    /* renamed from: t  reason: collision with root package name */
    private TextView f881t;

    /* renamed from: u  reason: collision with root package name */
    private int f882u;

    /* renamed from: v  reason: collision with root package name */
    private int f883v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f884w;

    /* renamed from: x  reason: collision with root package name */
    private int f885x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f886e;

        a(androidx.appcompat.view.b bVar) {
            this.f886e = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f886e.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.f9124j);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l2 v9 = l2.v(context, attributeSet, h.j.f9374y, i10, 0);
        androidx.core.view.v0.v0(this, v9.g(h.j.f9379z));
        this.f882u = v9.n(h.j.D, 0);
        this.f883v = v9.n(h.j.C, 0);
        this.f1036i = v9.m(h.j.B, 0);
        this.f885x = v9.n(h.j.A, h.g.f9220d);
        v9.w();
    }

    private void i() {
        if (this.f879r == null) {
            LayoutInflater.from(getContext()).inflate(h.g.f9217a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f879r = linearLayout;
            this.f880s = (TextView) linearLayout.findViewById(h.f.f9195e);
            this.f881t = (TextView) this.f879r.findViewById(h.f.f9194d);
            if (this.f882u != 0) {
                this.f880s.setTextAppearance(getContext(), this.f882u);
            }
            if (this.f883v != 0) {
                this.f881t.setTextAppearance(getContext(), this.f883v);
            }
        }
        this.f880s.setText(this.f874m);
        this.f881t.setText(this.f875n);
        boolean z9 = !TextUtils.isEmpty(this.f874m);
        boolean z10 = !TextUtils.isEmpty(this.f875n);
        int i10 = 0;
        this.f881t.setVisibility(z10 ? 0 : 8);
        LinearLayout linearLayout2 = this.f879r;
        if (!z9 && !z10) {
            i10 = 8;
        }
        linearLayout2.setVisibility(i10);
        if (this.f879r.getParent() == null) {
            addView(this.f879r);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ androidx.core.view.y2 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f876o == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f875n;
    }

    public CharSequence getTitle() {
        return this.f874m;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(androidx.appcompat.view.b bVar) {
        View view;
        c cVar;
        View view2 = this.f876o;
        if (view2 != null) {
            if (view2.getParent() == null) {
                view = this.f876o;
            }
            View findViewById = this.f876o.findViewById(h.f.f9199i);
            this.f877p = findViewById;
            findViewById.setOnClickListener(new a(bVar));
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.e();
            cVar = this.f1035h;
            if (cVar != null) {
                cVar.y();
            }
            c cVar2 = new c(getContext());
            this.f1035h = cVar2;
            cVar2.J(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            gVar.c(this.f1035h, this.f1033f);
            ActionMenuView actionMenuView = (ActionMenuView) this.f1035h.o(this);
            this.f1034g = actionMenuView;
            androidx.core.view.v0.v0(actionMenuView, null);
            addView(this.f1034g, layoutParams);
        }
        view = LayoutInflater.from(getContext()).inflate(this.f885x, (ViewGroup) this, false);
        this.f876o = view;
        addView(view);
        View findViewById2 = this.f876o.findViewById(h.f.f9199i);
        this.f877p = findViewById2;
        findViewById2.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) bVar.e();
        cVar = this.f1035h;
        if (cVar != null) {
        }
        c cVar22 = new c(getContext());
        this.f1035h = cVar22;
        cVar22.J(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        gVar2.c(this.f1035h, this.f1033f);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f1035h.o(this);
        this.f1034g = actionMenuView2;
        androidx.core.view.v0.v0(actionMenuView2, null);
        addView(this.f1034g, layoutParams2);
    }

    public boolean j() {
        return this.f884w;
    }

    public void k() {
        removeAllViews();
        this.f878q = null;
        this.f1034g = null;
        this.f1035h = null;
        View view = this.f877p;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f1035h;
        if (cVar != null) {
            return cVar.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f1035h;
        if (cVar != null) {
            cVar.B();
            this.f1035h.C();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        boolean b10 = x2.b(this);
        int paddingRight = b10 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f876o;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f876o.getLayoutParams();
            int i14 = b10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = b10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d10 = androidx.appcompat.widget.a.d(paddingRight, i14, b10);
            paddingRight = androidx.appcompat.widget.a.d(d10 + e(this.f876o, d10, paddingTop, paddingTop2, b10), i15, b10);
        }
        int i16 = paddingRight;
        LinearLayout linearLayout = this.f879r;
        if (linearLayout != null && this.f878q == null && linearLayout.getVisibility() != 8) {
            i16 += e(this.f879r, i16, paddingTop, paddingTop2, b10);
        }
        int i17 = i16;
        View view2 = this.f878q;
        if (view2 != null) {
            e(view2, i17, paddingTop, paddingTop2, b10);
        }
        int paddingLeft = b10 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1034g;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b10);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        } else if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        } else {
            int size = View.MeasureSpec.getSize(i10);
            int i12 = this.f1036i;
            if (i12 <= 0) {
                i12 = View.MeasureSpec.getSize(i11);
            }
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i13 = i12 - paddingTop;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
            View view = this.f876o;
            if (view != null) {
                int c10 = c(view, paddingLeft, makeMeasureSpec, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f876o.getLayoutParams();
                paddingLeft = c10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f1034g;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = c(this.f1034g, paddingLeft, makeMeasureSpec, 0);
            }
            LinearLayout linearLayout = this.f879r;
            if (linearLayout != null && this.f878q == null) {
                if (this.f884w) {
                    this.f879r.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f879r.getMeasuredWidth();
                    boolean z9 = measuredWidth <= paddingLeft;
                    if (z9) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f879r.setVisibility(z9 ? 0 : 8);
                } else {
                    paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                }
            }
            View view2 = this.f878q;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i14 = layoutParams.width;
                int i15 = i14 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i14 >= 0) {
                    paddingLeft = Math.min(i14, paddingLeft);
                }
                int i16 = layoutParams.height;
                int i17 = i16 == -2 ? Integer.MIN_VALUE : 1073741824;
                if (i16 >= 0) {
                    i13 = Math.min(i16, i13);
                }
                this.f878q.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i15), View.MeasureSpec.makeMeasureSpec(i13, i17));
            }
            if (this.f1036i > 0) {
                setMeasuredDimension(size, i12);
                return;
            }
            int childCount = getChildCount();
            int i18 = 0;
            for (int i19 = 0; i19 < childCount; i19++) {
                int measuredHeight = getChildAt(i19).getMeasuredHeight() + paddingTop;
                if (measuredHeight > i18) {
                    i18 = measuredHeight;
                }
            }
            setMeasuredDimension(size, i18);
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i10) {
        this.f1036i = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f878q;
        if (view2 != null) {
            removeView(view2);
        }
        this.f878q = view;
        if (view != null && (linearLayout = this.f879r) != null) {
            removeView(linearLayout);
            this.f879r = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f875n = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f874m = charSequence;
        i();
        androidx.core.view.v0.u0(this, charSequence);
    }

    public void setTitleOptional(boolean z9) {
        if (z9 != this.f884w) {
            requestLayout();
        }
        this.f884w = z9;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
