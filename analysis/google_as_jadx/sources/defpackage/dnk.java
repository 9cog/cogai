package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dnk  reason: default package */
/* loaded from: classes.dex */
final class dnk implements clw {
    public final dnl a;
    final /* synthetic */ dnn b;

    public dnk(dnn dnnVar, dnl dnlVar) {
        this.b = dnnVar;
        this.a = dnlVar;
    }

    @Override // defpackage.clo
    public final void aY(lgy lgyVar) {
        dor.a(new dms(this, lgyVar, 10));
    }

    public final void e(Locale locale, boolean z) {
        dnl dnlVar = this.a;
        dnlVar.e = locale;
        dnlVar.f = z;
        if (!z) {
            this.b.o.j(locale);
            dnn.ab(this.a.a, locale);
        }
        this.b.W(this.a);
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        dor.a(new dms(this, locale, 11));
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
        dor.a(new dmy(this, optional, dziVar, 2));
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }

    @Override // defpackage.clw
    public final void d(Locale locale) {
    }
}
