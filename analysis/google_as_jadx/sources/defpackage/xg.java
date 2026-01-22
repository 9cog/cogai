package defpackage;

import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: xg  reason: default package */
/* loaded from: classes.dex */
public class xg extends xl {
    final WindowInsets a;
    um b;
    int c;
    private um d;
    private xn g;

    public xg(xn xnVar, WindowInsets windowInsets) {
        super(xnVar);
        this.d = null;
        this.a = windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean k(int i, int i2) {
        if ((i & 6) == (i2 & 6)) {
            return true;
        }
        return false;
    }

    private um u(int i, boolean z) {
        um umVar = um.a;
        for (int i2 = 1; i2 <= 256; i2 += i2) {
            if ((i & i2) != 0) {
                um b = b(i2, false);
                umVar = um.b(Math.max(umVar.b, b.b), Math.max(umVar.c, b.c), Math.max(umVar.d, b.d), Math.max(umVar.e, b.e));
            }
        }
        return umVar;
    }

    private um v() {
        xn xnVar = this.g;
        if (xnVar != null) {
            return xnVar.g();
        }
        return um.a;
    }

    private um w(View view) {
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @Override // defpackage.xl
    public um a(int i) {
        return u(i, false);
    }

    protected um b(int i, boolean z) {
        um umVar;
        um umVar2;
        vx p;
        if (i != 1) {
            if (i != 2) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 32) {
                            if (i != 64) {
                                if (i == 128) {
                                    xn xnVar = this.g;
                                    if (xnVar != null) {
                                        p = xnVar.b.p();
                                    } else {
                                        p = p();
                                    }
                                    if (p != null) {
                                        DisplayCutout displayCutout = p.a;
                                        return um.b(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                    }
                                }
                            } else {
                                return t();
                            }
                        } else {
                            return r();
                        }
                    } else {
                        return s();
                    }
                } else {
                    um c = c();
                    um v = v();
                    int i2 = c.e;
                    if (i2 > v.e || ((umVar2 = this.b) != null && !umVar2.equals(um.a) && (i2 = this.b.e) > v.e)) {
                        return um.b(0, 0, 0, i2);
                    }
                }
            } else if ((this.c & 2) == 0) {
                um c2 = c();
                xn xnVar2 = this.g;
                if (xnVar2 != null) {
                    umVar = xnVar2.g();
                } else {
                    umVar = null;
                }
                int i3 = c2.e;
                if (umVar != null) {
                    i3 = Math.min(i3, umVar.e);
                }
                return um.b(c2.b, 0, c2.d, i3);
            }
        } else if ((this.c & 4) == 0) {
            return um.b(0, c().c, 0, 0);
        }
        return um.a;
    }

    @Override // defpackage.xl
    public final um c() {
        if (this.d == null) {
            WindowInsets windowInsets = this.a;
            this.d = um.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // defpackage.xl
    public xn d(int i, int i2, int i3, int i4) {
        xe xeVar = new xe(xn.m(this.a));
        xeVar.c(xn.h(c(), i, i2, i3, i4));
        xeVar.b(xn.h(l(), i, i2, i3, i4));
        return xeVar.a();
    }

    @Override // defpackage.xl
    public void e(View view) {
        um w = w(view);
        if (w == null) {
            w = um.a;
        }
        g(w);
    }

    @Override // defpackage.xl
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        xg xgVar = (xg) obj;
        if (!Objects.equals(this.b, xgVar.b) || !k(this.c, xgVar.c)) {
            return false;
        }
        return true;
    }

    public void g(um umVar) {
        this.b = umVar;
    }

    @Override // defpackage.xl
    public void h(xn xnVar) {
        this.g = xnVar;
    }

    @Override // defpackage.xl
    public void i(int i) {
        this.c = i;
    }

    @Override // defpackage.xl
    public boolean j() {
        return this.a.isRound();
    }

    @Override // defpackage.xl
    public void f(um[] umVarArr) {
    }
}
