package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public class j extends n {

    /* renamed from: d  reason: collision with root package name */
    private i f5128d;

    /* renamed from: e  reason: collision with root package name */
    private i f5129e;

    /* loaded from: classes.dex */
    class a extends g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.z
        protected void o(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            j jVar = j.this;
            int[] c10 = jVar.c(jVar.f5136a.getLayoutManager(), view);
            int i10 = c10[0];
            int i11 = c10[1];
            int w9 = w(Math.max(Math.abs(i10), Math.abs(i11)));
            if (w9 > 0) {
                aVar.d(i10, i11, w9, this.f5117j);
            }
        }

        @Override // androidx.recyclerview.widget.g
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.g
        public int x(int i10) {
            return Math.min(100, super.x(i10));
        }
    }

    private int l(RecyclerView.o oVar, View view, i iVar) {
        return (iVar.g(view) + (iVar.e(view) / 2)) - (iVar.m() + (iVar.n() / 2));
    }

    private View m(RecyclerView.o oVar, i iVar) {
        int O = oVar.O();
        View view = null;
        if (O == 0) {
            return null;
        }
        int m10 = iVar.m() + (iVar.n() / 2);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < O; i11++) {
            View N = oVar.N(i11);
            int abs = Math.abs((iVar.g(N) + (iVar.e(N) / 2)) - m10);
            if (abs < i10) {
                view = N;
                i10 = abs;
            }
        }
        return view;
    }

    private i n(RecyclerView.o oVar) {
        i iVar = this.f5129e;
        if (iVar == null || iVar.f5125a != oVar) {
            this.f5129e = i.a(oVar);
        }
        return this.f5129e;
    }

    private i o(RecyclerView.o oVar) {
        if (oVar.q()) {
            return p(oVar);
        }
        if (oVar.p()) {
            return n(oVar);
        }
        return null;
    }

    private i p(RecyclerView.o oVar) {
        i iVar = this.f5128d;
        if (iVar == null || iVar.f5125a != oVar) {
            this.f5128d = i.c(oVar);
        }
        return this.f5128d;
    }

    private boolean q(RecyclerView.o oVar, int i10, int i11) {
        return oVar.p() ? i10 > 0 : i11 > 0;
    }

    private boolean r(RecyclerView.o oVar) {
        PointF c10;
        int e10 = oVar.e();
        if (!(oVar instanceof RecyclerView.z.b) || (c10 = ((RecyclerView.z.b) oVar).c(e10 - 1)) == null) {
            return false;
        }
        return c10.x < 0.0f || c10.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.n
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.p()) {
            iArr[0] = l(oVar, view, n(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.q()) {
            iArr[1] = l(oVar, view, p(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.n
    protected g e(RecyclerView.o oVar) {
        if (oVar instanceof RecyclerView.z.b) {
            return new a(this.f5136a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.n
    public View g(RecyclerView.o oVar) {
        i n10;
        if (oVar.q()) {
            n10 = p(oVar);
        } else if (!oVar.p()) {
            return null;
        } else {
            n10 = n(oVar);
        }
        return m(oVar, n10);
    }

    @Override // androidx.recyclerview.widget.n
    public int h(RecyclerView.o oVar, int i10, int i11) {
        i o10;
        int e10 = oVar.e();
        if (e10 == 0 || (o10 = o(oVar)) == null) {
            return -1;
        }
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MAX_VALUE;
        int O = oVar.O();
        View view = null;
        View view2 = null;
        for (int i14 = 0; i14 < O; i14++) {
            View N = oVar.N(i14);
            if (N != null) {
                int l10 = l(oVar, N, o10);
                if (l10 <= 0 && l10 > i12) {
                    view2 = N;
                    i12 = l10;
                }
                if (l10 >= 0 && l10 < i13) {
                    view = N;
                    i13 = l10;
                }
            }
        }
        boolean q10 = q(oVar, i10, i11);
        if (!q10 || view == null) {
            if (q10 || view2 == null) {
                if (q10) {
                    view = view2;
                }
                if (view == null) {
                    return -1;
                }
                int n02 = oVar.n0(view) + (r(oVar) == q10 ? -1 : 1);
                if (n02 < 0 || n02 >= e10) {
                    return -1;
                }
                return n02;
            }
            return oVar.n0(view2);
        }
        return oVar.n0(view);
    }
}
