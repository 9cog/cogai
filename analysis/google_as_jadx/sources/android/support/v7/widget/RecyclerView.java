package android.support.v7.widget;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.android.as.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements wa {
    public static final /* synthetic */ int W = 0;
    public EdgeEffect A;
    public EdgeEffect B;
    public EdgeEffect C;
    public EdgeEffect D;
    public kt E;
    public float F;
    public float G;
    public final lj H;
    public jp I;
    public jn J;
    public final lh K;
    public List L;
    public boolean M;
    public boolean N;
    public boolean O;
    public lm P;
    public final int[] Q;
    final List R;
    boolean S;
    vv T;
    public final abs U;
    bdx V;
    private Runnable aA;
    private boolean aB;
    private int aC;
    private int aD;
    private final vw aE;
    private kr aF;
    private bvf aG;
    private pac aH;
    private final pac aI;
    private final float ad;
    private final lc ae;
    private final Rect af;
    private int ag;
    private boolean ah;
    private int ai;
    private final AccessibilityManager aj;
    private int ak;
    private int al;
    private int am;
    private int an;
    private VelocityTracker ao;
    private int ap;
    private int aq;
    private int ar;
    private int as;
    private int at;
    private final int au;
    private final int av;
    private boolean aw;
    private final int[] ax;
    private final int[] ay;
    private final int[] az;
    public final la e;
    public le f;
    public gw g;
    public ik h;
    public boolean i;
    public final Runnable j;
    public final Rect k;
    public final RectF l;
    public kp m;
    public kw n;
    public final List o;
    public final ArrayList p;
    public final ArrayList q;
    public ky r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    boolean z;
    private static final int[] aa = {16843830};
    private static final float ab = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean a = true;
    public static final boolean b = true;
    private static final Class[] ac = {Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
    public static final Interpolator c = new kn();
    static final li d = new li();

    public RecyclerView(Context context) {
        this(context, null);
    }

    public static void G(View view, Rect rect) {
        kx kxVar = (kx) view.getLayoutParams();
        Rect rect2 = kxVar.d;
        rect.set((view.getLeft() - rect2.left) - kxVar.leftMargin, (view.getTop() - rect2.top) - kxVar.topMargin, view.getRight() + rect2.right + kxVar.rightMargin, view.getBottom() + rect2.bottom + kxVar.bottomMargin);
    }

    private final int a(int i, float f) {
        float width = i / getWidth();
        float height = f / getHeight();
        EdgeEffect edgeEffect = this.A;
        float f2 = 0.0f;
        if (edgeEffect != null && yf.a(edgeEffect) != 0.0f) {
            if (canScrollHorizontally(-1)) {
                this.A.onRelease();
            } else {
                float f3 = -yf.b(this.A, -width, 1.0f - height);
                if (yf.a(this.A) == 0.0f) {
                    this.A.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.C;
            if (edgeEffect2 != null && yf.a(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.C.onRelease();
                } else {
                    float b2 = yf.b(this.C, width, height);
                    if (yf.a(this.C) == 0.0f) {
                        this.C.onRelease();
                    }
                    f2 = b2;
                }
                invalidate();
            }
        }
        return Math.round(f2 * getWidth());
    }

    private final void aA() {
        boolean z;
        EdgeEffect edgeEffect = this.A;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.A.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.B;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.B.isFinished();
        }
        EdgeEffect edgeEffect3 = this.C;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.C.isFinished();
        }
        EdgeEffect edgeEffect4 = this.D;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.D.isFinished();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    private final void aB(View view, View view2) {
        View view3;
        boolean z;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        this.k.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof kx) {
            kx kxVar = (kx) layoutParams;
            if (!kxVar.e) {
                Rect rect = kxVar.d;
                this.k.left -= rect.left;
                this.k.right += rect.right;
                this.k.top -= rect.top;
                this.k.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.k);
            offsetRectIntoDescendantCoords(view, this.k);
        } else {
            view2 = null;
        }
        kw kwVar = this.n;
        Rect rect2 = this.k;
        boolean z2 = !this.u;
        if (view2 == null) {
            z = true;
        } else {
            z = false;
        }
        kwVar.aY(this, view, rect2, z2, z);
    }

    private final void aC() {
        lh lhVar = this.K;
        lhVar.m = -1L;
        lhVar.l = -1;
        lhVar.n = -1;
    }

    private final void aD() {
        VelocityTracker velocityTracker = this.ao;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        aa(0);
        aA();
    }

    private final void aE(int i) {
        boolean V = this.n.V();
        int i2 = V;
        if (this.n.W()) {
            i2 = (V ? 1 : 0) | 2;
        }
        ap(i2, i);
    }

    private final void aF() {
        lg lgVar;
        this.H.d();
        kw kwVar = this.n;
        if (kwVar != null && (lgVar = kwVar.t) != null) {
            lgVar.c();
        }
    }

    private final boolean aG(MotionEvent motionEvent) {
        ArrayList arrayList = this.q;
        int action = motionEvent.getAction();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ky kyVar = (ky) this.q.get(i);
            if (kyVar.k(motionEvent) && action != 3) {
                this.r = kyVar;
                return true;
            }
        }
        return false;
    }

    private final boolean aH() {
        if (this.E != null && this.n.u()) {
            return true;
        }
        return false;
    }

    private final boolean aI(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float a2 = yf.a(edgeEffect) * i2;
        double log = Math.log((Math.abs(-i) * 0.35f) / (this.ad * 0.015f));
        double d2 = ab;
        if (((float) (this.ad * 0.015f * Math.exp((d2 / ((-1.0d) + d2)) * log))) < a2) {
            return true;
        }
        return false;
    }

    private final void aJ(Context context, String str, AttributeSet attributeSet, int i) {
        ClassLoader classLoader;
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = String.valueOf(context.getPackageName()).concat(String.valueOf(trim));
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(trim, false, classLoader).asSubclass(kw.class);
                    try {
                        constructor = asSubclass.getConstructor(ac);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i), 0};
                    } catch (NoSuchMethodException e) {
                        objArr = null;
                        try {
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(a.an(trim, attributeSet, ": Error creating LayoutManager "), e2);
                        }
                    }
                    constructor.setAccessible(true);
                    V((kw) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(a.an(trim, attributeSet, ": Class is not a LayoutManager "), e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(a.an(trim, attributeSet, ": Unable to find LayoutManager "), e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(a.an(trim, attributeSet, ": Cannot access non-public constructor "), e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(a.an(trim, attributeSet, ": Could not instantiate the LayoutManager: "), e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(a.an(trim, attributeSet, ": Could not instantiate the LayoutManager: "), e7);
                }
            }
        }
    }

    private final bvf aK() {
        if (this.aG == null) {
            this.aG = new bvf(this);
        }
        return this.aG;
    }

    public static final int aj(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && yf.a(edgeEffect) != 0.0f) {
            int round = Math.round(((-i2) / 4.0f) * yf.b(edgeEffect, ((-i) * 4.0f) / i2, 0.5f));
            if (round != i) {
                edgeEffect.finish();
            }
            return i - round;
        } else if (i < 0 && edgeEffect2 != null && yf.a(edgeEffect2) != 0.0f) {
            float f = i2;
            int round2 = Math.round((f / 4.0f) * yf.b(edgeEffect2, (i * 4.0f) / f, 0.5f));
            if (round2 != i) {
                edgeEffect2.finish();
            }
            return i - round2;
        } else {
            return i;
        }
    }

    public static final long ak() {
        if (b) {
            return System.nanoTime();
        }
        return 0L;
    }

    private final int at(int i, float f) {
        float height = i / getHeight();
        float width = f / getWidth();
        EdgeEffect edgeEffect = this.B;
        float f2 = 0.0f;
        if (edgeEffect != null && yf.a(edgeEffect) != 0.0f) {
            if (canScrollVertically(-1)) {
                this.B.onRelease();
            } else {
                float f3 = -yf.b(this.B, -height, width);
                if (yf.a(this.B) == 0.0f) {
                    this.B.onRelease();
                }
                f2 = f3;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.D;
            if (edgeEffect2 != null && yf.a(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.D.onRelease();
                } else {
                    float b2 = yf.b(this.D, height, 1.0f - width);
                    if (yf.a(this.D) == 0.0f) {
                        this.D.onRelease();
                    }
                    f2 = b2;
                }
                invalidate();
            }
        }
        return Math.round(f2 * getHeight());
    }

    private final void au() {
        aD();
        W(0);
    }

    private final void av() {
        View view;
        long j;
        int a2;
        mp mpVar;
        View i;
        boolean z = true;
        this.K.b(1);
        F(this.K);
        this.K.i = false;
        Y();
        this.U.i();
        M();
        az();
        lk lkVar = null;
        if (this.aw && hasFocus() && this.m != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view != null && (i = i(view)) != null) {
            lkVar = f(i);
        }
        if (lkVar == null) {
            aC();
        } else {
            lh lhVar = this.K;
            if (this.m.b) {
                j = lkVar.e;
            } else {
                j = -1;
            }
            lhVar.m = j;
            if (this.y) {
                a2 = -1;
            } else if (lkVar.v()) {
                a2 = lkVar.d;
            } else {
                a2 = lkVar.a();
            }
            lhVar.l = a2;
            lh lhVar2 = this.K;
            View view2 = lkVar.a;
            int id = view2.getId();
            while (!view2.isFocused() && (view2 instanceof ViewGroup) && view2.hasFocus()) {
                view2 = ((ViewGroup) view2).getFocusedChild();
                if (view2.getId() != -1) {
                    id = view2.getId();
                }
            }
            lhVar2.n = id;
        }
        lh lhVar3 = this.K;
        lhVar3.h = (lhVar3.j && this.N) ? false : false;
        this.N = false;
        this.M = false;
        lhVar3.g = lhVar3.k;
        lhVar3.e = this.m.b();
        ax(this.ax);
        if (this.K.j) {
            int a3 = this.h.a();
            for (int i2 = 0; i2 < a3; i2++) {
                lk g = g(this.h.e(i2));
                if (!g.A() && (!g.t() || this.m.b)) {
                    kt.j(g);
                    g.d();
                    this.U.r(g, kt.k(g));
                    if (this.K.h && g.y() && !g.v() && !g.A() && !g.t()) {
                        this.U.h(c(g), g);
                    }
                }
            }
        }
        if (this.K.k) {
            int c2 = this.h.c();
            for (int i3 = 0; i3 < c2; i3++) {
                lk g2 = g(this.h.f(i3));
                if (!g2.A() && g2.d == -1) {
                    g2.d = g2.c;
                }
            }
            lh lhVar4 = this.K;
            boolean z2 = lhVar4.f;
            lhVar4.f = false;
            this.n.o(this.e, lhVar4);
            this.K.f = z2;
            for (int i4 = 0; i4 < this.h.a(); i4++) {
                lk g3 = g(this.h.e(i4));
                if (!g3.A() && ((mpVar = (mp) ((qa) this.U.a).get(g3)) == null || (mpVar.a & 4) == 0)) {
                    kt.j(g3);
                    boolean q = g3.q(8192);
                    g3.d();
                    amq k = kt.k(g3);
                    if (q) {
                        aq(g3, k);
                    } else {
                        abs absVar = this.U;
                        mp mpVar2 = (mp) ((qa) absVar.a).get(g3);
                        if (mpVar2 == null) {
                            Object obj = absVar.a;
                            mpVar2 = mp.a();
                            ((qa) obj).put(g3, mpVar2);
                        }
                        mpVar2.a |= 2;
                        mpVar2.c = k;
                    }
                }
            }
            t();
        } else {
            t();
        }
        N();
        Z(false);
        this.K.d = 2;
    }

    private final void aw() {
        boolean z;
        Y();
        M();
        this.K.b(6);
        this.g.e();
        int b2 = this.m.b();
        lh lhVar = this.K;
        lhVar.e = b2;
        lhVar.c = 0;
        if (this.f != null && this.m.t()) {
            Parcelable parcelable = this.f.a;
            if (parcelable != null) {
                this.n.R(parcelable);
            }
            this.f = null;
        }
        lh lhVar2 = this.K;
        lhVar2.g = false;
        this.n.o(this.e, lhVar2);
        lh lhVar3 = this.K;
        lhVar3.f = false;
        if (lhVar3.j && this.E != null) {
            z = true;
        } else {
            z = false;
        }
        lhVar3.j = z;
        lhVar3.d = 4;
        N();
        Z(false);
    }

    private final void ax(int[] iArr) {
        int a2 = this.h.a();
        if (a2 != 0) {
            int i = Integer.MIN_VALUE;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < a2; i3++) {
                lk g = g(this.h.e(i3));
                if (!g.A()) {
                    int c2 = g.c();
                    if (c2 < i2) {
                        i2 = c2;
                    }
                    if (c2 > i) {
                        i = c2;
                    }
                }
            }
            iArr[0] = i2;
            iArr[1] = i;
            return;
        }
        iArr[0] = -1;
        iArr[1] = -1;
    }

    private final void ay(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.an) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.an = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.ar = x;
            this.ap = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.as = y;
            this.aq = y;
        }
    }

    private final void az() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.y) {
            this.g.j();
            if (this.z) {
                this.n.x();
            }
        }
        if (aH()) {
            this.g.g();
        } else {
            this.g.e();
        }
        boolean z4 = true;
        if (!this.M && !this.N) {
            z = false;
        } else {
            z = true;
        }
        lh lhVar = this.K;
        if (this.u && this.E != null && (((z3 = this.y) || z || this.n.u) && (!z3 || this.m.b))) {
            z2 = true;
        } else {
            z2 = false;
        }
        lhVar.j = z2;
        if (!z2 || !z || this.y || !aH()) {
            z4 = false;
        }
        lhVar.k = z4;
    }

    public static lk g(View view) {
        if (view == null) {
            return null;
        }
        return ((kx) view.getLayoutParams()).c;
    }

    public static RecyclerView h(View view) {
        if (view instanceof ViewGroup) {
            if (view instanceof RecyclerView) {
                return (RecyclerView) view;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                RecyclerView h = h(viewGroup.getChildAt(i));
                if (h != null) {
                    return h;
                }
            }
            return null;
        }
        return null;
    }

    public static void s(lk lkVar) {
        WeakReference weakReference = lkVar.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view != lkVar.a) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                } else {
                    return;
                }
            }
            lkVar.b = null;
        }
    }

    public final void A(int i, int i2) {
        this.al++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        List list = this.L;
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                ((kr) this.L.get(size)).c(this);
            }
        }
        this.al--;
    }

    public final void B() {
        if (this.D != null) {
            return;
        }
        EdgeEffect n = this.aF.n(this);
        this.D = n;
        if (this.i) {
            n.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            n.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void C() {
        if (this.A != null) {
            return;
        }
        EdgeEffect n = this.aF.n(this);
        this.A = n;
        if (this.i) {
            n.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            n.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void D() {
        if (this.C != null) {
            return;
        }
        EdgeEffect n = this.aF.n(this);
        this.C = n;
        if (this.i) {
            n.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            n.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void E() {
        if (this.B != null) {
            return;
        }
        EdgeEffect n = this.aF.n(this);
        this.B = n;
        if (this.i) {
            n.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            n.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    final void F(lh lhVar) {
        if (this.am == 2) {
            OverScroller overScroller = this.H.a;
            lhVar.o = overScroller.getFinalX() - overScroller.getCurrX();
            lhVar.p = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        lhVar.o = 0;
        lhVar.p = 0;
    }

    final void H() {
        this.D = null;
        this.B = null;
        this.C = null;
        this.A = null;
    }

    public final void I() {
        if (this.p.size() == 0) {
            return;
        }
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.N("Cannot invalidate item decorations during a scroll or layout");
        }
        K();
        requestLayout();
    }

    public final void J(int i) {
        if (this.n == null) {
            return;
        }
        W(2);
        this.n.S(i);
        awakenScrollBars();
    }

    public final void K() {
        int c2 = this.h.c();
        for (int i = 0; i < c2; i++) {
            ((kx) this.h.f(i).getLayoutParams()).e = true;
        }
        la laVar = this.e;
        int size = laVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            kx kxVar = (kx) ((lk) laVar.c.get(i2)).a.getLayoutParams();
            if (kxVar != null) {
                kxVar.e = true;
            }
        }
    }

    public final void L(int i, int i2, boolean z) {
        int i3;
        int c2 = this.h.c();
        int i4 = 0;
        while (true) {
            i3 = i + i2;
            if (i4 >= c2) {
                break;
            }
            lk g = g(this.h.f(i4));
            if (g != null && !g.A()) {
                int i5 = g.c;
                if (i5 >= i3) {
                    g.k(-i2, z);
                    this.K.f = true;
                } else if (i5 >= i) {
                    g.f(8);
                    g.k(-i2, z);
                    g.c = i - 1;
                    this.K.f = true;
                }
            }
            i4++;
        }
        la laVar = this.e;
        int size = laVar.c.size();
        while (true) {
            size--;
            if (size >= 0) {
                lk lkVar = (lk) laVar.c.get(size);
                if (lkVar != null) {
                    int i6 = lkVar.c;
                    if (i6 >= i3) {
                        lkVar.k(-i2, z);
                    } else if (i6 >= i) {
                        lkVar.f(8);
                        laVar.i(size);
                    }
                }
            } else {
                requestLayout();
                return;
            }
        }
    }

    public final void M() {
        this.ak++;
    }

    final void N() {
        O(true);
    }

    public final void O(boolean z) {
        int i;
        int i2 = this.ak - 1;
        this.ak = i2;
        if (i2 <= 0) {
            this.ak = 0;
            if (z) {
                int i3 = this.ai;
                this.ai = 0;
                if (i3 != 0 && ag()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                for (int size = this.R.size() - 1; size >= 0; size--) {
                    lk lkVar = (lk) this.R.get(size);
                    if (lkVar.a.getParent() == this && !lkVar.A() && (i = lkVar.p) != -1) {
                        lkVar.a.setImportantForAccessibility(i);
                        lkVar.p = -1;
                    }
                }
                this.R.clear();
            }
        }
    }

    public final void P() {
        if (!this.O && this.s) {
            Runnable runnable = this.aA;
            int i = wt.a;
            postOnAnimation(runnable);
            this.O = true;
        }
    }

    public final void Q(boolean z) {
        this.z = z | this.z;
        this.y = true;
        int c2 = this.h.c();
        for (int i = 0; i < c2; i++) {
            lk g = g(this.h.f(i));
            if (g != null && !g.A()) {
                g.f(6);
            }
        }
        K();
        la laVar = this.e;
        int size = laVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            lk lkVar = (lk) laVar.c.get(i2);
            if (lkVar != null) {
                lkVar.f(6);
                lkVar.e(null);
            }
        }
        kp kpVar = laVar.f.m;
        if (kpVar != null && kpVar.b) {
            return;
        }
        laVar.h();
    }

    public final void R() {
        kt ktVar = this.E;
        if (ktVar != null) {
            ktVar.e();
        }
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.aK(this.e);
            this.n.aL(this.e);
        }
        this.e.d();
    }

    public final void S(int i, int i2, int[] iArr) {
        int i3;
        int i4;
        lk lkVar;
        Y();
        M();
        Trace.beginSection("RV Scroll");
        F(this.K);
        if (i != 0) {
            i3 = this.n.d(i, this.e, this.K);
        } else {
            i3 = 0;
        }
        if (i2 != 0) {
            i4 = this.n.e(i2, this.e, this.K);
        } else {
            i4 = 0;
        }
        Trace.endSection();
        int a2 = this.h.a();
        for (int i5 = 0; i5 < a2; i5++) {
            View e = this.h.e(i5);
            lk f = f(e);
            if (f != null && (lkVar = f.i) != null) {
                int left = e.getLeft();
                int top = e.getTop();
                View view = lkVar.a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        N();
        Z(false);
        if (iArr != null) {
            iArr[0] = i3;
            iArr[1] = i4;
        }
    }

    public final void T(lm lmVar) {
        this.P = lmVar;
        wt.g(this, lmVar);
    }

    public void U(kp kpVar) {
        suppressLayout(false);
        kp kpVar2 = this.m;
        if (kpVar2 != null) {
            kpVar2.a.unregisterObserver(this.ae);
            this.m.bd(this);
        }
        R();
        this.g.j();
        kp kpVar3 = this.m;
        this.m = kpVar;
        if (kpVar != null) {
            kpVar.u(this.ae);
            kpVar.bc(this);
        }
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.bk();
        }
        la laVar = this.e;
        kp kpVar4 = this.m;
        laVar.d();
        laVar.f(kpVar3, true);
        ud p = laVar.p();
        if (kpVar3 != null) {
            p.a--;
        }
        if (p.a == 0) {
            for (int i = 0; i < ((SparseArray) p.c).size(); i++) {
                kz kzVar = (kz) ((SparseArray) p.c).valueAt(i);
                ArrayList arrayList = kzVar.a;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ws.d(((lk) arrayList.get(i2)).a);
                }
                kzVar.a.clear();
            }
        }
        if (kpVar4 != null) {
            p.a++;
        }
        laVar.e();
        this.K.f = true;
        Q(false);
        requestLayout();
    }

    public void V(kw kwVar) {
        if (kwVar == this.n) {
            return;
        }
        ab();
        if (this.n != null) {
            kt ktVar = this.E;
            if (ktVar != null) {
                ktVar.e();
            }
            this.n.aK(this.e);
            this.n.aL(this.e);
            this.e.d();
            if (this.s) {
                this.n.bn(this);
            }
            this.n.aU(null);
            this.n = null;
        } else {
            this.e.d();
        }
        ik ikVar = this.h;
        ikVar.a.d();
        int size = ikVar.b.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ikVar.e.K((View) ikVar.b.get(size));
            ikVar.b.remove(size);
        }
        pac pacVar = ikVar.e;
        int H = pacVar.H();
        for (int i = 0; i < H; i++) {
            View J = pacVar.J(i);
            ((RecyclerView) pacVar.a).x(J);
            J.clearAnimation();
        }
        ((RecyclerView) pacVar.a).removeAllViews();
        this.n = kwVar;
        if (kwVar != null) {
            if (kwVar.s == null) {
                this.n.aU(this);
                if (this.s) {
                    this.n.ba();
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + kwVar + " is already attached to a RecyclerView:" + kwVar.s.j());
            }
        }
        this.e.n();
        requestLayout();
    }

    public final void W(int i) {
        if (i != this.am) {
            this.am = i;
            if (i != 2) {
                aF();
            }
            kw kwVar = this.n;
            if (kwVar != null) {
                kwVar.aJ(i);
            }
            List list = this.L;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        kr krVar = (kr) this.L.get(size);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void X(int i) {
        if (this.w) {
            return;
        }
        kw kwVar = this.n;
        if (kwVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            kwVar.aj(this, i);
        }
    }

    public final void Y() {
        int i = this.ag + 1;
        this.ag = i;
        if (i == 1 && !this.w) {
            this.v = false;
        }
    }

    public final void Z(boolean z) {
        int i = this.ag;
        if (i <= 0) {
            this.ag = 1;
            i = 1;
        }
        if (!z && !this.w) {
            this.v = false;
        }
        if (i == 1) {
            if (z && this.v && !this.w && this.n != null && this.m != null) {
                y();
            }
            if (!this.w) {
                this.v = false;
            }
        }
        this.ag--;
    }

    public final void aa(int i) {
        aK().b(i);
    }

    public final void ab() {
        W(0);
        aF();
    }

    public final boolean ad(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return aK().e(i, i2, iArr, iArr2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ae(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int max;
        int max2;
        float f;
        float f2;
        boolean z;
        kw kwVar = this.n;
        if (kwVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.w) {
            return false;
        } else {
            boolean V = kwVar.V();
            boolean W2 = kwVar.W();
            if (!V || Math.abs(i) < i3) {
                i = 0;
            }
            if (!W2 || Math.abs(i2) < i3) {
                i2 = 0;
            }
            if (i == 0) {
                if (i2 == 0) {
                    return false;
                }
                i = 0;
            }
            if (i != 0) {
                EdgeEffect edgeEffect = this.A;
                if (edgeEffect != null && yf.a(edgeEffect) != 0.0f) {
                    int i7 = -i;
                    if (aI(this.A, i7, getWidth())) {
                        this.A.onAbsorb(i7);
                        i = 0;
                    }
                    i5 = i;
                    i = 0;
                } else {
                    EdgeEffect edgeEffect2 = this.C;
                    if (edgeEffect2 != null && yf.a(edgeEffect2) != 0.0f) {
                        if (aI(this.C, i, getWidth())) {
                            this.C.onAbsorb(i);
                            i = 0;
                        }
                        i5 = i;
                        i = 0;
                    }
                }
                if (i2 != 0) {
                    EdgeEffect edgeEffect3 = this.B;
                    if (edgeEffect3 != null && yf.a(edgeEffect3) != 0.0f) {
                        int i8 = -i2;
                        if (aI(this.B, i8, getHeight())) {
                            this.B.onAbsorb(i8);
                            i2 = 0;
                        }
                        i6 = 0;
                    } else {
                        EdgeEffect edgeEffect4 = this.D;
                        if (edgeEffect4 != null && yf.a(edgeEffect4) != 0.0f) {
                            if (aI(this.D, i2, getHeight())) {
                                this.D.onAbsorb(i2);
                                i2 = 0;
                            }
                            i6 = 0;
                        }
                    }
                    if (i5 == 0) {
                        if (i2 != 0) {
                            i5 = 0;
                        } else {
                            max2 = 0;
                            max = 0;
                            if (i == 0) {
                                if (i6 == 0) {
                                    if (max == 0 && max2 == 0) {
                                        return false;
                                    }
                                    return true;
                                }
                                i = 0;
                            }
                            f = i;
                            f2 = i6;
                            if (!dispatchNestedPreFling(f, f2)) {
                                if (!V && !W2) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                dispatchNestedFling(f, f2, z);
                                if (z) {
                                    int i9 = -i4;
                                    aE(1);
                                    this.H.a(Math.max(i9, Math.min(i, i4)), Math.max(i9, Math.min(i6, i4)));
                                    return true;
                                }
                            }
                            return false;
                        }
                    }
                    int i10 = -i4;
                    max = Math.max(i10, Math.min(i5, i4));
                    max2 = Math.max(i10, Math.min(i2, i4));
                    aE(1);
                    this.H.a(max, max2);
                    if (i == 0) {
                    }
                    f = i;
                    f2 = i6;
                    if (!dispatchNestedPreFling(f, f2)) {
                    }
                    return false;
                }
                i6 = i2;
                i2 = 0;
                if (i5 == 0) {
                }
                int i102 = -i4;
                max = Math.max(i102, Math.min(i5, i4));
                max2 = Math.max(i102, Math.min(i2, i4));
                aE(1);
                this.H.a(max, max2);
                if (i == 0) {
                }
                f = i;
                f2 = i6;
                if (!dispatchNestedPreFling(f, f2)) {
                }
                return false;
            }
            i5 = 0;
            if (i2 != 0) {
            }
            i6 = i2;
            i2 = 0;
            if (i5 == 0) {
            }
            int i1022 = -i4;
            max = Math.max(i1022, Math.min(i5, i4));
            max2 = Math.max(i1022, Math.min(i2, i4));
            aE(1);
            this.H.a(max, max2);
            if (i == 0) {
            }
            f = i;
            f2 = i6;
            if (!dispatchNestedPreFling(f, f2)) {
            }
            return false;
        }
    }

    public final boolean af() {
        if (this.u && !this.y && !this.g.l()) {
            return false;
        }
        return true;
    }

    public final boolean ag() {
        AccessibilityManager accessibilityManager = this.aj;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            return true;
        }
        return false;
    }

    public final boolean ah() {
        if (this.ak > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0183, code lost:
        if (r7 == 0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean ai(int i, int i2, int i3, int i4, MotionEvent motionEvent, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        int i12;
        float f;
        boolean z2;
        v();
        if (this.m != null) {
            int[] iArr = this.Q;
            iArr[0] = 0;
            iArr[1] = 0;
            S(i, i2, iArr);
            int[] iArr2 = this.Q;
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            i7 = i14;
            i6 = i13;
            i8 = i - i13;
            i9 = i2 - i14;
        } else {
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if (!this.p.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.Q;
        iArr3[0] = 0;
        iArr3[1] = 0;
        int i15 = i6;
        int i16 = i7;
        z(i6, i7, i8, i9, this.ay, i5, iArr3);
        int[] iArr4 = this.Q;
        int i17 = iArr4[0];
        int i18 = i8 - i17;
        int i19 = iArr4[1];
        int i20 = i9 - i19;
        if (i17 == 0 && i19 == 0) {
            z = false;
        } else {
            z = true;
        }
        int i21 = this.ar;
        int[] iArr5 = this.ay;
        int i22 = iArr5[0];
        this.ar = i21 - i22;
        int i23 = this.as;
        int i24 = iArr5[1];
        this.as = i23 - i24;
        int[] iArr6 = this.az;
        iArr6[0] = iArr6[0] + i22;
        iArr6[1] = iArr6[1] + i24;
        if (motionEvent != null) {
            if (i15 != 0) {
                this.V.B(motionEvent.getDeviceId(), motionEvent.getSource(), i3, i15);
            }
            i10 = i16;
            if (i10 != 0) {
                this.V.B(motionEvent.getDeviceId(), motionEvent.getSource(), i4, i10);
            }
        } else {
            i10 = i16;
        }
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !wl.j(motionEvent, 8194)) {
                float x = motionEvent.getX();
                float f2 = i18;
                float y = motionEvent.getY();
                float f3 = i20;
                if (f2 < 0.0f) {
                    C();
                    yf.b(this.A, (-f2) / getWidth(), 1.0f - (y / getHeight()));
                    this.V.A(motionEvent.getDeviceId(), motionEvent.getSource(), i3, true);
                } else if (f2 > 0.0f) {
                    D();
                    yf.b(this.C, f2 / getWidth(), y / getHeight());
                    this.V.A(motionEvent.getDeviceId(), motionEvent.getSource(), i3, false);
                } else {
                    f = 0.0f;
                    z2 = false;
                    if (f3 >= f) {
                        E();
                        yf.b(this.B, (-f3) / getHeight(), x / getWidth());
                        this.V.A(motionEvent.getDeviceId(), motionEvent.getSource(), i4, true);
                    } else {
                        int i25 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
                        if (i25 > 0) {
                            B();
                            yf.b(this.D, f3 / getHeight(), 1.0f - (x / getWidth()));
                            this.V.A(motionEvent.getDeviceId(), motionEvent.getSource(), i4, false);
                        } else if (!z2) {
                            if (f2 == 0.0f) {
                            }
                        }
                    }
                    postInvalidateOnAnimation();
                    if (wl.j(motionEvent, 4194304)) {
                        aA();
                    }
                }
                f = 0.0f;
                z2 = true;
                if (f3 >= f) {
                }
                postInvalidateOnAnimation();
                if (wl.j(motionEvent, 4194304)) {
                }
            }
            u(i, i2);
        }
        if (i15 == 0) {
            if (i10 != 0) {
                i11 = 0;
            } else {
                i12 = 0;
                if (!awakenScrollBars()) {
                    invalidate();
                }
                if (z && i12 == 0 && i10 == 0) {
                    return false;
                }
                return true;
            }
        } else {
            i11 = i15;
        }
        A(i11, i10);
        i12 = i11;
        if (!awakenScrollBars()) {
        }
        return z ? true : true;
    }

    public final void al(lk lkVar, int i) {
        if (ah()) {
            lkVar.p = i;
            this.R.add(lkVar);
            return;
        }
        lkVar.a.setImportantForAccessibility(i);
    }

    public final void am() {
        kt ktVar = this.E;
        if (ktVar != null) {
            ktVar.e();
            this.E.m = null;
        }
        this.E = null;
    }

    public final void an(int i, int i2) {
        ao(i, i2, false);
    }

    public final void ao(int i, int i2, boolean z) {
        kw kwVar = this.n;
        if (kwVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.w) {
            int i3 = 0;
            if (true != kwVar.V()) {
                i = 0;
            }
            if (true != kwVar.W()) {
                i2 = 0;
            }
            if (i == 0) {
                if (i2 != 0) {
                    i = 0;
                } else {
                    return;
                }
            }
            if (z) {
                if (i != 0) {
                    i3 = 1;
                }
                if (i2 != 0) {
                    i3 |= 2;
                }
                ap(i3, 1);
            }
            this.H.c(i, i2, Integer.MIN_VALUE, null);
        }
    }

    public final void ap(int i, int i2) {
        aK().i(i, i2);
    }

    public final void aq(lk lkVar, amq amqVar) {
        lkVar.m(0, 8192);
        if (this.K.h && lkVar.y() && !lkVar.v() && !lkVar.A()) {
            this.U.h(c(lkVar), lkVar);
        }
        this.U.r(lkVar, amqVar);
    }

    public final void ar(kr krVar) {
        if (this.L == null) {
            this.L = new ArrayList();
        }
        this.L.add(krVar);
    }

    public final void as(kr krVar) {
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.N("Cannot add item decoration during a scroll  or layout");
        }
        if (this.p.isEmpty()) {
            setWillNotDraw(false);
        }
        this.p.add(krVar);
        K();
        requestLayout();
    }

    public final int b(lk lkVar) {
        int i;
        if (lkVar.q(524) || !lkVar.s()) {
            return -1;
        }
        gw gwVar = this.g;
        int i2 = lkVar.c;
        int size = gwVar.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            gv gvVar = (gv) gwVar.a.get(i3);
            int i4 = gvVar.a;
            if (i4 != 1) {
                if (i4 == 2 && (i = gvVar.b) <= i2) {
                    int i5 = gvVar.d;
                    if (i + i5 > i2) {
                        return -1;
                    }
                    i2 -= i5;
                }
            } else if (gvVar.b <= i2) {
                i2 += gvVar.d;
            }
        }
        return i2;
    }

    final long c(lk lkVar) {
        if (this.m.b) {
            return lkVar.e;
        }
        return lkVar.c;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof kx) && this.n.s((kx) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.V()) {
            return kwVar.A(this.K);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.V()) {
            return kwVar.B(this.K);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.V()) {
            return kwVar.C(this.K);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.W()) {
            return kwVar.D(this.K);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.W()) {
            return kwVar.E(this.K);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        kw kwVar = this.n;
        if (kwVar != null && kwVar.W()) {
            return kwVar.F(this.K);
        }
        return 0;
    }

    public final Rect d(View view) {
        kx kxVar = (kx) view.getLayoutParams();
        if (!kxVar.e) {
            return kxVar.d;
        }
        if (this.K.g && (kxVar.b() || kxVar.c.t())) {
            return kxVar.d;
        }
        Rect rect = kxVar.d;
        rect.set(0, 0, 0, 0);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            this.k.set(0, 0, 0, 0);
            ((kr) this.p.get(i)).b(this.k, view, this);
            rect.left += this.k.left;
            rect.top += this.k.top;
            rect.right += this.k.right;
            rect.bottom += this.k.bottom;
        }
        kxVar.e = false;
        return rect;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        kw kwVar = this.n;
        int i = 0;
        if (kwVar == null) {
            return false;
        }
        if (kwVar.W()) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 92 && keyCode != 93) {
                if (keyCode == 122 || keyCode == 123) {
                    boolean Z = kwVar.Z();
                    if (keyCode == 122) {
                        if (Z) {
                            i = this.m.b();
                        }
                    } else if (!Z) {
                        i = this.m.b();
                    }
                    X(i);
                    return true;
                }
            } else {
                int measuredHeight = getMeasuredHeight();
                if (keyCode == 93) {
                    an(0, measuredHeight);
                } else {
                    an(0, -measuredHeight);
                }
                return true;
            }
        } else if (kwVar.V()) {
            int keyCode2 = keyEvent.getKeyCode();
            if (keyCode2 != 92 && keyCode2 != 93) {
                if (keyCode2 == 122 || keyCode2 == 123) {
                    boolean Z2 = kwVar.Z();
                    if (keyCode2 == 122) {
                        if (Z2) {
                            i = this.m.b();
                        }
                    } else if (!Z2) {
                        i = this.m.b();
                    }
                    X(i);
                    return true;
                }
            } else {
                int measuredWidth = getMeasuredWidth();
                if (keyCode2 == 93) {
                    an(measuredWidth, 0);
                } else {
                    an(-measuredWidth, 0);
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return aK().c(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return aK().d(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return aK().e(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return aK().f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        super.draw(canvas);
        int size = this.p.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ((kr) this.p.get(i3)).j(canvas, this);
        }
        EdgeEffect edgeEffect = this.A;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.i) {
                i2 = getPaddingBottom();
            } else {
                i2 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i2, 0.0f);
            EdgeEffect edgeEffect2 = this.A;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z = true;
            } else {
                z = false;
            }
            canvas.restoreToCount(save);
        } else {
            z = false;
        }
        EdgeEffect edgeEffect3 = this.B;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.B;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z3 = true;
            } else {
                z3 = false;
            }
            z |= z3;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.C;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.i) {
                i = getPaddingTop();
            } else {
                i = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(i, -width);
            EdgeEffect edgeEffect6 = this.C;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z2 = true;
            } else {
                z2 = false;
            }
            z |= z2;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.D;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.i) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.D;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z |= z4;
            canvas.restoreToCount(save4);
        }
        if (!z && (this.E == null || this.p.size() <= 0 || !this.E.h())) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final lk e(int i) {
        lk lkVar = null;
        if (this.y) {
            return null;
        }
        int c2 = this.h.c();
        for (int i2 = 0; i2 < c2; i2++) {
            lk g = g(this.h.f(i2));
            if (g != null && !g.v() && b(g) == i) {
                if (this.h.k(g.a)) {
                    lkVar = g;
                } else {
                    return g;
                }
            }
        }
        return lkVar;
    }

    public final lk f(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException(a.ao(this, view, "View ", " is not a direct child of "));
        }
        return g(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x003d, code lost:
        if (r3.findNextFocus(r13, r14, r0) != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0061, code lost:
        if (r3.findNextFocus(r13, r14, r0) == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0063, code lost:
        v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x006a, code lost:
        if (i(r14) != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x006c, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x006d, code lost:
        Y();
        r13.n.j(r14, r15, r13.e, r13.K);
        Z(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0116, code lost:
        if (r13.k.right <= r13.af.left) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0136, code lost:
        if (r13.k.left >= r13.af.right) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0157, code lost:
        if (r13.k.bottom <= r13.af.top) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0177, code lost:
        if (r13.k.top >= r13.af.bottom) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0190, code lost:
        if (r2 > 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x01ae, code lost:
        if (r10 > 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x01b1, code lost:
        if (r2 < 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x01b4, code lost:
        if (r10 < 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x01bc, code lost:
        if ((r10 * r3) <= 0) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x01c4, code lost:
        if ((r10 * r3) >= 0) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x01bf  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        boolean z;
        View view2;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        char c2 = 0;
        if (this.m != null && this.n != null && !ah() && !this.w) {
            z = true;
        } else {
            z = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z) {
            if (i != 2) {
                if (i == 1) {
                    i = 1;
                }
            }
            if (this.n.W()) {
                if (i == 2) {
                    i5 = 130;
                } else {
                    i5 = 33;
                }
            }
            if (this.n.V()) {
                if (this.n.ao() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (true != (z2 ^ z3)) {
                    i4 = 17;
                } else {
                    i4 = 66;
                }
            }
            view2 = focusFinder.findNextFocus(this, view, i);
            if (view2 == null && !view2.hasFocusable()) {
                if (getFocusedChild() == null) {
                    return super.focusSearch(view, i);
                }
                aB(view2, null);
                return view;
            }
            if (view2 != null && view2 != this && view2 != view && i(view2) != null) {
                if (view != null && i(view) != null) {
                    this.k.set(0, 0, view.getWidth(), view.getHeight());
                    this.af.set(0, 0, view2.getWidth(), view2.getHeight());
                    offsetDescendantRectToMyCoords(view, this.k);
                    offsetDescendantRectToMyCoords(view2, this.af);
                    if (this.n.ao() != 1) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    if (this.k.left >= this.af.left) {
                    }
                    if (this.k.right < this.af.right) {
                        i3 = 1;
                        if (this.k.top >= this.af.top) {
                        }
                        if (this.k.bottom < this.af.bottom) {
                            c2 = 1;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 17) {
                                        if (i != 33) {
                                            if (i != 66) {
                                                if (i != 130) {
                                                    throw new IllegalArgumentException("Invalid direction: " + i + j());
                                                }
                                            }
                                        }
                                    }
                                } else if (c2 <= 0) {
                                    if (c2 == 0) {
                                    }
                                }
                            } else if (c2 >= 0) {
                                if (c2 == 0) {
                                }
                            }
                        }
                        if (this.k.bottom <= this.af.bottom) {
                        }
                        if (this.k.top > this.af.top) {
                            c2 = 65535;
                        }
                        if (i != 1) {
                        }
                    }
                    if (this.k.right <= this.af.right) {
                    }
                    if (this.k.left > this.af.left) {
                        i3 = -1;
                        if (this.k.top >= this.af.top) {
                        }
                        if (this.k.bottom < this.af.bottom) {
                        }
                        if (this.k.bottom <= this.af.bottom) {
                        }
                        if (this.k.top > this.af.top) {
                        }
                        if (i != 1) {
                        }
                    }
                    i3 = 0;
                    if (this.k.top >= this.af.top) {
                    }
                    if (this.k.bottom < this.af.bottom) {
                    }
                    if (this.k.bottom <= this.af.bottom) {
                    }
                    if (this.k.top > this.af.top) {
                    }
                    if (i != 1) {
                    }
                }
                return view2;
            }
            return super.focusSearch(view, i);
        }
        View findNextFocus = focusFinder.findNextFocus(this, view, i);
        if (findNextFocus == null && z) {
            v();
            if (i(view) == null) {
                return null;
            }
            Y();
            view2 = this.n.j(view, i, this.e, this.K);
            Z(false);
        } else {
            view2 = findNextFocus;
        }
        if (view2 == null) {
        }
        if (view2 != null) {
            if (view != null) {
                this.k.set(0, 0, view.getWidth(), view.getHeight());
                this.af.set(0, 0, view2.getWidth(), view2.getHeight());
                offsetDescendantRectToMyCoords(view, this.k);
                offsetDescendantRectToMyCoords(view2, this.af);
                if (this.n.ao() != 1) {
                }
                if (this.k.left >= this.af.left) {
                }
                if (this.k.right < this.af.right) {
                }
                if (this.k.right <= this.af.right) {
                }
                if (this.k.left > this.af.left) {
                }
                i3 = 0;
                if (this.k.top >= this.af.top) {
                }
                if (this.k.bottom < this.af.bottom) {
                }
                if (this.k.bottom <= this.af.bottom) {
                }
                if (this.k.top > this.af.top) {
                }
                if (i != 1) {
                }
            }
            return view2;
        }
        return super.focusSearch(view, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        kw kwVar = this.n;
        if (kwVar != null) {
            return kwVar.f();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager".concat(j()));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        kw kwVar = this.n;
        if (kwVar != null) {
            return kwVar.h(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager".concat(j()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final CharSequence getAccessibilityClassName() {
        return "android.support.v7.widget.RecyclerView";
    }

    @Override // android.view.View
    public final int getBaseline() {
        if (this.n != null) {
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final boolean getClipToPadding() {
        return this.i;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return aK().h(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0016, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = (View) parent;
            parent = view.getParent();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.w;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return aK().a;
    }

    public final String j() {
        return " " + super.toString() + ", adapter:" + this.m + ", layout:" + this.n + ", context:" + getContext();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ak = 0;
        boolean z = true;
        this.s = true;
        if (!this.u || isLayoutRequested()) {
            z = false;
        }
        this.u = z;
        this.e.e();
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.ba();
        }
        this.O = false;
        if (b) {
            jp jpVar = (jp) jp.a.get();
            this.I = jpVar;
            if (jpVar == null) {
                this.I = new jp();
                int i = wt.a;
                Display display = getDisplay();
                float f = 60.0f;
                if (!isInEditMode() && display != null) {
                    float refreshRate = display.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f = refreshRate;
                    }
                }
                jp jpVar2 = this.I;
                jpVar2.e = 1.0E9f / f;
                jp.a.set(jpVar2);
            }
            this.I.c.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        jp jpVar;
        super.onDetachedFromWindow();
        kt ktVar = this.E;
        if (ktVar != null) {
            ktVar.e();
        }
        ab();
        this.s = false;
        kw kwVar = this.n;
        if (kwVar != null) {
            kwVar.bn(this);
        }
        this.R.clear();
        removeCallbacks(this.aA);
        do {
        } while (mp.b.a() != null);
        la laVar = this.e;
        for (int i = 0; i < laVar.c.size(); i++) {
            ws.d(((lk) laVar.c.get(i)).a);
        }
        laVar.f(laVar.f.m, false);
        Iterator a2 = new ww(this, 1).a();
        while (a2.hasNext()) {
            ws.y((View) a2.next()).s();
        }
        if (b && (jpVar = this.I) != null) {
            jpVar.c.remove(this);
            this.I = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.p.size();
        for (int i = 0; i < size; i++) {
            ((kr) this.p.get(i)).a(canvas, this, this.K);
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        int i;
        boolean z;
        int i2;
        boolean z2;
        float f2;
        int i3;
        int i4;
        int i5;
        float y;
        float x;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f3;
        int i11;
        if (this.n != null && !this.w && motionEvent.getAction() == 8) {
            float f4 = 0.0f;
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.n.W()) {
                    i11 = 9;
                    f3 = -motionEvent.getAxisValue(9);
                } else {
                    f3 = 0.0f;
                    i11 = 0;
                }
                if (this.n.V()) {
                    f = motionEvent.getAxisValue(10);
                    i2 = i11;
                    i = 10;
                    f4 = f3;
                    z = false;
                } else {
                    i2 = i11;
                    f = 0.0f;
                    f4 = f3;
                    i = 0;
                    z = false;
                }
                z2 = z;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue = motionEvent.getAxisValue(26);
                if (this.n.W()) {
                    f2 = -axisValue;
                    i3 = 0;
                    i4 = 26;
                } else if (this.n.V()) {
                    i4 = 0;
                    i3 = 26;
                    f4 = axisValue;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    i3 = 0;
                    i4 = 0;
                }
                i = i3;
                i2 = i4;
                z = this.S;
                z2 = true;
                f = f4;
                f4 = f2;
            } else {
                f = 0.0f;
                i = 0;
                z = false;
                i2 = 0;
                z2 = false;
            }
            float f5 = f4 * this.G;
            int i12 = (int) (f * this.F);
            int i13 = (int) f5;
            if (z) {
                OverScroller overScroller = this.H.a;
                ao(i12 + (overScroller.getFinalX() - overScroller.getCurrX()), i13 + (overScroller.getFinalY() - overScroller.getCurrY()), true);
            } else {
                kw kwVar = this.n;
                if (kwVar == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else if (!this.w) {
                    int[] iArr = this.Q;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean V = kwVar.V();
                    boolean W2 = kwVar.W();
                    if (W2) {
                        i5 = V | 2;
                    } else {
                        i5 = V;
                    }
                    if (motionEvent == null) {
                        y = getHeight() / 2.0f;
                    } else {
                        y = motionEvent.getY();
                    }
                    if (motionEvent == null) {
                        x = getWidth() / 2.0f;
                    } else {
                        x = motionEvent.getX();
                    }
                    int a2 = i12 - a(i12, y);
                    int at = i13 - at(i13, x);
                    ap(i5, 1);
                    if (1 != V) {
                        i6 = 0;
                    } else {
                        i6 = a2;
                    }
                    if (true != W2) {
                        i7 = 0;
                    } else {
                        i7 = at;
                    }
                    if (ad(i6, i7, this.Q, this.ay, 1)) {
                        int[] iArr2 = this.Q;
                        a2 -= iArr2[0];
                        at -= iArr2[1];
                    }
                    if (1 != V) {
                        i8 = 0;
                    } else {
                        i8 = a2;
                    }
                    if (true != W2) {
                        i9 = 0;
                    } else {
                        i9 = at;
                    }
                    ai(i8, i9, i, i2, motionEvent, 1);
                    jp jpVar = this.I;
                    if (jpVar != null) {
                        if (a2 == 0) {
                            if (at != 0) {
                                i10 = 0;
                            }
                        } else {
                            i10 = a2;
                        }
                        jpVar.a(this, i10, at);
                    }
                    aa(1);
                }
            }
            if (z2 && !z) {
                this.T.a(motionEvent, 26);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x00ec, code lost:
        if (r2 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x01b2, code lost:
        if (r9.am != 2) goto L93;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.w) {
            return false;
        }
        this.r = null;
        if (aG(motionEvent)) {
            au();
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            int size = this.q.size();
            for (int i = 0; i < size; i++) {
                ky kyVar = (ky) this.q.get(i);
                if (kyVar != null && kyVar != this.r) {
                    kyVar.k(obtain);
                }
            }
            return true;
        }
        kw kwVar = this.n;
        if (kwVar == null) {
            return false;
        }
        boolean V = kwVar.V();
        boolean W2 = kwVar.W();
        if (this.ao == null) {
            this.ao = VelocityTracker.obtain();
        }
        this.ao.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                ay(motionEvent);
                            }
                        } else {
                            this.an = motionEvent.getPointerId(actionIndex);
                            int x = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.ar = x;
                            this.ap = x;
                            int y = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.as = y;
                            this.aq = y;
                        }
                    } else {
                        au();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.an);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.an + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    float x2 = motionEvent.getX(findPointerIndex) + 0.5f;
                    float y2 = motionEvent.getY(findPointerIndex) + 0.5f;
                    if (this.am != 1) {
                        int i2 = (int) y2;
                        int i3 = (int) x2;
                        int i4 = i3 - this.ap;
                        int i5 = i2 - this.aq;
                        if (V && Math.abs(i4) > this.at) {
                            this.ar = i3;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (W2 && Math.abs(i5) > this.at) {
                            this.as = i2;
                        }
                        W(1);
                    }
                }
            } else {
                this.ao.clear();
                aa(0);
            }
        } else {
            if (this.ah) {
                this.ah = false;
            }
            this.an = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.ar = x3;
            this.ap = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.as = y3;
            this.aq = y3;
            EdgeEffect edgeEffect = this.A;
            if (edgeEffect != null && yf.a(edgeEffect) != 0.0f && !canScrollHorizontally(-1)) {
                yf.b(this.A, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z = true;
            } else {
                z = false;
            }
            EdgeEffect edgeEffect2 = this.C;
            if (edgeEffect2 != null && yf.a(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                yf.b(this.C, 0.0f, motionEvent.getY() / getHeight());
                z = true;
            }
            EdgeEffect edgeEffect3 = this.B;
            if (edgeEffect3 != null && yf.a(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                yf.b(this.B, 0.0f, motionEvent.getX() / getWidth());
                z = true;
            }
            EdgeEffect edgeEffect4 = this.D;
            if (edgeEffect4 != null && yf.a(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                yf.b(this.D, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            } else if (!z) {
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            W(1);
            aa(1);
            int[] iArr = this.az;
            iArr[1] = 0;
            iArr[0] = 0;
            aE(0);
        }
        if (this.am != 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        y();
        Trace.endSection();
        this.u = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        kw kwVar = this.n;
        if (kwVar == null) {
            w(i, i2);
            return;
        }
        boolean z = false;
        if (kwVar.X()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.n.bl(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.aB = z;
            if (!z && this.m != null) {
                if (this.K.d == 1) {
                    av();
                }
                this.n.aR(i, i2);
                this.K.i = true;
                aw();
                this.n.aT(i, i2);
                if (this.n.ab()) {
                    this.n.aR(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.K.i = true;
                    aw();
                    this.n.aT(i, i2);
                }
                this.aC = getMeasuredWidth();
                this.aD = getMeasuredHeight();
            }
        } else if (this.t) {
            kwVar.bl(i, i2);
        } else {
            if (this.x) {
                Y();
                M();
                az();
                N();
                lh lhVar = this.K;
                if (lhVar.k) {
                    lhVar.g = true;
                } else {
                    this.g.e();
                    this.K.g = false;
                }
                this.x = false;
                Z(false);
            } else if (this.K.k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            kp kpVar = this.m;
            if (kpVar != null) {
                this.K.e = kpVar.b();
            } else {
                this.K.e = 0;
            }
            Y();
            this.n.bl(i, i2);
            Z(false);
            this.K.g = false;
        }
    }

    @Override // android.view.ViewGroup
    protected final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (ah()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof le)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        le leVar = (le) parcelable;
        this.f = leVar;
        super.onRestoreInstanceState(leVar.d);
        requestLayout();
    }

    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Parcelable parcelable;
        le leVar = new le(super.onSaveInstanceState());
        le leVar2 = this.f;
        if (leVar2 != null) {
            leVar.a = leVar2.a;
        } else {
            kw kwVar = this.n;
            if (kwVar != null) {
                parcelable = kwVar.K();
            } else {
                parcelable = null;
            }
            leVar.a = parcelable;
        }
        return leVar;
    }

    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        H();
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x019a, code lost:
        if (r12 != 0) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0109  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int min;
        int min2;
        int i5 = 0;
        if (!this.w && !this.ah) {
            ky kyVar = this.r;
            if (kyVar == null) {
                if (motionEvent.getAction() == 0 || !aG(motionEvent)) {
                    kw kwVar = this.n;
                    if (kwVar != null) {
                        boolean V = kwVar.V();
                        boolean W2 = kwVar.W();
                        if (this.ao == null) {
                            this.ao = VelocityTracker.obtain();
                        }
                        int actionMasked = motionEvent.getActionMasked();
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionMasked == 0) {
                            int[] iArr = this.az;
                            iArr[1] = 0;
                            iArr[0] = 0;
                            actionMasked = 0;
                        }
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        int[] iArr2 = this.az;
                        obtain.offsetLocation(iArr2[0], iArr2[1]);
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 2) {
                                    if (actionMasked != 3) {
                                        if (actionMasked != 5) {
                                            if (actionMasked == 6) {
                                                ay(motionEvent);
                                            }
                                        } else {
                                            this.an = motionEvent.getPointerId(actionIndex);
                                            int x = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                            this.ar = x;
                                            this.ap = x;
                                            int y = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                            this.as = y;
                                            this.aq = y;
                                        }
                                    } else {
                                        au();
                                    }
                                } else {
                                    int findPointerIndex = motionEvent.findPointerIndex(this.an);
                                    if (findPointerIndex < 0) {
                                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.an + " not found. Did any MotionEvents get skipped?");
                                        return false;
                                    }
                                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                                    int i6 = this.ar - x2;
                                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                                    int i7 = this.as - y2;
                                    if (this.am != 1) {
                                        if (V) {
                                            if (i6 > 0) {
                                                min2 = Math.max(0, i6 - this.at);
                                            } else {
                                                min2 = Math.min(0, i6 + this.at);
                                            }
                                            if (min2 != 0) {
                                                i6 = min2;
                                                z = true;
                                            } else {
                                                i6 = min2;
                                                z = false;
                                                V = true;
                                                if (!W2) {
                                                    if (i7 > 0) {
                                                        min = Math.max(0, i7 - this.at);
                                                    } else {
                                                        min = Math.min(0, i7 + this.at);
                                                    }
                                                    if (min != 0) {
                                                        i7 = min;
                                                        W2 = true;
                                                        z = true;
                                                    } else {
                                                        i7 = min;
                                                        W2 = true;
                                                    }
                                                } else {
                                                    W2 = false;
                                                }
                                                if (z) {
                                                    W(1);
                                                }
                                            }
                                        } else {
                                            z = false;
                                        }
                                        V = z;
                                        if (!W2) {
                                        }
                                        if (z) {
                                        }
                                    }
                                    boolean z2 = W2;
                                    boolean z3 = V;
                                    if (this.am == 1) {
                                        int[] iArr3 = this.Q;
                                        iArr3[0] = 0;
                                        iArr3[1] = 0;
                                        int a2 = i6 - a(i6, motionEvent.getY());
                                        int at = i7 - at(i7, motionEvent.getX());
                                        if (true != z3) {
                                            i = 0;
                                        } else {
                                            i = a2;
                                        }
                                        if (true != z2) {
                                            i2 = 0;
                                        } else {
                                            i2 = at;
                                        }
                                        if (ad(i, i2, this.Q, this.ay, 0)) {
                                            int[] iArr4 = this.Q;
                                            a2 -= iArr4[0];
                                            at -= iArr4[1];
                                            int[] iArr5 = this.az;
                                            int i8 = iArr5[0];
                                            int[] iArr6 = this.ay;
                                            iArr5[0] = i8 + iArr6[0];
                                            iArr5[1] = iArr5[1] + iArr6[1];
                                            getParent().requestDisallowInterceptTouchEvent(true);
                                        }
                                        int[] iArr7 = this.ay;
                                        this.ar = x2 - iArr7[0];
                                        this.as = y2 - iArr7[1];
                                        if (true != z3) {
                                            i3 = 0;
                                        } else {
                                            i3 = a2;
                                        }
                                        if (true != z2) {
                                            i4 = 0;
                                        } else {
                                            i4 = at;
                                        }
                                        int i9 = at;
                                        if (ai(i3, i4, 0, 1, motionEvent, 0)) {
                                            getParent().requestDisallowInterceptTouchEvent(true);
                                        }
                                        jp jpVar = this.I;
                                        if (jpVar != null) {
                                            if (a2 != 0) {
                                                i5 = a2;
                                            }
                                            jpVar.a(this, i5, i9);
                                        }
                                    }
                                }
                            } else {
                                this.ao.addMovement(obtain);
                                this.ao.computeCurrentVelocity(1000, this.av);
                                if (V) {
                                    f = -this.ao.getXVelocity(this.an);
                                } else {
                                    f = 0.0f;
                                }
                                if (W2) {
                                    f2 = -this.ao.getYVelocity(this.an);
                                } else {
                                    f2 = 0.0f;
                                }
                                if ((f == 0.0f && f2 == 0.0f) || !ae((int) f, (int) f2, this.au, this.av)) {
                                    W(0);
                                }
                                aD();
                                obtain.recycle();
                                return true;
                            }
                        } else {
                            this.an = motionEvent.getPointerId(0);
                            int x3 = (int) (motionEvent.getX() + 0.5f);
                            this.ar = x3;
                            this.ap = x3;
                            int y3 = (int) (motionEvent.getY() + 0.5f);
                            this.as = y3;
                            this.aq = y3;
                            aE(0);
                        }
                        this.ao.addMovement(obtain);
                        obtain.recycle();
                        return true;
                    }
                }
            } else {
                kyVar.d(this, motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.r = null;
                }
            }
            au();
            return true;
        }
        return false;
    }

    public final void p(lk lkVar) {
        View view = lkVar.a;
        ViewParent parent = view.getParent();
        this.e.m(f(view));
        if (lkVar.x()) {
            this.h.h(view, -1, view.getLayoutParams(), true);
        } else if (parent != this) {
            this.h.g(view, -1, true);
        } else {
            ik ikVar = this.h;
            int I = ikVar.e.I(view);
            if (I >= 0) {
                ikVar.a.e(I);
                ikVar.j(view);
                return;
            }
            Objects.toString(view);
            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(view.toString()));
        }
    }

    public final void q(ky kyVar) {
        this.q.add(kyVar);
    }

    public final void r(String str) {
        if (ah()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(j()));
            }
            throw new IllegalStateException(str);
        } else if (this.al > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("".concat(j())));
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        lk g = g(view);
        if (g != null) {
            if (g.x()) {
                g.j();
            } else if (!g.A()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + g + j());
            }
        }
        view.clearAnimation();
        x(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.n.aX() && !ah() && view2 != null) {
            aB(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.n.aY(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.q.size();
        for (int i = 0; i < size; i++) {
            ((ky) this.q.get(i)).l();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.ag == 0 && !this.w) {
            super.requestLayout();
        } else {
            this.v = true;
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        int i3;
        int i4;
        kw kwVar = this.n;
        if (kwVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.w) {
            boolean V = kwVar.V();
            boolean W2 = kwVar.W();
            if (!V) {
                if (W2) {
                    W2 = true;
                } else {
                    return;
                }
            }
            if (true != V) {
                i3 = 0;
            } else {
                i3 = i;
            }
            if (true != W2) {
                i4 = 0;
            } else {
                i4 = i2;
            }
            ai(i3, i4, -1, -1, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i;
        if (ah()) {
            int i2 = 0;
            if (accessibilityEvent != null) {
                i = accessibilityEvent.getContentChangeTypes();
            } else {
                i = 0;
            }
            if (i != 0) {
                i2 = i;
            }
            this.ai |= i2;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    @Override // android.view.ViewGroup
    public final void setClipToPadding(boolean z) {
        if (z != this.i) {
            H();
        }
        this.i = z;
        super.setClipToPadding(z);
        if (this.u) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public final void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public final void setNestedScrollingEnabled(boolean z) {
        aK().a(z);
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return aK().i(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        aK().b(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.w) {
            r("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.w = false;
                if (this.v && this.n != null && this.m != null) {
                    requestLayout();
                }
                this.v = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.w = true;
            this.ah = true;
            ab();
        }
    }

    final void t() {
        int c2 = this.h.c();
        for (int i = 0; i < c2; i++) {
            lk g = g(this.h.f(i));
            if (!g.A()) {
                g.g();
            }
        }
        la laVar = this.e;
        int size = laVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((lk) laVar.c.get(i2)).g();
        }
        int size2 = laVar.a.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((lk) laVar.a.get(i3)).g();
        }
        ArrayList arrayList = laVar.b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((lk) laVar.b.get(i4)).g();
            }
        }
    }

    public final void u(int i, int i2) {
        EdgeEffect edgeEffect = this.A;
        boolean z = false;
        if (edgeEffect != null && !edgeEffect.isFinished() && i > 0) {
            this.A.onRelease();
            z = this.A.isFinished();
        }
        EdgeEffect edgeEffect2 = this.C;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.C.onRelease();
            z |= this.C.isFinished();
        }
        EdgeEffect edgeEffect3 = this.B;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.B.onRelease();
            z |= this.B.isFinished();
        }
        EdgeEffect edgeEffect4 = this.D;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.D.onRelease();
            z |= this.D.isFinished();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void v() {
        if (this.u && !this.y) {
            if (this.g.l()) {
                if (this.g.k(4) && !this.g.k(11)) {
                    Trace.beginSection("RV PartialInvalidate");
                    Y();
                    M();
                    this.g.g();
                    if (!this.v) {
                        int a2 = this.h.a();
                        int i = 0;
                        while (true) {
                            if (i < a2) {
                                lk g = g(this.h.e(i));
                                if (g != null && !g.A() && g.y()) {
                                    y();
                                    break;
                                }
                                i++;
                            } else {
                                this.g.d();
                                break;
                            }
                        }
                    }
                    Z(true);
                    N();
                    Trace.endSection();
                    return;
                } else if (this.g.l()) {
                    Trace.beginSection("RV FullInvalidate");
                    y();
                    Trace.endSection();
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        Trace.beginSection("RV FullInvalidate");
        y();
        Trace.endSection();
    }

    public final void w(int i, int i2) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i3 = wt.a;
        setMeasuredDimension(kw.ak(i, paddingLeft, getMinimumWidth()), kw.ak(i2, getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
    }

    public final void x(View view) {
        lk g = g(view);
        kp kpVar = this.m;
        if (kpVar != null && g != null) {
            kpVar.bf(g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:382:0x030d, code lost:
        if (r16.h.k(getFocusedChild()) != false) goto L150;
     */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x03b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void y() {
        boolean z;
        lk lkVar;
        View findViewById;
        if (this.m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            int i = 0;
            this.K.i = false;
            if (this.aB && (this.aC != getWidth() || this.aD != getHeight())) {
                z = true;
            } else {
                z = false;
            }
            this.aC = 0;
            this.aD = 0;
            this.aB = false;
            if (this.K.d == 1) {
                av();
                this.n.aQ(this);
                aw();
            } else {
                gw gwVar = this.g;
                if ((gwVar.b.isEmpty() || gwVar.a.isEmpty()) && !z && this.n.C == getWidth() && this.n.D == getHeight()) {
                    this.n.aQ(this);
                } else {
                    this.n.aQ(this);
                    aw();
                }
            }
            int i2 = 4;
            this.K.b(4);
            Y();
            M();
            lh lhVar = this.K;
            lhVar.d = 1;
            View view = null;
            if (lhVar.j) {
                int a2 = this.h.a() - 1;
                while (a2 >= 0) {
                    lk g = g(this.h.e(a2));
                    if (!g.A()) {
                        long c2 = c(g);
                        amq amqVar = new amq(null);
                        amqVar.g(g);
                        lk lkVar2 = (lk) ((px) this.U.b).c(c2);
                        if (lkVar2 != null && !lkVar2.A()) {
                            boolean l = this.U.l(lkVar2);
                            boolean l2 = this.U.l(g);
                            if (l && lkVar2 == g) {
                                this.U.q(g, amqVar);
                            } else {
                                amq p = this.U.p(lkVar2, i2);
                                this.U.q(g, amqVar);
                                amq p2 = this.U.p(g, 8);
                                if (p == null) {
                                    int a3 = this.h.a();
                                    for (int i3 = 0; i3 < a3; i3++) {
                                        lk g2 = g(this.h.e(i3));
                                        if (g2 != g && c(g2) == c2) {
                                            kp kpVar = this.m;
                                            if (kpVar != null && kpVar.b) {
                                                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + g2 + " \n View Holder 2:" + g + j());
                                            }
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + g2 + " \n View Holder 2:" + g + j());
                                        }
                                    }
                                    Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + lkVar2 + " cannot be found but it is necessary for " + g + j());
                                } else {
                                    lkVar2.n(false);
                                    if (l) {
                                        p(lkVar2);
                                    }
                                    if (lkVar2 != g) {
                                        if (l2) {
                                            p(g);
                                        }
                                        lkVar2.h = g;
                                        p(lkVar2);
                                        this.e.m(lkVar2);
                                        g.n(false);
                                        g.i = lkVar2;
                                    }
                                    if (this.E.l(lkVar2, g, p, p2)) {
                                        P();
                                    }
                                }
                            }
                        } else {
                            this.U.q(g, amqVar);
                        }
                    }
                    a2--;
                    i2 = 4;
                }
                abs absVar = this.U;
                pac pacVar = this.aI;
                for (int i4 = ((qa) absVar.a).f - 1; i4 >= 0; i4--) {
                    lk lkVar3 = (lk) ((qa) absVar.a).c(i4);
                    mp mpVar = (mp) ((qa) absVar.a).d(i4);
                    int i5 = mpVar.a;
                    if ((i5 & 3) == 3) {
                        pacVar.M(lkVar3);
                    } else if ((i5 & 1) != 0) {
                        amq amqVar2 = mpVar.c;
                        if (amqVar2 == null) {
                            pacVar.M(lkVar3);
                        } else {
                            pacVar.O(lkVar3, amqVar2, mpVar.d);
                        }
                    } else if ((i5 & 14) == 14) {
                        pacVar.N(lkVar3, mpVar.c, mpVar.d);
                    } else if ((i5 & 12) == 12) {
                        amq amqVar3 = mpVar.c;
                        amq amqVar4 = mpVar.d;
                        lkVar3.n(false);
                        RecyclerView recyclerView = (RecyclerView) pacVar.a;
                        if (recyclerView.y) {
                            if (recyclerView.E.l(lkVar3, lkVar3, amqVar3, amqVar4)) {
                                ((RecyclerView) pacVar.a).P();
                            }
                        } else {
                            kt ktVar = recyclerView.E;
                            int i6 = amqVar3.b;
                            int i7 = amqVar4.b;
                            if (i6 == i7 && amqVar3.a == amqVar4.a) {
                                ktVar.a(lkVar3);
                            } else if (ktVar.g(lkVar3, i6, amqVar3.a, i7, amqVar4.a)) {
                                ((RecyclerView) pacVar.a).P();
                            }
                        }
                    } else if ((i5 & 4) != 0) {
                        pacVar.O(lkVar3, mpVar.c, null);
                    } else if ((i5 & 8) != 0) {
                        pacVar.N(lkVar3, mpVar.c, mpVar.d);
                    }
                    mp.b(mpVar);
                }
            }
            this.n.aL(this.e);
            lh lhVar2 = this.K;
            lhVar2.b = lhVar2.e;
            this.y = false;
            this.z = false;
            lhVar2.j = false;
            lhVar2.k = false;
            this.n.u = false;
            ArrayList arrayList = this.e.b;
            if (arrayList != null) {
                arrayList.clear();
            }
            kw kwVar = this.n;
            if (kwVar.z) {
                kwVar.y = 0;
                kwVar.z = false;
                this.e.n();
            }
            this.n.p(this.K);
            N();
            Z(false);
            this.U.i();
            int[] iArr = this.ax;
            int i8 = iArr[0];
            int i9 = iArr[1];
            ax(iArr);
            int[] iArr2 = this.ax;
            if (iArr2[0] != i8 || iArr2[1] != i9) {
                A(0, 0);
            }
            if (this.aw && this.m != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                if (!isFocused()) {
                }
                long j = this.K.m;
                if (j != -1) {
                    kp kpVar2 = this.m;
                    if (kpVar2.b && kpVar2 != null) {
                        int c3 = this.h.c();
                        int i10 = 0;
                        lkVar = null;
                        while (true) {
                            if (i10 >= c3) {
                                break;
                            }
                            lk g3 = g(this.h.f(i10));
                            if (g3 != null && !g3.v() && g3.e == j) {
                                if (this.h.k(g3.a)) {
                                    lkVar = g3;
                                } else {
                                    lkVar = g3;
                                    break;
                                }
                            }
                            i10++;
                        }
                        if (lkVar == null && !this.h.k(lkVar.a) && lkVar.a.hasFocusable()) {
                            view = lkVar.a;
                        } else if (this.h.a() > 0) {
                            lh lhVar3 = this.K;
                            int i11 = lhVar3.l;
                            if (i11 != -1) {
                                i = i11;
                            }
                            int a4 = lhVar3.a();
                            for (int i12 = i; i12 < a4; i12++) {
                                lk e = e(i12);
                                if (e == null) {
                                    break;
                                } else if (e.a.hasFocusable()) {
                                    view = e.a;
                                    break;
                                }
                            }
                            int min = Math.min(a4, i) - 1;
                            while (true) {
                                if (min < 0) {
                                    break;
                                }
                                lk e2 = e(min);
                                if (e2 == null) {
                                    break;
                                } else if (e2.a.hasFocusable()) {
                                    view = e2.a;
                                    break;
                                } else {
                                    min--;
                                }
                            }
                        }
                        if (view != null) {
                            int i13 = this.K.n;
                            if (i13 != -1 && (findViewById = view.findViewById(i13)) != null && findViewById.isFocusable()) {
                                view = findViewById;
                            }
                            view.requestFocus();
                        }
                    }
                }
                lkVar = null;
                if (lkVar == null) {
                }
                if (this.h.a() > 0) {
                }
                if (view != null) {
                }
            }
            aC();
        }
    }

    public final void z(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        aK().g(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ae = new lc(this);
        this.e = new la(this);
        this.U = new abs((char[]) null);
        this.j = new km(this, 1);
        this.k = new Rect();
        this.af = new Rect();
        this.l = new RectF();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.ag = 0;
        this.y = false;
        this.z = false;
        this.ak = 0;
        this.al = 0;
        this.aF = d;
        this.E = new kt(null);
        this.am = 0;
        this.an = -1;
        this.F = Float.MIN_VALUE;
        this.G = Float.MIN_VALUE;
        this.aw = true;
        this.H = new lj(this);
        this.J = b ? new jn() : null;
        this.K = new lh();
        this.M = false;
        this.N = false;
        this.aH = new pac(this, null);
        this.O = false;
        this.ax = new int[2];
        this.ay = new int[2];
        this.az = new int[2];
        this.Q = new int[2];
        this.R = new ArrayList();
        this.aA = new km(this, 0);
        this.aC = 0;
        this.aD = 0;
        this.aI = new pac(this, null);
        ko koVar = new ko(this);
        this.aE = koVar;
        this.T = new vv(getContext(), koVar);
        this.V = new bdx((View) this, (byte[]) null);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.at = viewConfiguration.getScaledTouchSlop();
        this.F = viewConfiguration.getScaledHorizontalScrollFactor();
        this.G = viewConfiguration.getScaledVerticalScrollFactor();
        this.au = viewConfiguration.getScaledMinimumFlingVelocity();
        this.av = viewConfiguration.getScaledMaximumFlingVelocity();
        this.ad = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.E.m = this.aH;
        this.g = new gw(new pac(this, null));
        this.h = new ik(new pac(this, null));
        int i2 = wt.a;
        if (wp.a(this) == 0) {
            wp.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.aj = (AccessibilityManager) getContext().getSystemService("accessibility");
        T(new lm(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ef.a, i, 0);
        wr.b(this, context, ef.a, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.i = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                new jj(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables.".concat(j()));
            }
        }
        obtainStyledAttributes.recycle();
        this.S = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        aJ(context, string, attributeSet, i);
        int[] iArr = aa;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        wr.b(this, context, iArr, attributeSet, obtainStyledAttributes2, i, 0);
        boolean z = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(R.id.is_pooling_container_tag, true);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        kw kwVar = this.n;
        if (kwVar != null) {
            return kwVar.g(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager".concat(j()));
    }
}
