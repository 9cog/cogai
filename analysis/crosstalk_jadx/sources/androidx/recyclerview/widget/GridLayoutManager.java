package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import x0.n;
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    boolean I;
    int J;
    int[] K;
    View[] L;
    final SparseIntArray M;
    final SparseIntArray N;
    c O;
    final Rect P;
    private boolean Q;

    /* loaded from: classes.dex */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.p {

        /* renamed from: e  reason: collision with root package name */
        int f4746e;

        /* renamed from: f  reason: collision with root package name */
        int f4747f;

        public b(int i10, int i11) {
            super(i10, i11);
            this.f4746e = -1;
            this.f4747f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4746e = -1;
            this.f4747f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4746e = -1;
            this.f4747f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4746e = -1;
            this.f4747f = 0;
        }

        public int e() {
            return this.f4746e;
        }

        public int f() {
            return this.f4747f;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final SparseIntArray f4748a = new SparseIntArray();

        /* renamed from: b  reason: collision with root package name */
        final SparseIntArray f4749b = new SparseIntArray();

        /* renamed from: c  reason: collision with root package name */
        private boolean f4750c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4751d = false;

        static int a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        int b(int i10, int i11) {
            if (this.f4751d) {
                int i12 = this.f4749b.get(i10, -1);
                if (i12 != -1) {
                    return i12;
                }
                int d10 = d(i10, i11);
                this.f4749b.put(i10, d10);
                return d10;
            }
            return d(i10, i11);
        }

        int c(int i10, int i11) {
            if (this.f4750c) {
                int i12 = this.f4748a.get(i10, -1);
                if (i12 != -1) {
                    return i12;
                }
                int e10 = e(i10, i11);
                this.f4748a.put(i10, e10);
                return e10;
            }
            return e(i10, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int d(int i10, int i11) {
            int i12;
            int i13;
            int a10;
            if (this.f4751d && (a10 = a(this.f4749b, i10)) != -1) {
                int i14 = this.f4749b.get(a10);
                i12 = a10 + 1;
                i13 = c(a10, i11) + f(a10);
                i14 = i13 == i11 ? i14 + 1 : 0;
                int f10 = f(i10);
                while (i12 < i10) {
                    int f11 = f(i12);
                    i13 += f11;
                    if (i13 == i11) {
                        i14++;
                        i13 = 0;
                    } else if (i13 > i11) {
                        i14++;
                        i13 = f11;
                    }
                    i12++;
                }
                return i13 + f10 <= i11 ? i14 + 1 : i14;
            }
            i12 = 0;
            i13 = 0;
            int f102 = f(i10);
            while (i12 < i10) {
            }
            if (i13 + f102 <= i11) {
            }
        }

        public abstract int e(int i10, int i11);

        public abstract int f(int i10);

        public void g() {
            this.f4749b.clear();
        }

        public void h() {
            this.f4748a.clear();
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z9) {
        super(context, i11, z9);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        k3(i10);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.I = false;
        this.J = -1;
        this.M = new SparseIntArray();
        this.N = new SparseIntArray();
        this.O = new a();
        this.P = new Rect();
        k3(RecyclerView.o.o0(context, attributeSet, i10, i11).f4915b);
    }

    private void T2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, boolean z9) {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = -1;
        if (z9) {
            i14 = i10;
            i11 = 0;
            i12 = 1;
        } else {
            i11 = i10 - 1;
            i12 = -1;
        }
        while (i11 != i14) {
            View view = this.L[i11];
            b bVar = (b) view.getLayoutParams();
            int g32 = g3(vVar, a0Var, n0(view));
            bVar.f4747f = g32;
            bVar.f4746e = i13;
            i13 += g32;
            i11 += i12;
        }
    }

    private void U2() {
        int O = O();
        for (int i10 = 0; i10 < O; i10++) {
            b bVar = (b) N(i10).getLayoutParams();
            int a10 = bVar.a();
            this.M.put(a10, bVar.f());
            this.N.put(a10, bVar.e());
        }
    }

    private void V2(int i10) {
        this.K = W2(this.K, this.J, i10);
    }

    static int[] W2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    private void X2() {
        this.M.clear();
        this.N.clear();
    }

    private int Y2(RecyclerView.a0 a0Var) {
        if (O() != 0 && a0Var.b() != 0) {
            Z1();
            boolean x22 = x2();
            View e22 = e2(!x22, true);
            View d22 = d2(!x22, true);
            if (e22 != null && d22 != null) {
                int b10 = this.O.b(n0(e22), this.J);
                int b11 = this.O.b(n0(d22), this.J);
                int min = Math.min(b10, b11);
                int max = this.f4757x ? Math.max(0, ((this.O.b(a0Var.b() - 1, this.J) + 1) - Math.max(b10, b11)) - 1) : Math.max(0, min);
                if (x22) {
                    return Math.round((max * (Math.abs(this.f4754u.d(d22) - this.f4754u.g(e22)) / ((this.O.b(n0(d22), this.J) - this.O.b(n0(e22), this.J)) + 1))) + (this.f4754u.m() - this.f4754u.g(e22)));
                }
                return max;
            }
        }
        return 0;
    }

    private int Z2(RecyclerView.a0 a0Var) {
        if (O() != 0 && a0Var.b() != 0) {
            Z1();
            View e22 = e2(!x2(), true);
            View d22 = d2(!x2(), true);
            if (e22 != null && d22 != null) {
                if (x2()) {
                    int d10 = this.f4754u.d(d22) - this.f4754u.g(e22);
                    int b10 = this.O.b(n0(e22), this.J);
                    return (int) ((d10 / ((this.O.b(n0(d22), this.J) - b10) + 1)) * (this.O.b(a0Var.b() - 1, this.J) + 1));
                }
                return this.O.b(a0Var.b() - 1, this.J) + 1;
            }
        }
        return 0;
    }

    private void a3(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z9 = i10 == 1;
        int f32 = f3(vVar, a0Var, aVar.f4761b);
        if (z9) {
            while (f32 > 0) {
                int i11 = aVar.f4761b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                aVar.f4761b = i12;
                f32 = f3(vVar, a0Var, i12);
            }
            return;
        }
        int b10 = a0Var.b() - 1;
        int i13 = aVar.f4761b;
        while (i13 < b10) {
            int i14 = i13 + 1;
            int f33 = f3(vVar, a0Var, i14);
            if (f33 <= f32) {
                break;
            }
            i13 = i14;
            f32 = f33;
        }
        aVar.f4761b = i13;
    }

    private void b3() {
        View[] viewArr = this.L;
        if (viewArr == null || viewArr.length != this.J) {
            this.L = new View[this.J];
        }
    }

    private int e3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (a0Var.e()) {
            int f10 = vVar.f(i10);
            if (f10 == -1) {
                Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
                return 0;
            }
            return this.O.b(f10, this.J);
        }
        return this.O.b(i10, this.J);
    }

    private int f3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (a0Var.e()) {
            int i11 = this.N.get(i10, -1);
            if (i11 != -1) {
                return i11;
            }
            int f10 = vVar.f(i10);
            if (f10 == -1) {
                Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
                return 0;
            }
            return this.O.c(f10, this.J);
        }
        return this.O.c(i10, this.J);
    }

    private int g3(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        if (a0Var.e()) {
            int i11 = this.M.get(i10, -1);
            if (i11 != -1) {
                return i11;
            }
            int f10 = vVar.f(i10);
            if (f10 == -1) {
                Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
                return 1;
            }
            return this.O.f(f10);
        }
        return this.O.f(i10);
    }

    private void h3(float f10, int i10) {
        V2(Math.max(Math.round(f10 * this.J), i10));
    }

    private void i3(View view, int i10, boolean z9) {
        int i11;
        int i12;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f4919b;
        int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int c32 = c3(bVar.f4746e, bVar.f4747f);
        if (this.f4752s == 1) {
            i12 = RecyclerView.o.P(c32, i10, i14, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            i11 = RecyclerView.o.P(this.f4754u.n(), c0(), i13, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int P = RecyclerView.o.P(c32, i10, i13, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int P2 = RecyclerView.o.P(this.f4754u.n(), v0(), i14, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            i11 = P;
            i12 = P2;
        }
        j3(view, i12, i11, z9);
    }

    private void j3(View view, int i10, int i11, boolean z9) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        if (z9 ? N1(view, i10, i11, pVar) : L1(view, i10, i11, pVar)) {
            view.measure(i10, i11);
        }
    }

    private void l3() {
        int b02;
        int m02;
        if (v2() == 1) {
            b02 = u0() - k0();
            m02 = j0();
        } else {
            b02 = b0() - h0();
            m02 = m0();
        }
        V2(b02 - m02);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.a0 a0Var) {
        return this.Q ? Z2(a0Var) : super.A(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void A2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        super.A2(vVar, a0Var, aVar, i10);
        l3();
        if (a0Var.b() > 0 && !a0Var.e()) {
            a3(vVar, a0Var, aVar, i10);
        }
        b3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        l3();
        b3();
        return super.C1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int E1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        l3();
        b3();
        return super.E1(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return this.f4752s == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I1(Rect rect, int i10, int i11) {
        int s9;
        int s10;
        if (this.K == null) {
            super.I1(rect, i10, i11);
        }
        int j02 = j0() + k0();
        int m02 = m0() + h0();
        if (this.f4752s == 1) {
            s10 = RecyclerView.o.s(i11, rect.height() + m02, f0());
            int[] iArr = this.K;
            s9 = RecyclerView.o.s(i10, iArr[iArr.length - 1] + j02, g0());
        } else {
            s9 = RecyclerView.o.s(i10, rect.width() + j02, g0());
            int[] iArr2 = this.K;
            s10 = RecyclerView.o.s(i11, iArr2[iArr2.length - 1] + m02, f0());
        }
        H1(s9, s10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p J(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void K2(boolean z9) {
        if (z9) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.K2(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
        if (r13 == (r2 > r15)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f6, code lost:
        if (r13 == (r2 > r7)) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0107  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View P0(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int O;
        int i11;
        int i12;
        View view2;
        View view3;
        int i13;
        int i14;
        boolean z9;
        int i15;
        int i16;
        RecyclerView.v vVar2 = vVar;
        RecyclerView.a0 a0Var2 = a0Var;
        View G = G(view);
        View view4 = null;
        if (G == null) {
            return null;
        }
        b bVar = (b) G.getLayoutParams();
        int i17 = bVar.f4746e;
        int i18 = bVar.f4747f + i17;
        if (super.P0(view, i10, vVar, a0Var) == null) {
            return null;
        }
        if ((X1(i10) == 1) != this.f4757x) {
            i11 = O() - 1;
            O = -1;
            i12 = -1;
        } else {
            O = O();
            i11 = 0;
            i12 = 1;
        }
        boolean z10 = this.f4752s == 1 && w2();
        int e32 = e3(vVar2, a0Var2, i11);
        int i19 = i11;
        int i20 = 0;
        int i21 = -1;
        int i22 = -1;
        int i23 = 0;
        View view5 = null;
        while (i19 != O) {
            int e33 = e3(vVar2, a0Var2, i19);
            View N = N(i19);
            if (N == G) {
                break;
            }
            if (!N.hasFocusable() || e33 == e32) {
                b bVar2 = (b) N.getLayoutParams();
                int i24 = bVar2.f4746e;
                view2 = G;
                int i25 = bVar2.f4747f + i24;
                if (N.hasFocusable() && i24 == i17 && i25 == i18) {
                    return N;
                }
                if (!(N.hasFocusable() && view4 == null) && (N.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int min = Math.min(i25, i18) - Math.max(i24, i17);
                    if (N.hasFocusable()) {
                        if (min <= i20) {
                            if (min == i20) {
                            }
                        }
                    } else if (view4 == null) {
                        i13 = i20;
                        i14 = O;
                        if (E0(N, false, true)) {
                            i15 = i23;
                            if (min > i15) {
                                i16 = i22;
                                if (z9) {
                                    if (N.hasFocusable()) {
                                        i21 = bVar2.f4746e;
                                        i22 = i16;
                                        i23 = i15;
                                        view5 = view3;
                                        view4 = N;
                                        i20 = Math.min(i25, i18) - Math.max(i24, i17);
                                    } else {
                                        int i26 = bVar2.f4746e;
                                        i23 = Math.min(i25, i18) - Math.max(i24, i17);
                                        i22 = i26;
                                        i20 = i13;
                                        view5 = N;
                                    }
                                    i19 += i12;
                                    vVar2 = vVar;
                                    a0Var2 = a0Var;
                                    G = view2;
                                    O = i14;
                                }
                            } else {
                                if (min == i15) {
                                    i16 = i22;
                                } else {
                                    i16 = i22;
                                }
                                z9 = false;
                                if (z9) {
                                }
                            }
                        }
                        i16 = i22;
                        i15 = i23;
                        z9 = false;
                        if (z9) {
                        }
                    }
                    i13 = i20;
                    i14 = O;
                    i16 = i22;
                    i15 = i23;
                    z9 = false;
                    if (z9) {
                    }
                } else {
                    view3 = view5;
                }
                i13 = i20;
                i14 = O;
                i16 = i22;
                i15 = i23;
                z9 = true;
                if (z9) {
                }
            } else if (view4 != null) {
                break;
            } else {
                view2 = G;
                view3 = view5;
                i13 = i20;
                i14 = O;
                i16 = i22;
                i15 = i23;
            }
            i22 = i16;
            i23 = i15;
            i20 = i13;
            view5 = view3;
            i19 += i12;
            vVar2 = vVar;
            a0Var2 = a0Var;
            G = view2;
            O = i14;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public boolean R1() {
        return this.D == null && !this.I;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int S(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f4752s == 1) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return e3(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void T1(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.o.c cVar2) {
        int i10 = this.J;
        for (int i11 = 0; i11 < this.J && cVar.c(a0Var) && i10 > 0; i11++) {
            int i12 = cVar.f4772d;
            cVar2.a(i12, Math.max(0, cVar.f4775g));
            i10 -= this.O.f(i12);
            cVar.f4772d += cVar.f4773e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, x0.n nVar) {
        int i10;
        int e10;
        int f10;
        boolean z9;
        boolean z10;
        int i11;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            super.U0(view, nVar);
            return;
        }
        b bVar = (b) layoutParams;
        int e32 = e3(vVar, a0Var, bVar.a());
        if (this.f4752s == 0) {
            i11 = bVar.e();
            i10 = bVar.f();
            f10 = 1;
            z9 = false;
            z10 = false;
            e10 = e32;
        } else {
            i10 = 1;
            e10 = bVar.e();
            f10 = bVar.f();
            z9 = false;
            z10 = false;
            i11 = e32;
        }
        nVar.m0(n.f.a(i11, i10, e10, f10, z9, z10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView, int i10, int i11) {
        this.O.h();
        this.O.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.O.h();
        this.O.g();
    }

    int c3(int i10, int i11) {
        if (this.f4752s != 1 || !w2()) {
            int[] iArr = this.K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.K;
        int i12 = this.J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void d1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.e()) {
            U2();
        }
        super.d1(vVar, a0Var);
        X2();
    }

    public int d3() {
        return this.J;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void e1(RecyclerView.a0 a0Var) {
        super.e1(a0Var);
        this.I = false;
    }

    public void k3(int i10) {
        if (i10 == this.J) {
            return;
        }
        this.I = true;
        if (i10 >= 1) {
            this.J = i10;
            this.O.h();
            z1();
            return;
        }
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View n2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        Z1();
        int m10 = this.f4754u.m();
        int i13 = this.f4754u.i();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View N = N(i10);
            int n02 = n0(N);
            if (n02 >= 0 && n02 < i12 && f3(vVar, a0Var, n02) == 0) {
                if (((RecyclerView.p) N.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = N;
                    }
                } else if (this.f4754u.g(N) < i13 && this.f4754u.d(N) >= m10) {
                    return N;
                } else {
                    if (view == null) {
                        view = N;
                    }
                }
            }
            i10 += i14;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int q0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f4752s == 0) {
            return this.J;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return e3(vVar, a0Var, a0Var.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean r(RecyclerView.p pVar) {
        return pVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.a0 a0Var) {
        return this.Q ? Y2(a0Var) : super.w(a0Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.a0 a0Var) {
        return this.Q ? Z2(a0Var) : super.x(a0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
        r21.f4766b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void y2(RecyclerView.v vVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int f10;
        int i16;
        int P;
        int i17;
        View d10;
        int l10 = this.f4754u.l();
        ?? r52 = 0;
        boolean z9 = l10 != 1073741824;
        int i18 = O() > 0 ? this.K[this.J] : 0;
        if (z9) {
            l3();
        }
        boolean z10 = cVar.f4773e == 1;
        int i19 = this.J;
        if (!z10) {
            i19 = f3(vVar, a0Var, cVar.f4772d) + g3(vVar, a0Var, cVar.f4772d);
        }
        int i20 = 0;
        while (i20 < this.J && cVar.c(a0Var) && i19 > 0) {
            int i21 = cVar.f4772d;
            int g32 = g3(vVar, a0Var, i21);
            if (g32 > this.J) {
                throw new IllegalArgumentException("Item at position " + i21 + " requires " + g32 + " spans but GridLayoutManager has only " + this.J + " spans.");
            }
            i19 -= g32;
            if (i19 < 0 || (d10 = cVar.d(vVar)) == null) {
                break;
            }
            this.L[i20] = d10;
            i20++;
        }
        float f11 = 0.0f;
        T2(vVar, a0Var, i20, z10);
        int i22 = 0;
        int i23 = 0;
        while (i22 < i20) {
            View view = this.L[i22];
            if (cVar.f4780l == null) {
                if (z10) {
                    i(view);
                } else {
                    j(view, r52);
                }
            } else if (z10) {
                g(view);
            } else {
                h(view, r52);
            }
            o(view, this.P);
            i3(view, l10, r52);
            int e10 = this.f4754u.e(view);
            if (e10 > i23) {
                i23 = e10;
            }
            float f12 = (this.f4754u.f(view) * 1.0f) / ((b) view.getLayoutParams()).f4747f;
            if (f12 > f11) {
                f11 = f12;
            }
            i22++;
            r52 = 0;
        }
        if (z9) {
            h3(f11, i18);
            i23 = 0;
            for (int i24 = 0; i24 < i20; i24++) {
                View view2 = this.L[i24];
                i3(view2, 1073741824, true);
                int e11 = this.f4754u.e(view2);
                if (e11 > i23) {
                    i23 = e11;
                }
            }
        }
        for (int i25 = 0; i25 < i20; i25++) {
            View view3 = this.L[i25];
            if (this.f4754u.e(view3) != i23) {
                b bVar2 = (b) view3.getLayoutParams();
                Rect rect = bVar2.f4919b;
                int i26 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar2).topMargin + ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                int i27 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                int c32 = c3(bVar2.f4746e, bVar2.f4747f);
                if (this.f4752s == 1) {
                    i17 = RecyclerView.o.P(c32, 1073741824, i27, ((ViewGroup.MarginLayoutParams) bVar2).width, false);
                    P = View.MeasureSpec.makeMeasureSpec(i23 - i26, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i23 - i27, 1073741824);
                    P = RecyclerView.o.P(c32, 1073741824, i26, ((ViewGroup.MarginLayoutParams) bVar2).height, false);
                    i17 = makeMeasureSpec;
                }
                j3(view3, i17, P, true);
            }
        }
        int i28 = 0;
        bVar.f4765a = i23;
        if (this.f4752s == 1) {
            if (cVar.f4774f == -1) {
                i12 = cVar.f4770b;
                i13 = i12 - i23;
            } else {
                int i29 = cVar.f4770b;
                i13 = i29;
                i12 = i23 + i29;
            }
            i10 = 0;
            i11 = 0;
        } else if (cVar.f4774f == -1) {
            int i30 = cVar.f4770b;
            i11 = i30 - i23;
            i13 = 0;
            i10 = i30;
            i12 = 0;
        } else {
            int i31 = cVar.f4770b;
            i10 = i23 + i31;
            i11 = i31;
            i12 = 0;
            i13 = 0;
        }
        while (i28 < i20) {
            View view4 = this.L[i28];
            b bVar3 = (b) view4.getLayoutParams();
            if (this.f4752s != 1) {
                int m02 = m0() + this.K[bVar3.f4746e];
                i14 = m02;
                i15 = i10;
                f10 = this.f4754u.f(view4) + m02;
            } else if (w2()) {
                int j02 = j0() + this.K[this.J - bVar3.f4746e];
                i11 = j02 - this.f4754u.f(view4);
                f10 = i12;
                i15 = j02;
                i14 = i13;
            } else {
                int j03 = j0() + this.K[bVar3.f4746e];
                f10 = i12;
                i16 = j03;
                i14 = i13;
                i15 = this.f4754u.f(view4) + j03;
                F0(view4, i16, i14, i15, f10);
                if (!bVar3.c() || bVar3.b()) {
                    bVar.f4767c = true;
                }
                bVar.f4768d |= view4.hasFocusable();
                i28++;
                i12 = f10;
                i10 = i15;
                i13 = i14;
                i11 = i16;
            }
            i16 = i11;
            F0(view4, i16, i14, i15, f10);
            if (!bVar3.c()) {
            }
            bVar.f4767c = true;
            bVar.f4768d |= view4.hasFocusable();
            i28++;
            i12 = f10;
            i10 = i15;
            i13 = i14;
            i11 = i16;
        }
        Arrays.fill(this.L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.a0 a0Var) {
        return this.Q ? Y2(a0Var) : super.z(a0Var);
    }
}
