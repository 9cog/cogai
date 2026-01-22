package defpackage;

import android.view.WindowInsets;
/* compiled from: PG */
/* renamed from: xd  reason: default package */
/* loaded from: classes.dex */
class xd extends xf {
    final WindowInsets.Builder a;

    public xd() {
        this.a = new WindowInsets.Builder();
    }

    @Override // defpackage.xf
    public xn a() {
        xn m = xn.m(this.a.build());
        m.b.f(null);
        return m;
    }

    @Override // defpackage.xf
    public void b(um umVar) {
        this.a.setStableInsets(umVar.a());
    }

    @Override // defpackage.xf
    public void c(um umVar) {
        this.a.setSystemWindowInsets(umVar.a());
    }

    public xd(xn xnVar) {
        super(xnVar);
        WindowInsets.Builder builder;
        WindowInsets e = xnVar.e();
        if (e != null) {
            builder = new WindowInsets.Builder(e);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.a = builder;
    }
}
