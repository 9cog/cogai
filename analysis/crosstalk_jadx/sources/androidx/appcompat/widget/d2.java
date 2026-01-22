package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.widget.q1;
/* loaded from: classes.dex */
public class d2 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: n  reason: collision with root package name */
    private static final Interpolator f1097n = new DecelerateInterpolator();

    /* renamed from: e  reason: collision with root package name */
    Runnable f1098e;

    /* renamed from: f  reason: collision with root package name */
    private c f1099f;

    /* renamed from: g  reason: collision with root package name */
    q1 f1100g;

    /* renamed from: h  reason: collision with root package name */
    private Spinner f1101h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1102i;

    /* renamed from: j  reason: collision with root package name */
    int f1103j;

    /* renamed from: k  reason: collision with root package name */
    int f1104k;

    /* renamed from: l  reason: collision with root package name */
    private int f1105l;

    /* renamed from: m  reason: collision with root package name */
    private int f1106m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f1107e;

        a(View view) {
            this.f1107e = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            d2.this.smoothScrollTo(this.f1107e.getLeft() - ((d2.this.getWidth() - this.f1107e.getWidth()) / 2), 0);
            d2.this.f1098e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends BaseAdapter {
        b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return d2.this.f1100g.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) d2.this.f1100g.getChildAt(i10)).b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return d2.this.c((a.c) getItem(i10), true);
            }
            ((d) view).a((a.c) getItem(i10));
            return view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).b().e();
            int childCount = d2.this.f1100g.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = d2.this.f1100g.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends LinearLayout {

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1111e;

        /* renamed from: f  reason: collision with root package name */
        private a.c f1112f;

        /* renamed from: g  reason: collision with root package name */
        private TextView f1113g;

        /* renamed from: h  reason: collision with root package name */
        private ImageView f1114h;

        /* renamed from: i  reason: collision with root package name */
        private View f1115i;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public d(Context context, a.c cVar, boolean z9) {
            super(context, null, r5);
            int i10 = h.a.f9118d;
            int[] iArr = {16842964};
            this.f1111e = iArr;
            this.f1112f = cVar;
            l2 v9 = l2.v(context, null, iArr, i10, 0);
            if (v9.s(0)) {
                setBackgroundDrawable(v9.g(0));
            }
            v9.w();
            if (z9) {
                setGravity(8388627);
            }
            c();
        }

        public void a(a.c cVar) {
            this.f1112f = cVar;
            c();
        }

        public a.c b() {
            return this.f1112f;
        }

        public void c() {
            a.c cVar = this.f1112f;
            View b10 = cVar.b();
            if (b10 != null) {
                ViewParent parent = b10.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b10);
                    }
                    addView(b10);
                }
                this.f1115i = b10;
                TextView textView = this.f1113g;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1114h;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1114h.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1115i;
            if (view != null) {
                removeView(view);
                this.f1115i = null;
            }
            Drawable c10 = cVar.c();
            CharSequence d10 = cVar.d();
            if (c10 != null) {
                if (this.f1114h == null) {
                    r rVar = new r(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    rVar.setLayoutParams(layoutParams);
                    addView(rVar, 0);
                    this.f1114h = rVar;
                }
                this.f1114h.setImageDrawable(c10);
                this.f1114h.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1114h;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1114h.setImageDrawable(null);
                }
            }
            boolean z9 = !TextUtils.isEmpty(d10);
            if (z9) {
                if (this.f1113g == null) {
                    d1 d1Var = new d1(getContext(), null, h.a.f9119e);
                    d1Var.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    d1Var.setLayoutParams(layoutParams2);
                    addView(d1Var);
                    this.f1113g = d1Var;
                }
                this.f1113g.setText(d10);
                this.f1113g.setVisibility(0);
            } else {
                TextView textView2 = this.f1113g;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1113g.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.f1114h;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.a());
            }
            r2.a(this, z9 ? null : cVar.a());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (d2.this.f1103j > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = d2.this.f1103j;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z9) {
            boolean z10 = isSelected() != z9;
            super.setSelected(z9);
            if (z10 && z9) {
                sendAccessibilityEvent(4);
            }
        }
    }

    private Spinner b() {
        t0 t0Var = new t0(getContext(), null, h.a.f9122h);
        t0Var.setLayoutParams(new q1.a(-2, -1));
        t0Var.setOnItemSelectedListener(this);
        return t0Var;
    }

    private boolean d() {
        Spinner spinner = this.f1101h;
        return spinner != null && spinner.getParent() == this;
    }

    private void e() {
        if (d()) {
            return;
        }
        if (this.f1101h == null) {
            this.f1101h = b();
        }
        removeView(this.f1100g);
        addView(this.f1101h, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1101h.getAdapter() == null) {
            this.f1101h.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1098e;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1098e = null;
        }
        this.f1101h.setSelection(this.f1106m);
    }

    private boolean f() {
        if (d()) {
            removeView(this.f1101h);
            addView(this.f1100g, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f1101h.getSelectedItemPosition());
            return false;
        }
        return false;
    }

    public void a(int i10) {
        View childAt = this.f1100g.getChildAt(i10);
        Runnable runnable = this.f1098e;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1098e = aVar;
        post(aVar);
    }

    d c(a.c cVar, boolean z9) {
        d dVar = new d(getContext(), cVar, z9);
        if (z9) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1105l));
        } else {
            dVar.setFocusable(true);
            if (this.f1099f == null) {
                this.f1099f = new c();
            }
            dVar.setOnClickListener(this.f1099f);
        }
        return dVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1098e;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(getContext());
        setContentHeight(b10.f());
        this.f1104k = b10.e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1098e;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).b().e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int mode = View.MeasureSpec.getMode(i10);
        boolean z9 = true;
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f1100g.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            i12 = -1;
        } else {
            if (childCount > 2) {
                this.f1103j = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f1103j = View.MeasureSpec.getSize(i10) / 2;
            }
            i12 = Math.min(this.f1103j, this.f1104k);
        }
        this.f1103j = i12;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1105l, 1073741824);
        if ((z10 || !this.f1102i) ? false : false) {
            this.f1100g.measure(0, makeMeasureSpec);
            if (this.f1100g.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                e();
                int measuredWidth = getMeasuredWidth();
                super.onMeasure(i10, makeMeasureSpec);
                int measuredWidth2 = getMeasuredWidth();
                if (z10 || measuredWidth == measuredWidth2) {
                }
                setTabSelected(this.f1106m);
                return;
            }
        }
        f();
        int measuredWidth3 = getMeasuredWidth();
        super.onMeasure(i10, makeMeasureSpec);
        int measuredWidth22 = getMeasuredWidth();
        if (z10) {
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z9) {
        this.f1102i = z9;
    }

    public void setContentHeight(int i10) {
        this.f1105l = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f1106m = i10;
        int childCount = this.f1100g.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f1100g.getChildAt(i11);
            boolean z9 = i11 == i10;
            childAt.setSelected(z9);
            if (z9) {
                a(i10);
            }
            i11++;
        }
        Spinner spinner = this.f1101h;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }
}
