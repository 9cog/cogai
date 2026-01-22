package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cog  reason: default package */
/* loaded from: classes.dex */
final class cog implements cnt {
    private final lgq a;

    public cog(lgq lgqVar) {
        this.a = lgqVar;
    }

    private final void D(Consumer consumer) {
        int i = 0;
        while (true) {
            lgq lgqVar = this.a;
            if (i < ((lmc) lgqVar).c) {
                consumer.accept((cnt) lgqVar.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override // defpackage.cnt
    public final void A() {
        D(new cob(4));
    }

    @Override // defpackage.cnt
    public final void B(final int i, final boolean z) {
        D(new Consumer() { // from class: coe
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((cnt) obj).B(i, z);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.cnt
    public final void C(String str) {
        D(new coc(str, 5));
    }

    @Override // defpackage.cnt
    public final void a() {
        D(new cob(7));
    }

    @Override // defpackage.cnt
    public final void b(int i) {
        D(new cod(i, 2));
    }

    @Override // defpackage.cnt
    public final void c(int i) {
        D(new cod(i, 0));
    }

    @Override // defpackage.cnt
    public final void d() {
        D(new cob(11));
    }

    @Override // defpackage.cnt
    public final void e() {
        D(new cob(10));
    }

    @Override // defpackage.cnt
    public final void f() {
        D(new cob(13));
    }

    @Override // defpackage.cnt
    public final void g() {
        D(new cob(16));
    }

    @Override // defpackage.cnt
    public final void h(int i) {
        D(new cod(i, 1));
    }

    @Override // defpackage.cnt
    public final void i() {
        D(new cob(15));
    }

    @Override // defpackage.cnt
    public final void j(cnr cnrVar) {
        D(new coc(cnrVar, 4));
    }

    @Override // defpackage.cnt
    public final void k(cnr cnrVar) {
        D(new coc(cnrVar, 0));
    }

    @Override // defpackage.cnt
    public final void l() {
        D(new cob(12));
    }

    @Override // defpackage.cnt
    public final void m() {
        D(new cob(0));
    }

    @Override // defpackage.cnt
    public final void n() {
        D(new cob(2));
    }

    @Override // defpackage.cnt
    public final void o() {
        D(new cob(14));
    }

    @Override // defpackage.cnt
    public final void p() {
        D(new cob(17));
    }

    @Override // defpackage.cnt
    public final void q() {
        D(new cob(1));
    }

    @Override // defpackage.cnt
    public final void r(String str) {
        D(new coc(str, 1));
    }

    @Override // defpackage.cnt
    public final void s() {
        D(new cob(5));
    }

    @Override // defpackage.cnt
    public final void t() {
        D(new cob(6));
    }

    @Override // defpackage.cnt
    public final void u(cns cnsVar) {
        D(new coc(cnsVar, 2));
    }

    @Override // defpackage.cnt
    public final void v() {
        D(new cob(9));
    }

    @Override // defpackage.cnt
    public final void w(final String str, final int i) {
        D(new Consumer() { // from class: cof
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((cnt) obj).w(str, i);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.cnt
    public final void x(String str) {
        D(new coc(str, 3));
    }

    @Override // defpackage.cnt
    public final void y() {
        D(new cob(3));
    }

    @Override // defpackage.cnt
    public final void z() {
        D(new cob(8));
    }
}
