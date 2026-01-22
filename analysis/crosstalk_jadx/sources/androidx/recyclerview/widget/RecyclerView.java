package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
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
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.s2;
import androidx.core.view.v0;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.o;
import androidx.recyclerview.widget.p;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x0.n;
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements g0 {
    private static final int[] C0 = {16843830};
    static final boolean D0;
    static final boolean E0;
    static final boolean F0;
    static final boolean G0;
    private static final boolean H0;
    private static final boolean I0;
    private static final Class<?>[] J0;
    static final Interpolator K0;
    boolean A;
    private Runnable A0;
    boolean B;
    private final p.b B0;
    private boolean C;
    private int D;
    boolean E;
    private final AccessibilityManager F;
    private List<q> G;
    boolean H;
    boolean I;
    private int J;
    private int K;
    private k L;
    private EdgeEffect M;
    private EdgeEffect N;
    private EdgeEffect O;
    private EdgeEffect P;
    l Q;
    private int R;
    private int S;
    private VelocityTracker T;
    private int U;
    private int V;
    private int W;

    /* renamed from: a0  reason: collision with root package name */
    private int f4785a0;

    /* renamed from: b0  reason: collision with root package name */
    private int f4786b0;

    /* renamed from: c0  reason: collision with root package name */
    private r f4787c0;

    /* renamed from: d0  reason: collision with root package name */
    private final int f4788d0;

    /* renamed from: e  reason: collision with root package name */
    private final x f4789e;

    /* renamed from: e0  reason: collision with root package name */
    private final int f4790e0;

    /* renamed from: f  reason: collision with root package name */
    final v f4791f;

    /* renamed from: f0  reason: collision with root package name */
    private float f4792f0;

    /* renamed from: g  reason: collision with root package name */
    private y f4793g;

    /* renamed from: g0  reason: collision with root package name */
    private float f4794g0;

    /* renamed from: h  reason: collision with root package name */
    androidx.recyclerview.widget.a f4795h;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f4796h0;

    /* renamed from: i  reason: collision with root package name */
    androidx.recyclerview.widget.b f4797i;

    /* renamed from: i0  reason: collision with root package name */
    final c0 f4798i0;

    /* renamed from: j  reason: collision with root package name */
    final androidx.recyclerview.widget.p f4799j;

    /* renamed from: j0  reason: collision with root package name */
    androidx.recyclerview.widget.e f4800j0;

    /* renamed from: k  reason: collision with root package name */
    boolean f4801k;

    /* renamed from: k0  reason: collision with root package name */
    e.b f4802k0;

    /* renamed from: l  reason: collision with root package name */
    final Runnable f4803l;

    /* renamed from: l0  reason: collision with root package name */
    final a0 f4804l0;

    /* renamed from: m  reason: collision with root package name */
    final Rect f4805m;

    /* renamed from: m0  reason: collision with root package name */
    private t f4806m0;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f4807n;

    /* renamed from: n0  reason: collision with root package name */
    private List<t> f4808n0;

    /* renamed from: o  reason: collision with root package name */
    final RectF f4809o;

    /* renamed from: o0  reason: collision with root package name */
    boolean f4810o0;

    /* renamed from: p  reason: collision with root package name */
    g f4811p;

    /* renamed from: p0  reason: collision with root package name */
    boolean f4812p0;

    /* renamed from: q  reason: collision with root package name */
    o f4813q;

    /* renamed from: q0  reason: collision with root package name */
    private l.b f4814q0;

    /* renamed from: r  reason: collision with root package name */
    w f4815r;

    /* renamed from: r0  reason: collision with root package name */
    boolean f4816r0;

    /* renamed from: s  reason: collision with root package name */
    final ArrayList<n> f4817s;

    /* renamed from: s0  reason: collision with root package name */
    androidx.recyclerview.widget.k f4818s0;

    /* renamed from: t  reason: collision with root package name */
    private final ArrayList<s> f4819t;

    /* renamed from: t0  reason: collision with root package name */
    private j f4820t0;

    /* renamed from: u  reason: collision with root package name */
    private s f4821u;

    /* renamed from: u0  reason: collision with root package name */
    private final int[] f4822u0;

    /* renamed from: v  reason: collision with root package name */
    boolean f4823v;

    /* renamed from: v0  reason: collision with root package name */
    private h0 f4824v0;

    /* renamed from: w  reason: collision with root package name */
    boolean f4825w;

    /* renamed from: w0  reason: collision with root package name */
    private final int[] f4826w0;

    /* renamed from: x  reason: collision with root package name */
    boolean f4827x;

    /* renamed from: x0  reason: collision with root package name */
    private final int[] f4828x0;

    /* renamed from: y  reason: collision with root package name */
    boolean f4829y;

    /* renamed from: y0  reason: collision with root package name */
    final int[] f4830y0;

    /* renamed from: z  reason: collision with root package name */
    private int f4831z;

    /* renamed from: z0  reason: collision with root package name */
    final List<d0> f4832z0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f4829y || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f4823v) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.B) {
                recyclerView2.A = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a0 {

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<Object> f4835b;

        /* renamed from: m  reason: collision with root package name */
        int f4846m;

        /* renamed from: n  reason: collision with root package name */
        long f4847n;

        /* renamed from: o  reason: collision with root package name */
        int f4848o;

        /* renamed from: p  reason: collision with root package name */
        int f4849p;

        /* renamed from: q  reason: collision with root package name */
        int f4850q;

        /* renamed from: a  reason: collision with root package name */
        int f4834a = -1;

        /* renamed from: c  reason: collision with root package name */
        int f4836c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f4837d = 0;

        /* renamed from: e  reason: collision with root package name */
        int f4838e = 1;

        /* renamed from: f  reason: collision with root package name */
        int f4839f = 0;

        /* renamed from: g  reason: collision with root package name */
        boolean f4840g = false;

        /* renamed from: h  reason: collision with root package name */
        boolean f4841h = false;

        /* renamed from: i  reason: collision with root package name */
        boolean f4842i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f4843j = false;

        /* renamed from: k  reason: collision with root package name */
        boolean f4844k = false;

        /* renamed from: l  reason: collision with root package name */
        boolean f4845l = false;

        void a(int i10) {
            if ((this.f4838e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f4838e));
        }

        public int b() {
            return this.f4841h ? this.f4836c - this.f4837d : this.f4839f;
        }

        public int c() {
            return this.f4834a;
        }

        public boolean d() {
            return this.f4834a != -1;
        }

        public boolean e() {
            return this.f4841h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void f(g gVar) {
            this.f4838e = 1;
            this.f4839f = gVar.c();
            this.f4841h = false;
            this.f4842i = false;
            this.f4843j = false;
        }

        public boolean g() {
            return this.f4845l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f4834a + ", mData=" + this.f4835b + ", mItemCount=" + this.f4839f + ", mIsMeasuring=" + this.f4843j + ", mPreviousLayoutItemCount=" + this.f4836c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f4837d + ", mStructureChanged=" + this.f4840g + ", mInPreLayout=" + this.f4841h + ", mRunSimpleAnimations=" + this.f4844k + ", mRunPredictiveAnimations=" + this.f4845l + '}';
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.Q;
            if (lVar != null) {
                lVar.u();
            }
            RecyclerView.this.f4816r0 = false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b0 {
    }

    /* loaded from: classes.dex */
    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c0 implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private int f4852e;

        /* renamed from: f  reason: collision with root package name */
        private int f4853f;

        /* renamed from: g  reason: collision with root package name */
        OverScroller f4854g;

        /* renamed from: h  reason: collision with root package name */
        Interpolator f4855h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f4856i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f4857j;

        c0() {
            Interpolator interpolator = RecyclerView.K0;
            this.f4855h = interpolator;
            this.f4856i = false;
            this.f4857j = false;
            this.f4854g = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i10, int i11, int i12, int i13) {
            int i14;
            int abs = Math.abs(i10);
            int abs2 = Math.abs(i11);
            boolean z9 = abs > abs2;
            int sqrt = (int) Math.sqrt((i12 * i12) + (i13 * i13));
            int sqrt2 = (int) Math.sqrt((i10 * i10) + (i11 * i11));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z9 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i15 = width / 2;
            float f10 = width;
            float f11 = i15;
            float b10 = f11 + (b(Math.min(1.0f, (sqrt2 * 1.0f) / f10)) * f11);
            if (sqrt > 0) {
                i14 = Math.round(Math.abs(b10 / sqrt) * 1000.0f) * 4;
            } else {
                if (!z9) {
                    abs = abs2;
                }
                i14 = (int) (((abs / f10) + 1.0f) * 300.0f);
            }
            return Math.min(i14, 2000);
        }

        private float b(float f10) {
            return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            v0.j0(RecyclerView.this, this);
        }

        public void c(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f4853f = 0;
            this.f4852e = 0;
            Interpolator interpolator = this.f4855h;
            Interpolator interpolator2 = RecyclerView.K0;
            if (interpolator != interpolator2) {
                this.f4855h = interpolator2;
                this.f4854g = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f4854g.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            e();
        }

        void e() {
            if (this.f4856i) {
                this.f4857j = true;
            } else {
                d();
            }
        }

        public void f(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = a(i10, i11, 0, 0);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.K0;
            }
            if (this.f4855h != interpolator) {
                this.f4855h = interpolator;
                this.f4854g = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f4853f = 0;
            this.f4852e = 0;
            RecyclerView.this.setScrollState(2);
            this.f4854g.startScroll(0, 0, i10, i11, i13);
            if (Build.VERSION.SDK_INT < 23) {
                this.f4854g.computeScrollOffset();
            }
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.f4854g.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4813q == null) {
                g();
                return;
            }
            this.f4857j = false;
            this.f4856i = true;
            recyclerView.u();
            OverScroller overScroller = this.f4854g;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i12 = currX - this.f4852e;
                int i13 = currY - this.f4853f;
                this.f4852e = currX;
                this.f4853f = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f4830y0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i12, i13, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f4830y0;
                    i12 -= iArr2[0];
                    i13 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(i12, i13);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f4811p != null) {
                    int[] iArr3 = recyclerView3.f4830y0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i12, i13, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f4830y0;
                    i11 = iArr4[0];
                    i10 = iArr4[1];
                    i12 -= i11;
                    i13 -= i10;
                    z zVar = recyclerView4.f4813q.f4900g;
                    if (zVar != null && !zVar.g() && zVar.h()) {
                        int b10 = RecyclerView.this.f4804l0.b();
                        if (b10 == 0) {
                            zVar.r();
                        } else {
                            if (zVar.f() >= b10) {
                                zVar.p(b10 - 1);
                            }
                            zVar.j(i11, i10);
                        }
                    }
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (!RecyclerView.this.f4817s.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f4830y0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i11, i10, i12, i13, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f4830y0;
                int i14 = i12 - iArr6[0];
                int i15 = i13 - iArr6[1];
                if (i11 != 0 || i10 != 0) {
                    recyclerView6.I(i11, i10);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z9 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i14 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i15 != 0));
                z zVar2 = RecyclerView.this.f4813q.f4900g;
                if ((zVar2 != null && zVar2.g()) || !z9) {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.e eVar = recyclerView7.f4800j0;
                    if (eVar != null) {
                        eVar.f(recyclerView7, i11, i10);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i16 = i14 < 0 ? -currVelocity : i14 > 0 ? currVelocity : 0;
                        if (i15 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i15 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i16, currVelocity);
                    }
                    if (RecyclerView.G0) {
                        RecyclerView.this.f4802k0.b();
                    }
                }
            }
            z zVar3 = RecyclerView.this.f4813q.f4900g;
            if (zVar3 != null && zVar3.g()) {
                zVar3.j(0, 0);
            }
            this.f4856i = false;
            if (this.f4857j) {
                d();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.s1(1);
        }
    }

    /* loaded from: classes.dex */
    class d implements p.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.p.b
        public void a(d0 d0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4813q.s1(d0Var.f4861a, recyclerView.f4791f);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void b(d0 d0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.l(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void c(d0 d0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.f4791f.J(d0Var);
            RecyclerView.this.n(d0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.p.b
        public void d(d0 d0Var, l.c cVar, l.c cVar2) {
            d0Var.G(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z9 = recyclerView.H;
            l lVar = recyclerView.Q;
            if (z9) {
                if (!lVar.b(d0Var, d0Var, cVar, cVar2)) {
                    return;
                }
            } else if (!lVar.d(d0Var, cVar, cVar2)) {
                return;
            }
            RecyclerView.this.L0();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d0 {

        /* renamed from: s  reason: collision with root package name */
        private static final List<Object> f4860s = Collections.emptyList();

        /* renamed from: a  reason: collision with root package name */
        public final View f4861a;

        /* renamed from: b  reason: collision with root package name */
        WeakReference<RecyclerView> f4862b;

        /* renamed from: j  reason: collision with root package name */
        int f4870j;

        /* renamed from: r  reason: collision with root package name */
        RecyclerView f4878r;

        /* renamed from: c  reason: collision with root package name */
        int f4863c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f4864d = -1;

        /* renamed from: e  reason: collision with root package name */
        long f4865e = -1;

        /* renamed from: f  reason: collision with root package name */
        int f4866f = -1;

        /* renamed from: g  reason: collision with root package name */
        int f4867g = -1;

        /* renamed from: h  reason: collision with root package name */
        d0 f4868h = null;

        /* renamed from: i  reason: collision with root package name */
        d0 f4869i = null;

        /* renamed from: k  reason: collision with root package name */
        List<Object> f4871k = null;

        /* renamed from: l  reason: collision with root package name */
        List<Object> f4872l = null;

        /* renamed from: m  reason: collision with root package name */
        private int f4873m = 0;

        /* renamed from: n  reason: collision with root package name */
        v f4874n = null;

        /* renamed from: o  reason: collision with root package name */
        boolean f4875o = false;

        /* renamed from: p  reason: collision with root package name */
        private int f4876p = 0;

        /* renamed from: q  reason: collision with root package name */
        int f4877q = -1;

        public d0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f4861a = view;
        }

        private void g() {
            if (this.f4871k == null) {
                ArrayList arrayList = new ArrayList();
                this.f4871k = arrayList;
                this.f4872l = Collections.unmodifiableList(arrayList);
            }
        }

        void A(int i10, boolean z9) {
            if (this.f4864d == -1) {
                this.f4864d = this.f4863c;
            }
            if (this.f4867g == -1) {
                this.f4867g = this.f4863c;
            }
            if (z9) {
                this.f4867g += i10;
            }
            this.f4863c += i10;
            if (this.f4861a.getLayoutParams() != null) {
                ((p) this.f4861a.getLayoutParams()).f4920c = true;
            }
        }

        void B(RecyclerView recyclerView) {
            int i10 = this.f4877q;
            if (i10 == -1) {
                i10 = v0.B(this.f4861a);
            }
            this.f4876p = i10;
            recyclerView.i1(this, 4);
        }

        void C(RecyclerView recyclerView) {
            recyclerView.i1(this, this.f4876p);
            this.f4876p = 0;
        }

        void D() {
            this.f4870j = 0;
            this.f4863c = -1;
            this.f4864d = -1;
            this.f4865e = -1L;
            this.f4867g = -1;
            this.f4873m = 0;
            this.f4868h = null;
            this.f4869i = null;
            d();
            this.f4876p = 0;
            this.f4877q = -1;
            RecyclerView.r(this);
        }

        void E() {
            if (this.f4864d == -1) {
                this.f4864d = this.f4863c;
            }
        }

        void F(int i10, int i11) {
            this.f4870j = (i10 & i11) | (this.f4870j & (~i11));
        }

        public final void G(boolean z9) {
            int i10;
            int i11 = this.f4873m;
            int i12 = z9 ? i11 - 1 : i11 + 1;
            this.f4873m = i12;
            if (i12 < 0) {
                this.f4873m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z9 && i12 == 1) {
                i10 = this.f4870j | 16;
            } else if (!z9 || i12 != 0) {
                return;
            } else {
                i10 = this.f4870j & (-17);
            }
            this.f4870j = i10;
        }

        void H(v vVar, boolean z9) {
            this.f4874n = vVar;
            this.f4875o = z9;
        }

        boolean I() {
            return (this.f4870j & 16) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean J() {
            return (this.f4870j & RecognitionOptions.ITF) != 0;
        }

        void K() {
            this.f4874n.J(this);
        }

        boolean L() {
            return (this.f4870j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(RecognitionOptions.UPC_E);
            } else if ((1024 & this.f4870j) == 0) {
                g();
                this.f4871k.add(obj);
            }
        }

        void b(int i10) {
            this.f4870j = i10 | this.f4870j;
        }

        void c() {
            this.f4864d = -1;
            this.f4867g = -1;
        }

        void d() {
            List<Object> list = this.f4871k;
            if (list != null) {
                list.clear();
            }
            this.f4870j &= -1025;
        }

        void e() {
            this.f4870j &= -33;
        }

        void f() {
            this.f4870j &= -257;
        }

        boolean h() {
            return (this.f4870j & 16) == 0 && v0.S(this.f4861a);
        }

        void i(int i10, int i11, boolean z9) {
            b(8);
            A(i11, z9);
            this.f4863c = i10;
        }

        public final int j() {
            RecyclerView recyclerView = this.f4878r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long k() {
            return this.f4865e;
        }

        public final int l() {
            return this.f4866f;
        }

        public final int m() {
            int i10 = this.f4867g;
            return i10 == -1 ? this.f4863c : i10;
        }

        public final int n() {
            return this.f4864d;
        }

        List<Object> o() {
            if ((this.f4870j & RecognitionOptions.UPC_E) == 0) {
                List<Object> list = this.f4871k;
                return (list == null || list.size() == 0) ? f4860s : this.f4872l;
            }
            return f4860s;
        }

        boolean p(int i10) {
            return (i10 & this.f4870j) != 0;
        }

        boolean q() {
            return (this.f4870j & RecognitionOptions.UPC_A) != 0 || t();
        }

        boolean r() {
            return (this.f4861a.getParent() == null || this.f4861a.getParent() == this.f4878r) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean s() {
            return (this.f4870j & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean t() {
            return (this.f4870j & 4) != 0;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.f4863c + " id=" + this.f4865e + ", oldPos=" + this.f4864d + ", pLpos:" + this.f4867g);
            if (w()) {
                sb.append(" scrap ");
                sb.append(this.f4875o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (t()) {
                sb.append(" invalid");
            }
            if (!s()) {
                sb.append(" unbound");
            }
            if (z()) {
                sb.append(" update");
            }
            if (v()) {
                sb.append(" removed");
            }
            if (J()) {
                sb.append(" ignored");
            }
            if (x()) {
                sb.append(" tmpDetached");
            }
            if (!u()) {
                sb.append(" not recyclable(" + this.f4873m + ")");
            }
            if (q()) {
                sb.append(" undefined adapter position");
            }
            if (this.f4861a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public final boolean u() {
            return (this.f4870j & 16) == 0 && !v0.S(this.f4861a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean v() {
            return (this.f4870j & 8) != 0;
        }

        boolean w() {
            return this.f4874n != null;
        }

        boolean x() {
            return (this.f4870j & RecognitionOptions.QR_CODE) != 0;
        }

        boolean y() {
            return (this.f4870j & 2) != 0;
        }

        boolean z() {
            return (this.f4870j & 2) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements b.InterfaceC0064b {
        e() {
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public View a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void b(View view) {
            d0 f02 = RecyclerView.f0(view);
            if (f02 != null) {
                f02.B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void d() {
            int c10 = c();
            for (int i10 = 0; i10 < c10; i10++) {
                View a10 = a(i10);
                RecyclerView.this.z(a10);
                a10.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public d0 f(View view) {
            return RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void g(int i10) {
            d0 f02;
            View a10 = a(i10);
            if (a10 != null && (f02 = RecyclerView.f0(a10)) != null) {
                if (f02.x() && !f02.J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + f02 + RecyclerView.this.P());
                }
                f02.b(RecognitionOptions.QR_CODE);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void h(View view) {
            d0 f02 = RecyclerView.f0(view);
            if (f02 != null) {
                f02.C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void i(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.b.InterfaceC0064b
        public void k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            d0 f02 = RecyclerView.f0(view);
            if (f02 != null) {
                if (!f02.x() && !f02.J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + f02 + RecyclerView.this.P());
                }
                f02.f();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements a.InterfaceC0063a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void a(int i10, int i11) {
            RecyclerView.this.B0(i10, i11);
            RecyclerView.this.f4810o0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void c(int i10, int i11, Object obj) {
            RecyclerView.this.v1(i10, i11, obj);
            RecyclerView.this.f4812p0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void d(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public d0 e(int i10) {
            d0 Z = RecyclerView.this.Z(i10, true);
            if (Z == null || RecyclerView.this.f4797i.n(Z.f4861a)) {
                return null;
            }
            return Z;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void f(int i10, int i11) {
            RecyclerView.this.C0(i10, i11, false);
            RecyclerView.this.f4810o0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void g(int i10, int i11) {
            RecyclerView.this.A0(i10, i11);
            RecyclerView.this.f4810o0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0063a
        public void h(int i10, int i11) {
            RecyclerView.this.C0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4810o0 = true;
            recyclerView.f4804l0.f4837d += i11;
        }

        void i(a.b bVar) {
            int i10 = bVar.f5001a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f4813q.X0(recyclerView, bVar.f5002b, bVar.f5004d);
            } else if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f4813q.a1(recyclerView2, bVar.f5002b, bVar.f5004d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f4813q.c1(recyclerView3, bVar.f5002b, bVar.f5004d, bVar.f5003c);
            } else if (i10 != 8) {
            } else {
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f4813q.Z0(recyclerView4, bVar.f5002b, bVar.f5004d, 1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class g<VH extends d0> {

        /* renamed from: a  reason: collision with root package name */
        private final h f4881a = new h();

        /* renamed from: b  reason: collision with root package name */
        private boolean f4882b = false;

        public final void a(VH vh, int i10) {
            vh.f4863c = i10;
            if (g()) {
                vh.f4865e = d(i10);
            }
            vh.F(1, 519);
            androidx.core.os.o.a("RV OnBindView");
            k(vh, i10, vh.o());
            vh.d();
            ViewGroup.LayoutParams layoutParams = vh.f4861a.getLayoutParams();
            if (layoutParams instanceof p) {
                ((p) layoutParams).f4920c = true;
            }
            androidx.core.os.o.b();
        }

        public final VH b(ViewGroup viewGroup, int i10) {
            try {
                androidx.core.os.o.a("RV CreateView");
                VH l10 = l(viewGroup, i10);
                if (l10.f4861a.getParent() == null) {
                    l10.f4866f = i10;
                    return l10;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                androidx.core.os.o.b();
            }
        }

        public abstract int c();

        public long d(int i10) {
            return -1L;
        }

        public int e(int i10) {
            return 0;
        }

        public final boolean f() {
            return this.f4881a.a();
        }

        public final boolean g() {
            return this.f4882b;
        }

        public final void h() {
            this.f4881a.b();
        }

        public void i(RecyclerView recyclerView) {
        }

        public abstract void j(VH vh, int i10);

        public void k(VH vh, int i10, List<Object> list) {
            j(vh, i10);
        }

        public abstract VH l(ViewGroup viewGroup, int i10);

        public void m(RecyclerView recyclerView) {
        }

        public boolean n(VH vh) {
            return false;
        }

        public void o(VH vh) {
        }

        public void p(VH vh) {
        }

        public void q(VH vh) {
        }

        public void r(i iVar) {
            this.f4881a.registerObserver(iVar);
        }

        public void s(boolean z9) {
            if (f()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f4882b = z9;
        }

        public void t(i iVar) {
            this.f4881a.unregisterObserver(iVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends Observable<i> {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public void a() {
        }
    }

    /* loaded from: classes.dex */
    public interface j {
        int a(int i10, int i11);
    }

    /* loaded from: classes.dex */
    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* loaded from: classes.dex */
    public static abstract class l {

        /* renamed from: a  reason: collision with root package name */
        private b f4883a = null;

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<a> f4884b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private long f4885c = 120;

        /* renamed from: d  reason: collision with root package name */
        private long f4886d = 120;

        /* renamed from: e  reason: collision with root package name */
        private long f4887e = 250;

        /* renamed from: f  reason: collision with root package name */
        private long f4888f = 250;

        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface b {
            void a(d0 d0Var);
        }

        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a  reason: collision with root package name */
            public int f4889a;

            /* renamed from: b  reason: collision with root package name */
            public int f4890b;

            /* renamed from: c  reason: collision with root package name */
            public int f4891c;

            /* renamed from: d  reason: collision with root package name */
            public int f4892d;

            public c a(d0 d0Var) {
                return b(d0Var, 0);
            }

            public c b(d0 d0Var, int i10) {
                View view = d0Var.f4861a;
                this.f4889a = view.getLeft();
                this.f4890b = view.getTop();
                this.f4891c = view.getRight();
                this.f4892d = view.getBottom();
                return this;
            }
        }

        static int e(d0 d0Var) {
            int i10 = d0Var.f4870j & 14;
            if (d0Var.t()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int n10 = d0Var.n();
                int j10 = d0Var.j();
                return (n10 == -1 || j10 == -1 || n10 == j10) ? i10 : i10 | RecognitionOptions.PDF417;
            }
            return i10;
        }

        public abstract boolean a(d0 d0Var, c cVar, c cVar2);

        public abstract boolean b(d0 d0Var, d0 d0Var2, c cVar, c cVar2);

        public abstract boolean c(d0 d0Var, c cVar, c cVar2);

        public abstract boolean d(d0 d0Var, c cVar, c cVar2);

        public abstract boolean f(d0 d0Var);

        public boolean g(d0 d0Var, List<Object> list) {
            return f(d0Var);
        }

        public final void h(d0 d0Var) {
            r(d0Var);
            b bVar = this.f4883a;
            if (bVar != null) {
                bVar.a(d0Var);
            }
        }

        public final void i() {
            int size = this.f4884b.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f4884b.get(i10).a();
            }
            this.f4884b.clear();
        }

        public abstract void j(d0 d0Var);

        public abstract void k();

        public long l() {
            return this.f4885c;
        }

        public long m() {
            return this.f4888f;
        }

        public long n() {
            return this.f4887e;
        }

        public long o() {
            return this.f4886d;
        }

        public abstract boolean p();

        public c q() {
            return new c();
        }

        public void r(d0 d0Var) {
        }

        public c s(a0 a0Var, d0 d0Var) {
            return q().a(d0Var);
        }

        public c t(a0 a0Var, d0 d0Var, int i10, List<Object> list) {
            return q().a(d0Var);
        }

        public abstract void u();

        void v(b bVar) {
            this.f4883a = bVar;
        }
    }

    /* loaded from: classes.dex */
    private class m implements l.b {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.b
        public void a(d0 d0Var) {
            d0Var.G(true);
            if (d0Var.f4868h != null && d0Var.f4869i == null) {
                d0Var.f4868h = null;
            }
            d0Var.f4869i = null;
            if (d0Var.I() || RecyclerView.this.U0(d0Var.f4861a) || !d0Var.x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(d0Var.f4861a, false);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class n {
        @Deprecated
        public void d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, a0 a0Var) {
            d(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        @Deprecated
        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            f(canvas, recyclerView);
        }

        @Deprecated
        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, a0 a0Var) {
            h(canvas, recyclerView);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class o {

        /* renamed from: a  reason: collision with root package name */
        androidx.recyclerview.widget.b f4894a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView f4895b;

        /* renamed from: c  reason: collision with root package name */
        private final o.b f4896c;

        /* renamed from: d  reason: collision with root package name */
        private final o.b f4897d;

        /* renamed from: e  reason: collision with root package name */
        androidx.recyclerview.widget.o f4898e;

        /* renamed from: f  reason: collision with root package name */
        androidx.recyclerview.widget.o f4899f;

        /* renamed from: g  reason: collision with root package name */
        z f4900g;

        /* renamed from: h  reason: collision with root package name */
        boolean f4901h;

        /* renamed from: i  reason: collision with root package name */
        boolean f4902i;

        /* renamed from: j  reason: collision with root package name */
        boolean f4903j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f4904k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f4905l;

        /* renamed from: m  reason: collision with root package name */
        int f4906m;

        /* renamed from: n  reason: collision with root package name */
        boolean f4907n;

        /* renamed from: o  reason: collision with root package name */
        private int f4908o;

        /* renamed from: p  reason: collision with root package name */
        private int f4909p;

        /* renamed from: q  reason: collision with root package name */
        private int f4910q;

        /* renamed from: r  reason: collision with root package name */
        private int f4911r;

        /* loaded from: classes.dex */
        class a implements o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public View a(int i10) {
                return o.this.N(i10);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b(View view) {
                return o.this.V(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return o.this.j0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return o.this.u0() - o.this.k0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return o.this.Y(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }
        }

        /* loaded from: classes.dex */
        class b implements o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.o.b
            public View a(int i10) {
                return o.this.N(i10);
            }

            @Override // androidx.recyclerview.widget.o.b
            public int b(View view) {
                return o.this.Z(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.o.b
            public int c() {
                return o.this.m0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int d() {
                return o.this.b0() - o.this.h0();
            }

            @Override // androidx.recyclerview.widget.o.b
            public int e(View view) {
                return o.this.T(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }
        }

        /* loaded from: classes.dex */
        public interface c {
            void a(int i10, int i11);
        }

        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            public int f4914a;

            /* renamed from: b  reason: collision with root package name */
            public int f4915b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f4916c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f4917d;
        }

        public o() {
            a aVar = new a();
            this.f4896c = aVar;
            b bVar = new b();
            this.f4897d = bVar;
            this.f4898e = new androidx.recyclerview.widget.o(aVar);
            this.f4899f = new androidx.recyclerview.widget.o(bVar);
            this.f4901h = false;
            this.f4902i = false;
            this.f4903j = false;
            this.f4904k = true;
            this.f4905l = true;
        }

        private void B1(v vVar, int i10, View view) {
            d0 f02 = RecyclerView.f0(view);
            if (f02.J()) {
                return;
            }
            if (f02.t() && !f02.v() && !this.f4895b.f4811p.g()) {
                w1(i10);
                vVar.C(f02);
                return;
            }
            C(i10);
            vVar.D(view);
            this.f4895b.f4799j.k(f02);
        }

        private static boolean C0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 <= 0 || i10 == i12) {
                if (mode == Integer.MIN_VALUE) {
                    return size >= i10;
                } else if (mode != 0) {
                    return mode == 1073741824 && size == i10;
                } else {
                    return true;
                }
            }
            return false;
        }

        private void D(int i10, View view) {
            this.f4894a.d(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
            if (r5 == 1073741824) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int P(int i10, int i11, int i12, int i13, boolean z9) {
            int max = Math.max(0, i10 - i12);
            if (z9) {
                if (i13 < 0) {
                    if (i13 == -1) {
                        if (i11 != Integer.MIN_VALUE) {
                            if (i11 != 0) {
                            }
                        }
                        i13 = max;
                    }
                    i11 = 0;
                    i13 = 0;
                }
                i11 = 1073741824;
            } else {
                if (i13 < 0) {
                    if (i13 != -1) {
                        if (i13 == -2) {
                            i11 = (i11 == Integer.MIN_VALUE || i11 == 1073741824) ? Integer.MIN_VALUE : 0;
                        }
                        i11 = 0;
                        i13 = 0;
                    }
                    i13 = max;
                }
                i11 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] Q(View view, Rect rect) {
            int[] iArr = new int[2];
            int j02 = j0();
            int m02 = m0();
            int u02 = u0() - k0();
            int b02 = b0() - h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i10 = left - j02;
            int min = Math.min(0, i10);
            int i11 = top - m02;
            int min2 = Math.min(0, i11);
            int i12 = width - u02;
            int max = Math.max(0, i12);
            int max2 = Math.max(0, height - b02);
            if (d0() != 1) {
                if (min == 0) {
                    min = Math.min(i10, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i12);
            }
            if (min2 == 0) {
                min2 = Math.min(i11, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        private void k(View view, int i10, boolean z9) {
            d0 f02 = RecyclerView.f0(view);
            if (z9 || f02.v()) {
                this.f4895b.f4799j.b(f02);
            } else {
                this.f4895b.f4799j.p(f02);
            }
            p pVar = (p) view.getLayoutParams();
            if (f02.L() || f02.w()) {
                if (f02.w()) {
                    f02.K();
                } else {
                    f02.e();
                }
                this.f4894a.c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f4895b) {
                int m10 = this.f4894a.m(view);
                if (i10 == -1) {
                    i10 = this.f4894a.g();
                }
                if (m10 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f4895b.indexOfChild(view) + this.f4895b.P());
                } else if (m10 != i10) {
                    this.f4895b.f4813q.H0(m10, i10);
                }
            } else {
                this.f4894a.a(view, i10, false);
                pVar.f4920c = true;
                z zVar = this.f4900g;
                if (zVar != null && zVar.h()) {
                    this.f4900g.k(view);
                }
            }
            if (pVar.f4921d) {
                f02.f4861a.invalidate();
                pVar.f4921d = false;
            }
        }

        public static d o0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t1.c.f15469f, i10, i11);
            dVar.f4914a = obtainStyledAttributes.getInt(t1.c.f15470g, 1);
            dVar.f4915b = obtainStyledAttributes.getInt(t1.c.f15480q, 1);
            dVar.f4916c = obtainStyledAttributes.getBoolean(t1.c.f15479p, false);
            dVar.f4917d = obtainStyledAttributes.getBoolean(t1.c.f15481r, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i11, i12) : size : Math.min(size, Math.max(i11, i12));
        }

        private boolean z0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int j02 = j0();
            int m02 = m0();
            int u02 = u0() - k0();
            int b02 = b0() - h0();
            Rect rect = this.f4895b.f4805m;
            U(focusedChild, rect);
            return rect.left - i10 < u02 && rect.right - i10 > j02 && rect.top - i11 < b02 && rect.bottom - i11 > m02;
        }

        public int A(a0 a0Var) {
            return 0;
        }

        public final boolean A0() {
            return this.f4905l;
        }

        public void A1() {
            this.f4901h = true;
        }

        public void B(v vVar) {
            for (int O = O() - 1; O >= 0; O--) {
                B1(vVar, O, N(O));
            }
        }

        public boolean B0(v vVar, a0 a0Var) {
            return false;
        }

        public void C(int i10) {
            D(i10, N(i10));
        }

        public int C1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        public boolean D0() {
            z zVar = this.f4900g;
            return zVar != null && zVar.h();
        }

        public void D1(int i10) {
        }

        void E(RecyclerView recyclerView) {
            this.f4902i = true;
            M0(recyclerView);
        }

        public boolean E0(View view, boolean z9, boolean z10) {
            boolean z11 = this.f4898e.b(view, 24579) && this.f4899f.b(view, 24579);
            return z9 ? z11 : !z11;
        }

        public int E1(int i10, v vVar, a0 a0Var) {
            return 0;
        }

        void F(RecyclerView recyclerView, v vVar) {
            this.f4902i = false;
            O0(recyclerView, vVar);
        }

        public void F0(View view, int i10, int i11, int i12, int i13) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f4919b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void F1(RecyclerView recyclerView) {
            G1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public View G(View view) {
            View R;
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null || (R = recyclerView.R(view)) == null || this.f4894a.n(R)) {
                return null;
            }
            return R;
        }

        public void G0(View view, int i10, int i11) {
            p pVar = (p) view.getLayoutParams();
            Rect j02 = this.f4895b.j0(view);
            int i12 = i10 + j02.left + j02.right;
            int i13 = i11 + j02.top + j02.bottom;
            int P = P(u0(), v0(), j0() + k0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i12, ((ViewGroup.MarginLayoutParams) pVar).width, p());
            int P2 = P(b0(), c0(), m0() + h0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) pVar).height, q());
            if (L1(view, P, P2, pVar)) {
                view.measure(P, P2);
            }
        }

        void G1(int i10, int i11) {
            this.f4910q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f4908o = mode;
            if (mode == 0 && !RecyclerView.E0) {
                this.f4910q = 0;
            }
            this.f4911r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f4909p = mode2;
            if (mode2 != 0 || RecyclerView.E0) {
                return;
            }
            this.f4911r = 0;
        }

        public View H(int i10) {
            int O = O();
            for (int i11 = 0; i11 < O; i11++) {
                View N = N(i11);
                d0 f02 = RecyclerView.f0(N);
                if (f02 != null && f02.m() == i10 && !f02.J() && (this.f4895b.f4804l0.e() || !f02.v())) {
                    return N;
                }
            }
            return null;
        }

        public void H0(int i10, int i11) {
            View N = N(i10);
            if (N != null) {
                C(i10);
                m(N, i11);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f4895b.toString());
        }

        public void H1(int i10, int i11) {
            this.f4895b.setMeasuredDimension(i10, i11);
        }

        public abstract p I();

        public void I0(int i10) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                recyclerView.y0(i10);
            }
        }

        public void I1(Rect rect, int i10, int i11) {
            H1(s(i10, rect.width() + j0() + k0(), g0()), s(i11, rect.height() + m0() + h0(), f0()));
        }

        public p J(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public void J0(int i10) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                recyclerView.z0(i10);
            }
        }

        void J1(int i10, int i11) {
            int O = O();
            if (O == 0) {
                this.f4895b.w(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < O; i16++) {
                View N = N(i16);
                Rect rect = this.f4895b.f4805m;
                U(N, rect);
                int i17 = rect.left;
                if (i17 < i14) {
                    i14 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i15) {
                    i15 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i13) {
                    i13 = i20;
                }
            }
            this.f4895b.f4805m.set(i14, i15, i12, i13);
            I1(this.f4895b.f4805m, i10, i11);
        }

        public p K(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof p ? new p((p) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public void K0(g gVar, g gVar2) {
        }

        void K1(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f4895b = null;
                this.f4894a = null;
                height = 0;
                this.f4910q = 0;
            } else {
                this.f4895b = recyclerView;
                this.f4894a = recyclerView.f4797i;
                this.f4910q = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.f4911r = height;
            this.f4908o = 1073741824;
            this.f4909p = 1073741824;
        }

        public int L() {
            return -1;
        }

        public boolean L0(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean L1(View view, int i10, int i11, p pVar) {
            return (!view.isLayoutRequested() && this.f4904k && C0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && C0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int M(View view) {
            return ((p) view.getLayoutParams()).f4919b.bottom;
        }

        public void M0(RecyclerView recyclerView) {
        }

        boolean M1() {
            return false;
        }

        public View N(int i10) {
            androidx.recyclerview.widget.b bVar = this.f4894a;
            if (bVar != null) {
                return bVar.f(i10);
            }
            return null;
        }

        @Deprecated
        public void N0(RecyclerView recyclerView) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean N1(View view, int i10, int i11, p pVar) {
            return (this.f4904k && C0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) pVar).width) && C0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int O() {
            androidx.recyclerview.widget.b bVar = this.f4894a;
            if (bVar != null) {
                return bVar.g();
            }
            return 0;
        }

        public void O0(RecyclerView recyclerView, v vVar) {
            N0(recyclerView);
        }

        public void O1(RecyclerView recyclerView, a0 a0Var, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public View P0(View view, int i10, v vVar, a0 a0Var) {
            return null;
        }

        public void P1(z zVar) {
            z zVar2 = this.f4900g;
            if (zVar2 != null && zVar != zVar2 && zVar2.h()) {
                this.f4900g.r();
            }
            this.f4900g = zVar;
            zVar.q(this.f4895b, this);
        }

        public void Q0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4895b;
            R0(recyclerView.f4791f, recyclerView.f4804l0, accessibilityEvent);
        }

        void Q1() {
            z zVar = this.f4900g;
            if (zVar != null) {
                zVar.r();
            }
        }

        public boolean R() {
            RecyclerView recyclerView = this.f4895b;
            return recyclerView != null && recyclerView.f4801k;
        }

        public void R0(v vVar, a0 a0Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z9 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f4895b.canScrollVertically(-1) && !this.f4895b.canScrollHorizontally(-1) && !this.f4895b.canScrollHorizontally(1)) {
                z9 = false;
            }
            accessibilityEvent.setScrollable(z9);
            g gVar = this.f4895b.f4811p;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.c());
            }
        }

        public boolean R1() {
            return false;
        }

        public int S(v vVar, a0 a0Var) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null || recyclerView.f4811p == null || !p()) {
                return 1;
            }
            return this.f4895b.f4811p.c();
        }

        public void S0(v vVar, a0 a0Var, x0.n nVar) {
            if (this.f4895b.canScrollVertically(-1) || this.f4895b.canScrollHorizontally(-1)) {
                nVar.a(8192);
                nVar.B0(true);
            }
            if (this.f4895b.canScrollVertically(1) || this.f4895b.canScrollHorizontally(1)) {
                nVar.a(RecognitionOptions.AZTEC);
                nVar.B0(true);
            }
            nVar.l0(n.e.a(q0(vVar, a0Var), S(vVar, a0Var), B0(vVar, a0Var), r0(vVar, a0Var)));
        }

        public int T(View view) {
            return view.getBottom() + M(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void T0(x0.n nVar) {
            RecyclerView recyclerView = this.f4895b;
            S0(recyclerView.f4791f, recyclerView.f4804l0, nVar);
        }

        public void U(View view, Rect rect) {
            RecyclerView.g0(view, rect);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void U0(View view, x0.n nVar) {
            d0 f02 = RecyclerView.f0(view);
            if (f02 == null || f02.v() || this.f4894a.n(f02.f4861a)) {
                return;
            }
            RecyclerView recyclerView = this.f4895b;
            V0(recyclerView.f4791f, recyclerView.f4804l0, view, nVar);
        }

        public int V(View view) {
            return view.getLeft() - e0(view);
        }

        public void V0(v vVar, a0 a0Var, View view, x0.n nVar) {
            nVar.m0(n.f.a(q() ? n0(view) : 0, 1, p() ? n0(view) : 0, 1, false, false));
        }

        public int W(View view) {
            Rect rect = ((p) view.getLayoutParams()).f4919b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public View W0(View view, int i10) {
            return null;
        }

        public int X(View view) {
            Rect rect = ((p) view.getLayoutParams()).f4919b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void X0(RecyclerView recyclerView, int i10, int i11) {
        }

        public int Y(View view) {
            return view.getRight() + p0(view);
        }

        public void Y0(RecyclerView recyclerView) {
        }

        public int Z(View view) {
            return view.getTop() - s0(view);
        }

        public void Z0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public View a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f4894a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void a1(RecyclerView recyclerView, int i10, int i11) {
        }

        public int b0() {
            return this.f4911r;
        }

        public void b1(RecyclerView recyclerView, int i10, int i11) {
        }

        public int c0() {
            return this.f4909p;
        }

        public void c1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            b1(recyclerView, i10, i11);
        }

        public int d0() {
            return v0.D(this.f4895b);
        }

        public void d1(v vVar, a0 a0Var) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int e() {
            RecyclerView recyclerView = this.f4895b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.c();
            }
            return 0;
        }

        public int e0(View view) {
            return ((p) view.getLayoutParams()).f4919b.left;
        }

        public void e1(a0 a0Var) {
        }

        public int f0() {
            return v0.E(this.f4895b);
        }

        public void f1(v vVar, a0 a0Var, int i10, int i11) {
            this.f4895b.w(i10, i11);
        }

        public void g(View view) {
            h(view, -1);
        }

        public int g0() {
            return v0.F(this.f4895b);
        }

        @Deprecated
        public boolean g1(RecyclerView recyclerView, View view, View view2) {
            return D0() || recyclerView.t0();
        }

        public void h(View view, int i10) {
            k(view, i10, true);
        }

        public int h0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public boolean h1(RecyclerView recyclerView, a0 a0Var, View view, View view2) {
            return g1(recyclerView, view, view2);
        }

        public void i(View view) {
            j(view, -1);
        }

        public int i0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return v0.H(recyclerView);
            }
            return 0;
        }

        public void i1(Parcelable parcelable) {
        }

        public void j(View view, int i10) {
            k(view, i10, false);
        }

        public int j0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public Parcelable j1() {
            return null;
        }

        public int k0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public void k1(int i10) {
        }

        public void l(String str) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int l0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return v0.I(recyclerView);
            }
            return 0;
        }

        void l1(z zVar) {
            if (this.f4900g == zVar) {
                this.f4900g = null;
            }
        }

        public void m(View view, int i10) {
            n(view, i10, (p) view.getLayoutParams());
        }

        public int m0() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean m1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f4895b;
            return n1(recyclerView.f4791f, recyclerView.f4804l0, i10, bundle);
        }

        public void n(View view, int i10, p pVar) {
            d0 f02 = RecyclerView.f0(view);
            if (f02.v()) {
                this.f4895b.f4799j.b(f02);
            } else {
                this.f4895b.f4799j.p(f02);
            }
            this.f4894a.c(view, i10, pVar, f02.v());
        }

        public int n0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        public boolean n1(v vVar, a0 a0Var, int i10, Bundle bundle) {
            int b02;
            int u02;
            int i11;
            int i12;
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null) {
                return false;
            }
            if (i10 == 4096) {
                b02 = recyclerView.canScrollVertically(1) ? (b0() - m0()) - h0() : 0;
                if (this.f4895b.canScrollHorizontally(1)) {
                    u02 = (u0() - j0()) - k0();
                    i11 = b02;
                    i12 = u02;
                }
                i11 = b02;
                i12 = 0;
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                b02 = recyclerView.canScrollVertically(-1) ? -((b0() - m0()) - h0()) : 0;
                if (this.f4895b.canScrollHorizontally(-1)) {
                    u02 = -((u0() - j0()) - k0());
                    i11 = b02;
                    i12 = u02;
                }
                i11 = b02;
                i12 = 0;
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f4895b.n1(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void o(View view, Rect rect) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean o1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f4895b;
            return p1(recyclerView.f4791f, recyclerView.f4804l0, view, i10, bundle);
        }

        public boolean p() {
            return false;
        }

        public int p0(View view) {
            return ((p) view.getLayoutParams()).f4919b.right;
        }

        public boolean p1(v vVar, a0 a0Var, View view, int i10, Bundle bundle) {
            return false;
        }

        public boolean q() {
            return false;
        }

        public int q0(v vVar, a0 a0Var) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView == null || recyclerView.f4811p == null || !q()) {
                return 1;
            }
            return this.f4895b.f4811p.c();
        }

        public void q1(v vVar) {
            for (int O = O() - 1; O >= 0; O--) {
                if (!RecyclerView.f0(N(O)).J()) {
                    t1(O, vVar);
                }
            }
        }

        public boolean r(p pVar) {
            return pVar != null;
        }

        public int r0(v vVar, a0 a0Var) {
            return 0;
        }

        void r1(v vVar) {
            int j10 = vVar.j();
            for (int i10 = j10 - 1; i10 >= 0; i10--) {
                View n10 = vVar.n(i10);
                d0 f02 = RecyclerView.f0(n10);
                if (!f02.J()) {
                    f02.G(false);
                    if (f02.x()) {
                        this.f4895b.removeDetachedView(n10, false);
                    }
                    l lVar = this.f4895b.Q;
                    if (lVar != null) {
                        lVar.j(f02);
                    }
                    f02.G(true);
                    vVar.y(n10);
                }
            }
            vVar.e();
            if (j10 > 0) {
                this.f4895b.invalidate();
            }
        }

        public int s0(View view) {
            return ((p) view.getLayoutParams()).f4919b.top;
        }

        public void s1(View view, v vVar) {
            v1(view);
            vVar.B(view);
        }

        public void t(int i10, int i11, a0 a0Var, c cVar) {
        }

        public void t0(View view, boolean z9, Rect rect) {
            Matrix matrix;
            if (z9) {
                Rect rect2 = ((p) view.getLayoutParams()).f4919b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f4895b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f4895b.f4809o;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void t1(int i10, v vVar) {
            View N = N(i10);
            w1(i10);
            vVar.B(N);
        }

        public void u(int i10, c cVar) {
        }

        public int u0() {
            return this.f4910q;
        }

        public boolean u1(Runnable runnable) {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public int v(a0 a0Var) {
            return 0;
        }

        public int v0() {
            return this.f4908o;
        }

        public void v1(View view) {
            this.f4894a.p(view);
        }

        public int w(a0 a0Var) {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean w0() {
            int O = O();
            for (int i10 = 0; i10 < O; i10++) {
                ViewGroup.LayoutParams layoutParams = N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void w1(int i10) {
            if (N(i10) != null) {
                this.f4894a.q(i10);
            }
        }

        public int x(a0 a0Var) {
            return 0;
        }

        public boolean x0() {
            return this.f4902i;
        }

        public boolean x1(RecyclerView recyclerView, View view, Rect rect, boolean z9) {
            return y1(recyclerView, view, rect, z9, false);
        }

        public int y(a0 a0Var) {
            return 0;
        }

        public boolean y0() {
            return this.f4903j;
        }

        public boolean y1(RecyclerView recyclerView, View view, Rect rect, boolean z9, boolean z10) {
            int[] Q = Q(view, rect);
            int i10 = Q[0];
            int i11 = Q[1];
            if ((!z10 || z0(recyclerView, i10, i11)) && !(i10 == 0 && i11 == 0)) {
                if (z9) {
                    recyclerView.scrollBy(i10, i11);
                } else {
                    recyclerView.k1(i10, i11);
                }
                return true;
            }
            return false;
        }

        public int z(a0 a0Var) {
            return 0;
        }

        public void z1() {
            RecyclerView recyclerView = this.f4895b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class p extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        d0 f4918a;

        /* renamed from: b  reason: collision with root package name */
        final Rect f4919b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4920c;

        /* renamed from: d  reason: collision with root package name */
        boolean f4921d;

        public p(int i10, int i11) {
            super(i10, i11);
            this.f4919b = new Rect();
            this.f4920c = true;
            this.f4921d = false;
        }

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4919b = new Rect();
            this.f4920c = true;
            this.f4921d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4919b = new Rect();
            this.f4920c = true;
            this.f4921d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4919b = new Rect();
            this.f4920c = true;
            this.f4921d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f4919b = new Rect();
            this.f4920c = true;
            this.f4921d = false;
        }

        public int a() {
            return this.f4918a.m();
        }

        public boolean b() {
            return this.f4918a.y();
        }

        public boolean c() {
            return this.f4918a.v();
        }

        public boolean d() {
            return this.f4918a.t();
        }
    }

    /* loaded from: classes.dex */
    public interface q {
        void a(View view);

        void b(View view);
    }

    /* loaded from: classes.dex */
    public static abstract class r {
        public abstract boolean a(int i10, int i11);
    }

    /* loaded from: classes.dex */
    public interface s {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z9);
    }

    /* loaded from: classes.dex */
    public static abstract class t {
        public void a(RecyclerView recyclerView, int i10) {
        }

        public void b(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    /* loaded from: classes.dex */
    public static class u {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<a> f4922a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private int f4923b = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ArrayList<d0> f4924a = new ArrayList<>();

            /* renamed from: b  reason: collision with root package name */
            int f4925b = 5;

            /* renamed from: c  reason: collision with root package name */
            long f4926c = 0;

            /* renamed from: d  reason: collision with root package name */
            long f4927d = 0;

            a() {
            }
        }

        private a g(int i10) {
            a aVar = this.f4922a.get(i10);
            if (aVar == null) {
                a aVar2 = new a();
                this.f4922a.put(i10, aVar2);
                return aVar2;
            }
            return aVar;
        }

        void a() {
            this.f4923b++;
        }

        public void b() {
            for (int i10 = 0; i10 < this.f4922a.size(); i10++) {
                this.f4922a.valueAt(i10).f4924a.clear();
            }
        }

        void c() {
            this.f4923b--;
        }

        void d(int i10, long j10) {
            a g10 = g(i10);
            g10.f4927d = j(g10.f4927d, j10);
        }

        void e(int i10, long j10) {
            a g10 = g(i10);
            g10.f4926c = j(g10.f4926c, j10);
        }

        public d0 f(int i10) {
            a aVar = this.f4922a.get(i10);
            if (aVar == null || aVar.f4924a.isEmpty()) {
                return null;
            }
            ArrayList<d0> arrayList = aVar.f4924a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).r()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z9) {
            if (gVar != null) {
                c();
            }
            if (!z9 && this.f4923b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(d0 d0Var) {
            int l10 = d0Var.l();
            ArrayList<d0> arrayList = g(l10).f4924a;
            if (this.f4922a.get(l10).f4925b <= arrayList.size()) {
                return;
            }
            d0Var.D();
            arrayList.add(d0Var);
        }

        long j(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        boolean k(int i10, long j10, long j11) {
            long j12 = g(i10).f4927d;
            return j12 == 0 || j10 + j12 < j11;
        }

        boolean l(int i10, long j10, long j11) {
            long j12 = g(i10).f4926c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    /* loaded from: classes.dex */
    public final class v {

        /* renamed from: a  reason: collision with root package name */
        final ArrayList<d0> f4928a;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<d0> f4929b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<d0> f4930c;

        /* renamed from: d  reason: collision with root package name */
        private final List<d0> f4931d;

        /* renamed from: e  reason: collision with root package name */
        private int f4932e;

        /* renamed from: f  reason: collision with root package name */
        int f4933f;

        /* renamed from: g  reason: collision with root package name */
        u f4934g;

        public v() {
            ArrayList<d0> arrayList = new ArrayList<>();
            this.f4928a = arrayList;
            this.f4929b = null;
            this.f4930c = new ArrayList<>();
            this.f4931d = Collections.unmodifiableList(arrayList);
            this.f4932e = 2;
            this.f4933f = 2;
        }

        private boolean H(d0 d0Var, int i10, int i11, long j10) {
            d0Var.f4878r = RecyclerView.this;
            int l10 = d0Var.l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 == Long.MAX_VALUE || this.f4934g.k(l10, nanoTime, j10)) {
                RecyclerView.this.f4811p.a(d0Var, i10);
                this.f4934g.d(d0Var.l(), RecyclerView.this.getNanoTime() - nanoTime);
                b(d0Var);
                if (RecyclerView.this.f4804l0.e()) {
                    d0Var.f4867g = i11;
                    return true;
                }
                return true;
            }
            return false;
        }

        private void b(d0 d0Var) {
            if (RecyclerView.this.s0()) {
                View view = d0Var.f4861a;
                if (v0.B(view) == 0) {
                    v0.B0(view, 1);
                }
                androidx.recyclerview.widget.k kVar = RecyclerView.this.f4818s0;
                if (kVar == null) {
                    return;
                }
                androidx.core.view.a n10 = kVar.n();
                if (n10 instanceof k.a) {
                    ((k.a) n10).o(view);
                }
                v0.r0(view, n10);
            }
        }

        private void q(ViewGroup viewGroup, boolean z9) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z9) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        private void r(d0 d0Var) {
            View view = d0Var.f4861a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i10) {
            a(this.f4930c.get(i10), true);
            this.f4930c.remove(i10);
        }

        public void B(View view) {
            d0 f02 = RecyclerView.f0(view);
            if (f02.x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (f02.w()) {
                f02.K();
            } else if (f02.L()) {
                f02.e();
            }
            C(f02);
            if (RecyclerView.this.Q == null || f02.u()) {
                return;
            }
            RecyclerView.this.Q.j(f02);
        }

        void C(d0 d0Var) {
            boolean z9;
            boolean z10 = true;
            if (d0Var.w() || d0Var.f4861a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(d0Var.w());
                sb.append(" isAttached:");
                sb.append(d0Var.f4861a.getParent() != null);
                sb.append(RecyclerView.this.P());
                throw new IllegalArgumentException(sb.toString());
            } else if (d0Var.x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + d0Var + RecyclerView.this.P());
            } else if (d0Var.J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.P());
            } else {
                boolean h10 = d0Var.h();
                g gVar = RecyclerView.this.f4811p;
                if ((gVar != null && h10 && gVar.n(d0Var)) || d0Var.u()) {
                    if (this.f4933f <= 0 || d0Var.p(526)) {
                        z9 = false;
                    } else {
                        int size = this.f4930c.size();
                        if (size >= this.f4933f && size > 0) {
                            A(0);
                            size--;
                        }
                        if (RecyclerView.G0 && size > 0 && !RecyclerView.this.f4802k0.d(d0Var.f4863c)) {
                            int i10 = size - 1;
                            while (i10 >= 0) {
                                if (!RecyclerView.this.f4802k0.d(this.f4930c.get(i10).f4863c)) {
                                    break;
                                }
                                i10--;
                            }
                            size = i10 + 1;
                        }
                        this.f4930c.add(size, d0Var);
                        z9 = true;
                    }
                    if (!z9) {
                        a(d0Var, true);
                        r1 = z9;
                        RecyclerView.this.f4799j.q(d0Var);
                        if (r1 && !z10 && h10) {
                            d0Var.f4878r = null;
                            return;
                        }
                        return;
                    }
                    r1 = z9;
                }
                z10 = false;
                RecyclerView.this.f4799j.q(d0Var);
                if (r1) {
                }
            }
        }

        void D(View view) {
            ArrayList<d0> arrayList;
            d0 f02 = RecyclerView.f0(view);
            if (!f02.p(12) && f02.y() && !RecyclerView.this.p(f02)) {
                if (this.f4929b == null) {
                    this.f4929b = new ArrayList<>();
                }
                f02.H(this, true);
                arrayList = this.f4929b;
            } else if (f02.t() && !f02.v() && !RecyclerView.this.f4811p.g()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.P());
            } else {
                f02.H(this, false);
                arrayList = this.f4928a;
            }
            arrayList.add(f02);
        }

        void E(u uVar) {
            u uVar2 = this.f4934g;
            if (uVar2 != null) {
                uVar2.c();
            }
            this.f4934g = uVar;
            if (uVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f4934g.a();
        }

        void F(b0 b0Var) {
        }

        public void G(int i10) {
            this.f4932e = i10;
            K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x017f  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01b7  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01cc A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public d0 I(int i10, boolean z9, long j10) {
            d0 d0Var;
            boolean z10;
            d0 d0Var2;
            boolean z11;
            boolean H;
            ViewGroup.LayoutParams layoutParams;
            p pVar;
            ViewGroup.LayoutParams generateLayoutParams;
            RecyclerView V;
            if (i10 < 0 || i10 >= RecyclerView.this.f4804l0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f4804l0.b() + RecyclerView.this.P());
            }
            boolean z12 = true;
            if (RecyclerView.this.f4804l0.e()) {
                d0Var = h(i10);
                if (d0Var != null) {
                    z10 = true;
                    if (d0Var == null && (d0Var = m(i10, z9)) != null) {
                        if (L(d0Var)) {
                            if (!z9) {
                                d0Var.b(4);
                                if (d0Var.w()) {
                                    RecyclerView.this.removeDetachedView(d0Var.f4861a, false);
                                    d0Var.K();
                                } else if (d0Var.L()) {
                                    d0Var.e();
                                }
                                C(d0Var);
                            }
                            d0Var = null;
                        } else {
                            z10 = true;
                        }
                    }
                    if (d0Var == null) {
                        int m10 = RecyclerView.this.f4795h.m(i10);
                        if (m10 < 0 || m10 >= RecyclerView.this.f4811p.c()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + m10 + ").state:" + RecyclerView.this.f4804l0.b() + RecyclerView.this.P());
                        }
                        int e10 = RecyclerView.this.f4811p.e(m10);
                        if (RecyclerView.this.f4811p.g() && (d0Var = l(RecyclerView.this.f4811p.d(m10), e10, z9)) != null) {
                            d0Var.f4863c = m10;
                            z10 = true;
                        }
                        if (d0Var == null) {
                            d0 f10 = i().f(e10);
                            if (f10 != null) {
                                f10.D();
                                if (RecyclerView.D0) {
                                    r(f10);
                                }
                            }
                            d0Var = f10;
                        }
                        if (d0Var == null) {
                            long nanoTime = RecyclerView.this.getNanoTime();
                            if (j10 == Long.MAX_VALUE || this.f4934g.l(e10, nanoTime, j10)) {
                                RecyclerView recyclerView = RecyclerView.this;
                                d0 b10 = recyclerView.f4811p.b(recyclerView, e10);
                                if (RecyclerView.G0 && (V = RecyclerView.V(b10.f4861a)) != null) {
                                    b10.f4862b = new WeakReference<>(V);
                                }
                                this.f4934g.e(e10, RecyclerView.this.getNanoTime() - nanoTime);
                                d0Var2 = b10;
                                z11 = z10;
                                if (z11 && !RecyclerView.this.f4804l0.e() && d0Var2.p(8192)) {
                                    d0Var2.F(0, 8192);
                                    if (RecyclerView.this.f4804l0.f4844k) {
                                        int e11 = l.e(d0Var2) | RecognitionOptions.AZTEC;
                                        RecyclerView recyclerView2 = RecyclerView.this;
                                        RecyclerView.this.Q0(d0Var2, recyclerView2.Q.t(recyclerView2.f4804l0, d0Var2, e11, d0Var2.o()));
                                    }
                                }
                                if (!RecyclerView.this.f4804l0.e() && d0Var2.s()) {
                                    d0Var2.f4867g = i10;
                                } else if (d0Var2.s() || d0Var2.z() || d0Var2.t()) {
                                    H = H(d0Var2, RecyclerView.this.f4795h.m(i10), i10, j10);
                                    layoutParams = d0Var2.f4861a.getLayoutParams();
                                    if (layoutParams != null) {
                                        generateLayoutParams = RecyclerView.this.generateDefaultLayoutParams();
                                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                                        pVar = (p) layoutParams;
                                        pVar.f4918a = d0Var2;
                                        pVar.f4921d = (z11 || !H) ? false : false;
                                        return d0Var2;
                                    } else {
                                        generateLayoutParams = RecyclerView.this.generateLayoutParams(layoutParams);
                                    }
                                    pVar = (p) generateLayoutParams;
                                    d0Var2.f4861a.setLayoutParams(pVar);
                                    pVar.f4918a = d0Var2;
                                    pVar.f4921d = (z11 || !H) ? false : false;
                                    return d0Var2;
                                }
                                H = false;
                                layoutParams = d0Var2.f4861a.getLayoutParams();
                                if (layoutParams != null) {
                                }
                                pVar = (p) generateLayoutParams;
                                d0Var2.f4861a.setLayoutParams(pVar);
                                pVar.f4918a = d0Var2;
                                pVar.f4921d = (z11 || !H) ? false : false;
                                return d0Var2;
                            }
                            return null;
                        }
                    }
                    d0Var2 = d0Var;
                    z11 = z10;
                    if (z11) {
                        d0Var2.F(0, 8192);
                        if (RecyclerView.this.f4804l0.f4844k) {
                        }
                    }
                    if (!RecyclerView.this.f4804l0.e()) {
                    }
                    if (d0Var2.s()) {
                    }
                    H = H(d0Var2, RecyclerView.this.f4795h.m(i10), i10, j10);
                    layoutParams = d0Var2.f4861a.getLayoutParams();
                    if (layoutParams != null) {
                    }
                    pVar = (p) generateLayoutParams;
                    d0Var2.f4861a.setLayoutParams(pVar);
                    pVar.f4918a = d0Var2;
                    pVar.f4921d = (z11 || !H) ? false : false;
                    return d0Var2;
                }
            } else {
                d0Var = null;
            }
            z10 = false;
            if (d0Var == null) {
                if (L(d0Var)) {
                }
            }
            if (d0Var == null) {
            }
            d0Var2 = d0Var;
            z11 = z10;
            if (z11) {
            }
            if (!RecyclerView.this.f4804l0.e()) {
            }
            if (d0Var2.s()) {
            }
            H = H(d0Var2, RecyclerView.this.f4795h.m(i10), i10, j10);
            layoutParams = d0Var2.f4861a.getLayoutParams();
            if (layoutParams != null) {
            }
            pVar = (p) generateLayoutParams;
            d0Var2.f4861a.setLayoutParams(pVar);
            pVar.f4918a = d0Var2;
            pVar.f4921d = (z11 || !H) ? false : false;
            return d0Var2;
        }

        void J(d0 d0Var) {
            (d0Var.f4875o ? this.f4929b : this.f4928a).remove(d0Var);
            d0Var.f4874n = null;
            d0Var.f4875o = false;
            d0Var.e();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void K() {
            o oVar = RecyclerView.this.f4813q;
            this.f4933f = this.f4932e + (oVar != null ? oVar.f4906m : 0);
            for (int size = this.f4930c.size() - 1; size >= 0 && this.f4930c.size() > this.f4933f; size--) {
                A(size);
            }
        }

        boolean L(d0 d0Var) {
            if (d0Var.v()) {
                return RecyclerView.this.f4804l0.e();
            }
            int i10 = d0Var.f4863c;
            if (i10 >= 0 && i10 < RecyclerView.this.f4811p.c()) {
                if (RecyclerView.this.f4804l0.e() || RecyclerView.this.f4811p.e(d0Var.f4863c) == d0Var.l()) {
                    return !RecyclerView.this.f4811p.g() || d0Var.k() == RecyclerView.this.f4811p.d(d0Var.f4863c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + d0Var + RecyclerView.this.P());
        }

        void M(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f4930c.size() - 1; size >= 0; size--) {
                d0 d0Var = this.f4930c.get(size);
                if (d0Var != null && (i12 = d0Var.f4863c) >= i10 && i12 < i13) {
                    d0Var.b(2);
                    A(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(d0 d0Var, boolean z9) {
            RecyclerView.r(d0Var);
            View view = d0Var.f4861a;
            androidx.recyclerview.widget.k kVar = RecyclerView.this.f4818s0;
            if (kVar != null) {
                androidx.core.view.a n10 = kVar.n();
                v0.r0(view, n10 instanceof k.a ? ((k.a) n10).n(view) : null);
            }
            if (z9) {
                g(d0Var);
            }
            d0Var.f4878r = null;
            i().i(d0Var);
        }

        public void c() {
            this.f4928a.clear();
            z();
        }

        void d() {
            int size = this.f4930c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f4930c.get(i10).c();
            }
            int size2 = this.f4928a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f4928a.get(i11).c();
            }
            ArrayList<d0> arrayList = this.f4929b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f4929b.get(i12).c();
                }
            }
        }

        void e() {
            this.f4928a.clear();
            ArrayList<d0> arrayList = this.f4929b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f4804l0.b()) {
                return !RecyclerView.this.f4804l0.e() ? i10 : RecyclerView.this.f4795h.m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f4804l0.b() + RecyclerView.this.P());
        }

        void g(d0 d0Var) {
            w wVar = RecyclerView.this.f4815r;
            if (wVar != null) {
                wVar.a(d0Var);
            }
            g gVar = RecyclerView.this.f4811p;
            if (gVar != null) {
                gVar.q(d0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4804l0 != null) {
                recyclerView.f4799j.q(d0Var);
            }
        }

        d0 h(int i10) {
            int size;
            int m10;
            ArrayList<d0> arrayList = this.f4929b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    d0 d0Var = this.f4929b.get(i11);
                    if (!d0Var.L() && d0Var.m() == i10) {
                        d0Var.b(32);
                        return d0Var;
                    }
                }
                if (RecyclerView.this.f4811p.g() && (m10 = RecyclerView.this.f4795h.m(i10)) > 0 && m10 < RecyclerView.this.f4811p.c()) {
                    long d10 = RecyclerView.this.f4811p.d(m10);
                    for (int i12 = 0; i12 < size; i12++) {
                        d0 d0Var2 = this.f4929b.get(i12);
                        if (!d0Var2.L() && d0Var2.k() == d10) {
                            d0Var2.b(32);
                            return d0Var2;
                        }
                    }
                }
            }
            return null;
        }

        u i() {
            if (this.f4934g == null) {
                this.f4934g = new u();
            }
            return this.f4934g;
        }

        int j() {
            return this.f4928a.size();
        }

        public List<d0> k() {
            return this.f4931d;
        }

        d0 l(long j10, int i10, boolean z9) {
            for (int size = this.f4928a.size() - 1; size >= 0; size--) {
                d0 d0Var = this.f4928a.get(size);
                if (d0Var.k() == j10 && !d0Var.L()) {
                    if (i10 == d0Var.l()) {
                        d0Var.b(32);
                        if (d0Var.v() && !RecyclerView.this.f4804l0.e()) {
                            d0Var.F(2, 14);
                        }
                        return d0Var;
                    } else if (!z9) {
                        this.f4928a.remove(size);
                        RecyclerView.this.removeDetachedView(d0Var.f4861a, false);
                        y(d0Var.f4861a);
                    }
                }
            }
            int size2 = this.f4930c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                d0 d0Var2 = this.f4930c.get(size2);
                if (d0Var2.k() == j10 && !d0Var2.r()) {
                    if (i10 == d0Var2.l()) {
                        if (!z9) {
                            this.f4930c.remove(size2);
                        }
                        return d0Var2;
                    } else if (!z9) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        d0 m(int i10, boolean z9) {
            View e10;
            int size = this.f4928a.size();
            for (int i11 = 0; i11 < size; i11++) {
                d0 d0Var = this.f4928a.get(i11);
                if (!d0Var.L() && d0Var.m() == i10 && !d0Var.t() && (RecyclerView.this.f4804l0.f4841h || !d0Var.v())) {
                    d0Var.b(32);
                    return d0Var;
                }
            }
            if (z9 || (e10 = RecyclerView.this.f4797i.e(i10)) == null) {
                int size2 = this.f4930c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    d0 d0Var2 = this.f4930c.get(i12);
                    if (!d0Var2.t() && d0Var2.m() == i10 && !d0Var2.r()) {
                        if (!z9) {
                            this.f4930c.remove(i12);
                        }
                        return d0Var2;
                    }
                }
                return null;
            }
            d0 f02 = RecyclerView.f0(e10);
            RecyclerView.this.f4797i.s(e10);
            int m10 = RecyclerView.this.f4797i.m(e10);
            if (m10 != -1) {
                RecyclerView.this.f4797i.d(m10);
                D(e10);
                f02.b(8224);
                return f02;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + f02 + RecyclerView.this.P());
        }

        View n(int i10) {
            return this.f4928a.get(i10).f4861a;
        }

        public View o(int i10) {
            return p(i10, false);
        }

        View p(int i10, boolean z9) {
            return I(i10, z9, Long.MAX_VALUE).f4861a;
        }

        void s() {
            int size = this.f4930c.size();
            for (int i10 = 0; i10 < size; i10++) {
                p pVar = (p) this.f4930c.get(i10).f4861a.getLayoutParams();
                if (pVar != null) {
                    pVar.f4920c = true;
                }
            }
        }

        void t() {
            int size = this.f4930c.size();
            for (int i10 = 0; i10 < size; i10++) {
                d0 d0Var = this.f4930c.get(i10);
                if (d0Var != null) {
                    d0Var.b(6);
                    d0Var.a(null);
                }
            }
            g gVar = RecyclerView.this.f4811p;
            if (gVar == null || !gVar.g()) {
                z();
            }
        }

        void u(int i10, int i11) {
            int size = this.f4930c.size();
            for (int i12 = 0; i12 < size; i12++) {
                d0 d0Var = this.f4930c.get(i12);
                if (d0Var != null && d0Var.f4863c >= i10) {
                    d0Var.A(i11, true);
                }
            }
        }

        void v(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f4930c.size();
            for (int i16 = 0; i16 < size; i16++) {
                d0 d0Var = this.f4930c.get(i16);
                if (d0Var != null && (i15 = d0Var.f4863c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        d0Var.A(i11 - i10, false);
                    } else {
                        d0Var.A(i12, false);
                    }
                }
            }
        }

        void w(int i10, int i11, boolean z9) {
            int i12 = i10 + i11;
            for (int size = this.f4930c.size() - 1; size >= 0; size--) {
                d0 d0Var = this.f4930c.get(size);
                if (d0Var != null) {
                    int i13 = d0Var.f4863c;
                    if (i13 >= i12) {
                        d0Var.A(-i11, z9);
                    } else if (i13 >= i10) {
                        d0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z9) {
            c();
            i().h(gVar, gVar2, z9);
        }

        void y(View view) {
            d0 f02 = RecyclerView.f0(view);
            f02.f4874n = null;
            f02.f4875o = false;
            f02.e();
            C(f02);
        }

        void z() {
            for (int size = this.f4930c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f4930c.clear();
            if (RecyclerView.G0) {
                RecyclerView.this.f4802k0.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface w {
        void a(d0 d0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class x extends i {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.o(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4804l0.f4840g = true;
            recyclerView.O0(true);
            if (RecyclerView.this.f4795h.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public static class y extends c1.a {
        public static final Parcelable.Creator<y> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        Parcelable f4937g;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<y> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public y createFromParcel(Parcel parcel) {
                return new y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public y[] newArray(int i10) {
                return new y[i10];
            }
        }

        y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4937g = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        y(Parcelable parcelable) {
            super(parcelable);
        }

        void b(y yVar) {
            this.f4937g = yVar.f4937g;
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f4937g, 0);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class z {

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView f4939b;

        /* renamed from: c  reason: collision with root package name */
        private o f4940c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4941d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4942e;

        /* renamed from: f  reason: collision with root package name */
        private View f4943f;

        /* renamed from: h  reason: collision with root package name */
        private boolean f4945h;

        /* renamed from: a  reason: collision with root package name */
        private int f4938a = -1;

        /* renamed from: g  reason: collision with root package name */
        private final a f4944g = new a(0, 0);

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private int f4946a;

            /* renamed from: b  reason: collision with root package name */
            private int f4947b;

            /* renamed from: c  reason: collision with root package name */
            private int f4948c;

            /* renamed from: d  reason: collision with root package name */
            private int f4949d;

            /* renamed from: e  reason: collision with root package name */
            private Interpolator f4950e;

            /* renamed from: f  reason: collision with root package name */
            private boolean f4951f;

            /* renamed from: g  reason: collision with root package name */
            private int f4952g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f4949d = -1;
                this.f4951f = false;
                this.f4952g = 0;
                this.f4946a = i10;
                this.f4947b = i11;
                this.f4948c = i12;
                this.f4950e = interpolator;
            }

            private void e() {
                if (this.f4950e != null && this.f4948c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f4948c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f4949d >= 0;
            }

            public void b(int i10) {
                this.f4949d = i10;
            }

            void c(RecyclerView recyclerView) {
                int i10 = this.f4949d;
                if (i10 >= 0) {
                    this.f4949d = -1;
                    recyclerView.v0(i10);
                    this.f4951f = false;
                } else if (!this.f4951f) {
                    this.f4952g = 0;
                } else {
                    e();
                    recyclerView.f4798i0.f(this.f4946a, this.f4947b, this.f4948c, this.f4950e);
                    int i11 = this.f4952g + 1;
                    this.f4952g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f4951f = false;
                }
            }

            public void d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f4946a = i10;
                this.f4947b = i11;
                this.f4948c = i12;
                this.f4950e = interpolator;
                this.f4951f = true;
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            PointF c(int i10);
        }

        public PointF a(int i10) {
            o e10 = e();
            if (e10 instanceof b) {
                return ((b) e10).c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i10) {
            return this.f4939b.f4813q.H(i10);
        }

        public int c() {
            return this.f4939b.f4813q.O();
        }

        public int d(View view) {
            return this.f4939b.d0(view);
        }

        public o e() {
            return this.f4940c;
        }

        public int f() {
            return this.f4938a;
        }

        public boolean g() {
            return this.f4941d;
        }

        public boolean h() {
            return this.f4942e;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float sqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i10, int i11) {
            PointF a10;
            RecyclerView recyclerView = this.f4939b;
            if (this.f4938a == -1 || recyclerView == null) {
                r();
            }
            if (this.f4941d && this.f4943f == null && this.f4940c != null && (a10 = a(this.f4938a)) != null) {
                float f10 = a10.x;
                if (f10 != 0.0f || a10.y != 0.0f) {
                    recyclerView.f1((int) Math.signum(f10), (int) Math.signum(a10.y), null);
                }
            }
            this.f4941d = false;
            View view = this.f4943f;
            if (view != null) {
                if (d(view) == this.f4938a) {
                    o(this.f4943f, recyclerView.f4804l0, this.f4944g);
                    this.f4944g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f4943f = null;
                }
            }
            if (this.f4942e) {
                l(i10, i11, recyclerView.f4804l0, this.f4944g);
                boolean a11 = this.f4944g.a();
                this.f4944g.c(recyclerView);
                if (a11 && this.f4942e) {
                    this.f4941d = true;
                    recyclerView.f4798i0.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f4943f = view;
            }
        }

        protected abstract void l(int i10, int i11, a0 a0Var, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, a0 a0Var, a aVar);

        public void p(int i10) {
            this.f4938a = i10;
        }

        void q(RecyclerView recyclerView, o oVar) {
            recyclerView.f4798i0.g();
            if (this.f4945h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f4939b = recyclerView;
            this.f4940c = oVar;
            int i10 = this.f4938a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f4804l0.f4834a = i10;
            this.f4942e = true;
            this.f4941d = true;
            this.f4943f = b(f());
            m();
            this.f4939b.f4798i0.e();
            this.f4945h = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void r() {
            if (this.f4942e) {
                this.f4942e = false;
                n();
                this.f4939b.f4804l0.f4834a = -1;
                this.f4943f = null;
                this.f4938a = -1;
                this.f4941d = false;
                this.f4940c.l1(this);
                this.f4940c = null;
                this.f4939b = null;
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        D0 = false;
        E0 = i10 >= 23;
        F0 = true;
        G0 = true;
        H0 = false;
        I0 = false;
        Class<?> cls = Integer.TYPE;
        J0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        K0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t1.a.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f4789e = new x();
        this.f4791f = new v();
        this.f4799j = new androidx.recyclerview.widget.p();
        this.f4803l = new a();
        this.f4805m = new Rect();
        this.f4807n = new Rect();
        this.f4809o = new RectF();
        this.f4817s = new ArrayList<>();
        this.f4819t = new ArrayList<>();
        this.f4831z = 0;
        this.H = false;
        this.I = false;
        this.J = 0;
        this.K = 0;
        this.L = new k();
        this.Q = new androidx.recyclerview.widget.c();
        this.R = 0;
        this.S = -1;
        this.f4792f0 = Float.MIN_VALUE;
        this.f4794g0 = Float.MIN_VALUE;
        this.f4796h0 = true;
        this.f4798i0 = new c0();
        this.f4802k0 = G0 ? new e.b() : null;
        this.f4804l0 = new a0();
        this.f4810o0 = false;
        this.f4812p0 = false;
        this.f4814q0 = new m();
        this.f4816r0 = false;
        this.f4822u0 = new int[2];
        this.f4826w0 = new int[2];
        this.f4828x0 = new int[2];
        this.f4830y0 = new int[2];
        this.f4832z0 = new ArrayList();
        this.A0 = new b();
        this.B0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4786b0 = viewConfiguration.getScaledTouchSlop();
        this.f4792f0 = s2.f(viewConfiguration, context);
        this.f4794g0 = s2.j(viewConfiguration, context);
        this.f4788d0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4790e0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.Q.v(this.f4814q0);
        n0();
        p0();
        o0();
        if (v0.B(this) == 0) {
            v0.B0(this, 1);
        }
        this.F = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.k(this));
        int[] iArr = t1.c.f15469f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, i10, 0);
        }
        String string = obtainStyledAttributes.getString(t1.c.f15478o);
        if (obtainStyledAttributes.getInt(t1.c.f15472i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f4801k = obtainStyledAttributes.getBoolean(t1.c.f15471h, true);
        boolean z9 = obtainStyledAttributes.getBoolean(t1.c.f15473j, false);
        this.f4827x = z9;
        if (z9) {
            q0((StateListDrawable) obtainStyledAttributes.getDrawable(t1.c.f15476m), obtainStyledAttributes.getDrawable(t1.c.f15477n), (StateListDrawable) obtainStyledAttributes.getDrawable(t1.c.f15474k), obtainStyledAttributes.getDrawable(t1.c.f15475l));
        }
        obtainStyledAttributes.recycle();
        v(context, string, attributeSet, i10, 0);
        int[] iArr2 = C0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        if (i11 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes2, i10, 0);
        }
        boolean z10 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
    }

    private void A() {
        int i10 = this.D;
        this.D = 0;
        if (i10 == 0 || !s0()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain();
        obtain.setEventType(RecognitionOptions.PDF417);
        x0.b.b(obtain, i10);
        sendAccessibilityEventUnchecked(obtain);
    }

    private void C() {
        boolean z9 = true;
        this.f4804l0.a(1);
        Q(this.f4804l0);
        this.f4804l0.f4843j = false;
        p1();
        this.f4799j.f();
        F0();
        N0();
        c1();
        a0 a0Var = this.f4804l0;
        a0Var.f4842i = (a0Var.f4844k && this.f4812p0) ? false : false;
        this.f4812p0 = false;
        this.f4810o0 = false;
        a0Var.f4841h = a0Var.f4845l;
        a0Var.f4839f = this.f4811p.c();
        U(this.f4822u0);
        if (this.f4804l0.f4844k) {
            int g10 = this.f4797i.g();
            for (int i10 = 0; i10 < g10; i10++) {
                d0 f02 = f0(this.f4797i.f(i10));
                if (!f02.J() && (!f02.t() || this.f4811p.g())) {
                    this.f4799j.e(f02, this.Q.t(this.f4804l0, f02, l.e(f02), f02.o()));
                    if (this.f4804l0.f4842i && f02.y() && !f02.v() && !f02.J() && !f02.t()) {
                        this.f4799j.c(c0(f02), f02);
                    }
                }
            }
        }
        if (this.f4804l0.f4845l) {
            d1();
            a0 a0Var2 = this.f4804l0;
            boolean z10 = a0Var2.f4840g;
            a0Var2.f4840g = false;
            this.f4813q.d1(this.f4791f, a0Var2);
            this.f4804l0.f4840g = z10;
            for (int i11 = 0; i11 < this.f4797i.g(); i11++) {
                d0 f03 = f0(this.f4797i.f(i11));
                if (!f03.J() && !this.f4799j.i(f03)) {
                    int e10 = l.e(f03);
                    boolean p10 = f03.p(8192);
                    if (!p10) {
                        e10 |= RecognitionOptions.AZTEC;
                    }
                    l.c t9 = this.Q.t(this.f4804l0, f03, e10, f03.o());
                    if (p10) {
                        Q0(f03, t9);
                    } else {
                        this.f4799j.a(f03, t9);
                    }
                }
            }
        }
        s();
        G0();
        r1(false);
        this.f4804l0.f4838e = 2;
    }

    private void D() {
        p1();
        F0();
        this.f4804l0.a(6);
        this.f4795h.j();
        this.f4804l0.f4839f = this.f4811p.c();
        a0 a0Var = this.f4804l0;
        a0Var.f4837d = 0;
        a0Var.f4841h = false;
        this.f4813q.d1(this.f4791f, a0Var);
        a0 a0Var2 = this.f4804l0;
        a0Var2.f4840g = false;
        this.f4793g = null;
        a0Var2.f4844k = a0Var2.f4844k && this.Q != null;
        a0Var2.f4838e = 4;
        G0();
        r1(false);
    }

    private void E() {
        this.f4804l0.a(4);
        p1();
        F0();
        a0 a0Var = this.f4804l0;
        a0Var.f4838e = 1;
        if (a0Var.f4844k) {
            for (int g10 = this.f4797i.g() - 1; g10 >= 0; g10--) {
                d0 f02 = f0(this.f4797i.f(g10));
                if (!f02.J()) {
                    long c02 = c0(f02);
                    l.c s9 = this.Q.s(this.f4804l0, f02);
                    d0 g11 = this.f4799j.g(c02);
                    if (g11 != null && !g11.J()) {
                        boolean h10 = this.f4799j.h(g11);
                        boolean h11 = this.f4799j.h(f02);
                        if (!h10 || g11 != f02) {
                            l.c n10 = this.f4799j.n(g11);
                            this.f4799j.d(f02, s9);
                            l.c m10 = this.f4799j.m(f02);
                            if (n10 == null) {
                                k0(c02, f02, g11);
                            } else {
                                m(g11, f02, n10, m10, h10, h11);
                            }
                        }
                    }
                    this.f4799j.d(f02, s9);
                }
            }
            this.f4799j.o(this.B0);
        }
        this.f4813q.r1(this.f4791f);
        a0 a0Var2 = this.f4804l0;
        a0Var2.f4836c = a0Var2.f4839f;
        this.H = false;
        this.I = false;
        a0Var2.f4844k = false;
        a0Var2.f4845l = false;
        this.f4813q.f4901h = false;
        ArrayList<d0> arrayList = this.f4791f.f4929b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.f4813q;
        if (oVar.f4907n) {
            oVar.f4906m = 0;
            oVar.f4907n = false;
            this.f4791f.K();
        }
        this.f4813q.e1(this.f4804l0);
        G0();
        r1(false);
        this.f4799j.f();
        int[] iArr = this.f4822u0;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.S) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.S = motionEvent.getPointerId(i10);
            int x9 = (int) (motionEvent.getX(i10) + 0.5f);
            this.W = x9;
            this.U = x9;
            int y9 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f4785a0 = y9;
            this.V = y9;
        }
    }

    private boolean K(MotionEvent motionEvent) {
        s sVar = this.f4821u;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        sVar.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f4821u = null;
        }
        return true;
    }

    private boolean M0() {
        return this.Q != null && this.f4813q.R1();
    }

    private void N0() {
        boolean z9;
        if (this.H) {
            this.f4795h.u();
            if (this.I) {
                this.f4813q.Y0(this);
            }
        }
        if (M0()) {
            this.f4795h.s();
        } else {
            this.f4795h.j();
        }
        boolean z10 = false;
        boolean z11 = this.f4810o0 || this.f4812p0;
        this.f4804l0.f4844k = this.f4829y && this.Q != null && ((z9 = this.H) || z11 || this.f4813q.f4901h) && (!z9 || this.f4811p.g());
        a0 a0Var = this.f4804l0;
        if (a0Var.f4844k && z11 && !this.H && M0()) {
            z10 = true;
        }
        a0Var.f4845l = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void P0(float f10, float f11, float f12, float f13) {
        boolean z9;
        EdgeEffect edgeEffect;
        float width;
        float height;
        boolean z10 = true;
        if (f11 < 0.0f) {
            M();
            edgeEffect = this.M;
            width = (-f11) / getWidth();
            height = 1.0f - (f12 / getHeight());
        } else if (f11 <= 0.0f) {
            z9 = false;
            if (f13 >= 0.0f) {
                O();
                androidx.core.widget.e.c(this.N, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                L();
                androidx.core.widget.e.c(this.P, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z10 = z9;
            }
            if (z10 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            v0.i0(this);
        } else {
            N();
            edgeEffect = this.O;
            width = f11 / getWidth();
            height = f12 / getHeight();
        }
        androidx.core.widget.e.c(edgeEffect, width, height);
        z9 = true;
        if (f13 >= 0.0f) {
        }
        if (z10) {
        }
        v0.i0(this);
    }

    private void R0() {
        View findViewById;
        if (!this.f4796h0 || this.f4811p == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!I0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f4797i.n(focusedChild)) {
                    return;
                }
            } else if (this.f4797i.g() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        d0 Y = (this.f4804l0.f4847n == -1 || !this.f4811p.g()) ? null : Y(this.f4804l0.f4847n);
        if (Y != null && !this.f4797i.n(Y.f4861a) && Y.f4861a.hasFocusable()) {
            view = Y.f4861a;
        } else if (this.f4797i.g() > 0) {
            view = W();
        }
        if (view != null) {
            int i10 = this.f4804l0.f4848o;
            if (i10 != -1 && (findViewById = view.findViewById(i10)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    private void S0() {
        boolean z9;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z9 = this.M.isFinished();
        } else {
            z9 = false;
        }
        EdgeEffect edgeEffect2 = this.N;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z9 |= this.N.isFinished();
        }
        EdgeEffect edgeEffect3 = this.O;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z9 |= this.O.isFinished();
        }
        EdgeEffect edgeEffect4 = this.P;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z9 |= this.P.isFinished();
        }
        if (z9) {
            v0.i0(this);
        }
    }

    private boolean T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f4819t.size();
        for (int i10 = 0; i10 < size; i10++) {
            s sVar = this.f4819t.get(i10);
            if (sVar.b(this, motionEvent) && action != 3) {
                this.f4821u = sVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int g10 = this.f4797i.g();
        if (g10 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < g10; i12++) {
            d0 f02 = f0(this.f4797i.f(i12));
            if (!f02.J()) {
                int m10 = f02.m();
                if (m10 < i10) {
                    i10 = m10;
                }
                if (m10 > i11) {
                    i11 = m10;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    static RecyclerView V(View view) {
        if (view instanceof ViewGroup) {
            if (view instanceof RecyclerView) {
                return (RecyclerView) view;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                RecyclerView V = V(viewGroup.getChildAt(i10));
                if (V != null) {
                    return V;
                }
            }
            return null;
        }
        return null;
    }

    private View W() {
        d0 X;
        a0 a0Var = this.f4804l0;
        int i10 = a0Var.f4846m;
        if (i10 == -1) {
            i10 = 0;
        }
        int b10 = a0Var.b();
        for (int i11 = i10; i11 < b10; i11++) {
            d0 X2 = X(i11);
            if (X2 == null) {
                break;
            } else if (X2.f4861a.hasFocusable()) {
                return X2.f4861a;
            }
        }
        int min = Math.min(b10, i10);
        while (true) {
            min--;
            if (min < 0 || (X = X(min)) == null) {
                return null;
            }
            if (X.f4861a.hasFocusable()) {
                return X.f4861a;
            }
        }
    }

    private void Z0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f4805m.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f4920c) {
                Rect rect = pVar.f4919b;
                Rect rect2 = this.f4805m;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f4805m);
            offsetRectIntoDescendantCoords(view, this.f4805m);
        }
        this.f4813q.y1(this, view, this.f4805m, !this.f4829y, view2 == null);
    }

    private void a1() {
        a0 a0Var = this.f4804l0;
        a0Var.f4847n = -1L;
        a0Var.f4846m = -1;
        a0Var.f4848o = -1;
    }

    private void b1() {
        VelocityTracker velocityTracker = this.T;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        View focusedChild = (this.f4796h0 && hasFocus() && this.f4811p != null) ? getFocusedChild() : null;
        d0 S = focusedChild != null ? S(focusedChild) : null;
        if (S == null) {
            a1();
            return;
        }
        this.f4804l0.f4847n = this.f4811p.g() ? S.k() : -1L;
        this.f4804l0.f4846m = this.H ? -1 : S.v() ? S.f4864d : S.j();
        this.f4804l0.f4848o = h0(S.f4861a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d0 f0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f4918a;
    }

    private void g(d0 d0Var) {
        View view = d0Var.f4861a;
        boolean z9 = view.getParent() == this;
        this.f4791f.J(e0(view));
        if (d0Var.x()) {
            this.f4797i.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.f4797i;
        if (z9) {
            bVar.k(view);
        } else {
            bVar.b(view, true);
        }
    }

    static void g0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f4919b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private h0 getScrollingChildHelper() {
        if (this.f4824v0 == null) {
            this.f4824v0 = new h0(this);
        }
        return this.f4824v0;
    }

    private int h0(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    break;
                }
            }
        }
        return id;
    }

    private void h1(g gVar, boolean z9, boolean z10) {
        g gVar2 = this.f4811p;
        if (gVar2 != null) {
            gVar2.t(this.f4789e);
            this.f4811p.m(this);
        }
        if (!z9 || z10) {
            T0();
        }
        this.f4795h.u();
        g gVar3 = this.f4811p;
        this.f4811p = gVar;
        if (gVar != null) {
            gVar.r(this.f4789e);
            gVar.i(this);
        }
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.K0(gVar3, this.f4811p);
        }
        this.f4791f.x(gVar3, this.f4811p, z9);
        this.f4804l0.f4840g = true;
    }

    private String i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    private void k0(long j10, d0 d0Var, d0 d0Var2) {
        int g10 = this.f4797i.g();
        for (int i10 = 0; i10 < g10; i10++) {
            d0 f02 = f0(this.f4797i.f(i10));
            if (f02 != d0Var && c0(f02) == j10) {
                g gVar = this.f4811p;
                if (gVar == null || !gVar.g()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + d0Var + P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + f02 + " \n View Holder 2:" + d0Var + P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + d0Var2 + " cannot be found but it is necessary for " + d0Var + P());
    }

    private void m(d0 d0Var, d0 d0Var2, l.c cVar, l.c cVar2, boolean z9, boolean z10) {
        d0Var.G(false);
        if (z9) {
            g(d0Var);
        }
        if (d0Var != d0Var2) {
            if (z10) {
                g(d0Var2);
            }
            d0Var.f4868h = d0Var2;
            g(d0Var);
            this.f4791f.J(d0Var);
            d0Var2.G(false);
            d0Var2.f4869i = d0Var;
        }
        if (this.Q.b(d0Var, d0Var2, cVar, cVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int g10 = this.f4797i.g();
        for (int i10 = 0; i10 < g10; i10++) {
            d0 f02 = f0(this.f4797i.f(i10));
            if (f02 != null && !f02.J() && f02.y()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void o0() {
        if (v0.C(this) == 0) {
            v0.D0(this, 8);
        }
    }

    private void p0() {
        this.f4797i = new androidx.recyclerview.widget.b(new e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(d0 d0Var) {
        WeakReference<RecyclerView> weakReference = d0Var.f4862b;
        if (weakReference != null) {
            ViewParent viewParent = weakReference.get();
            while (true) {
                for (View view = (View) viewParent; view != null; view = null) {
                    if (view == d0Var.f4861a) {
                        return;
                    }
                    viewParent = view.getParent();
                    if (viewParent instanceof View) {
                        break;
                    }
                }
                d0Var.f4862b = null;
                return;
            }
        }
    }

    private boolean u0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.f4805m.set(0, 0, view.getWidth(), view.getHeight());
        this.f4807n.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f4805m);
        offsetDescendantRectToMyCoords(view2, this.f4807n);
        char c10 = 65535;
        int i12 = this.f4813q.d0() == 1 ? -1 : 1;
        Rect rect = this.f4805m;
        int i13 = rect.left;
        Rect rect2 = this.f4807n;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            c10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                c10 = 0;
            }
        }
        if (i10 == 1) {
            return c10 < 0 || (c10 == 0 && i11 * i12 <= 0);
        } else if (i10 == 2) {
            return c10 > 0 || (c10 == 0 && i11 * i12 >= 0);
        } else if (i10 == 17) {
            return i11 < 0;
        } else if (i10 == 33) {
            return c10 < 0;
        } else if (i10 == 66) {
            return i11 > 0;
        } else if (i10 == 130) {
            return c10 > 0;
        } else {
            throw new IllegalArgumentException("Invalid direction: " + i10 + P());
        }
    }

    private void u1() {
        this.f4798i0.g();
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.Q1();
        }
    }

    private void v(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty()) {
                return;
            }
            String i02 = i0(context, trim);
            try {
                Class<? extends U> asSubclass = Class.forName(i02, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                Object[] objArr = null;
                try {
                    constructor = asSubclass.getConstructor(J0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    try {
                        constructor = asSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + i02, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + i02, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + i02, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + i02, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + i02, e16);
            }
        }
    }

    private boolean x(int i10, int i11) {
        U(this.f4822u0);
        int[] iArr = this.f4822u0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    void A0(int i10, int i11) {
        int j10 = this.f4797i.j();
        for (int i12 = 0; i12 < j10; i12++) {
            d0 f02 = f0(this.f4797i.i(i12));
            if (f02 != null && !f02.J() && f02.f4863c >= i10) {
                f02.A(i11, false);
                this.f4804l0.f4840g = true;
            }
        }
        this.f4791f.u(i10, i11);
        requestLayout();
    }

    void B() {
        String str;
        if (this.f4811p == null) {
            str = "No adapter attached; skipping layout";
        } else if (this.f4813q != null) {
            a0 a0Var = this.f4804l0;
            a0Var.f4843j = false;
            if (a0Var.f4838e == 1) {
                C();
            } else if (!this.f4795h.q() && this.f4813q.u0() == getWidth() && this.f4813q.b0() == getHeight()) {
                this.f4813q.F1(this);
                E();
                return;
            }
            this.f4813q.F1(this);
            D();
            E();
            return;
        } else {
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    void B0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int j10 = this.f4797i.j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < j10; i16++) {
            d0 f02 = f0(this.f4797i.i(i16));
            if (f02 != null && (i15 = f02.f4863c) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    f02.A(i11 - i10, false);
                } else {
                    f02.A(i14, false);
                }
                this.f4804l0.f4840g = true;
            }
        }
        this.f4791f.v(i10, i11);
        requestLayout();
    }

    void C0(int i10, int i11, boolean z9) {
        int i12 = i10 + i11;
        int j10 = this.f4797i.j();
        for (int i13 = 0; i13 < j10; i13++) {
            d0 f02 = f0(this.f4797i.i(i13));
            if (f02 != null && !f02.J()) {
                int i14 = f02.f4863c;
                if (i14 >= i12) {
                    f02.A(-i11, z9);
                } else if (i14 >= i10) {
                    f02.i(i10 - 1, -i11, z9);
                }
                this.f4804l0.f4840g = true;
            }
        }
        this.f4791f.w(i10, i11, z9);
        requestLayout();
    }

    public void D0(View view) {
    }

    public void E0(View view) {
    }

    public boolean F(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().d(i10, i11, iArr, iArr2, i12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F0() {
        this.J++;
    }

    public final void G(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i10) {
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.k1(i10);
        }
        J0(i10);
        t tVar = this.f4806m0;
        if (tVar != null) {
            tVar.a(this, i10);
        }
        List<t> list = this.f4808n0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4808n0.get(size).a(this, i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H0(boolean z9) {
        int i10 = this.J - 1;
        this.J = i10;
        if (i10 < 1) {
            this.J = 0;
            if (z9) {
                A();
                J();
            }
        }
    }

    void I(int i10, int i11) {
        this.K++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        K0(i10, i11);
        t tVar = this.f4806m0;
        if (tVar != null) {
            tVar.b(this, i10, i11);
        }
        List<t> list = this.f4808n0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4808n0.get(size).b(this, i10, i11);
            }
        }
        this.K--;
    }

    void J() {
        int i10;
        for (int size = this.f4832z0.size() - 1; size >= 0; size--) {
            d0 d0Var = this.f4832z0.get(size);
            if (d0Var.f4861a.getParent() == this && !d0Var.J() && (i10 = d0Var.f4877q) != -1) {
                v0.B0(d0Var.f4861a, i10);
                d0Var.f4877q = -1;
            }
        }
        this.f4832z0.clear();
    }

    public void J0(int i10) {
    }

    public void K0(int i10, int i11) {
    }

    void L() {
        int measuredWidth;
        int measuredHeight;
        if (this.P != null) {
            return;
        }
        EdgeEffect a10 = this.L.a(this, 3);
        this.P = a10;
        if (this.f4801k) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        a10.setSize(measuredWidth, measuredHeight);
    }

    void L0() {
        if (this.f4816r0 || !this.f4823v) {
            return;
        }
        v0.j0(this, this.A0);
        this.f4816r0 = true;
    }

    void M() {
        int measuredHeight;
        int measuredWidth;
        if (this.M != null) {
            return;
        }
        EdgeEffect a10 = this.L.a(this, 0);
        this.M = a10;
        if (this.f4801k) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        a10.setSize(measuredHeight, measuredWidth);
    }

    void N() {
        int measuredHeight;
        int measuredWidth;
        if (this.O != null) {
            return;
        }
        EdgeEffect a10 = this.L.a(this, 2);
        this.O = a10;
        if (this.f4801k) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        a10.setSize(measuredHeight, measuredWidth);
    }

    void O() {
        int measuredWidth;
        int measuredHeight;
        if (this.N != null) {
            return;
        }
        EdgeEffect a10 = this.L.a(this, 1);
        this.N = a10;
        if (this.f4801k) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        a10.setSize(measuredWidth, measuredHeight);
    }

    void O0(boolean z9) {
        this.I = z9 | this.I;
        this.H = true;
        x0();
    }

    String P() {
        return " " + super.toString() + ", adapter:" + this.f4811p + ", layout:" + this.f4813q + ", context:" + getContext();
    }

    final void Q(a0 a0Var) {
        if (getScrollState() != 2) {
            a0Var.f4849p = 0;
            a0Var.f4850q = 0;
            return;
        }
        OverScroller overScroller = this.f4798i0.f4854g;
        a0Var.f4849p = overScroller.getFinalX() - overScroller.getCurrX();
        a0Var.f4850q = overScroller.getFinalY() - overScroller.getCurrY();
    }

    void Q0(d0 d0Var, l.c cVar) {
        d0Var.F(0, 8192);
        if (this.f4804l0.f4842i && d0Var.y() && !d0Var.v() && !d0Var.J()) {
            this.f4799j.c(c0(d0Var), d0Var);
        }
        this.f4799j.e(d0Var, cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View R(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return null;
    }

    public d0 S(View view) {
        View R = R(view);
        if (R == null) {
            return null;
        }
        return e0(R);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T0() {
        l lVar = this.Q;
        if (lVar != null) {
            lVar.k();
        }
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.q1(this.f4791f);
            this.f4813q.r1(this.f4791f);
        }
        this.f4791f.c();
    }

    boolean U0(View view) {
        p1();
        boolean r9 = this.f4797i.r(view);
        if (r9) {
            d0 f02 = f0(view);
            this.f4791f.J(f02);
            this.f4791f.C(f02);
        }
        r1(!r9);
        return r9;
    }

    public void V0(n nVar) {
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f4817s.remove(nVar);
        if (this.f4817s.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(s sVar) {
        this.f4819t.remove(sVar);
        if (this.f4821u == sVar) {
            this.f4821u = null;
        }
    }

    public d0 X(int i10) {
        d0 d0Var = null;
        if (this.H) {
            return null;
        }
        int j10 = this.f4797i.j();
        for (int i11 = 0; i11 < j10; i11++) {
            d0 f02 = f0(this.f4797i.i(i11));
            if (f02 != null && !f02.v() && b0(f02) == i10) {
                if (!this.f4797i.n(f02.f4861a)) {
                    return f02;
                }
                d0Var = f02;
            }
        }
        return d0Var;
    }

    public void X0(t tVar) {
        List<t> list = this.f4808n0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    public d0 Y(long j10) {
        g gVar = this.f4811p;
        d0 d0Var = null;
        if (gVar != null && gVar.g()) {
            int j11 = this.f4797i.j();
            for (int i10 = 0; i10 < j11; i10++) {
                d0 f02 = f0(this.f4797i.i(i10));
                if (f02 != null && !f02.v() && f02.k() == j10) {
                    if (!this.f4797i.n(f02.f4861a)) {
                        return f02;
                    }
                    d0Var = f02;
                }
            }
        }
        return d0Var;
    }

    void Y0() {
        d0 d0Var;
        int g10 = this.f4797i.g();
        for (int i10 = 0; i10 < g10; i10++) {
            View f10 = this.f4797i.f(i10);
            d0 e02 = e0(f10);
            if (e02 != null && (d0Var = e02.f4869i) != null) {
                View view = d0Var.f4861a;
                int left = f10.getLeft();
                int top = f10.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    d0 Z(int i10, boolean z9) {
        int j10 = this.f4797i.j();
        d0 d0Var = null;
        for (int i11 = 0; i11 < j10; i11++) {
            d0 f02 = f0(this.f4797i.i(i11));
            if (f02 != null && !f02.v()) {
                if (z9) {
                    if (f02.f4863c != i10) {
                        continue;
                    }
                    if (this.f4797i.n(f02.f4861a)) {
                        return f02;
                    }
                    d0Var = f02;
                } else {
                    if (f02.m() != i10) {
                        continue;
                    }
                    if (this.f4797i.n(f02.f4861a)) {
                    }
                }
            }
        }
        return d0Var;
    }

    void a(int i10, int i11) {
        if (i10 < 0) {
            M();
            if (this.M.isFinished()) {
                this.M.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            N();
            if (this.O.isFinished()) {
                this.O.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            O();
            if (this.N.isFinished()) {
                this.N.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            L();
            if (this.P.isFinished()) {
                this.P.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        v0.i0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean a0(int i10, int i11) {
        o oVar = this.f4813q;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.B) {
            return false;
        } else {
            int p10 = oVar.p();
            boolean q10 = this.f4813q.q();
            i10 = (p10 == 0 || Math.abs(i10) < this.f4788d0) ? 0 : 0;
            i11 = (!q10 || Math.abs(i11) < this.f4788d0) ? 0 : 0;
            if (i10 == 0 && i11 == 0) {
                return false;
            }
            float f10 = i10;
            float f11 = i11;
            if (!dispatchNestedPreFling(f10, f11)) {
                boolean z9 = p10 != 0 || q10;
                dispatchNestedFling(f10, f11, z9);
                r rVar = this.f4787c0;
                if (rVar != null && rVar.a(i10, i11)) {
                    return true;
                }
                if (z9) {
                    if (q10) {
                        p10 = (p10 == true ? 1 : 0) | 2;
                    }
                    q1(p10, 1);
                    int i12 = this.f4790e0;
                    int max = Math.max(-i12, Math.min(i10, i12));
                    int i13 = this.f4790e0;
                    this.f4798i0.c(max, Math.max(-i13, Math.min(i11, i13)));
                    return true;
                }
            }
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        o oVar = this.f4813q;
        if (oVar == null || !oVar.L0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    int b0(d0 d0Var) {
        if (d0Var.p(524) || !d0Var.s()) {
            return -1;
        }
        return this.f4795h.e(d0Var.f4863c);
    }

    long c0(d0 d0Var) {
        return this.f4811p.g() ? d0Var.k() : d0Var.f4863c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.f4813q.r((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.p()) {
            return this.f4813q.v(this.f4804l0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.p()) {
            return this.f4813q.w(this.f4804l0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.p()) {
            return this.f4813q.x(this.f4804l0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.q()) {
            return this.f4813q.y(this.f4804l0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.q()) {
            return this.f4813q.z(this.f4804l0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.f4813q;
        if (oVar != null && oVar.q()) {
            return this.f4813q.A(this.f4804l0);
        }
        return 0;
    }

    public int d0(View view) {
        d0 f02 = f0(view);
        if (f02 != null) {
            return f02.m();
        }
        return -1;
    }

    void d1() {
        int j10 = this.f4797i.j();
        for (int i10 = 0; i10 < j10; i10++) {
            d0 f02 = f0(this.f4797i.i(i10));
            if (!f02.J()) {
                f02.E();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z9) {
        return getScrollingChildHelper().a(f10, f11, z9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z9;
        float f10;
        int i10;
        super.draw(canvas);
        int size = this.f4817s.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            this.f4817s.get(i11).i(canvas, this, this.f4804l0);
        }
        EdgeEffect edgeEffect = this.M;
        boolean z11 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z9 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f4801k ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.M;
            z9 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f4801k) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.N;
            z9 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.O;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f4801k ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.O;
            z9 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.P;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f4801k) {
                f10 = (-getWidth()) + getPaddingRight();
                i10 = (-getHeight()) + getPaddingBottom();
            } else {
                f10 = -getWidth();
                i10 = -getHeight();
            }
            canvas.translate(f10, i10);
            EdgeEffect edgeEffect8 = this.P;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z10 = true;
            }
            z9 |= z10;
            canvas.restoreToCount(save4);
        }
        if (z9 || this.Q == null || this.f4817s.size() <= 0 || !this.Q.p()) {
            z11 = z9;
        }
        if (z11) {
            v0.i0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public d0 e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i10, int i11, MotionEvent motionEvent) {
        int i12;
        int i13;
        int i14;
        int i15;
        u();
        if (this.f4811p != null) {
            int[] iArr = this.f4830y0;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i10, i11, iArr);
            int[] iArr2 = this.f4830y0;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            i12 = i17;
            i13 = i16;
            i14 = i10 - i16;
            i15 = i11 - i17;
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if (!this.f4817s.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f4830y0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i13, i12, i14, i15, this.f4826w0, 0, iArr3);
        int[] iArr4 = this.f4830y0;
        int i18 = iArr4[0];
        int i19 = i14 - i18;
        int i20 = iArr4[1];
        int i21 = i15 - i20;
        boolean z9 = (i18 == 0 && i20 == 0) ? false : true;
        int i22 = this.W;
        int[] iArr5 = this.f4826w0;
        int i23 = iArr5[0];
        this.W = i22 - i23;
        int i24 = this.f4785a0;
        int i25 = iArr5[1];
        this.f4785a0 = i24 - i25;
        int[] iArr6 = this.f4828x0;
        iArr6[0] = iArr6[0] + i23;
        iArr6[1] = iArr6[1] + i25;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !f0.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i19, motionEvent.getY(), i21);
            }
            t(i10, i11);
        }
        if (i13 != 0 || i12 != 0) {
            I(i13, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z9 && i13 == 0 && i12 == 0) ? false : true;
    }

    void f1(int i10, int i11, int[] iArr) {
        p1();
        F0();
        androidx.core.os.o.a("RV Scroll");
        Q(this.f4804l0);
        int C1 = i10 != 0 ? this.f4813q.C1(i10, this.f4791f, this.f4804l0) : 0;
        int E1 = i11 != 0 ? this.f4813q.E1(i11, this.f4791f, this.f4804l0) : 0;
        androidx.core.os.o.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = C1;
            iArr[1] = E1;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View view2;
        boolean z9;
        View W0 = this.f4813q.W0(view, i10);
        if (W0 != null) {
            return W0;
        }
        boolean z10 = (this.f4811p == null || this.f4813q == null || t0() || this.B) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z10 && (i10 == 2 || i10 == 1)) {
            if (this.f4813q.q()) {
                int i11 = i10 == 2 ? 130 : 33;
                z9 = focusFinder.findNextFocus(this, view, i11) == null;
                if (H0) {
                    i10 = i11;
                }
            } else {
                z9 = false;
            }
            if (!z9 && this.f4813q.p()) {
                int i12 = (this.f4813q.d0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z11 = focusFinder.findNextFocus(this, view, i12) == null;
                if (H0) {
                    i10 = i12;
                }
                z9 = z11;
            }
            if (z9) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.f4813q.P0(view, i10, this.f4791f, this.f4804l0);
                r1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (findNextFocus == null && z10) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                view2 = this.f4813q.P0(view, i10, this.f4791f, this.f4804l0);
                r1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return u0(view, view2, i10) ? view2 : super.focusSearch(view, i10);
        } else if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        } else {
            Z0(view2, null);
            return view;
        }
    }

    public void g1(int i10) {
        if (this.B) {
            return;
        }
        t1();
        o oVar = this.f4813q;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        oVar.D1(i10);
        awakenScrollBars();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.f4813q;
        if (oVar != null) {
            return oVar.I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.f4813q;
        if (oVar != null) {
            return oVar.J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.f4813q;
        if (oVar != null) {
            return oVar.K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.f4811p;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.f4813q;
        return oVar != null ? oVar.L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        j jVar = this.f4820t0;
        return jVar == null ? super.getChildDrawingOrder(i10, i11) : jVar.a(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f4801k;
    }

    public androidx.recyclerview.widget.k getCompatAccessibilityDelegate() {
        return this.f4818s0;
    }

    public k getEdgeEffectFactory() {
        return this.L;
    }

    public l getItemAnimator() {
        return this.Q;
    }

    public int getItemDecorationCount() {
        return this.f4817s.size();
    }

    public o getLayoutManager() {
        return this.f4813q;
    }

    public int getMaxFlingVelocity() {
        return this.f4790e0;
    }

    public int getMinFlingVelocity() {
        return this.f4788d0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (G0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.f4787c0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f4796h0;
    }

    public u getRecycledViewPool() {
        return this.f4791f.i();
    }

    public int getScrollState() {
        return this.R;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().k();
    }

    public void i(n nVar, int i10) {
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f4817s.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f4817s.add(nVar);
        } else {
            this.f4817s.add(i10, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(d0 d0Var, int i10) {
        if (!t0()) {
            v0.B0(d0Var.f4861a, i10);
            return true;
        }
        d0Var.f4877q = i10;
        this.f4832z0.add(d0Var);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f4823v;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.B;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m();
    }

    public void j(s sVar) {
        this.f4819t.add(sVar);
    }

    Rect j0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (pVar.f4920c) {
            if (this.f4804l0.e() && (pVar.b() || pVar.d())) {
                return pVar.f4919b;
            }
            Rect rect = pVar.f4919b;
            rect.set(0, 0, 0, 0);
            int size = this.f4817s.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f4805m.set(0, 0, 0, 0);
                this.f4817s.get(i10).e(this.f4805m, view, this, this.f4804l0);
                int i11 = rect.left;
                Rect rect2 = this.f4805m;
                rect.left = i11 + rect2.left;
                rect.top += rect2.top;
                rect.right += rect2.right;
                rect.bottom += rect2.bottom;
            }
            pVar.f4920c = false;
            return rect;
        }
        return pVar.f4919b;
    }

    boolean j1(AccessibilityEvent accessibilityEvent) {
        if (t0()) {
            int a10 = accessibilityEvent != null ? x0.b.a(accessibilityEvent) : 0;
            this.D |= a10 != 0 ? a10 : 0;
            return true;
        }
        return false;
    }

    public void k(t tVar) {
        if (this.f4808n0 == null) {
            this.f4808n0 = new ArrayList();
        }
        this.f4808n0.add(tVar);
    }

    public void k1(int i10, int i11) {
        l1(i10, i11, null);
    }

    void l(d0 d0Var, l.c cVar, l.c cVar2) {
        d0Var.G(false);
        if (this.Q.a(d0Var, cVar, cVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.f4829y || this.H || this.f4795h.p();
    }

    public void l1(int i10, int i11, Interpolator interpolator) {
        m1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public void m1(int i10, int i11, Interpolator interpolator, int i12) {
        n1(i10, i11, interpolator, i12, false);
    }

    void n(d0 d0Var, l.c cVar, l.c cVar2) {
        g(d0Var);
        d0Var.G(false);
        if (this.Q.c(d0Var, cVar, cVar2)) {
            L0();
        }
    }

    void n0() {
        this.f4795h = new androidx.recyclerview.widget.a(new f());
    }

    void n1(int i10, int i11, Interpolator interpolator, int i12, boolean z9) {
        o oVar = this.f4813q;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.B) {
        } else {
            if (!oVar.p()) {
                i10 = 0;
            }
            if (!this.f4813q.q()) {
                i11 = 0;
            }
            if (i10 == 0 && i11 == 0) {
                return;
            }
            if (!(i12 == Integer.MIN_VALUE || i12 > 0)) {
                scrollBy(i10, i11);
                return;
            }
            if (z9) {
                int i13 = i10 != 0 ? 1 : 0;
                if (i11 != 0) {
                    i13 |= 2;
                }
                q1(i13, 1);
            }
            this.f4798i0.f(i10, i11, i12, interpolator);
        }
    }

    void o(String str) {
        if (t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        } else if (this.K > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + P()));
        }
    }

    public void o1(int i10) {
        if (this.B) {
            return;
        }
        o oVar = this.f4813q;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.O1(this, this.f4804l0, i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J = 0;
        boolean z9 = true;
        this.f4823v = true;
        this.f4829y = (!this.f4829y || isLayoutRequested()) ? false : false;
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.E(this);
        }
        this.f4816r0 = false;
        if (G0) {
            ThreadLocal<androidx.recyclerview.widget.e> threadLocal = androidx.recyclerview.widget.e.f5092i;
            androidx.recyclerview.widget.e eVar = threadLocal.get();
            this.f4800j0 = eVar;
            if (eVar == null) {
                this.f4800j0 = new androidx.recyclerview.widget.e();
                Display w9 = v0.w(this);
                float f10 = 60.0f;
                if (!isInEditMode() && w9 != null) {
                    float refreshRate = w9.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f10 = refreshRate;
                    }
                }
                androidx.recyclerview.widget.e eVar2 = this.f4800j0;
                eVar2.f5096g = 1.0E9f / f10;
                threadLocal.set(eVar2);
            }
            this.f4800j0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.e eVar;
        super.onDetachedFromWindow();
        l lVar = this.Q;
        if (lVar != null) {
            lVar.k();
        }
        t1();
        this.f4823v = false;
        o oVar = this.f4813q;
        if (oVar != null) {
            oVar.F(this, this.f4791f);
        }
        this.f4832z0.clear();
        removeCallbacks(this.A0);
        this.f4799j.j();
        if (!G0 || (eVar = this.f4800j0) == null) {
            return;
        }
        eVar.j(this);
        this.f4800j0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f4817s.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4817s.get(i10).g(canvas, this, this.f4804l0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float f11;
        if (this.f4813q != null && !this.B && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f4813q.q() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f4813q.p()) {
                    f11 = motionEvent.getAxisValue(10);
                    if (f10 == 0.0f || f11 != 0.0f) {
                        e1((int) (f11 * this.f4792f0), (int) (f10 * this.f4794g0), motionEvent);
                    }
                }
                f11 = 0.0f;
                if (f10 == 0.0f) {
                }
                e1((int) (f11 * this.f4792f0), (int) (f10 * this.f4794g0), motionEvent);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f4813q.q()) {
                        f10 = -axisValue;
                        f11 = 0.0f;
                        if (f10 == 0.0f) {
                        }
                        e1((int) (f11 * this.f4792f0), (int) (f10 * this.f4794g0), motionEvent);
                    } else if (this.f4813q.p()) {
                        f11 = axisValue;
                        f10 = 0.0f;
                        if (f10 == 0.0f) {
                        }
                        e1((int) (f11 * this.f4792f0), (int) (f10 * this.f4794g0), motionEvent);
                    }
                }
                f10 = 0.0f;
                f11 = 0.0f;
                if (f10 == 0.0f) {
                }
                e1((int) (f11 * this.f4792f0), (int) (f10 * this.f4794g0), motionEvent);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        if (this.B) {
            return false;
        }
        this.f4821u = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.f4813q;
        if (oVar == null) {
            return false;
        }
        boolean p10 = oVar.p();
        boolean q10 = this.f4813q.q();
        if (this.T == null) {
            this.T = VelocityTracker.obtain();
        }
        this.T.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.C) {
                this.C = false;
            }
            this.S = motionEvent.getPointerId(0);
            int x9 = (int) (motionEvent.getX() + 0.5f);
            this.W = x9;
            this.U = x9;
            int y9 = (int) (motionEvent.getY() + 0.5f);
            this.f4785a0 = y9;
            this.V = y9;
            if (this.R == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.f4828x0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = p10;
            if (q10) {
                i10 = (p10 ? 1 : 0) | 2;
            }
            q1(i10, 0);
        } else if (actionMasked == 1) {
            this.T.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.S);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.S + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x10 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.R != 1) {
                int i11 = x10 - this.U;
                int i12 = y10 - this.V;
                if (!p10 || Math.abs(i11) <= this.f4786b0) {
                    z9 = false;
                } else {
                    this.W = x10;
                    z9 = true;
                }
                if (q10 && Math.abs(i12) > this.f4786b0) {
                    this.f4785a0 = y10;
                    z9 = true;
                }
                if (z9) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.S = motionEvent.getPointerId(actionIndex);
            int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.W = x11;
            this.U = x11;
            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f4785a0 = y11;
            this.V = y11;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.R == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        androidx.core.os.o.a("RV OnLayout");
        B();
        androidx.core.os.o.b();
        this.f4829y = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        o oVar = this.f4813q;
        if (oVar == null) {
            w(i10, i11);
            return;
        }
        boolean z9 = false;
        if (oVar.y0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f4813q.f1(this.f4791f, this.f4804l0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z9 = true;
            }
            if (z9 || this.f4811p == null) {
                return;
            }
            if (this.f4804l0.f4838e == 1) {
                C();
            }
            this.f4813q.G1(i10, i11);
            this.f4804l0.f4843j = true;
            D();
            this.f4813q.J1(i10, i11);
            if (this.f4813q.M1()) {
                this.f4813q.G1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f4804l0.f4843j = true;
                D();
                this.f4813q.J1(i10, i11);
            }
        } else if (this.f4825w) {
            this.f4813q.f1(this.f4791f, this.f4804l0, i10, i11);
        } else {
            if (this.E) {
                p1();
                F0();
                N0();
                G0();
                a0 a0Var = this.f4804l0;
                if (a0Var.f4845l) {
                    a0Var.f4841h = true;
                } else {
                    this.f4795h.j();
                    this.f4804l0.f4841h = false;
                }
                this.E = false;
                r1(false);
            } else if (this.f4804l0.f4845l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            g gVar = this.f4811p;
            if (gVar != null) {
                this.f4804l0.f4839f = gVar.c();
            } else {
                this.f4804l0.f4839f = 0;
            }
            p1();
            this.f4813q.f1(this.f4791f, this.f4804l0, i10, i11);
            r1(false);
            this.f4804l0.f4841h = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y yVar = (y) parcelable;
        this.f4793g = yVar;
        super.onRestoreInstanceState(yVar.a());
        o oVar = this.f4813q;
        if (oVar == null || (parcelable2 = this.f4793g.f4937g) == null) {
            return;
        }
        oVar.i1(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        y yVar = new y(super.onSaveInstanceState());
        y yVar2 = this.f4793g;
        if (yVar2 != null) {
            yVar.b(yVar2);
        } else {
            o oVar = this.f4813q;
            yVar.f4937g = oVar != null ? oVar.j1() : null;
        }
        return yVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        r0();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        boolean z10 = false;
        if (this.B || this.C) {
            return false;
        }
        if (K(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.f4813q;
        if (oVar == null) {
            return false;
        }
        boolean p10 = oVar.p();
        boolean q10 = this.f4813q.q();
        if (this.T == null) {
            this.T = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f4828x0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f4828x0;
        obtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.S = motionEvent.getPointerId(0);
            int x9 = (int) (motionEvent.getX() + 0.5f);
            this.W = x9;
            this.U = x9;
            int y9 = (int) (motionEvent.getY() + 0.5f);
            this.f4785a0 = y9;
            this.V = y9;
            int i10 = p10;
            if (q10) {
                i10 = (p10 ? 1 : 0) | 2;
            }
            q1(i10, 0);
        } else if (actionMasked == 1) {
            this.T.addMovement(obtain);
            this.T.computeCurrentVelocity(1000, this.f4790e0);
            float f10 = p10 ? -this.T.getXVelocity(this.S) : 0.0f;
            float f11 = q10 ? -this.T.getYVelocity(this.S) : 0.0f;
            if ((f10 == 0.0f && f11 == 0.0f) || !a0((int) f10, (int) f11)) {
                setScrollState(0);
            }
            b1();
            z10 = true;
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.S);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.S + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x10 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            int i11 = this.W - x10;
            int i12 = this.f4785a0 - y10;
            if (this.R != 1) {
                if (p10) {
                    int i13 = this.f4786b0;
                    i11 = i11 > 0 ? Math.max(0, i11 - i13) : Math.min(0, i11 + i13);
                    if (i11 != 0) {
                        z9 = true;
                        if (q10) {
                            int i14 = this.f4786b0;
                            i12 = i12 > 0 ? Math.max(0, i12 - i14) : Math.min(0, i12 + i14);
                            if (i12 != 0) {
                                z9 = true;
                            }
                        }
                        if (z9) {
                            setScrollState(1);
                        }
                    }
                }
                z9 = false;
                if (q10) {
                }
                if (z9) {
                }
            }
            int i15 = i11;
            int i16 = i12;
            if (this.R == 1) {
                int[] iArr3 = this.f4830y0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (F(p10 ? i15 : 0, q10 ? i16 : 0, iArr3, this.f4826w0, 0)) {
                    int[] iArr4 = this.f4830y0;
                    i15 -= iArr4[0];
                    i16 -= iArr4[1];
                    int[] iArr5 = this.f4828x0;
                    int i17 = iArr5[0];
                    int[] iArr6 = this.f4826w0;
                    iArr5[0] = i17 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i18 = i16;
                int[] iArr7 = this.f4826w0;
                this.W = x10 - iArr7[0];
                this.f4785a0 = y10 - iArr7[1];
                if (e1(p10 ? i15 : 0, q10 ? i18 : 0, motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                androidx.recyclerview.widget.e eVar = this.f4800j0;
                if (eVar != null && (i15 != 0 || i18 != 0)) {
                    eVar.f(this, i15, i18);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.S = motionEvent.getPointerId(actionIndex);
            int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.W = x11;
            this.U = x11;
            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f4785a0 = y11;
            this.V = y11;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        if (!z10) {
            this.T.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    boolean p(d0 d0Var) {
        l lVar = this.Q;
        return lVar == null || lVar.g(d0Var, d0Var.o());
    }

    void p1() {
        int i10 = this.f4831z + 1;
        this.f4831z = i10;
        if (i10 != 1 || this.B) {
            return;
        }
        this.A = false;
    }

    void q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(t1.b.fastscroll_default_thickness), resources.getDimensionPixelSize(t1.b.fastscroll_minimum_range), resources.getDimensionPixelOffset(t1.b.fastscroll_margin));
            return;
        }
        throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
    }

    public boolean q1(int i10, int i11) {
        return getScrollingChildHelper().q(i10, i11);
    }

    void r0() {
        this.P = null;
        this.N = null;
        this.O = null;
        this.M = null;
    }

    void r1(boolean z9) {
        if (this.f4831z < 1) {
            this.f4831z = 1;
        }
        if (!z9 && !this.B) {
            this.A = false;
        }
        if (this.f4831z == 1) {
            if (z9 && this.A && !this.B && this.f4813q != null && this.f4811p != null) {
                B();
            }
            if (!this.B) {
                this.A = false;
            }
        }
        this.f4831z--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z9) {
        d0 f02 = f0(view);
        if (f02 != null) {
            if (f02.x()) {
                f02.f();
            } else if (!f02.J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + f02 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f4813q.h1(this, this.f4804l0, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        return this.f4813q.x1(this, view, rect, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        int size = this.f4819t.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4819t.get(i10).c(z9);
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f4831z != 0 || this.B) {
            this.A = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int j10 = this.f4797i.j();
        for (int i10 = 0; i10 < j10; i10++) {
            d0 f02 = f0(this.f4797i.i(i10));
            if (!f02.J()) {
                f02.c();
            }
        }
        this.f4791f.d();
    }

    boolean s0() {
        AccessibilityManager accessibilityManager = this.F;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i10) {
        getScrollingChildHelper().s(i10);
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        o oVar = this.f4813q;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (this.B) {
        } else {
            boolean p10 = oVar.p();
            boolean q10 = this.f4813q.q();
            if (p10 || q10) {
                if (!p10) {
                    i10 = 0;
                }
                if (!q10) {
                    i11 = 0;
                }
                e1(i10, i11, null);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.k kVar) {
        this.f4818s0 = kVar;
        v0.r0(this, kVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == this.f4820t0) {
            return;
        }
        this.f4820t0 = jVar;
        setChildrenDrawingOrderEnabled(jVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z9) {
        if (z9 != this.f4801k) {
            r0();
        }
        this.f4801k = z9;
        super.setClipToPadding(z9);
        if (this.f4829y) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        w0.h.k(kVar);
        this.L = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z9) {
        this.f4825w = z9;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.Q;
        if (lVar2 != null) {
            lVar2.k();
            this.Q.v(null);
        }
        this.Q = lVar;
        if (lVar != null) {
            lVar.v(this.f4814q0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f4791f.G(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z9) {
        suppressLayout(z9);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.f4813q) {
            return;
        }
        t1();
        if (this.f4813q != null) {
            l lVar = this.Q;
            if (lVar != null) {
                lVar.k();
            }
            this.f4813q.q1(this.f4791f);
            this.f4813q.r1(this.f4791f);
            this.f4791f.c();
            if (this.f4823v) {
                this.f4813q.F(this, this.f4791f);
            }
            this.f4813q.K1(null);
            this.f4813q = null;
        } else {
            this.f4791f.c();
        }
        this.f4797i.o();
        this.f4813q = oVar;
        if (oVar != null) {
            if (oVar.f4895b != null) {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f4895b.P());
            }
            oVar.K1(this);
            if (this.f4823v) {
                this.f4813q.E(this);
            }
        }
        this.f4791f.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z9) {
        getScrollingChildHelper().n(z9);
    }

    public void setOnFlingListener(r rVar) {
        this.f4787c0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.f4806m0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z9) {
        this.f4796h0 = z9;
    }

    public void setRecycledViewPool(u uVar) {
        this.f4791f.E(uVar);
    }

    public void setRecyclerListener(w wVar) {
        this.f4815r = wVar;
    }

    void setScrollState(int i10) {
        if (i10 == this.R) {
            return;
        }
        this.R = i10;
        if (i10 != 2) {
            u1();
        }
        H(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.f4786b0 = scaledTouchSlop;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f4786b0 = scaledTouchSlop;
    }

    public void setViewCacheExtension(b0 b0Var) {
        this.f4791f.F(b0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().p(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().r();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z9) {
        if (z9 != this.B) {
            o("Do not suppressLayout in layout or scroll");
            if (z9) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.B = true;
                this.C = true;
                t1();
                return;
            }
            this.B = false;
            if (this.A && this.f4813q != null && this.f4811p != null) {
                requestLayout();
            }
            this.A = false;
        }
    }

    void t(int i10, int i11) {
        boolean z9;
        EdgeEffect edgeEffect = this.M;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            z9 = false;
        } else {
            this.M.onRelease();
            z9 = this.M.isFinished();
        }
        EdgeEffect edgeEffect2 = this.O;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.O.onRelease();
            z9 |= this.O.isFinished();
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.N.onRelease();
            z9 |= this.N.isFinished();
        }
        EdgeEffect edgeEffect4 = this.P;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.P.onRelease();
            z9 |= this.P.isFinished();
        }
        if (z9) {
            v0.i0(this);
        }
    }

    public boolean t0() {
        return this.J > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.f4829y || this.H) {
            androidx.core.os.o.a("RV FullInvalidate");
            B();
            androidx.core.os.o.b();
        } else if (this.f4795h.p()) {
            if (this.f4795h.o(4) && !this.f4795h.o(11)) {
                androidx.core.os.o.a("RV PartialInvalidate");
                p1();
                F0();
                this.f4795h.s();
                if (!this.A) {
                    if (m0()) {
                        B();
                    } else {
                        this.f4795h.i();
                    }
                }
                r1(true);
                G0();
            } else if (!this.f4795h.p()) {
                return;
            } else {
                androidx.core.os.o.a("RV FullInvalidate");
                B();
            }
            androidx.core.os.o.b();
        }
    }

    void v0(int i10) {
        if (this.f4813q == null) {
            return;
        }
        setScrollState(2);
        this.f4813q.D1(i10);
        awakenScrollBars();
    }

    void v1(int i10, int i11, Object obj) {
        int i12;
        int j10 = this.f4797i.j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < j10; i14++) {
            View i15 = this.f4797i.i(i14);
            d0 f02 = f0(i15);
            if (f02 != null && !f02.J() && (i12 = f02.f4863c) >= i10 && i12 < i13) {
                f02.b(2);
                f02.a(obj);
                ((p) i15.getLayoutParams()).f4920c = true;
            }
        }
        this.f4791f.M(i10, i11);
    }

    void w(int i10, int i11) {
        setMeasuredDimension(o.s(i10, getPaddingLeft() + getPaddingRight(), v0.F(this)), o.s(i11, getPaddingTop() + getPaddingBottom(), v0.E(this)));
    }

    void w0() {
        int j10 = this.f4797i.j();
        for (int i10 = 0; i10 < j10; i10++) {
            ((p) this.f4797i.i(i10).getLayoutParams()).f4920c = true;
        }
        this.f4791f.s();
    }

    void x0() {
        int j10 = this.f4797i.j();
        for (int i10 = 0; i10 < j10; i10++) {
            d0 f02 = f0(this.f4797i.i(i10));
            if (f02 != null && !f02.J()) {
                f02.b(6);
            }
        }
        w0();
        this.f4791f.t();
    }

    void y(View view) {
        d0 f02 = f0(view);
        D0(view);
        g gVar = this.f4811p;
        if (gVar != null && f02 != null) {
            gVar.o(f02);
        }
        List<q> list = this.G;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.G.get(size).b(view);
            }
        }
    }

    public void y0(int i10) {
        int g10 = this.f4797i.g();
        for (int i11 = 0; i11 < g10; i11++) {
            this.f4797i.f(i11).offsetLeftAndRight(i10);
        }
    }

    void z(View view) {
        d0 f02 = f0(view);
        E0(view);
        g gVar = this.f4811p;
        if (gVar != null && f02 != null) {
            gVar.p(f02);
        }
        List<q> list = this.G;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.G.get(size).a(view);
            }
        }
    }

    public void z0(int i10) {
        int g10 = this.f4797i.g();
        for (int i11 = 0; i11 < g10; i11++) {
            this.f4797i.f(i11).offsetTopAndBottom(i10);
        }
    }
}
