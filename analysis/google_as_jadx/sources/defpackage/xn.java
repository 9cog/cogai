package defpackage;

import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: xn  reason: default package */
/* loaded from: classes.dex */
public final class xn {
    public static final xn a = xk.d;
    public final xl b;

    private xn(WindowInsets windowInsets) {
        this.b = new xk(this, windowInsets);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static um h(um umVar, int i, int i2, int i3, int i4) {
        int max = Math.max(0, umVar.b - i);
        int max2 = Math.max(0, umVar.c - i2);
        int max3 = Math.max(0, umVar.d - i3);
        int max4 = Math.max(0, umVar.e - i4);
        if (max == i && max2 == i2 && max3 == i3 && max4 == i4) {
            return umVar;
        }
        return um.b(max, max2, max3, max4);
    }

    public static xn m(WindowInsets windowInsets) {
        return n(windowInsets, null);
    }

    public static xn n(WindowInsets windowInsets, View view) {
        wl.s(windowInsets);
        xn xnVar = new xn(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i = wt.a;
            xnVar.p(wo.a(view));
            xnVar.o(view.getRootView());
            xnVar.b.i(view.getWindowSystemUiVisibility());
        }
        return xnVar;
    }

    @Deprecated
    public final int a() {
        return this.b.c().e;
    }

    @Deprecated
    public final int b() {
        return this.b.c().b;
    }

    @Deprecated
    public final int c() {
        return this.b.c().d;
    }

    @Deprecated
    public final int d() {
        return this.b.c().c;
    }

    public final WindowInsets e() {
        xl xlVar = this.b;
        if (xlVar instanceof xg) {
            return ((xg) xlVar).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn)) {
            return false;
        }
        return Objects.equals(this.b, ((xn) obj).b);
    }

    public final um f(int i) {
        return this.b.a(i);
    }

    @Deprecated
    public final um g() {
        return this.b.l();
    }

    public final int hashCode() {
        xl xlVar = this.b;
        if (xlVar == null) {
            return 0;
        }
        return xlVar.hashCode();
    }

    @Deprecated
    public final xn i() {
        return this.b.q();
    }

    @Deprecated
    public final xn j() {
        return this.b.m();
    }

    @Deprecated
    public final xn k() {
        return this.b.n();
    }

    public final xn l(int i, int i2, int i3, int i4) {
        return this.b.d(i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o(View view) {
        this.b.e(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p(xn xnVar) {
        this.b.h(xnVar);
    }

    public final boolean q() {
        return this.b.o();
    }

    public xn() {
        this.b = new xl(this);
    }
}
