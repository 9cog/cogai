package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: kj  reason: default package */
/* loaded from: classes.dex */
final class kj extends kl {
    public kj(kw kwVar) {
        super(kwVar);
    }

    @Override // defpackage.kl
    public final int a(View view) {
        return kw.bf(view) + ((kx) view.getLayoutParams()).rightMargin;
    }

    @Override // defpackage.kl
    public final int b(View view) {
        kx kxVar = (kx) view.getLayoutParams();
        return kw.be(view) + kxVar.leftMargin + kxVar.rightMargin;
    }

    @Override // defpackage.kl
    public final int c(View view) {
        kx kxVar = (kx) view.getLayoutParams();
        return kw.bd(view) + kxVar.topMargin + kxVar.bottomMargin;
    }

    @Override // defpackage.kl
    public final int d(View view) {
        return kw.bc(view) - ((kx) view.getLayoutParams()).leftMargin;
    }

    @Override // defpackage.kl
    public final int e() {
        return this.a.C;
    }

    @Override // defpackage.kl
    public final int f() {
        kw kwVar = this.a;
        return kwVar.C - kwVar.at();
    }

    @Override // defpackage.kl
    public final int g() {
        return this.a.at();
    }

    @Override // defpackage.kl
    public final int h() {
        return this.a.A;
    }

    @Override // defpackage.kl
    public final int i() {
        return this.a.B;
    }

    @Override // defpackage.kl
    public final int j() {
        return this.a.as();
    }

    @Override // defpackage.kl
    public final int k() {
        kw kwVar = this.a;
        return (kwVar.C - kwVar.as()) - this.a.at();
    }

    @Override // defpackage.kl
    public final int l(View view) {
        this.a.bi(view, this.c);
        return this.c.right;
    }

    @Override // defpackage.kl
    public final int m(View view) {
        this.a.bi(view, this.c);
        return this.c.left;
    }

    @Override // defpackage.kl
    public final void n(int i) {
        this.a.aG(i);
    }
}
