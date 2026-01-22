package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class r1 implements androidx.appcompat.view.menu.p {
    private static Method K;
    private static Method L;
    private static Method M;
    final i A;
    private final h B;
    private final g C;
    private final e D;
    private Runnable E;
    final Handler F;
    private final Rect G;
    private Rect H;
    private boolean I;
    PopupWindow J;

    /* renamed from: e  reason: collision with root package name */
    private Context f1315e;

    /* renamed from: f  reason: collision with root package name */
    private ListAdapter f1316f;

    /* renamed from: g  reason: collision with root package name */
    n1 f1317g;

    /* renamed from: h  reason: collision with root package name */
    private int f1318h;

    /* renamed from: i  reason: collision with root package name */
    private int f1319i;

    /* renamed from: j  reason: collision with root package name */
    private int f1320j;

    /* renamed from: k  reason: collision with root package name */
    private int f1321k;

    /* renamed from: l  reason: collision with root package name */
    private int f1322l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1323m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1324n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1325o;

    /* renamed from: p  reason: collision with root package name */
    private int f1326p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f1327q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1328r;

    /* renamed from: s  reason: collision with root package name */
    int f1329s;

    /* renamed from: t  reason: collision with root package name */
    private View f1330t;

    /* renamed from: u  reason: collision with root package name */
    private int f1331u;

    /* renamed from: v  reason: collision with root package name */
    private DataSetObserver f1332v;

    /* renamed from: w  reason: collision with root package name */
    private View f1333w;

    /* renamed from: x  reason: collision with root package name */
    private Drawable f1334x;

    /* renamed from: y  reason: collision with root package name */
    private AdapterView.OnItemClickListener f1335y;

    /* renamed from: z  reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1336z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View t9 = r1.this.t();
            if (t9 == null || t9.getWindowToken() == null) {
                return;
            }
            r1.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            n1 n1Var;
            if (i10 == -1 || (n1Var = r1.this.f1317g) == null) {
                return;
            }
            n1Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z9) {
            int maxAvailableHeight;
            maxAvailableHeight = popupWindow.getMaxAvailableHeight(view, i10, z9);
            return maxAvailableHeight;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z9) {
            popupWindow.setIsClippedToScreen(z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r1.this.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (r1.this.c()) {
                r1.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            r1.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || r1.this.A() || r1.this.J.getContentView() == null) {
                return;
            }
            r1 r1Var = r1.this;
            r1Var.F.removeCallbacks(r1Var.A);
            r1.this.A.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x9 = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = r1.this.J) != null && popupWindow.isShowing() && x9 >= 0 && x9 < r1.this.J.getWidth() && y9 >= 0 && y9 < r1.this.J.getHeight()) {
                r1 r1Var = r1.this;
                r1Var.F.postDelayed(r1Var.A, 250L);
                return false;
            } else if (action == 1) {
                r1 r1Var2 = r1.this;
                r1Var2.F.removeCallbacks(r1Var2.A);
                return false;
            } else {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n1 n1Var = r1.this.f1317g;
            if (n1Var == null || !androidx.core.view.v0.U(n1Var) || r1.this.f1317g.getCount() <= r1.this.f1317g.getChildCount()) {
                return;
            }
            int childCount = r1.this.f1317g.getChildCount();
            r1 r1Var = r1.this;
            if (childCount <= r1Var.f1329s) {
                r1Var.J.setInputMethodMode(2);
                r1.this.a();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                K = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                M = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                L = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public r1(Context context) {
        this(context, null, h.a.E);
    }

    public r1(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public r1(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1318h = -2;
        this.f1319i = -2;
        this.f1322l = 1002;
        this.f1326p = 0;
        this.f1327q = false;
        this.f1328r = false;
        this.f1329s = Integer.MAX_VALUE;
        this.f1331u = 0;
        this.A = new i();
        this.B = new h();
        this.C = new g();
        this.D = new e();
        this.G = new Rect();
        this.f1315e = context;
        this.F = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.j.f9311l1, i10, i11);
        this.f1320j = obtainStyledAttributes.getDimensionPixelOffset(h.j.f9316m1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(h.j.f9321n1, 0);
        this.f1321k = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1323m = true;
        }
        obtainStyledAttributes.recycle();
        t tVar = new t(context, attributeSet, i10, i11);
        this.J = tVar;
        tVar.setInputMethodMode(1);
    }

    private void C() {
        View view = this.f1330t;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1330t);
            }
        }
    }

    private void O(boolean z9) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.J, z9);
            return;
        }
        Method method = K;
        if (method != null) {
            try {
                method.invoke(this.J, Boolean.valueOf(z9));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int q() {
        int i10;
        int i11;
        int makeMeasureSpec;
        int d10;
        int i12;
        int i13 = Integer.MIN_VALUE;
        if (this.f1317g == null) {
            Context context = this.f1315e;
            this.E = new a();
            n1 s9 = s(context, !this.I);
            this.f1317g = s9;
            Drawable drawable = this.f1334x;
            if (drawable != null) {
                s9.setSelector(drawable);
            }
            this.f1317g.setAdapter(this.f1316f);
            this.f1317g.setOnItemClickListener(this.f1335y);
            this.f1317g.setFocusable(true);
            this.f1317g.setFocusableInTouchMode(true);
            this.f1317g.setOnItemSelectedListener(new b());
            this.f1317g.setOnScrollListener(this.C);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1336z;
            if (onItemSelectedListener != null) {
                this.f1317g.setOnItemSelectedListener(onItemSelectedListener);
            }
            n1 n1Var = this.f1317g;
            View view = this.f1330t;
            if (view != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i14 = this.f1331u;
                if (i14 == 0) {
                    linearLayout.addView(view);
                    linearLayout.addView(n1Var, layoutParams);
                } else if (i14 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f1331u);
                } else {
                    linearLayout.addView(n1Var, layoutParams);
                    linearLayout.addView(view);
                }
                int i15 = this.f1319i;
                if (i15 >= 0) {
                    i12 = Integer.MIN_VALUE;
                } else {
                    i15 = 0;
                    i12 = 0;
                }
                view.measure(View.MeasureSpec.makeMeasureSpec(i15, i12), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
                i10 = view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                n1Var = linearLayout;
            } else {
                i10 = 0;
            }
            this.J.setContentView(n1Var);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.J.getContentView();
            View view2 = this.f1330t;
            if (view2 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i10 = view2.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i10 = 0;
            }
        }
        Drawable background = this.J.getBackground();
        if (background != null) {
            background.getPadding(this.G);
            Rect rect = this.G;
            int i16 = rect.top;
            i11 = rect.bottom + i16;
            if (!this.f1323m) {
                this.f1321k = -i16;
            }
        } else {
            this.G.setEmpty();
            i11 = 0;
        }
        int u9 = u(t(), this.f1321k, this.J.getInputMethodMode() == 2);
        if (this.f1327q || this.f1318h == -1) {
            return u9 + i11;
        }
        int i17 = this.f1319i;
        if (i17 != -2) {
            i13 = 1073741824;
            if (i17 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
                d10 = this.f1317g.d(makeMeasureSpec, 0, -1, u9 - i10, -1);
                if (d10 > 0) {
                    i10 += i11 + this.f1317g.getPaddingTop() + this.f1317g.getPaddingBottom();
                }
                return d10 + i10;
            }
        }
        int i18 = this.f1315e.getResources().getDisplayMetrics().widthPixels;
        Rect rect2 = this.G;
        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - (rect2.left + rect2.right), i13);
        d10 = this.f1317g.d(makeMeasureSpec, 0, -1, u9 - i10, -1);
        if (d10 > 0) {
        }
        return d10 + i10;
    }

    private int u(View view, int i10, boolean z9) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = L;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.J, view, Integer.valueOf(i10), Boolean.valueOf(z9))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            return this.J.getMaxAvailableHeight(view, i10);
        }
        return c.a(this.J, view, i10, z9);
    }

    public boolean A() {
        return this.J.getInputMethodMode() == 2;
    }

    public boolean B() {
        return this.I;
    }

    public void D(View view) {
        this.f1333w = view;
    }

    public void E(int i10) {
        this.J.setAnimationStyle(i10);
    }

    public void F(int i10) {
        Drawable background = this.J.getBackground();
        if (background == null) {
            R(i10);
            return;
        }
        background.getPadding(this.G);
        Rect rect = this.G;
        this.f1319i = rect.left + rect.right + i10;
    }

    public void G(int i10) {
        this.f1326p = i10;
    }

    public void H(Rect rect) {
        this.H = rect != null ? new Rect(rect) : null;
    }

    public void I(int i10) {
        this.J.setInputMethodMode(i10);
    }

    public void J(boolean z9) {
        this.I = z9;
        this.J.setFocusable(z9);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.J.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1335y = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1336z = onItemSelectedListener;
    }

    public void N(boolean z9) {
        this.f1325o = true;
        this.f1324n = z9;
    }

    public void P(int i10) {
        this.f1331u = i10;
    }

    public void Q(int i10) {
        n1 n1Var = this.f1317g;
        if (!c() || n1Var == null) {
            return;
        }
        n1Var.setListSelectionHidden(false);
        n1Var.setSelection(i10);
        if (n1Var.getChoiceMode() != 0) {
            n1Var.setItemChecked(i10, true);
        }
    }

    public void R(int i10) {
        this.f1319i = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        int q10 = q();
        boolean A = A();
        androidx.core.widget.o.b(this.J, this.f1322l);
        boolean z9 = true;
        if (this.J.isShowing()) {
            if (androidx.core.view.v0.U(t())) {
                int i10 = this.f1319i;
                if (i10 == -1) {
                    i10 = -1;
                } else if (i10 == -2) {
                    i10 = t().getWidth();
                }
                int i11 = this.f1318h;
                if (i11 == -1) {
                    if (!A) {
                        q10 = -1;
                    }
                    if (A) {
                        this.J.setWidth(this.f1319i == -1 ? -1 : 0);
                        this.J.setHeight(0);
                    } else {
                        this.J.setWidth(this.f1319i == -1 ? -1 : 0);
                        this.J.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    q10 = i11;
                }
                this.J.setOutsideTouchable((this.f1328r || this.f1327q) ? false : false);
                this.J.update(t(), this.f1320j, this.f1321k, i10 < 0 ? -1 : i10, q10 < 0 ? -1 : q10);
                return;
            }
            return;
        }
        int i12 = this.f1319i;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = t().getWidth();
        }
        int i13 = this.f1318h;
        if (i13 == -1) {
            q10 = -1;
        } else if (i13 != -2) {
            q10 = i13;
        }
        this.J.setWidth(i12);
        this.J.setHeight(q10);
        O(true);
        this.J.setOutsideTouchable((this.f1328r || this.f1327q) ? false : true);
        this.J.setTouchInterceptor(this.B);
        if (this.f1325o) {
            androidx.core.widget.o.a(this.J, this.f1324n);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = M;
            if (method != null) {
                try {
                    method.invoke(this.J, this.H);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.J, this.H);
        }
        androidx.core.widget.o.c(this.J, t(), this.f1320j, this.f1321k, this.f1326p);
        this.f1317g.setSelection(-1);
        if (!this.I || this.f1317g.isInTouchMode()) {
            r();
        }
        if (this.I) {
            return;
        }
        this.F.post(this.D);
    }

    public void b(Drawable drawable) {
        this.J.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean c() {
        return this.J.isShowing();
    }

    public int d() {
        return this.f1320j;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.J.dismiss();
        C();
        this.J.setContentView(null);
        this.f1317g = null;
        this.F.removeCallbacks(this.A);
    }

    public void f(int i10) {
        this.f1320j = i10;
    }

    public Drawable i() {
        return this.J.getBackground();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        return this.f1317g;
    }

    public void l(int i10) {
        this.f1321k = i10;
        this.f1323m = true;
    }

    public int o() {
        if (this.f1323m) {
            return this.f1321k;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1332v;
        if (dataSetObserver == null) {
            this.f1332v = new f();
        } else {
            ListAdapter listAdapter2 = this.f1316f;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1316f = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1332v);
        }
        n1 n1Var = this.f1317g;
        if (n1Var != null) {
            n1Var.setAdapter(this.f1316f);
        }
    }

    public void r() {
        n1 n1Var = this.f1317g;
        if (n1Var != null) {
            n1Var.setListSelectionHidden(true);
            n1Var.requestLayout();
        }
    }

    n1 s(Context context, boolean z9) {
        return new n1(context, z9);
    }

    public View t() {
        return this.f1333w;
    }

    public Object v() {
        if (c()) {
            return this.f1317g.getSelectedItem();
        }
        return null;
    }

    public long w() {
        if (c()) {
            return this.f1317g.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int x() {
        if (c()) {
            return this.f1317g.getSelectedItemPosition();
        }
        return -1;
    }

    public View y() {
        if (c()) {
            return this.f1317g.getSelectedView();
        }
        return null;
    }

    public int z() {
        return this.f1319i;
    }
}
