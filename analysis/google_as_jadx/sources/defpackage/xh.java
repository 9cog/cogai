package defpackage;

import android.view.WindowInsets;
/* compiled from: PG */
/* renamed from: xh  reason: default package */
/* loaded from: classes.dex */
class xh extends xg {
    private um d;

    public xh(xn xnVar, WindowInsets windowInsets) {
        super(xnVar, windowInsets);
        this.d = null;
    }

    @Override // defpackage.xl
    public final um l() {
        if (this.d == null) {
            WindowInsets windowInsets = this.a;
            this.d = um.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.d;
    }

    @Override // defpackage.xl
    public xn m() {
        return xn.m(this.a.consumeStableInsets());
    }

    @Override // defpackage.xl
    public xn n() {
        return xn.m(this.a.consumeSystemWindowInsets());
    }

    @Override // defpackage.xl
    public boolean o() {
        return this.a.isConsumed();
    }
}
