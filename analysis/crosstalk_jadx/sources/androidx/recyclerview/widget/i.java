package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    protected final RecyclerView.o f5125a;

    /* renamed from: b  reason: collision with root package name */
    private int f5126b;

    /* renamed from: c  reason: collision with root package name */
    final Rect f5127c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends i {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f5125a.Y(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5125a.X(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5125a.W(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f5125a.V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f5125a.u0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f5125a.u0() - this.f5125a.k0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f5125a.k0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f5125a.v0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f5125a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f5125a.j0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f5125a.u0() - this.f5125a.j0()) - this.f5125a.k0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f5125a.t0(view, true, this.f5127c);
            return this.f5127c.right;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f5125a.t0(view, true, this.f5127c);
            return this.f5127c.left;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i10) {
            this.f5125a.I0(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends i {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.i
        public int d(View view) {
            return this.f5125a.T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5125a.W(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f5125a.X(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int g(View view) {
            return this.f5125a.Z(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.i
        public int h() {
            return this.f5125a.b0();
        }

        @Override // androidx.recyclerview.widget.i
        public int i() {
            return this.f5125a.b0() - this.f5125a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int j() {
            return this.f5125a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int k() {
            return this.f5125a.c0();
        }

        @Override // androidx.recyclerview.widget.i
        public int l() {
            return this.f5125a.v0();
        }

        @Override // androidx.recyclerview.widget.i
        public int m() {
            return this.f5125a.m0();
        }

        @Override // androidx.recyclerview.widget.i
        public int n() {
            return (this.f5125a.b0() - this.f5125a.m0()) - this.f5125a.h0();
        }

        @Override // androidx.recyclerview.widget.i
        public int p(View view) {
            this.f5125a.t0(view, true, this.f5127c);
            return this.f5127c.bottom;
        }

        @Override // androidx.recyclerview.widget.i
        public int q(View view) {
            this.f5125a.t0(view, true, this.f5127c);
            return this.f5127c.top;
        }

        @Override // androidx.recyclerview.widget.i
        public void r(int i10) {
            this.f5125a.J0(i10);
        }
    }

    private i(RecyclerView.o oVar) {
        this.f5126b = Integer.MIN_VALUE;
        this.f5127c = new Rect();
        this.f5125a = oVar;
    }

    /* synthetic */ i(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static i a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static i b(RecyclerView.o oVar, int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                return c(oVar);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return a(oVar);
    }

    public static i c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f5126b) {
            return 0;
        }
        return n() - this.f5126b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f5126b = n();
    }
}
