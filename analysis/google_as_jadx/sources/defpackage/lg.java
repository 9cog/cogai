package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
/* compiled from: PG */
/* renamed from: lg  reason: default package */
/* loaded from: classes.dex */
public class lg {
    public int a;
    public RecyclerView b;
    public kw c;
    public boolean d;
    public boolean e;
    public View f;
    public boolean g;
    protected final LinearInterpolator h;
    protected final DecelerateInterpolator i;
    protected PointF j;
    protected int k;
    protected int l;
    private final DisplayMetrics m;
    private boolean n;
    private float o;
    private final fsk p;

    public lg() {
        this.a = -1;
        this.p = new fsk((byte[]) null);
    }

    public static int h(int i, int i2, int i3, int i4, int i5) {
        if (i5 != -1) {
            if (i5 != 0) {
                return i4 - i2;
            }
            int i6 = i3 - i;
            if (i6 > 0) {
                return i6;
            }
            int i7 = i4 - i2;
            if (i7 < 0) {
                return i7;
            }
            return 0;
        }
        return i3 - i;
    }

    public static final int i(View view) {
        lk g = RecyclerView.g(view);
        if (g != null) {
            return g.c();
        }
        return -1;
    }

    private static int j(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    public final PointF a(int i) {
        kw kwVar = this.c;
        if (kwVar instanceof lf) {
            return ((lf) kwVar).J(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement ".concat(String.valueOf(lf.class.getCanonicalName())));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(int i, int i2) {
        int i3;
        PointF a;
        RecyclerView recyclerView = this.b;
        int i4 = -1;
        if (this.a == -1 || recyclerView == null) {
            c();
        }
        if (this.d && this.f == null && this.c != null && (a = a(this.a)) != null && (a.x != 0.0f || a.y != 0.0f)) {
            recyclerView.S((int) Math.signum(a.x), (int) Math.signum(a.y), null);
        }
        int i5 = 0;
        this.d = false;
        View view = this.f;
        if (view != null) {
            if (i(view) == this.a) {
                View view2 = this.f;
                lh lhVar = recyclerView.K;
                fsk fskVar = this.p;
                PointF pointF = this.j;
                if (pointF != null && pointF.x != 0.0f) {
                    if (this.j.x > 0.0f) {
                        i4 = 1;
                    }
                } else {
                    i4 = 0;
                }
                kw kwVar = this.c;
                if (kwVar != null && kwVar.V()) {
                    kx kxVar = (kx) view2.getLayoutParams();
                    i3 = h(kw.bc(view2) - kxVar.leftMargin, kw.bf(view2) + kxVar.rightMargin, kwVar.as(), kwVar.C - kwVar.at(), i4);
                } else {
                    i3 = 0;
                }
                int f = f();
                kw kwVar2 = this.c;
                if (kwVar2 != null && kwVar2.W()) {
                    kx kxVar2 = (kx) view2.getLayoutParams();
                    i5 = h(kw.bg(view2) - kxVar2.topMargin, kw.bb(view2) + kxVar2.bottomMargin, kwVar2.au(), kwVar2.D - kwVar2.ar(), f);
                }
                int ceil = (int) Math.ceil(e((int) Math.sqrt((i3 * i3) + (i5 * i5))) / 0.3356d);
                if (ceil > 0) {
                    fskVar.b(-i3, -i5, ceil, this.i);
                }
                this.p.a(recyclerView);
                c();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.e) {
            lh lhVar2 = recyclerView.K;
            fsk fskVar2 = this.p;
            if (this.b.n.al() == 0) {
                c();
            } else {
                int j = j(this.k, i);
                this.k = j;
                int j2 = j(this.l, i2);
                this.l = j2;
                if (j == 0 && j2 == 0) {
                    PointF a2 = a(this.a);
                    if (a2 != null && (a2.x != 0.0f || a2.y != 0.0f)) {
                        float sqrt = (float) Math.sqrt((a2.x * a2.x) + (a2.y * a2.y));
                        a2.x /= sqrt;
                        a2.y /= sqrt;
                        this.j = a2;
                        this.k = (int) (a2.x * 10000.0f);
                        this.l = (int) (a2.y * 10000.0f);
                        fskVar2.b((int) (this.k * 1.2f), (int) (this.l * 1.2f), (int) (e(10000) * 1.2f), this.h);
                    } else {
                        fskVar2.e = this.a;
                        c();
                    }
                }
            }
            fsk fskVar3 = this.p;
            int i6 = fskVar3.e;
            fskVar3.a(recyclerView);
            if (i6 >= 0 && this.e) {
                this.d = true;
                recyclerView.H.b();
            }
        }
    }

    public final void c() {
        if (!this.e) {
            return;
        }
        this.e = false;
        g();
        this.b.K.a = -1;
        this.f = null;
        this.a = -1;
        this.d = false;
        kw kwVar = this.c;
        if (kwVar.t == this) {
            kwVar.t = null;
        }
        this.c = null;
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected final int e(int i) {
        float abs = Math.abs(i);
        if (!this.n) {
            this.o = d(this.m);
            this.n = true;
        }
        return (int) Math.ceil(abs * this.o);
    }

    protected int f() {
        PointF pointF = this.j;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        if (this.j.y <= 0.0f) {
            return -1;
        }
        return 1;
    }

    protected void g() {
        this.l = 0;
        this.k = 0;
        this.j = null;
    }

    public lg(Context context) {
        this.a = -1;
        this.p = new fsk((byte[]) null);
        this.h = new LinearInterpolator();
        this.i = new DecelerateInterpolator();
        this.n = false;
        this.k = 0;
        this.l = 0;
        this.m = context.getResources().getDisplayMetrics();
    }
}
