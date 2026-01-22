package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.g3;
import androidx.core.view.i0;
import androidx.core.view.j0;
import androidx.core.view.k0;
import androidx.core.view.l0;
import androidx.core.view.v0;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements i0, j0 {
    static final ThreadLocal<Map<String, Constructor<c>>> A;
    static final Comparator<View> B;
    private static final w0.e<Rect> C;

    /* renamed from: y  reason: collision with root package name */
    static final String f3040y;

    /* renamed from: z  reason: collision with root package name */
    static final Class<?>[] f3041z;

    /* renamed from: e  reason: collision with root package name */
    private final List<View> f3042e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a<View> f3043f;

    /* renamed from: g  reason: collision with root package name */
    private final List<View> f3044g;

    /* renamed from: h  reason: collision with root package name */
    private final List<View> f3045h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f3046i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f3047j;

    /* renamed from: k  reason: collision with root package name */
    private final int[] f3048k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f3049l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f3050m;

    /* renamed from: n  reason: collision with root package name */
    private int[] f3051n;

    /* renamed from: o  reason: collision with root package name */
    private View f3052o;

    /* renamed from: p  reason: collision with root package name */
    private View f3053p;

    /* renamed from: q  reason: collision with root package name */
    private g f3054q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f3055r;

    /* renamed from: s  reason: collision with root package name */
    private g3 f3056s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f3057t;

    /* renamed from: u  reason: collision with root package name */
    private Drawable f3058u;

    /* renamed from: v  reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f3059v;

    /* renamed from: w  reason: collision with root package name */
    private l0 f3060w;

    /* renamed from: x  reason: collision with root package name */
    private final k0 f3061x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements l0 {
        a() {
        }

        @Override // androidx.core.view.l0
        public g3 a(View view, g3 g3Var) {
            return CoordinatorLayout.this.Q(g3Var);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        c getBehavior();
    }

    /* loaded from: classes.dex */
    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
            if (i11 == 0) {
                return z(coordinatorLayout, v9, view, view2, i10);
            }
            return false;
        }

        @Deprecated
        public void B(CoordinatorLayout coordinatorLayout, V v9, View view) {
        }

        public void C(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
            if (i10 == 0) {
                B(coordinatorLayout, v9, view);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v9) {
            return d(coordinatorLayout, v9) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v9, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, V v9) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, V v9) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        public g3 f(CoordinatorLayout coordinatorLayout, V v9, g3 g3Var) {
            return g3Var;
        }

        public void g(f fVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, V v9, View view) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v9, int i10) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10, int i11, int i12, int i13) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, V v9, View view, float f10, float f11, boolean z9) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, V v9, View view, float f10, float f11) {
            return false;
        }

        @Deprecated
        public void p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                p(coordinatorLayout, v9, view, i10, i11, iArr);
            }
        }

        @Deprecated
        public void r(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int i12, int i13) {
        }

        @Deprecated
        public void s(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                r(coordinatorLayout, v9, view, i10, i11, i12, i13);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            s(coordinatorLayout, v9, view, i10, i11, i12, i13, i14);
        }

        @Deprecated
        public void u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10) {
        }

        public void v(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
            if (i11 == 0) {
                u(coordinatorLayout, v9, view, view2, i10);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, V v9, Rect rect, boolean z9) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, V v9) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean z(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface d {
        Class<? extends c> value();
    }

    /* loaded from: classes.dex */
    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3059v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.B(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f3059v;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        c f3064a;

        /* renamed from: b  reason: collision with root package name */
        boolean f3065b;

        /* renamed from: c  reason: collision with root package name */
        public int f3066c;

        /* renamed from: d  reason: collision with root package name */
        public int f3067d;

        /* renamed from: e  reason: collision with root package name */
        public int f3068e;

        /* renamed from: f  reason: collision with root package name */
        int f3069f;

        /* renamed from: g  reason: collision with root package name */
        public int f3070g;

        /* renamed from: h  reason: collision with root package name */
        public int f3071h;

        /* renamed from: i  reason: collision with root package name */
        int f3072i;

        /* renamed from: j  reason: collision with root package name */
        int f3073j;

        /* renamed from: k  reason: collision with root package name */
        View f3074k;

        /* renamed from: l  reason: collision with root package name */
        View f3075l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f3076m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f3077n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f3078o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f3079p;

        /* renamed from: q  reason: collision with root package name */
        final Rect f3080q;

        /* renamed from: r  reason: collision with root package name */
        Object f3081r;

        public f(int i10, int i11) {
            super(i10, i11);
            this.f3065b = false;
            this.f3066c = 0;
            this.f3067d = 0;
            this.f3068e = -1;
            this.f3069f = -1;
            this.f3070g = 0;
            this.f3071h = 0;
            this.f3080q = new Rect();
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3065b = false;
            this.f3066c = 0;
            this.f3067d = 0;
            this.f3068e = -1;
            this.f3069f = -1;
            this.f3070g = 0;
            this.f3071h = 0;
            this.f3080q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r0.c.f14091e);
            this.f3066c = obtainStyledAttributes.getInteger(r0.c.f14092f, 0);
            this.f3069f = obtainStyledAttributes.getResourceId(r0.c.f14093g, -1);
            this.f3067d = obtainStyledAttributes.getInteger(r0.c.f14094h, 0);
            this.f3068e = obtainStyledAttributes.getInteger(r0.c.f14098l, -1);
            this.f3070g = obtainStyledAttributes.getInt(r0.c.f14097k, 0);
            this.f3071h = obtainStyledAttributes.getInt(r0.c.f14096j, 0);
            int i10 = r0.c.f14095i;
            boolean hasValue = obtainStyledAttributes.hasValue(i10);
            this.f3065b = hasValue;
            if (hasValue) {
                this.f3064a = CoordinatorLayout.E(context, attributeSet, obtainStyledAttributes.getString(i10));
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f3064a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3065b = false;
            this.f3066c = 0;
            this.f3067d = 0;
            this.f3068e = -1;
            this.f3069f = -1;
            this.f3070g = 0;
            this.f3071h = 0;
            this.f3080q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3065b = false;
            this.f3066c = 0;
            this.f3067d = 0;
            this.f3068e = -1;
            this.f3069f = -1;
            this.f3070g = 0;
            this.f3071h = 0;
            this.f3080q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f3065b = false;
            this.f3066c = 0;
            this.f3067d = 0;
            this.f3068e = -1;
            this.f3069f = -1;
            this.f3070g = 0;
            this.f3071h = 0;
            this.f3080q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f3069f);
            this.f3074k = findViewById;
            if (findViewById != null) {
                if (findViewById != coordinatorLayout) {
                    for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                findViewById = (View) parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f3075l = findViewById;
                    return;
                } else if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f3069f) + " to anchor view " + view);
            }
            this.f3075l = null;
            this.f3074k = null;
        }

        private boolean s(View view, int i10) {
            int b10 = androidx.core.view.i.b(((f) view.getLayoutParams()).f3070g, i10);
            return b10 != 0 && (androidx.core.view.i.b(this.f3071h, i10) & b10) == b10;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f3074k.getId() != this.f3069f) {
                return false;
            }
            View view2 = this.f3074k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f3075l = null;
                    this.f3074k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f3075l = view2;
            return true;
        }

        boolean a() {
            return this.f3074k == null && this.f3069f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            c cVar;
            return view2 == this.f3075l || s(view2, v0.D(coordinatorLayout)) || ((cVar = this.f3064a) != null && cVar.e(coordinatorLayout, view, view2));
        }

        boolean c() {
            if (this.f3064a == null) {
                this.f3076m = false;
            }
            return this.f3076m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f3069f == -1) {
                this.f3075l = null;
                this.f3074k = null;
                return null;
            }
            if (this.f3074k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f3074k;
        }

        public int e() {
            return this.f3069f;
        }

        public c f() {
            return this.f3064a;
        }

        boolean g() {
            return this.f3079p;
        }

        Rect h() {
            return this.f3080q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z9 = this.f3076m;
            if (z9) {
                return true;
            }
            c cVar = this.f3064a;
            boolean a10 = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z9;
            this.f3076m = a10;
            return a10;
        }

        boolean j(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    return false;
                }
                return this.f3078o;
            }
            return this.f3077n;
        }

        void k() {
            this.f3079p = false;
        }

        void l(int i10) {
            r(i10, false);
        }

        void m() {
            this.f3076m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f3064a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f3064a = cVar;
                this.f3081r = null;
                this.f3065b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void p(boolean z9) {
            this.f3079p = z9;
        }

        void q(Rect rect) {
            this.f3080q.set(rect);
        }

        void r(int i10, boolean z9) {
            if (i10 == 0) {
                this.f3077n = z9;
            } else if (i10 != 1) {
            } else {
                this.f3078o = z9;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.B(0);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class h extends c1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        SparseArray<Parcelable> f3083g;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f3083g = new SparseArray<>(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f3083g.append(iArr[i10], readParcelableArray[i10]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f3083g;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f3083g.keyAt(i11);
                parcelableArr[i11] = this.f3083g.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    /* loaded from: classes.dex */
    static class i implements Comparator<View> {
        i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(View view, View view2) {
            float O = v0.O(view);
            float O2 = v0.O(view2);
            if (O > O2) {
                return -1;
            }
            return O < O2 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f3040y = r02 != null ? r02.getName() : null;
        B = new i();
        f3041z = new Class[]{Context.class, AttributeSet.class};
        A = new ThreadLocal<>();
        C = new w0.g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, r0.a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3042e = new ArrayList();
        this.f3043f = new androidx.coordinatorlayout.widget.a<>();
        this.f3044g = new ArrayList();
        this.f3045h = new ArrayList();
        this.f3047j = new int[2];
        this.f3048k = new int[2];
        this.f3061x = new k0(this);
        int[] iArr = r0.c.f14088b;
        TypedArray obtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, r0.b.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = r0.c.f14088b;
            if (i10 == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, r0.b.Widget_Support_CoordinatorLayout);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i10, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(r0.c.f14089c, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f3051n = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = this.f3051n.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr3 = this.f3051n;
                iArr3[i11] = (int) (iArr3[i11] * f10);
            }
        }
        this.f3058u = obtainStyledAttributes.getDrawable(r0.c.f14090d);
        obtainStyledAttributes.recycle();
        R();
        super.setOnHierarchyChangeListener(new e());
        if (v0.B(this) == 0) {
            v0.B0(this, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c E(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f3040y;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = A;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f3041z);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    private boolean F(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f3044g;
        t(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z9 = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = list.get(i11);
            f fVar = (f) view.getLayoutParams();
            c f10 = fVar.f();
            if (!(z9 || z10) || actionMasked == 0) {
                if (!z9 && f10 != null) {
                    if (i10 == 0) {
                        z9 = f10.k(this, view, motionEvent);
                    } else if (i10 == 1) {
                        z9 = f10.D(this, view, motionEvent);
                    }
                    if (z9) {
                        this.f3052o = view;
                    }
                }
                boolean c10 = fVar.c();
                boolean i12 = fVar.i(this, view);
                z10 = i12 && !c10;
                if (i12 && !z10) {
                    break;
                }
            } else if (f10 != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i10 == 0) {
                    f10.k(this, view, motionEvent2);
                } else if (i10 == 1) {
                    f10.D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z9;
    }

    private void G() {
        this.f3042e.clear();
        this.f3043f.c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f s9 = s(childAt);
            s9.d(this, childAt);
            this.f3043f.b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (s9.b(this, childAt, childAt2)) {
                        if (!this.f3043f.d(childAt2)) {
                            this.f3043f.b(childAt2);
                        }
                        this.f3043f.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f3042e.addAll(this.f3043f.i());
        Collections.reverse(this.f3042e);
    }

    private static void I(Rect rect) {
        rect.setEmpty();
        C.a(rect);
    }

    private void K(boolean z9) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            c f10 = ((f) childAt.getLayoutParams()).f();
            if (f10 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z9) {
                    f10.k(this, childAt, obtain);
                } else {
                    f10.D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((f) getChildAt(i11).getLayoutParams()).m();
        }
        this.f3052o = null;
        this.f3049l = false;
    }

    private static int L(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    private static int M(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0 ? i10 | 48 : i10;
    }

    private static int N(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    private void O(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f3072i;
        if (i11 != i10) {
            v0.b0(view, i10 - i11);
            fVar.f3072i = i10;
        }
    }

    private void P(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f3073j;
        if (i11 != i10) {
            v0.c0(view, i10 - i11);
            fVar.f3073j = i10;
        }
    }

    private void R() {
        if (!v0.A(this)) {
            v0.F0(this, null);
            return;
        }
        if (this.f3060w == null) {
            this.f3060w = new a();
        }
        v0.F0(this, this.f3060w);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect b10 = C.b();
        return b10 == null ? new Rect() : b10;
    }

    private static int c(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
    }

    private void d(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i10 + max, i11 + max2);
    }

    private g3 e(g3 g3Var) {
        c f10;
        if (g3Var.n()) {
            return g3Var;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (v0.A(childAt) && (f10 = ((f) childAt.getLayoutParams()).f()) != null) {
                g3Var = f10.f(this, childAt, g3Var);
                if (g3Var.n()) {
                    break;
                }
            }
        }
        return g3Var;
    }

    private void p(View view, int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int b10 = androidx.core.view.i.b(L(fVar.f3066c), i10);
        int b11 = androidx.core.view.i.b(M(fVar.f3067d), i10);
        int i13 = b10 & 7;
        int i14 = b10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int i15 = b11 & 7;
        int i16 = b11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int width = i15 != 1 ? i15 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i16 != 16 ? i16 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i13 == 1) {
            width -= i11 / 2;
        } else if (i13 != 5) {
            width -= i11;
        }
        if (i14 == 16) {
            height -= i12 / 2;
        } else if (i14 != 80) {
            height -= i12;
        }
        rect2.set(width, height, i11 + width, i12 + height);
    }

    private int q(int i10) {
        StringBuilder sb;
        int[] iArr = this.f3051n;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i10);
        } else if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        } else {
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i10);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    private void t(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator<View> comparator = B;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean u(View view) {
        return this.f3043f.j(view);
    }

    private void w(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        Rect a10 = a();
        a10.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f3056s != null && v0.A(this) && !v0.A(view)) {
            a10.left += this.f3056s.i();
            a10.top += this.f3056s.k();
            a10.right -= this.f3056s.j();
            a10.bottom -= this.f3056s.h();
        }
        Rect a11 = a();
        androidx.core.view.i.a(M(fVar.f3066c), view.getMeasuredWidth(), view.getMeasuredHeight(), a10, a11, i10);
        view.layout(a11.left, a11.top, a11.right, a11.bottom);
        I(a10);
        I(a11);
    }

    private void x(View view, View view2, int i10) {
        Rect a10 = a();
        Rect a11 = a();
        try {
            n(view2, a10);
            o(view, i10, a10, a11);
            view.layout(a11.left, a11.top, a11.right, a11.bottom);
        } finally {
            I(a10);
            I(a11);
        }
    }

    private void y(View view, int i10, int i11) {
        f fVar = (f) view.getLayoutParams();
        int b10 = androidx.core.view.i.b(N(fVar.f3066c), i11);
        int i12 = b10 & 7;
        int i13 = b10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int q10 = q(i10) - measuredWidth;
        int i14 = 0;
        if (i12 == 1) {
            q10 += measuredWidth / 2;
        } else if (i12 == 5) {
            q10 += measuredWidth;
        }
        if (i13 == 16) {
            i14 = 0 + (measuredHeight / 2);
        } else if (i13 == 80) {
            i14 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(q10, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i14, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void z(View view, Rect rect, int i10) {
        boolean z9;
        boolean z10;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (v0.V(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c f10 = fVar.f();
            Rect a10 = a();
            Rect a11 = a();
            a11.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (f10 == null || !f10.b(this, view, a10)) {
                a10.set(a11);
            } else if (!a11.contains(a10)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a10.toShortString() + " | Bounds:" + a11.toShortString());
            }
            I(a11);
            if (a10.isEmpty()) {
                I(a10);
                return;
            }
            int b10 = androidx.core.view.i.b(fVar.f3071h, i10);
            boolean z11 = true;
            if ((b10 & 48) != 48 || (i15 = (a10.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f3073j) >= (i16 = rect.top)) {
                z9 = false;
            } else {
                P(view, i16 - i15);
                z9 = true;
            }
            if ((b10 & 80) == 80 && (height = ((getHeight() - a10.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f3073j) < (i14 = rect.bottom)) {
                P(view, height - i14);
                z9 = true;
            }
            if (!z9) {
                P(view, 0);
            }
            if ((b10 & 3) != 3 || (i12 = (a10.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f3072i) >= (i13 = rect.left)) {
                z10 = false;
            } else {
                O(view, i13 - i12);
                z10 = true;
            }
            if ((b10 & 5) != 5 || (width = ((getWidth() - a10.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f3072i) >= (i11 = rect.right)) {
                z11 = z10;
            } else {
                O(view, width - i11);
            }
            if (!z11) {
                O(view, 0);
            }
            I(a10);
        }
    }

    void A(View view, int i10) {
        c f10;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f3074k != null) {
            Rect a10 = a();
            Rect a11 = a();
            Rect a12 = a();
            n(fVar.f3074k, a10);
            boolean z9 = false;
            k(view, false, a11);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            p(view, i10, a10, a12, fVar, measuredWidth, measuredHeight);
            z9 = (a12.left == a11.left && a12.top == a11.top) ? true : true;
            d(fVar, a12, measuredWidth, measuredHeight);
            int i11 = a12.left - a11.left;
            int i12 = a12.top - a11.top;
            if (i11 != 0) {
                v0.b0(view, i11);
            }
            if (i12 != 0) {
                v0.c0(view, i12);
            }
            if (z9 && (f10 = fVar.f()) != null) {
                f10.h(this, view, fVar.f3074k);
            }
            I(a10);
            I(a11);
            I(a12);
        }
    }

    final void B(int i10) {
        boolean z9;
        int D = v0.D(this);
        int size = this.f3042e.size();
        Rect a10 = a();
        Rect a11 = a();
        Rect a12 = a();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f3042e.get(i11);
            f fVar = (f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (fVar.f3075l == this.f3042e.get(i12)) {
                        A(view, D);
                    }
                }
                k(view, true, a11);
                if (fVar.f3070g != 0 && !a11.isEmpty()) {
                    int b10 = androidx.core.view.i.b(fVar.f3070g, D);
                    int i13 = b10 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                    if (i13 == 48) {
                        a10.top = Math.max(a10.top, a11.bottom);
                    } else if (i13 == 80) {
                        a10.bottom = Math.max(a10.bottom, getHeight() - a11.top);
                    }
                    int i14 = b10 & 7;
                    if (i14 == 3) {
                        a10.left = Math.max(a10.left, a11.right);
                    } else if (i14 == 5) {
                        a10.right = Math.max(a10.right, getWidth() - a11.left);
                    }
                }
                if (fVar.f3071h != 0 && view.getVisibility() == 0) {
                    z(view, a10, D);
                }
                if (i10 != 2) {
                    r(view, a12);
                    if (!a12.equals(a11)) {
                        H(view, a11);
                    }
                }
                for (int i15 = i11 + 1; i15 < size; i15++) {
                    View view2 = this.f3042e.get(i15);
                    f fVar2 = (f) view2.getLayoutParams();
                    c f10 = fVar2.f();
                    if (f10 != null && f10.e(this, view2, view)) {
                        if (i10 == 0 && fVar2.g()) {
                            fVar2.k();
                        } else {
                            if (i10 != 2) {
                                z9 = f10.h(this, view2, view);
                            } else {
                                f10.i(this, view2, view);
                                z9 = true;
                            }
                            if (i10 == 1) {
                                fVar2.p(z9);
                            }
                        }
                    }
                }
            }
        }
        I(a10);
        I(a11);
        I(a12);
    }

    public void C(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f3074k;
        if (view2 != null) {
            x(view, view2, i10);
            return;
        }
        int i11 = fVar.f3068e;
        if (i11 >= 0) {
            y(view, i11, i10);
        } else {
            w(view, i10);
        }
    }

    public void D(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    void H(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void J() {
        if (this.f3050m && this.f3054q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3054q);
        }
        this.f3055r = false;
    }

    final g3 Q(g3 g3Var) {
        if (w0.c.a(this.f3056s, g3Var)) {
            return g3Var;
        }
        this.f3056s = g3Var;
        boolean z9 = true;
        boolean z10 = g3Var != null && g3Var.k() > 0;
        this.f3057t = z10;
        setWillNotDraw((z10 || getBackground() != null) ? false : false);
        g3 e10 = e(g3Var);
        requestLayout();
        return e10;
    }

    void b() {
        if (this.f3050m) {
            if (this.f3054q == null) {
                this.f3054q = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3054q);
        }
        this.f3055r = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f3064a;
        if (cVar != null) {
            float d10 = cVar.d(this, view);
            if (d10 > 0.0f) {
                if (this.f3046i == null) {
                    this.f3046i = new Paint();
                }
                this.f3046i.setColor(fVar.f3064a.c(this, view));
                this.f3046i.setAlpha(c(Math.round(d10 * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f3046i);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3058u;
        boolean z9 = false;
        if (drawable != null && drawable.isStateful()) {
            z9 = false | drawable.setState(drawableState);
        }
        if (z9) {
            invalidate();
        }
    }

    public void f(View view) {
        List g10 = this.f3043f.g(view);
        if (g10 == null || g10.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < g10.size(); i10++) {
            View view2 = (View) g10.get(i10);
            c f10 = ((f) view2.getLayoutParams()).f();
            if (f10 != null) {
                f10.h(this, view2, view);
            }
        }
    }

    void g() {
        int childCount = getChildCount();
        boolean z9 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (u(getChildAt(i10))) {
                z9 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z9 != this.f3055r) {
            if (z9) {
                b();
            } else {
                J();
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        G();
        return Collections.unmodifiableList(this.f3042e);
    }

    public final g3 getLastWindowInsets() {
        return this.f3056s;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3061x.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f3058u;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: h */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: i */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: j */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void k(View view, boolean z9, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z9) {
            n(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> l(View view) {
        List<View> h10 = this.f3043f.h(view);
        this.f3045h.clear();
        if (h10 != null) {
            this.f3045h.addAll(h10);
        }
        return this.f3045h;
    }

    public List<View> m(View view) {
        List g10 = this.f3043f.g(view);
        this.f3045h.clear();
        if (g10 != null) {
            this.f3045h.addAll(g10);
        }
        return this.f3045h;
    }

    void n(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void o(View view, int i10, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        p(view, i10, rect, rect2, fVar, measuredWidth, measuredHeight);
        d(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        K(false);
        if (this.f3055r) {
            if (this.f3054q == null) {
                this.f3054q = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f3054q);
        }
        if (this.f3056s == null && v0.A(this)) {
            v0.o0(this);
        }
        this.f3050m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        K(false);
        if (this.f3055r && this.f3054q != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f3054q);
        }
        View view = this.f3053p;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f3050m = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f3057t || this.f3058u == null) {
            return;
        }
        g3 g3Var = this.f3056s;
        int k10 = g3Var != null ? g3Var.k() : 0;
        if (k10 > 0) {
            this.f3058u.setBounds(0, 0, getWidth(), k10);
            this.f3058u.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            K(true);
        }
        boolean F = F(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            K(true);
        }
        return F;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        c f10;
        int D = v0.D(this);
        int size = this.f3042e.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = this.f3042e.get(i14);
            if (view.getVisibility() != 8 && ((f10 = ((f) view.getLayoutParams()).f()) == null || !f10.l(this, view, D))) {
                C(view, D);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
        if (r0.m(r30, r20, r11, r21, r23, 0) == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        c f10;
        f fVar;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        G();
        g();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int D = v0.D(this);
        boolean z9 = D == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i22 = paddingLeft + paddingRight;
        int i23 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z10 = this.f3056s != null && v0.A(this);
        int size3 = this.f3042e.size();
        int i24 = suggestedMinimumWidth;
        int i25 = suggestedMinimumHeight;
        int i26 = 0;
        int i27 = 0;
        while (i27 < size3) {
            View view = this.f3042e.get(i27);
            if (view.getVisibility() == 8) {
                i20 = i27;
                i17 = size3;
                i18 = paddingLeft;
            } else {
                f fVar2 = (f) view.getLayoutParams();
                int i28 = fVar2.f3068e;
                if (i28 < 0 || mode == 0) {
                    i12 = i26;
                } else {
                    int q10 = q(i28);
                    int b10 = androidx.core.view.i.b(N(fVar2.f3066c), D) & 7;
                    i12 = i26;
                    if ((b10 == 3 && !z9) || (b10 == 5 && z9)) {
                        i13 = Math.max(0, (size - paddingRight) - q10);
                    } else if ((b10 == 5 && !z9) || (b10 == 3 && z9)) {
                        i13 = Math.max(0, q10 - paddingLeft);
                    }
                    if (z10 || v0.A(view)) {
                        i14 = i10;
                        i15 = i11;
                    } else {
                        i14 = View.MeasureSpec.makeMeasureSpec(size - (this.f3056s.i() + this.f3056s.j()), mode);
                        i15 = View.MeasureSpec.makeMeasureSpec(size2 - (this.f3056s.k() + this.f3056s.h()), mode2);
                    }
                    f10 = fVar2.f();
                    if (f10 == null) {
                        fVar = fVar2;
                        i19 = i12;
                        i20 = i27;
                        i16 = i25;
                        i18 = paddingLeft;
                        i21 = i24;
                        i17 = size3;
                    } else {
                        fVar = fVar2;
                        i16 = i25;
                        i17 = size3;
                        i18 = paddingLeft;
                        i19 = i12;
                        i20 = i27;
                        i21 = i24;
                    }
                    D(view, i14, i13, i15, 0);
                    f fVar3 = fVar;
                    int max = Math.max(i21, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar3).leftMargin + ((ViewGroup.MarginLayoutParams) fVar3).rightMargin);
                    int max2 = Math.max(i16, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar3).topMargin + ((ViewGroup.MarginLayoutParams) fVar3).bottomMargin);
                    i26 = View.combineMeasuredStates(i19, view.getMeasuredState());
                    i24 = max;
                    i25 = max2;
                }
                i13 = 0;
                if (z10) {
                }
                i14 = i10;
                i15 = i11;
                f10 = fVar2.f();
                if (f10 == null) {
                }
                D(view, i14, i13, i15, 0);
                f fVar32 = fVar;
                int max3 = Math.max(i21, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar32).leftMargin + ((ViewGroup.MarginLayoutParams) fVar32).rightMargin);
                int max22 = Math.max(i16, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar32).topMargin + ((ViewGroup.MarginLayoutParams) fVar32).bottomMargin);
                i26 = View.combineMeasuredStates(i19, view.getMeasuredState());
                i24 = max3;
                i25 = max22;
            }
            i27 = i20 + 1;
            paddingLeft = i18;
            size3 = i17;
        }
        int i29 = i26;
        setMeasuredDimension(View.resolveSizeAndState(i24, i10, (-16777216) & i29), View.resolveSizeAndState(i25, i11, i29 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z9) {
        c f12;
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (f12 = fVar.f()) != null) {
                    z10 |= f12.n(this, childAt, view, f10, f11, z9);
                }
            }
        }
        if (z10) {
            B(1);
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        c f12;
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (f12 = fVar.f()) != null) {
                    z9 |= f12.o(this, childAt, view, f10, f11);
                }
            }
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // androidx.core.view.i0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        c f10;
        int childCount = getChildCount();
        boolean z9 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i12) && (f10 = fVar.f()) != null) {
                    int[] iArr2 = this.f3047j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f10.q(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f3047j;
                    i13 = i10 > 0 ? Math.max(i13, iArr3[0]) : Math.min(i13, iArr3[0]);
                    int[] iArr4 = this.f3047j;
                    i14 = i11 > 0 ? Math.max(i14, iArr4[1]) : Math.min(i14, iArr4[1]);
                    z9 = true;
                }
            }
        }
        iArr[0] = i13;
        iArr[1] = i14;
        if (z9) {
            B(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    @Override // androidx.core.view.i0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f3048k);
    }

    @Override // androidx.core.view.j0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        c f10;
        int childCount = getChildCount();
        boolean z9 = false;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i14) && (f10 = fVar.f()) != null) {
                    int[] iArr2 = this.f3047j;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f10.t(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f3047j;
                    i15 = i12 > 0 ? Math.max(i15, iArr3[0]) : Math.min(i15, iArr3[0]);
                    i16 = i13 > 0 ? Math.max(i16, this.f3047j[1]) : Math.min(i16, this.f3047j[1]);
                    z9 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i15;
        iArr[1] = iArr[1] + i16;
        if (z9) {
            B(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // androidx.core.view.i0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        c f10;
        this.f3061x.c(view, view2, i10, i11);
        this.f3053p = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i11) && (f10 = fVar.f()) != null) {
                f10.v(this, childAt, view, view2, i10, i11);
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        SparseArray<Parcelable> sparseArray = hVar.f3083g;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            c f10 = s(childAt).f();
            if (id != -1 && f10 != null && (parcelable2 = sparseArray.get(id)) != null) {
                f10.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable y9;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            c f10 = ((f) childAt.getLayoutParams()).f();
            if (id != -1 && f10 != null && (y9 = f10.y(this, childAt)) != null) {
                sparseArray.append(id, y9);
            }
        }
        hVar.f3083g = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // androidx.core.view.i0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z9 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c f10 = fVar.f();
                if (f10 != null) {
                    boolean A2 = f10.A(this, childAt, view, view2, i10, i11);
                    z9 |= A2;
                    fVar.r(i11, A2);
                } else {
                    fVar.r(i11, false);
                }
            }
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // androidx.core.view.i0
    public void onStopNestedScroll(View view, int i10) {
        this.f3061x.e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i10)) {
                c f10 = fVar.f();
                if (f10 != null) {
                    f10.C(this, childAt, view, i10);
                }
                fVar.l(i10);
                fVar.k();
            }
        }
        this.f3053p = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r3 != false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean D;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3052o == null) {
            z9 = F(motionEvent, 1);
        } else {
            z9 = false;
        }
        c f10 = ((f) this.f3052o.getLayoutParams()).f();
        if (f10 != null) {
            D = f10.D(this, this.f3052o, motionEvent);
            motionEvent2 = null;
            if (this.f3052o != null) {
                D |= super.onTouchEvent(motionEvent);
            } else if (z9) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                K(false);
            }
            return D;
        }
        D = false;
        motionEvent2 = null;
        if (this.f3052o != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        K(false);
        return D;
    }

    void r(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        c f10 = ((f) view.getLayoutParams()).f();
        if (f10 == null || !f10.w(this, view, rect, z9)) {
            return super.requestChildRectangleOnScreen(view, rect, z9);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        super.requestDisallowInterceptTouchEvent(z9);
        if (!z9 || this.f3049l) {
            return;
        }
        K(false);
        this.f3049l = true;
    }

    f s(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f3065b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.o(behavior);
            } else {
                d dVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (d) cls.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.o(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e10) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                    }
                }
            }
            fVar.f3065b = true;
        }
        return fVar;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z9) {
        super.setFitsSystemWindows(z9);
        R();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f3059v = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f3058u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f3058u = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f3058u.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f3058u, v0.D(this));
                this.f3058u.setVisible(getVisibility() == 0, false);
                this.f3058u.setCallback(this);
            }
            v0.i0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? androidx.core.content.a.d(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z9 = i10 == 0;
        Drawable drawable = this.f3058u;
        if (drawable == null || drawable.isVisible() == z9) {
            return;
        }
        this.f3058u.setVisible(z9, false);
    }

    public boolean v(View view, int i10, int i11) {
        Rect a10 = a();
        n(view, a10);
        try {
            return a10.contains(i10, i11);
        } finally {
            I(a10);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3058u;
    }
}
