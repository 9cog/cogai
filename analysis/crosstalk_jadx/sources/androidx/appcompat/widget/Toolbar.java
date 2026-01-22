package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionMenuView;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.m {
    private int A;
    private CharSequence B;
    private CharSequence C;
    private ColorStateList D;
    private ColorStateList E;
    private boolean F;
    private boolean G;
    private final ArrayList<View> H;
    private final ArrayList<View> I;
    private final int[] J;
    final androidx.core.view.p K;
    private ArrayList<MenuItem> L;
    h M;
    private final ActionMenuView.e N;
    private p2 O;
    private androidx.appcompat.widget.c P;
    private f Q;
    private m.a R;
    g.a S;
    private boolean T;
    private OnBackInvokedCallback U;
    private OnBackInvokedDispatcher V;
    private boolean W;

    /* renamed from: a0  reason: collision with root package name */
    private final Runnable f994a0;

    /* renamed from: e  reason: collision with root package name */
    ActionMenuView f995e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f996f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f997g;

    /* renamed from: h  reason: collision with root package name */
    private ImageButton f998h;

    /* renamed from: i  reason: collision with root package name */
    private ImageView f999i;

    /* renamed from: j  reason: collision with root package name */
    private Drawable f1000j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1001k;

    /* renamed from: l  reason: collision with root package name */
    ImageButton f1002l;

    /* renamed from: m  reason: collision with root package name */
    View f1003m;

    /* renamed from: n  reason: collision with root package name */
    private Context f1004n;

    /* renamed from: o  reason: collision with root package name */
    private int f1005o;

    /* renamed from: p  reason: collision with root package name */
    private int f1006p;

    /* renamed from: q  reason: collision with root package name */
    private int f1007q;

    /* renamed from: r  reason: collision with root package name */
    int f1008r;

    /* renamed from: s  reason: collision with root package name */
    private int f1009s;

    /* renamed from: t  reason: collision with root package name */
    private int f1010t;

    /* renamed from: u  reason: collision with root package name */
    private int f1011u;

    /* renamed from: v  reason: collision with root package name */
    private int f1012v;

    /* renamed from: w  reason: collision with root package name */
    private int f1013w;

    /* renamed from: x  reason: collision with root package name */
    private c2 f1014x;

    /* renamed from: y  reason: collision with root package name */
    private int f1015y;

    /* renamed from: z  reason: collision with root package name */
    private int f1016z;

    /* loaded from: classes.dex */
    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.K.j(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.M;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements g.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            g.a aVar = Toolbar.this.S;
            return aVar != null && aVar.a(gVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f995e.H()) {
                Toolbar.this.K.k(gVar);
            }
            g.a aVar = Toolbar.this.S;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.o2
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements androidx.appcompat.view.menu.m {

        /* renamed from: e  reason: collision with root package name */
        androidx.appcompat.view.menu.g f1021e;

        /* renamed from: f  reason: collision with root package name */
        androidx.appcompat.view.menu.i f1022f;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
        }

        @Override // androidx.appcompat.view.menu.m
        public void d(boolean z9) {
            if (this.f1022f != null) {
                androidx.appcompat.view.menu.g gVar = this.f1021e;
                boolean z10 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            break;
                        } else if (this.f1021e.getItem(i10) == this.f1022f) {
                            z10 = true;
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                if (z10) {
                    return;
                }
                f(this.f1021e, this.f1022f);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean e() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean f(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            View view = Toolbar.this.f1003m;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1003m);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1002l);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1003m = null;
            toolbar3.a();
            this.f1022f = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean g(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1002l.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1002l);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1002l);
            }
            Toolbar.this.f1003m = iVar.getActionView();
            this.f1022f = iVar;
            ViewParent parent2 = Toolbar.this.f1003m.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1003m);
                }
                g generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f396a = 8388611 | (toolbar4.f1008r & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
                generateDefaultLayoutParams.f1024b = 2;
                toolbar4.f1003m.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1003m);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            iVar.r(true);
            View view = Toolbar.this.f1003m;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).onActionViewExpanded();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void i(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f1021e;
            if (gVar2 != null && (iVar = this.f1022f) != null) {
                gVar2.f(iVar);
            }
            this.f1021e = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean k(androidx.appcompat.view.menu.r rVar) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends a.C0008a {

        /* renamed from: b  reason: collision with root package name */
        int f1024b;

        public g(int i10, int i11) {
            super(i10, i11);
            this.f1024b = 0;
            this.f396a = 8388627;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1024b = 0;
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1024b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1024b = 0;
            a(marginLayoutParams);
        }

        public g(a.C0008a c0008a) {
            super(c0008a);
            this.f1024b = 0;
        }

        public g(g gVar) {
            super((a.C0008a) gVar);
            this.f1024b = 0;
            this.f1024b = gVar.f1024b;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* loaded from: classes.dex */
    public static class i extends c1.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        int f1025g;

        /* renamed from: h  reason: collision with root package name */
        boolean f1026h;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1025g = parcel.readInt();
            this.f1026h = parcel.readInt() != 0;
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1025g);
            parcel.writeInt(this.f1026h ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.N);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.A = 8388627;
        this.H = new ArrayList<>();
        this.I = new ArrayList<>();
        this.J = new int[2];
        this.K = new androidx.core.view.p(new Runnable() { // from class: androidx.appcompat.widget.m2
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.y();
            }
        });
        this.L = new ArrayList<>();
        this.N = new a();
        this.f994a0 = new b();
        Context context2 = getContext();
        int[] iArr = h.j.R2;
        l2 v9 = l2.v(context2, attributeSet, iArr, i10, 0);
        androidx.core.view.v0.p0(this, context, iArr, attributeSet, v9.r(), i10, 0);
        this.f1006p = v9.n(h.j.f9353t3, 0);
        this.f1007q = v9.n(h.j.f9308k3, 0);
        this.A = v9.l(h.j.S2, this.A);
        this.f1008r = v9.l(h.j.T2, 48);
        int e10 = v9.e(h.j.f9323n3, 0);
        int i11 = h.j.f9348s3;
        e10 = v9.s(i11) ? v9.e(i11, e10) : e10;
        this.f1013w = e10;
        this.f1012v = e10;
        this.f1011u = e10;
        this.f1010t = e10;
        int e11 = v9.e(h.j.f9338q3, -1);
        if (e11 >= 0) {
            this.f1010t = e11;
        }
        int e12 = v9.e(h.j.f9333p3, -1);
        if (e12 >= 0) {
            this.f1011u = e12;
        }
        int e13 = v9.e(h.j.f9343r3, -1);
        if (e13 >= 0) {
            this.f1012v = e13;
        }
        int e14 = v9.e(h.j.f9328o3, -1);
        if (e14 >= 0) {
            this.f1013w = e14;
        }
        this.f1009s = v9.f(h.j.f9278e3, -1);
        int e15 = v9.e(h.j.f9258a3, Integer.MIN_VALUE);
        int e16 = v9.e(h.j.W2, Integer.MIN_VALUE);
        int f10 = v9.f(h.j.Y2, 0);
        int f11 = v9.f(h.j.Z2, 0);
        h();
        this.f1014x.e(f10, f11);
        if (e15 != Integer.MIN_VALUE || e16 != Integer.MIN_VALUE) {
            this.f1014x.g(e15, e16);
        }
        this.f1015y = v9.e(h.j.f9263b3, Integer.MIN_VALUE);
        this.f1016z = v9.e(h.j.X2, Integer.MIN_VALUE);
        this.f1000j = v9.g(h.j.V2);
        this.f1001k = v9.p(h.j.U2);
        CharSequence p10 = v9.p(h.j.f9318m3);
        if (!TextUtils.isEmpty(p10)) {
            setTitle(p10);
        }
        CharSequence p11 = v9.p(h.j.f9303j3);
        if (!TextUtils.isEmpty(p11)) {
            setSubtitle(p11);
        }
        this.f1004n = getContext();
        setPopupTheme(v9.n(h.j.f9298i3, 0));
        Drawable g10 = v9.g(h.j.f9293h3);
        if (g10 != null) {
            setNavigationIcon(g10);
        }
        CharSequence p12 = v9.p(h.j.f9288g3);
        if (!TextUtils.isEmpty(p12)) {
            setNavigationContentDescription(p12);
        }
        Drawable g11 = v9.g(h.j.f9268c3);
        if (g11 != null) {
            setLogo(g11);
        }
        CharSequence p13 = v9.p(h.j.f9273d3);
        if (!TextUtils.isEmpty(p13)) {
            setLogoDescription(p13);
        }
        int i12 = h.j.f9358u3;
        if (v9.s(i12)) {
            setTitleTextColor(v9.c(i12));
        }
        int i13 = h.j.f9313l3;
        if (v9.s(i13)) {
            setSubtitleTextColor(v9.c(i13));
        }
        int i14 = h.j.f9283f3;
        if (v9.s(i14)) {
            x(v9.n(i14, 0));
        }
        v9.w();
    }

    private int C(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q10, max + measuredWidth, view.getMeasuredHeight() + q10);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q10, max, view.getMeasuredHeight() + q10);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + max + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.K.h(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.L = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f994a0);
        post(this.f994a0);
    }

    private boolean O() {
        if (this.T) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i10) {
        boolean z9 = androidx.core.view.v0.D(this) == 1;
        int childCount = getChildCount();
        int b10 = androidx.core.view.i.b(i10, androidx.core.view.v0.D(this));
        list.clear();
        if (!z9) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1024b == 0 && P(childAt) && p(gVar.f396a) == b10) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1024b == 0 && P(childAt2) && p(gVar2.f396a) == b10) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z9) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        generateDefaultLayoutParams.f1024b = 1;
        if (!z9 || this.f1003m == null) {
            addView(view, generateDefaultLayoutParams);
            return;
        }
        view.setLayoutParams(generateDefaultLayoutParams);
        this.I.add(view);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f1014x == null) {
            this.f1014x = new c2();
        }
    }

    private void i() {
        if (this.f999i == null) {
            this.f999i = new r(getContext());
        }
    }

    private void j() {
        k();
        if (this.f995e.L() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f995e.getMenu();
            if (this.Q == null) {
                this.Q = new f();
            }
            this.f995e.setExpandedActionViewsExclusive(true);
            gVar.c(this.Q, this.f1004n);
            R();
        }
    }

    private void k() {
        if (this.f995e == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f995e = actionMenuView;
            actionMenuView.setPopupTheme(this.f1005o);
            this.f995e.setOnMenuItemClickListener(this.N);
            this.f995e.M(this.R, new c());
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f396a = 8388613 | (this.f1008r & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            this.f995e.setLayoutParams(generateDefaultLayoutParams);
            c(this.f995e, false);
        }
    }

    private void l() {
        if (this.f998h == null) {
            this.f998h = new p(getContext(), null, h.a.M);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f396a = 8388611 | (this.f1008r & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            this.f998h.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int p(int i10) {
        int D = androidx.core.view.v0.D(this);
        int b10 = androidx.core.view.i.b(i10, D) & 7;
        return (b10 == 1 || b10 == 3 || b10 == 5) ? b10 : D == 1 ? 5 : 3;
    }

    private int q(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int r9 = r(gVar.f396a);
        if (r9 != 48) {
            if (r9 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i12 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i13 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                if (i12 < i13) {
                    i12 = i13;
                } else {
                    int i14 = (((height - paddingBottom) - measuredHeight) - i12) - paddingTop;
                    int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    if (i14 < i15) {
                        i12 = Math.max(0, i12 - (i15 - i14));
                    }
                }
                return paddingTop + i12;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        return getPaddingTop() - i11;
    }

    private int r(int i10) {
        int i11 = i10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.A & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.l.b(marginLayoutParams) + androidx.core.view.l.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            View view = list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int max = Math.max(0, i14);
            int max2 = Math.max(0, i15);
            int max3 = Math.max(0, -i14);
            int max4 = Math.max(0, -i15);
            i13 += max + view.getMeasuredWidth() + max2;
            i12++;
            i11 = max4;
            i10 = max3;
        }
        return i13;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.I.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f995e;
        return actionMenuView != null && actionMenuView.G();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f995e;
        return actionMenuView != null && actionMenuView.H();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f1024b != 2 && childAt != this.f995e) {
                removeViewAt(childCount);
                this.I.add(childAt);
            }
        }
    }

    public void J(int i10, int i11) {
        h();
        this.f1014x.g(i10, i11);
    }

    public void K(androidx.appcompat.view.menu.g gVar, androidx.appcompat.widget.c cVar) {
        if (gVar == null && this.f995e == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.g L = this.f995e.L();
        if (L == gVar) {
            return;
        }
        if (L != null) {
            L.O(this.P);
            L.O(this.Q);
        }
        if (this.Q == null) {
            this.Q = new f();
        }
        cVar.G(true);
        if (gVar != null) {
            gVar.c(cVar, this.f1004n);
            gVar.c(this.Q, this.f1004n);
        } else {
            cVar.i(this.f1004n, null);
            this.Q.i(this.f1004n, null);
            cVar.d(true);
            this.Q.d(true);
        }
        this.f995e.setPopupTheme(this.f1005o);
        this.f995e.setPresenter(cVar);
        this.P = cVar;
        R();
    }

    public void L(m.a aVar, g.a aVar2) {
        this.R = aVar;
        this.S = aVar2;
        ActionMenuView actionMenuView = this.f995e;
        if (actionMenuView != null) {
            actionMenuView.M(aVar, aVar2);
        }
    }

    public void M(Context context, int i10) {
        this.f1007q = i10;
        TextView textView = this.f997g;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void N(Context context, int i10) {
        this.f1006p = i10;
        TextView textView = this.f996f;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f995e;
        return actionMenuView != null && actionMenuView.N();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a10 = e.a(this);
            boolean z9 = v() && a10 != null && androidx.core.view.v0.U(this) && this.W;
            if (z9 && this.V == null) {
                if (this.U == null) {
                    this.U = e.b(new Runnable() { // from class: androidx.appcompat.widget.n2
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.e();
                        }
                    });
                }
                e.c(a10, this.U);
            } else if (z9 || (onBackInvokedDispatcher = this.V) == null) {
                return;
            } else {
                e.d(onBackInvokedDispatcher, this.U);
                a10 = null;
            }
            this.V = a10;
        }
    }

    void a() {
        for (int size = this.I.size() - 1; size >= 0; size--) {
            addView(this.I.get(size));
        }
        this.I.clear();
    }

    @Override // androidx.core.view.m
    public void addMenuProvider(androidx.core.view.e0 e0Var) {
        this.K.c(e0Var);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f995e) != null && actionMenuView.I();
    }

    public void e() {
        f fVar = this.Q;
        androidx.appcompat.view.menu.i iVar = fVar == null ? null : fVar.f1022f;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f995e;
        if (actionMenuView != null) {
            actionMenuView.z();
        }
    }

    void g() {
        if (this.f1002l == null) {
            p pVar = new p(getContext(), null, h.a.M);
            this.f1002l = pVar;
            pVar.setImageDrawable(this.f1000j);
            this.f1002l.setContentDescription(this.f1001k);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f396a = 8388611 | (this.f1008r & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            generateDefaultLayoutParams.f1024b = 2;
            this.f1002l.setLayoutParams(generateDefaultLayoutParams);
            this.f1002l.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1002l;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1002l;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        c2 c2Var = this.f1014x;
        if (c2Var != null) {
            return c2Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f1016z;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        c2 c2Var = this.f1014x;
        if (c2Var != null) {
            return c2Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        c2 c2Var = this.f1014x;
        if (c2Var != null) {
            return c2Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        c2 c2Var = this.f1014x;
        if (c2Var != null) {
            return c2Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f1015y;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g L;
        ActionMenuView actionMenuView = this.f995e;
        return actionMenuView != null && (L = actionMenuView.L()) != null && L.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f1016z, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return androidx.core.view.v0.D(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return androidx.core.view.v0.D(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1015y, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f999i;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f999i;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f995e.getMenu();
    }

    View getNavButtonView() {
        return this.f998h;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f998h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f998h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.P;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f995e.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1004n;
    }

    public int getPopupTheme() {
        return this.f1005o;
    }

    public CharSequence getSubtitle() {
        return this.C;
    }

    final TextView getSubtitleTextView() {
        return this.f997g;
    }

    public CharSequence getTitle() {
        return this.B;
    }

    public int getTitleMarginBottom() {
        return this.f1013w;
    }

    public int getTitleMarginEnd() {
        return this.f1011u;
    }

    public int getTitleMarginStart() {
        return this.f1010t;
    }

    public int getTitleMarginTop() {
        return this.f1012v;
    }

    final TextView getTitleTextView() {
        return this.f996f;
    }

    public l1 getWrapper() {
        if (this.O == null) {
            this.O = new p2(this, true);
        }
        return this.O;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof a.C0008a ? new g((a.C0008a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f994a0);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.G = false;
        }
        if (!this.G) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.G = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.G = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0295 A[LOOP:0: B:109:0x0293->B:110:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b7 A[LOOP:1: B:112:0x02b5->B:113:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f0 A[LOOP:2: B:121:0x02ee->B:122:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        boolean P;
        boolean P2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int paddingTop;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int i29;
        int size2;
        int i30;
        int i31;
        int size3;
        boolean z10 = androidx.core.view.v0.D(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i32 = width - paddingRight;
        int[] iArr = this.J;
        iArr[1] = 0;
        iArr[0] = 0;
        int E = androidx.core.view.v0.E(this);
        int min = E >= 0 ? Math.min(E, i13 - i11) : 0;
        if (P(this.f998h)) {
            ImageButton imageButton = this.f998h;
            if (z10) {
                i15 = D(imageButton, i32, iArr, min);
                i14 = paddingLeft;
                if (P(this.f1002l)) {
                    ImageButton imageButton2 = this.f1002l;
                    if (z10) {
                        i15 = D(imageButton2, i15, iArr, min);
                    } else {
                        i14 = C(imageButton2, i14, iArr, min);
                    }
                }
                if (P(this.f995e)) {
                    ActionMenuView actionMenuView = this.f995e;
                    if (z10) {
                        i14 = C(actionMenuView, i14, iArr, min);
                    } else {
                        i15 = D(actionMenuView, i15, iArr, min);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i14);
                iArr[1] = Math.max(0, currentContentInsetRight - (i32 - i15));
                int max = Math.max(i14, currentContentInsetLeft);
                int min2 = Math.min(i15, i32 - currentContentInsetRight);
                if (P(this.f1003m)) {
                    View view = this.f1003m;
                    if (z10) {
                        min2 = D(view, min2, iArr, min);
                    } else {
                        max = C(view, max, iArr, min);
                    }
                }
                if (P(this.f999i)) {
                    ImageView imageView = this.f999i;
                    if (z10) {
                        min2 = D(imageView, min2, iArr, min);
                    } else {
                        max = C(imageView, max, iArr, min);
                    }
                }
                P = P(this.f996f);
                P2 = P(this.f997g);
                if (P) {
                    i16 = paddingRight;
                    i17 = 0;
                } else {
                    g gVar = (g) this.f996f.getLayoutParams();
                    i16 = paddingRight;
                    i17 = ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f996f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar).bottomMargin + 0;
                }
                if (P2) {
                    i18 = width;
                } else {
                    g gVar2 = (g) this.f997g.getLayoutParams();
                    i18 = width;
                    i17 += ((ViewGroup.MarginLayoutParams) gVar2).topMargin + this.f997g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin;
                }
                if (!P || P2) {
                    TextView textView = !P ? this.f996f : this.f997g;
                    TextView textView2 = !P2 ? this.f997g : this.f996f;
                    g gVar3 = (g) textView.getLayoutParams();
                    g gVar4 = (g) textView2.getLayoutParams();
                    boolean z11 = (!P && this.f996f.getMeasuredWidth() > 0) || (P2 && this.f997g.getMeasuredWidth() > 0);
                    i19 = this.A & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    i20 = paddingLeft;
                    if (i19 != 48) {
                        i21 = max;
                        i22 = min;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f1012v;
                    } else if (i19 != 80) {
                        int i33 = (((height - paddingTop2) - paddingBottom) - i17) / 2;
                        int i34 = ((ViewGroup.MarginLayoutParams) gVar3).topMargin;
                        i22 = min;
                        int i35 = this.f1012v;
                        i21 = max;
                        if (i33 < i34 + i35) {
                            i33 = i34 + i35;
                        } else {
                            int i36 = (((height - paddingBottom) - i17) - i33) - paddingTop2;
                            int i37 = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin;
                            int i38 = this.f1013w;
                            if (i36 < i37 + i38) {
                                i33 = Math.max(0, i33 - ((((ViewGroup.MarginLayoutParams) gVar4).bottomMargin + i38) - i36));
                            }
                        }
                        paddingTop = paddingTop2 + i33;
                    } else {
                        i21 = max;
                        i22 = min;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin) - this.f1013w) - i17;
                    }
                    if (z10) {
                        if (z11) {
                            i24 = this.f1010t;
                            i23 = 0;
                        } else {
                            i23 = 0;
                            i24 = 0;
                        }
                        int i39 = i24 - iArr[i23];
                        max = i21 + Math.max(i23, i39);
                        iArr[i23] = Math.max(i23, -i39);
                        if (P) {
                            int measuredWidth = this.f996f.getMeasuredWidth() + max;
                            int measuredHeight = this.f996f.getMeasuredHeight() + paddingTop;
                            this.f996f.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i25 = measuredWidth + this.f1011u;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) ((g) this.f996f.getLayoutParams())).bottomMargin;
                        } else {
                            i25 = max;
                        }
                        if (P2) {
                            int i40 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f997g.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f997g.getMeasuredWidth() + max;
                            this.f997g.layout(max, i40, measuredWidth2, this.f997g.getMeasuredHeight() + i40);
                            i26 = measuredWidth2 + this.f1011u;
                        } else {
                            i26 = max;
                        }
                        if (z11) {
                            max = Math.max(i25, i26);
                        }
                        b(this.H, 3);
                        size = this.H.size();
                        for (i29 = 0; i29 < size; i29++) {
                            max = C(this.H.get(i29), max, iArr, i22);
                        }
                        int i41 = i22;
                        b(this.H, 5);
                        size2 = this.H.size();
                        for (i30 = 0; i30 < size2; i30++) {
                            min2 = D(this.H.get(i30), min2, iArr, i41);
                        }
                        b(this.H, 1);
                        int u9 = u(this.H, iArr);
                        i31 = (i20 + (((i18 - i20) - i16) / 2)) - (u9 / 2);
                        int i42 = u9 + i31;
                        if (i31 >= max) {
                            max = i42 > min2 ? i31 - (i42 - min2) : i31;
                        }
                        size3 = this.H.size();
                        while (i23 < size3) {
                            max = C(this.H.get(i23), max, iArr, i41);
                            i23++;
                        }
                        this.H.clear();
                        return;
                    }
                    int i43 = (z11 ? this.f1010t : 0) - iArr[1];
                    min2 -= Math.max(0, i43);
                    iArr[1] = Math.max(0, -i43);
                    if (P) {
                        int measuredWidth3 = min2 - this.f996f.getMeasuredWidth();
                        int measuredHeight2 = this.f996f.getMeasuredHeight() + paddingTop;
                        this.f996f.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                        i27 = measuredWidth3 - this.f1011u;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) ((g) this.f996f.getLayoutParams())).bottomMargin;
                    } else {
                        i27 = min2;
                    }
                    if (P2) {
                        int i44 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f997g.getLayoutParams())).topMargin;
                        this.f997g.layout(min2 - this.f997g.getMeasuredWidth(), i44, min2, this.f997g.getMeasuredHeight() + i44);
                        i28 = min2 - this.f1011u;
                    } else {
                        i28 = min2;
                    }
                    if (z11) {
                        min2 = Math.min(i27, i28);
                    }
                    max = i21;
                } else {
                    i20 = paddingLeft;
                    i22 = min;
                }
                i23 = 0;
                b(this.H, 3);
                size = this.H.size();
                while (i29 < size) {
                }
                int i412 = i22;
                b(this.H, 5);
                size2 = this.H.size();
                while (i30 < size2) {
                }
                b(this.H, 1);
                int u92 = u(this.H, iArr);
                i31 = (i20 + (((i18 - i20) - i16) / 2)) - (u92 / 2);
                int i422 = u92 + i31;
                if (i31 >= max) {
                }
                size3 = this.H.size();
                while (i23 < size3) {
                }
                this.H.clear();
                return;
            }
            i14 = C(imageButton, paddingLeft, iArr, min);
        } else {
            i14 = paddingLeft;
        }
        i15 = i32;
        if (P(this.f1002l)) {
        }
        if (P(this.f995e)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i14);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i32 - i15));
        int max2 = Math.max(i14, currentContentInsetLeft2);
        int min22 = Math.min(i15, i32 - currentContentInsetRight2);
        if (P(this.f1003m)) {
        }
        if (P(this.f999i)) {
        }
        P = P(this.f996f);
        P2 = P(this.f997g);
        if (P) {
        }
        if (P2) {
        }
        if (P) {
        }
        if (!P) {
        }
        if (!P2) {
        }
        g gVar32 = (g) textView.getLayoutParams();
        g gVar42 = (g) textView2.getLayoutParams();
        if (P) {
        }
        i19 = this.A & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        i20 = paddingLeft;
        if (i19 != 48) {
        }
        if (z10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = this.J;
        boolean b10 = x2.b(this);
        int i19 = !b10 ? 1 : 0;
        if (P(this.f998h)) {
            F(this.f998h, i10, 0, i11, 0, this.f1009s);
            i12 = this.f998h.getMeasuredWidth() + s(this.f998h);
            i13 = Math.max(0, this.f998h.getMeasuredHeight() + t(this.f998h));
            i14 = View.combineMeasuredStates(0, this.f998h.getMeasuredState());
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (P(this.f1002l)) {
            F(this.f1002l, i10, 0, i11, 0, this.f1009s);
            i12 = this.f1002l.getMeasuredWidth() + s(this.f1002l);
            i13 = Math.max(i13, this.f1002l.getMeasuredHeight() + t(this.f1002l));
            i14 = View.combineMeasuredStates(i14, this.f1002l.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i12);
        iArr[b10 ? 1 : 0] = Math.max(0, currentContentInsetStart - i12);
        if (P(this.f995e)) {
            F(this.f995e, i10, max, i11, 0, this.f1009s);
            i15 = this.f995e.getMeasuredWidth() + s(this.f995e);
            i13 = Math.max(i13, this.f995e.getMeasuredHeight() + t(this.f995e));
            i14 = View.combineMeasuredStates(i14, this.f995e.getMeasuredState());
        } else {
            i15 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i15);
        iArr[i19] = Math.max(0, currentContentInsetEnd - i15);
        if (P(this.f1003m)) {
            max2 += E(this.f1003m, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f1003m.getMeasuredHeight() + t(this.f1003m));
            i14 = View.combineMeasuredStates(i14, this.f1003m.getMeasuredState());
        }
        if (P(this.f999i)) {
            max2 += E(this.f999i, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f999i.getMeasuredHeight() + t(this.f999i));
            i14 = View.combineMeasuredStates(i14, this.f999i.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (((g) childAt.getLayoutParams()).f1024b == 0 && P(childAt)) {
                max2 += E(childAt, i10, max2, i11, 0, iArr);
                i13 = Math.max(i13, childAt.getMeasuredHeight() + t(childAt));
                i14 = View.combineMeasuredStates(i14, childAt.getMeasuredState());
            }
        }
        int i21 = this.f1012v + this.f1013w;
        int i22 = this.f1010t + this.f1011u;
        if (P(this.f996f)) {
            E(this.f996f, i10, max2 + i22, i11, i21, iArr);
            int measuredWidth = this.f996f.getMeasuredWidth() + s(this.f996f);
            i18 = this.f996f.getMeasuredHeight() + t(this.f996f);
            i16 = View.combineMeasuredStates(i14, this.f996f.getMeasuredState());
            i17 = measuredWidth;
        } else {
            i16 = i14;
            i17 = 0;
            i18 = 0;
        }
        if (P(this.f997g)) {
            i17 = Math.max(i17, E(this.f997g, i10, max2 + i22, i11, i18 + i21, iArr));
            i18 += this.f997g.getMeasuredHeight() + t(this.f997g);
            i16 = View.combineMeasuredStates(i16, this.f997g.getMeasuredState());
        }
        int max3 = Math.max(i13, i18);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max2 + i17 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & i16), O() ? 0 : View.resolveSizeAndState(Math.max(max3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, i16 << 16));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f995e;
        androidx.appcompat.view.menu.g L = actionMenuView != null ? actionMenuView.L() : null;
        int i10 = iVar.f1025g;
        if (i10 != 0 && this.Q != null && L != null && (findItem = L.findItem(i10)) != null) {
            findItem.expandActionView();
        }
        if (iVar.f1026h) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        this.f1014x.f(i10 == 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.Q;
        if (fVar != null && (iVar = fVar.f1022f) != null) {
            iVar2.f1025g = iVar.getItemId();
        }
        iVar2.f1026h = B();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.F = false;
        }
        if (!this.F) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.F = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.F = false;
        }
        return true;
    }

    @Override // androidx.core.view.m
    public void removeMenuProvider(androidx.core.view.e0 e0Var) {
        this.K.l(e0Var);
    }

    public void setBackInvokedCallbackEnabled(boolean z9) {
        if (this.W != z9) {
            this.W = z9;
            R();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1002l;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(i.a.b(getContext(), i10));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1002l.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1002l;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1000j);
        }
    }

    public void setCollapsible(boolean z9) {
        this.T = z9;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1016z) {
            this.f1016z = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1015y) {
            this.f1015y = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(i.a.b(getContext(), i10));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f999i)) {
                c(this.f999i, true);
            }
        } else {
            ImageView imageView = this.f999i;
            if (imageView != null && z(imageView)) {
                removeView(this.f999i);
                this.I.remove(this.f999i);
            }
        }
        ImageView imageView2 = this.f999i;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f999i;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f998h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            r2.a(this.f998h, charSequence);
        }
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(i.a.b(getContext(), i10));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f998h)) {
                c(this.f998h, true);
            }
        } else {
            ImageButton imageButton = this.f998h;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f998h);
                this.I.remove(this.f998h);
            }
        }
        ImageButton imageButton2 = this.f998h;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f998h.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.M = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f995e.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f1005o != i10) {
            this.f1005o = i10;
            if (i10 == 0) {
                this.f1004n = getContext();
            } else {
                this.f1004n = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f997g;
            if (textView != null && z(textView)) {
                removeView(this.f997g);
                this.I.remove(this.f997g);
            }
        } else {
            if (this.f997g == null) {
                Context context = getContext();
                d1 d1Var = new d1(context);
                this.f997g = d1Var;
                d1Var.setSingleLine();
                this.f997g.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1007q;
                if (i10 != 0) {
                    this.f997g.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.E;
                if (colorStateList != null) {
                    this.f997g.setTextColor(colorStateList);
                }
            }
            if (!z(this.f997g)) {
                c(this.f997g, true);
            }
        }
        TextView textView2 = this.f997g;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.C = charSequence;
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.E = colorStateList;
        TextView textView = this.f997g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f996f;
            if (textView != null && z(textView)) {
                removeView(this.f996f);
                this.I.remove(this.f996f);
            }
        } else {
            if (this.f996f == null) {
                Context context = getContext();
                d1 d1Var = new d1(context);
                this.f996f = d1Var;
                d1Var.setSingleLine();
                this.f996f.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1006p;
                if (i10 != 0) {
                    this.f996f.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.D;
                if (colorStateList != null) {
                    this.f996f.setTextColor(colorStateList);
                }
            }
            if (!z(this.f996f)) {
                c(this.f996f, true);
            }
        }
        TextView textView2 = this.f996f;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.B = charSequence;
    }

    public void setTitleMarginBottom(int i10) {
        this.f1013w = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f1011u = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f1010t = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f1012v = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.D = colorStateList;
        TextView textView = this.f996f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        f fVar = this.Q;
        return (fVar == null || fVar.f1022f == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f995e;
        return actionMenuView != null && actionMenuView.F();
    }

    public void x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.L.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }
}
