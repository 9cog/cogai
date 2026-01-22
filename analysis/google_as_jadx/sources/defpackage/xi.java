package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: xi  reason: default package */
/* loaded from: classes.dex */
class xi extends xh {
    public xi(xn xnVar, WindowInsets windowInsets) {
        super(xnVar, windowInsets);
    }

    @Override // defpackage.xg, defpackage.xl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi)) {
            return false;
        }
        xi xiVar = (xi) obj;
        if (Objects.equals(this.a, xiVar.a) && Objects.equals(this.b, xiVar.b) && k(this.c, xiVar.c)) {
            return true;
        }
        return false;
    }

    @Override // defpackage.xl
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.xl
    public vx p() {
        DisplayCutout displayCutout = this.a.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new vx(displayCutout);
    }

    @Override // defpackage.xl
    public xn q() {
        return xn.m(this.a.consumeDisplayCutout());
    }
}
