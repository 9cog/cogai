package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: kk  reason: default package */
/* loaded from: classes.dex */
final class kk extends kl {
    public kk(kw kwVar) {
        super(kwVar);
    }

    @Override // defpackage.kl
    public final int a(View view) {
        return kw.bb(view) + ((kx) view.getLayoutParams()).bottomMargin;
    }

    @Override // defpackage.kl
    public final int b(View view) {
        kx kxVar = (kx) view.getLayoutParams();
        return kw.bd(view) + kxVar.topMargin + kxVar.bottomMargin;
    }

    @Override // defpackage.kl
    public final int c(View view) {
        kx kxVar = (kx) view.getLayoutParams();
        return kw.be(view) + kxVar.leftMargin + kxVar.rightMargin;
    }

    @Override // defpackage.kl
    public final int d(View view) {
        return kw.bg(view) - ((kx) view.getLayoutParams()).topMargin;
    }

    @Override // defpackage.kl
    public final int e() {
        return this.a.D;
    }

    @Override // defpackage.kl
    public final int f() {
        kw kwVar = this.a;
        return kwVar.D - kwVar.ar();
    }

    @Override // defpackage.kl
    public final int g() {
        return this.a.ar();
    }

    @Override // defpackage.kl
    public final int h() {
        return this.a.B;
    }

    @Override // defpackage.kl
    public final int i() {
        return this.a.A;
    }

    @Override // defpackage.kl
    public final int j() {
        return this.a.au();
    }

    @Override // defpackage.kl
    public final int k() {
        kw kwVar = this.a;
        return (kwVar.D - kwVar.au()) - this.a.ar();
    }

    @Override // defpackage.kl
    public final int l(View view) {
        this.a.bi(view, this.c);
        return this.c.bottom;
    }

    @Override // defpackage.kl
    public final int m(View view) {
        this.a.bi(view, this.c);
        return this.c.top;
    }

    @Override // defpackage.kl
    public final void n(int i) {
        this.a.aH(i);
    }
}
