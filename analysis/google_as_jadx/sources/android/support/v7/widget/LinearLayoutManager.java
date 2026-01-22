package android.support.v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class LinearLayoutManager extends kw implements lf {
    private jw a;
    private boolean b;
    private boolean c;
    private boolean d;
    private final boolean e;
    private final jv f;
    private final int g;
    private final int[] h;
    int k;
    kl l;
    boolean m;
    int n;
    int o;
    jy p;
    final ju q;

    public LinearLayoutManager() {
        this.k = 1;
        this.c = false;
        this.m = false;
        this.d = false;
        this.e = true;
        this.n = -1;
        this.o = Integer.MIN_VALUE;
        this.p = null;
        this.q = new ju();
        this.f = new jv();
        this.g = 2;
        this.h = new int[2];
        T(1);
        U(false);
    }

    private final void bA(ju juVar) {
        bB(juVar.b, juVar.c);
    }

    private final void bB(int i, int i2) {
        int i3;
        this.a.c = this.l.f() - i2;
        jw jwVar = this.a;
        if (true != this.m) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        jwVar.e = i3;
        jwVar.d = i;
        jwVar.f = 1;
        jwVar.b = i2;
        jwVar.g = Integer.MIN_VALUE;
    }

    private final void bC(ju juVar) {
        bD(juVar.b, juVar.c);
    }

    private final void bD(int i, int i2) {
        this.a.c = i2 - this.l.j();
        jw jwVar = this.a;
        jwVar.d = i;
        int i3 = 1;
        if (true != this.m) {
            i3 = -1;
        }
        jwVar.e = i3;
        jwVar.f = -1;
        jwVar.b = i2;
        jwVar.g = Integer.MIN_VALUE;
    }

    private final int bo(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        P();
        return kr.q(lhVar, this.l, af(!this.e), ae(!this.e), this, this.e, this.m);
    }

    private final int bp(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        P();
        return kr.r(lhVar, this.l, af(!this.e), ae(!this.e), this, this.e);
    }

    private final int bq(int i, la laVar, lh lhVar, boolean z) {
        int f;
        int f2 = this.l.f() - i;
        if (f2 > 0) {
            int i2 = -I(-f2, laVar, lhVar);
            int i3 = i + i2;
            if (z && (f = this.l.f() - i3) > 0) {
                this.l.n(f);
                return f + i2;
            }
            return i2;
        }
        return 0;
    }

    private final int br(int i, la laVar, lh lhVar, boolean z) {
        int j;
        int j2 = i - this.l.j();
        if (j2 > 0) {
            int i2 = -I(j2, laVar, lhVar);
            int i3 = i + i2;
            if (z && (j = i3 - this.l.j()) > 0) {
                this.l.n(-j);
                return i2 - j;
            }
            return i2;
        }
        return 0;
    }

    private final View bs() {
        return L(0, al());
    }

    private final View bt() {
        return L(al() - 1, -1);
    }

    private final View bu() {
        int al;
        if (this.m) {
            al = 0;
        } else {
            al = al() - 1;
        }
        return ax(al);
    }

    private final View bv() {
        int i;
        if (this.m) {
            i = al() - 1;
        } else {
            i = 0;
        }
        return ax(i);
    }

    private final void bw(la laVar, jw jwVar) {
        if (jwVar.a && !jwVar.m) {
            int i = jwVar.g;
            int i2 = jwVar.i;
            if (jwVar.f == -1) {
                int al = al();
                if (i >= 0) {
                    int e = (this.l.e() - i) + i2;
                    if (this.m) {
                        for (int i3 = 0; i3 < al; i3++) {
                            View ax = ax(i3);
                            if (this.l.d(ax) < e || this.l.m(ax) < e) {
                                bx(laVar, 0, i3);
                                return;
                            }
                        }
                        return;
                    }
                    int i4 = al - 1;
                    for (int i5 = i4; i5 >= 0; i5--) {
                        View ax2 = ax(i5);
                        if (this.l.d(ax2) < e || this.l.m(ax2) < e) {
                            bx(laVar, i4, i5);
                            return;
                        }
                    }
                }
            } else if (i >= 0) {
                int i6 = i - i2;
                int al2 = al();
                if (this.m) {
                    int i7 = al2 - 1;
                    for (int i8 = i7; i8 >= 0; i8--) {
                        View ax3 = ax(i8);
                        if (this.l.a(ax3) > i6 || this.l.l(ax3) > i6) {
                            bx(laVar, i7, i8);
                            return;
                        }
                    }
                    return;
                }
                for (int i9 = 0; i9 < al2; i9++) {
                    View ax4 = ax(i9);
                    if (this.l.a(ax4) > i6 || this.l.l(ax4) > i6) {
                        bx(laVar, 0, i9);
                        return;
                    }
                }
            }
        }
    }

    private final void bx(la laVar, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    aN(i, laVar);
                    i--;
                }
                return;
            }
            while (true) {
                i2--;
                if (i2 >= i) {
                    aN(i2, laVar);
                } else {
                    return;
                }
            }
        }
    }

    private final void by() {
        boolean z;
        if (this.k != 1 && Y()) {
            z = !this.c;
        } else {
            z = this.c;
        }
        this.m = z;
    }

    private final void bz(int i, int i2, boolean z, lh lhVar) {
        int i3;
        int j;
        this.a.m = aa();
        this.a.f = i;
        int[] iArr = this.h;
        iArr[0] = 0;
        int i4 = 1;
        iArr[1] = 0;
        O(lhVar, iArr);
        int max = Math.max(0, this.h[0]);
        int max2 = Math.max(0, this.h[1]);
        if (i == 1) {
            i3 = max2;
        } else {
            i3 = max;
        }
        jw jwVar = this.a;
        jwVar.h = i3;
        if (i != 1) {
            max = max2;
        }
        jwVar.i = max;
        if (i == 1) {
            jwVar.h = i3 + this.l.g();
            View bu = bu();
            jw jwVar2 = this.a;
            if (true == this.m) {
                i4 = -1;
            }
            jwVar2.e = i4;
            int bh = bh(bu);
            jw jwVar3 = this.a;
            jwVar2.d = bh + jwVar3.e;
            jwVar3.b = this.l.a(bu);
            j = this.l.a(bu) - this.l.f();
        } else {
            View bv = bv();
            this.a.h += this.l.j();
            jw jwVar4 = this.a;
            if (true != this.m) {
                i4 = -1;
            }
            jwVar4.e = i4;
            int bh2 = bh(bv);
            jw jwVar5 = this.a;
            jwVar4.d = bh2 + jwVar5.e;
            jwVar5.b = this.l.d(bv);
            j = (-this.l.d(bv)) + this.l.j();
        }
        jw jwVar6 = this.a;
        jwVar6.c = i2;
        if (z) {
            jwVar6.c = i2 - j;
        }
        jwVar6.g = j;
    }

    private final int c(lh lhVar) {
        if (al() == 0) {
            return 0;
        }
        P();
        return kr.p(lhVar, this.l, af(!this.e), ae(!this.e), this, this.e);
    }

    @Override // defpackage.kw
    public final int A(lh lhVar) {
        return c(lhVar);
    }

    @Override // defpackage.kw
    public final int B(lh lhVar) {
        return bo(lhVar);
    }

    @Override // defpackage.kw
    public final int C(lh lhVar) {
        return bp(lhVar);
    }

    @Override // defpackage.kw
    public final int D(lh lhVar) {
        return c(lhVar);
    }

    @Override // defpackage.kw
    public final int E(lh lhVar) {
        return bo(lhVar);
    }

    @Override // defpackage.kw
    public final int F(lh lhVar) {
        return bp(lhVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0028 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(int i) {
        int i2 = -1;
        int i3 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i != 66) {
                            if (i == 130 && this.k == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        i2 = 1;
                    }
                    if (this.k == i3) {
                        return Integer.MIN_VALUE;
                    }
                    return i2;
                }
                i3 = 0;
                if (this.k == i3) {
                }
            } else if (this.k != 1 && Y()) {
                return -1;
            } else {
                return 1;
            }
        } else if (this.k == 1 || !Y()) {
            return -1;
        } else {
            return 1;
        }
    }

    final int H(la laVar, jw jwVar, lh lhVar, boolean z) {
        int i = jwVar.c;
        int i2 = jwVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                jwVar.g = i2 + i;
            }
            bw(laVar, jwVar);
        }
        int i3 = jwVar.c + jwVar.h;
        jv jvVar = this.f;
        while (true) {
            if ((!jwVar.m && i3 <= 0) || !jwVar.d(lhVar)) {
                break;
            }
            jvVar.a = 0;
            jvVar.b = false;
            jvVar.c = false;
            jvVar.d = false;
            k(laVar, lhVar, jwVar, jvVar);
            if (!jvVar.b) {
                int i4 = jwVar.b;
                int i5 = jvVar.a;
                jwVar.b = i4 + (jwVar.f * i5);
                if (!jvVar.c || jwVar.l != null || !lhVar.g) {
                    jwVar.c -= i5;
                    i3 -= i5;
                }
                int i6 = jwVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    jwVar.g = i7;
                    int i8 = jwVar.c;
                    if (i8 < 0) {
                        jwVar.g = i7 + i8;
                    }
                    bw(laVar, jwVar);
                }
                if (z && jvVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - jwVar.c;
    }

    final int I(int i, la laVar, lh lhVar) {
        int i2;
        if (al() != 0 && i != 0) {
            P();
            this.a.a = true;
            if (i > 0) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            int abs = Math.abs(i);
            bz(i2, abs, true, lhVar);
            jw jwVar = this.a;
            int H = jwVar.g + H(laVar, jwVar, lhVar, false);
            if (H >= 0) {
                if (abs > H) {
                    i = i2 * H;
                }
                this.l.n(-i);
                this.a.k = i;
                return i;
            }
        }
        return 0;
    }

    @Override // defpackage.lf
    public final PointF J(int i) {
        if (al() == 0) {
            return null;
        }
        boolean z = false;
        int i2 = 1;
        if (i < bh(ax(0))) {
            z = true;
        }
        if (z != this.m) {
            i2 = -1;
        }
        float f = i2;
        if (this.k == 0) {
            return new PointF(f, 0.0f);
        }
        return new PointF(0.0f, f);
    }

    @Override // defpackage.kw
    public final Parcelable K() {
        jy jyVar = this.p;
        if (jyVar != null) {
            return new jy(jyVar);
        }
        jy jyVar2 = new jy();
        if (al() > 0) {
            P();
            boolean z = this.b ^ this.m;
            jyVar2.c = z;
            if (z) {
                View bu = bu();
                jyVar2.b = this.l.f() - this.l.a(bu);
                jyVar2.a = bh(bu);
            } else {
                View bv = bv();
                jyVar2.a = bh(bv);
                jyVar2.b = this.l.d(bv) - this.l.j();
            }
        } else {
            jyVar2.a();
        }
        return jyVar2;
    }

    final View L(int i, int i2) {
        int i3;
        int i4;
        P();
        if (i2 <= i && i2 >= i) {
            return ax(i);
        }
        int d = this.l.d(ax(i));
        int j = this.l.j();
        if (d < j) {
            i3 = 16388;
        } else {
            i3 = 4097;
        }
        if (d < j) {
            i4 = 16644;
        } else {
            i4 = 4161;
        }
        if (this.k == 0) {
            return this.E.m(i, i2, i4, i3);
        }
        return this.F.m(i, i2, i4, i3);
    }

    @Override // defpackage.kw
    public final View M(int i) {
        int al = al();
        if (al == 0) {
            return null;
        }
        int bh = i - bh(ax(0));
        if (bh >= 0 && bh < al) {
            View ax = ax(bh);
            if (bh(ax) == i) {
                return ax;
            }
        }
        return super.M(i);
    }

    @Override // defpackage.kw
    public final void N(String str) {
        if (this.p == null) {
            super.N(str);
        }
    }

    protected final void O(lh lhVar, int[] iArr) {
        int i;
        int i2;
        if (lhVar.a != -1) {
            i = this.l.k();
        } else {
            i = 0;
        }
        int i3 = this.a.f;
        if (i3 == -1) {
            i2 = 0;
        } else {
            i2 = i;
        }
        if (i3 != -1) {
            i = 0;
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void P() {
        if (this.a == null) {
            this.a = new jw();
        }
    }

    @Override // defpackage.kw
    public final void Q(AccessibilityEvent accessibilityEvent) {
        int bh;
        super.Q(accessibilityEvent);
        if (al() > 0) {
            View ag = ag(0, al(), false);
            int i = -1;
            if (ag == null) {
                bh = -1;
            } else {
                bh = bh(ag);
            }
            accessibilityEvent.setFromIndex(bh);
            View ag2 = ag(al() - 1, -1, false);
            if (ag2 != null) {
                i = bh(ag2);
            }
            accessibilityEvent.setToIndex(i);
        }
    }

    @Override // defpackage.kw
    public final void R(Parcelable parcelable) {
        if (parcelable instanceof jy) {
            jy jyVar = (jy) parcelable;
            this.p = jyVar;
            if (this.n != -1) {
                jyVar.a();
            }
            aP();
        }
    }

    @Override // defpackage.kw
    public final void S(int i) {
        this.n = i;
        this.o = Integer.MIN_VALUE;
        jy jyVar = this.p;
        if (jyVar != null) {
            jyVar.a();
        }
        aP();
    }

    public final void T(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(a.ak(i, "invalid orientation:"));
        }
        N(null);
        if (i == this.k && this.l != null) {
            return;
        }
        kl p = kl.p(this, i);
        this.l = p;
        this.q.a = p;
        this.k = i;
        aP();
    }

    public final void U(boolean z) {
        N(null);
        if (z == this.c) {
            return;
        }
        this.c = z;
        aP();
    }

    @Override // defpackage.kw
    public final boolean V() {
        if (this.k == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean W() {
        if (this.k == 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean X() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean Y() {
        if (ao() == 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean Z() {
        return this.c;
    }

    final boolean aa() {
        if (this.l.h() == 0 && this.l.e() == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kw
    public final boolean ab() {
        if (this.B != 1073741824 && this.A != 1073741824) {
            int al = al();
            for (int i = 0; i < al; i++) {
                ViewGroup.LayoutParams layoutParams = ax(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.kw
    public final void ac(int i, int i2, lh lhVar, jn jnVar) {
        int i3;
        if (1 == this.k) {
            i = i2;
        }
        if (al() != 0 && i != 0) {
            P();
            if (i > 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            bz(i3, Math.abs(i), true, lhVar);
            v(lhVar, this.a, jnVar);
        }
    }

    @Override // defpackage.kw
    public final void ad(int i, jn jnVar) {
        boolean z;
        int i2;
        jy jyVar = this.p;
        int i3 = -1;
        if (jyVar != null && jyVar.b()) {
            z = jyVar.c;
            i2 = jyVar.a;
        } else {
            by();
            z = this.m;
            i2 = this.n;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        if (true != z) {
            i3 = 1;
        }
        for (int i4 = 0; i4 < this.g && i2 >= 0 && i2 < i; i4++) {
            jnVar.a(i2, 0);
            i2 += i3;
        }
    }

    final View ae(boolean z) {
        if (this.m) {
            return ag(0, al(), z);
        }
        return ag(al() - 1, -1, z);
    }

    final View af(boolean z) {
        if (this.m) {
            return ag(al() - 1, -1, z);
        }
        return ag(0, al(), z);
    }

    final View ag(int i, int i2, boolean z) {
        int i3;
        P();
        int i4 = this.k;
        if (true != z) {
            i3 = 320;
        } else {
            i3 = 24579;
        }
        if (i4 == 0) {
            return this.E.m(i, i2, i3, 320);
        }
        return this.F.m(i, i2, i3, 320);
    }

    public final void ai(int i) {
        this.n = i;
        this.o = 0;
        jy jyVar = this.p;
        if (jyVar != null) {
            jyVar.a();
        }
        aP();
    }

    @Override // defpackage.kw
    public final void aj(RecyclerView recyclerView, int i) {
        lg lgVar = new lg(recyclerView.getContext());
        lgVar.a = i;
        aV(lgVar);
    }

    @Override // defpackage.kw
    public int d(int i, la laVar, lh lhVar) {
        if (this.k == 1) {
            return 0;
        }
        return I(i, laVar, lhVar);
    }

    @Override // defpackage.kw
    public int e(int i, la laVar, lh lhVar) {
        if (this.k == 0) {
            return 0;
        }
        return I(i, laVar, lhVar);
    }

    @Override // defpackage.kw
    public kx f() {
        return new kx(-2, -2);
    }

    public View i(la laVar, lh lhVar, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        boolean z3;
        boolean z4;
        P();
        int al = al();
        if (z2) {
            i = -1;
            i3 = al() - 1;
            i2 = -1;
        } else {
            i = al;
            i2 = 1;
            i3 = 0;
        }
        int a = lhVar.a();
        int j = this.l.j();
        int f = this.l.f();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i3 != i) {
            View ax = ax(i3);
            int bh = bh(ax);
            int d = this.l.d(ax);
            int a2 = this.l.a(ax);
            if (bh >= 0 && bh < a) {
                if (((kx) ax.getLayoutParams()).c()) {
                    if (view3 == null) {
                        view3 = ax;
                    }
                } else {
                    if (a2 <= j && d < j) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (d >= f && a2 > f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z3 && !z4) {
                        return ax;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = ax;
                        }
                        view2 = ax;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = ax;
                        }
                        view2 = ax;
                    }
                }
            }
            i3 += i2;
        }
        if (view == null) {
            if (view2 != null) {
                return view2;
            }
            return view3;
        }
        return view;
    }

    @Override // defpackage.kw
    public View j(View view, int i, la laVar, lh lhVar) {
        int G;
        View bt;
        View bu;
        View bs;
        by();
        if (al() == 0 || (G = G(i)) == Integer.MIN_VALUE) {
            return null;
        }
        P();
        bz(G, (int) (this.l.k() * 0.33333334f), false, lhVar);
        jw jwVar = this.a;
        jwVar.g = Integer.MIN_VALUE;
        jwVar.a = false;
        H(laVar, jwVar, lhVar, true);
        if (G == -1) {
            if (this.m) {
                bs = bt();
            } else {
                bs = bs();
            }
            bt = bs;
            G = -1;
        } else if (this.m) {
            bt = bs();
        } else {
            bt = bt();
        }
        if (G == -1) {
            bu = bv();
        } else {
            bu = bu();
        }
        if (bu.hasFocusable()) {
            if (bt == null) {
                return null;
            }
            return bu;
        }
        return bt;
    }

    public void k(la laVar, lh lhVar, jw jwVar, jv jvVar) {
        boolean z;
        int au;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        View a = jwVar.a(laVar);
        if (a == null) {
            jvVar.b = true;
            return;
        }
        kx kxVar = (kx) a.getLayoutParams();
        if (jwVar.l == null) {
            boolean z3 = this.m;
            if (jwVar.f != -1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z3 == z2) {
                aB(a);
            } else {
                aC(a, 0);
            }
        } else {
            boolean z4 = this.m;
            if (jwVar.f != -1) {
                z = false;
            } else {
                z = true;
            }
            if (z4 == z) {
                az(a);
            } else {
                aA(a, 0);
            }
        }
        kx kxVar2 = (kx) a.getLayoutParams();
        Rect d = this.s.d(a);
        int i5 = d.left + d.right;
        int i6 = d.top + d.bottom;
        int am = kw.am(this.C, this.A, as() + at() + kxVar2.leftMargin + kxVar2.rightMargin + i5, kxVar2.width, V());
        int am2 = kw.am(this.D, this.B, au() + ar() + kxVar2.topMargin + kxVar2.bottomMargin + i6, kxVar2.height, W());
        if (aZ(a, am, am2, kxVar2)) {
            a.measure(am, am2);
        }
        jvVar.a = this.l.b(a);
        if (this.k == 1) {
            if (Y()) {
                i2 = this.C - at();
                i4 = i2 - this.l.c(a);
            } else {
                int as = as();
                i2 = this.l.c(a) + as;
                i4 = as;
            }
            if (jwVar.f == -1) {
                i3 = jwVar.b;
                au = i3 - jvVar.a;
            } else {
                au = jwVar.b;
                i3 = jvVar.a + au;
            }
        } else {
            au = au();
            int c = this.l.c(a) + au;
            if (jwVar.f == -1) {
                i2 = jwVar.b;
                i = i2 - jvVar.a;
            } else {
                i = jwVar.b;
                i2 = jvVar.a + i;
            }
            int i7 = i;
            i3 = c;
            i4 = i7;
        }
        bj(a, i4, au, i2, i3);
        if (kxVar.c() || kxVar.b()) {
            jvVar.c = true;
        }
        jvVar.d = a.hasFocusable();
    }

    @Override // defpackage.kw
    public void m(la laVar, lh lhVar, xq xqVar) {
        super.m(laVar, lhVar, xqVar);
        kp kpVar = this.s.m;
        if (kpVar != null && kpVar.b() > 0) {
            xqVar.h(xp.g);
        }
    }

    @Override // defpackage.kw
    public void o(la laVar, lh lhVar) {
        View i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        int d;
        int i3;
        int i4;
        int i5;
        boolean z5;
        int i6;
        int i7;
        int bq;
        int i8;
        View M;
        int d2;
        int i9;
        int i10 = -1;
        if ((this.p == null && this.n == -1) || lhVar.a() != 0) {
            jy jyVar = this.p;
            if (jyVar != null && jyVar.b()) {
                this.n = jyVar.a;
            }
            P();
            this.a.a = false;
            by();
            View ay = ay();
            ju juVar = this.q;
            if (juVar.e && this.n == -1 && this.p == null) {
                if (ay != null && (this.l.d(ay) >= this.l.f() || this.l.a(ay) <= this.l.j())) {
                    this.q.c(ay, bh(ay));
                }
            } else {
                juVar.d();
                ju juVar2 = this.q;
                juVar2.d = this.m ^ this.d;
                if (!lhVar.g && (i2 = this.n) != -1) {
                    if (i2 >= 0 && i2 < lhVar.a()) {
                        int i11 = this.n;
                        juVar2.b = i11;
                        jy jyVar2 = this.p;
                        if (jyVar2 != null && jyVar2.b()) {
                            boolean z6 = jyVar2.c;
                            juVar2.d = z6;
                            if (z6) {
                                juVar2.c = this.l.f() - this.p.b;
                            } else {
                                juVar2.c = this.l.j() + this.p.b;
                            }
                        } else if (this.o == Integer.MIN_VALUE) {
                            View M2 = M(i11);
                            if (M2 != null) {
                                if (this.l.b(M2) > this.l.k()) {
                                    juVar2.a();
                                } else if (this.l.d(M2) - this.l.j() < 0) {
                                    juVar2.c = this.l.j();
                                    juVar2.d = false;
                                } else if (this.l.f() - this.l.a(M2) < 0) {
                                    juVar2.c = this.l.f();
                                    juVar2.d = true;
                                } else {
                                    if (juVar2.d) {
                                        d = this.l.a(M2) + this.l.o();
                                    } else {
                                        d = this.l.d(M2);
                                    }
                                    juVar2.c = d;
                                }
                            } else {
                                if (al() > 0) {
                                    if (this.n >= bh(ax(0))) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3 == this.m) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    juVar2.d = z4;
                                }
                                juVar2.a();
                            }
                        } else {
                            boolean z7 = this.m;
                            juVar2.d = z7;
                            if (z7) {
                                juVar2.c = this.l.f() - this.o;
                            } else {
                                juVar2.c = this.l.j() + this.o;
                            }
                        }
                        this.q.e = true;
                    } else {
                        this.n = -1;
                        this.o = Integer.MIN_VALUE;
                    }
                }
                if (al() != 0) {
                    View ay2 = ay();
                    if (ay2 != null) {
                        kx kxVar = (kx) ay2.getLayoutParams();
                        if (!kxVar.c() && kxVar.a() >= 0 && kxVar.a() < lhVar.a()) {
                            juVar2.c(ay2, bh(ay2));
                            this.q.e = true;
                        }
                    }
                    boolean z8 = this.b;
                    boolean z9 = this.d;
                    if (z8 == z9 && (i = i(laVar, lhVar, juVar2.d, z9)) != null) {
                        juVar2.b(i, bh(i));
                        if (!lhVar.g && u()) {
                            int d3 = this.l.d(i);
                            int a = this.l.a(i);
                            int j = this.l.j();
                            int f = this.l.f();
                            if (a <= j && d3 < j) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (d3 >= f && a > f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z || z2) {
                                if (true == juVar2.d) {
                                    j = f;
                                }
                                juVar2.c = j;
                            }
                        }
                        this.q.e = true;
                    }
                }
                juVar2.a();
                juVar2.b = this.d ? lhVar.a() - 1 : 0;
                this.q.e = true;
            }
            jw jwVar = this.a;
            if (jwVar.k >= 0) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            jwVar.f = i3;
            int[] iArr = this.h;
            iArr[0] = 0;
            iArr[1] = 0;
            O(lhVar, iArr);
            int max = Math.max(0, this.h[0]) + this.l.j();
            int max2 = Math.max(0, this.h[1]) + this.l.g();
            if (lhVar.g && (i8 = this.n) != -1 && this.o != Integer.MIN_VALUE && (M = M(i8)) != null) {
                if (this.m) {
                    i9 = this.l.f() - this.l.a(M);
                    d2 = this.o;
                } else {
                    d2 = this.l.d(M) - this.l.j();
                    i9 = this.o;
                }
                int i12 = i9 - d2;
                if (i12 > 0) {
                    max += i12;
                } else {
                    max2 -= i12;
                }
            }
            ju juVar3 = this.q;
            if (!juVar3.d ? true != this.m : true == this.m) {
                i10 = 1;
            }
            l(laVar, lhVar, juVar3, i10);
            aE(laVar);
            this.a.m = aa();
            jw jwVar2 = this.a;
            jwVar2.j = lhVar.g;
            jwVar2.i = 0;
            ju juVar4 = this.q;
            if (juVar4.d) {
                bC(juVar4);
                jw jwVar3 = this.a;
                jwVar3.h = max;
                H(laVar, jwVar3, lhVar, false);
                jw jwVar4 = this.a;
                i5 = jwVar4.b;
                int i13 = jwVar4.d;
                int i14 = jwVar4.c;
                if (i14 > 0) {
                    max2 += i14;
                }
                bA(this.q);
                jw jwVar5 = this.a;
                jwVar5.h = max2;
                jwVar5.d += jwVar5.e;
                H(laVar, jwVar5, lhVar, false);
                jw jwVar6 = this.a;
                i4 = jwVar6.b;
                int i15 = jwVar6.c;
                if (i15 > 0) {
                    bD(i13, i5);
                    jw jwVar7 = this.a;
                    jwVar7.h = i15;
                    H(laVar, jwVar7, lhVar, false);
                    i5 = this.a.b;
                }
            } else {
                bA(juVar4);
                jw jwVar8 = this.a;
                jwVar8.h = max2;
                H(laVar, jwVar8, lhVar, false);
                jw jwVar9 = this.a;
                i4 = jwVar9.b;
                int i16 = jwVar9.d;
                int i17 = jwVar9.c;
                if (i17 > 0) {
                    max += i17;
                }
                bC(this.q);
                jw jwVar10 = this.a;
                jwVar10.h = max;
                jwVar10.d += jwVar10.e;
                H(laVar, jwVar10, lhVar, false);
                jw jwVar11 = this.a;
                i5 = jwVar11.b;
                int i18 = jwVar11.c;
                if (i18 > 0) {
                    bB(i16, i4);
                    jw jwVar12 = this.a;
                    jwVar12.h = i18;
                    H(laVar, jwVar12, lhVar, false);
                    i4 = this.a.b;
                }
            }
            if (al() > 0) {
                if (this.m ^ this.d) {
                    int bq2 = bq(i4, laVar, lhVar, true);
                    i6 = i5 + bq2;
                    i7 = i4 + bq2;
                    bq = br(i6, laVar, lhVar, false);
                } else {
                    int br = br(i5, laVar, lhVar, true);
                    i6 = i5 + br;
                    i7 = i4 + br;
                    bq = bq(i7, laVar, lhVar, false);
                }
                i5 = i6 + bq;
                i4 = i7 + bq;
            }
            if (lhVar.k && al() != 0 && !lhVar.g && u()) {
                List list = laVar.d;
                int size = list.size();
                int bh = bh(ax(0));
                int i19 = 0;
                int i20 = 0;
                for (int i21 = 0; i21 < size; i21++) {
                    lk lkVar = (lk) list.get(i21);
                    if (!lkVar.v()) {
                        if (lkVar.c() >= bh) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5 != this.m) {
                            i19 += this.l.b(lkVar.a);
                        } else {
                            i20 += this.l.b(lkVar.a);
                        }
                    }
                }
                this.a.l = list;
                if (i19 > 0) {
                    bD(bh(bv()), i5);
                    jw jwVar13 = this.a;
                    jwVar13.h = i19;
                    jwVar13.c = 0;
                    jwVar13.b();
                    H(laVar, this.a, lhVar, false);
                }
                if (i20 > 0) {
                    bB(bh(bu()), i4);
                    jw jwVar14 = this.a;
                    jwVar14.h = i20;
                    jwVar14.c = 0;
                    jwVar14.b();
                    H(laVar, this.a, lhVar, false);
                }
                this.a.l = null;
            }
            if (!lhVar.g) {
                kl klVar = this.l;
                klVar.b = klVar.k();
            } else {
                this.q.d();
            }
            this.b = this.d;
            return;
        }
        aK(laVar);
    }

    @Override // defpackage.kw
    public void p(lh lhVar) {
        this.p = null;
        this.n = -1;
        this.o = Integer.MIN_VALUE;
        this.q.d();
    }

    public void r(boolean z) {
        N(null);
        if (this.d == z) {
            return;
        }
        this.d = z;
        aP();
    }

    @Override // defpackage.kw
    public boolean t(int i, Bundle bundle) {
        int min;
        if (super.t(i, bundle)) {
            return true;
        }
        if (i == 16908343 && bundle != null) {
            if (this.k == 1) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i2 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.s;
                min = Math.min(i2, b(recyclerView.e, recyclerView.K) - 1);
            } else {
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.s;
                min = Math.min(i3, a(recyclerView2.e, recyclerView2.K) - 1);
            }
            if (min >= 0) {
                ai(min);
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kw
    public boolean u() {
        if (this.p == null && this.b == this.d) {
            return true;
        }
        return false;
    }

    public void v(lh lhVar, jw jwVar, jn jnVar) {
        int i = jwVar.d;
        if (i >= 0 && i < lhVar.a()) {
            jnVar.a(i, Math.max(0, jwVar.g));
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.k = 1;
        this.c = false;
        this.m = false;
        this.d = false;
        this.e = true;
        this.n = -1;
        this.o = Integer.MIN_VALUE;
        this.p = null;
        this.q = new ju();
        this.f = new jv();
        this.g = 2;
        this.h = new int[2];
        kv av = av(context, attributeSet, i, i2);
        T(av.a);
        U(av.c);
        r(av.d);
    }

    @Override // defpackage.kw
    public final void ah(RecyclerView recyclerView) {
    }

    public void l(la laVar, lh lhVar, ju juVar, int i) {
    }
}
