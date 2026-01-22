package defpackage;

import android.view.WindowInsets;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: xj  reason: default package */
/* loaded from: classes.dex */
public class xj extends xi {
    private um d;
    private um g;
    private um h;

    public xj(xn xnVar, WindowInsets windowInsets) {
        super(xnVar, windowInsets);
        this.d = null;
        this.g = null;
        this.h = null;
    }

    @Override // defpackage.xg, defpackage.xl
    public xn d(int i, int i2, int i3, int i4) {
        return xn.m(this.a.inset(i, i2, i3, i4));
    }

    @Override // defpackage.xl
    public um r() {
        if (this.g == null) {
            this.g = um.c(this.a.getMandatorySystemGestureInsets());
        }
        return this.g;
    }

    @Override // defpackage.xl
    public um s() {
        if (this.d == null) {
            this.d = um.c(this.a.getSystemGestureInsets());
        }
        return this.d;
    }

    @Override // defpackage.xl
    public um t() {
        if (this.h == null) {
            this.h = um.c(this.a.getTappableElementInsets());
        }
        return this.h;
    }
}
