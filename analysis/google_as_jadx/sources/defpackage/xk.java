package defpackage;

import android.view.View;
import android.view.WindowInsets;
/* compiled from: PG */
/* renamed from: xk  reason: default package */
/* loaded from: classes.dex */
final class xk extends xj {
    static final xn d = xn.m(WindowInsets.CONSUMED);

    public xk(xn xnVar, WindowInsets windowInsets) {
        super(xnVar, windowInsets);
    }

    @Override // defpackage.xg, defpackage.xl
    public um a(int i) {
        return um.c(this.a.getInsets(xm.a(i)));
    }

    @Override // defpackage.xg, defpackage.xl
    public final void e(View view) {
    }
}
