package defpackage;
/* compiled from: PG */
/* renamed from: ki  reason: default package */
/* loaded from: classes.dex */
public final class ki extends kr {
    final /* synthetic */ jjw a;

    public ki(jjw jjwVar) {
        this.a = jjwVar;
    }

    @Override // defpackage.kr
    public final void F() {
        jjw jjwVar = this.a;
        jjwVar.b = ((kp) jjwVar.a).b();
        ip ipVar = (ip) jjwVar.c;
        ipVar.a.o();
        ipVar.b();
    }

    @Override // defpackage.kr
    public final void G(int i, int i2) {
        jjw jjwVar = this.a;
        jjwVar.b += i2;
        ip ipVar = (ip) jjwVar.c;
        ipVar.a.q(i + ipVar.e(jjwVar), i2);
        jjw jjwVar2 = this.a;
        if (jjwVar2.b > 0 && ((kp) jjwVar2.a).c == 2) {
            ((ip) jjwVar2.c).b();
        }
    }

    @Override // defpackage.kr
    public final void H(int i, int i2) {
        jjw jjwVar = this.a;
        jjwVar.b -= i2;
        ip ipVar = (ip) jjwVar.c;
        ipVar.a.r(i + ipVar.e(jjwVar), i2);
        jjw jjwVar2 = this.a;
        if (jjwVar2.b <= 0 && ((kp) jjwVar2.a).c == 2) {
            ((ip) jjwVar2.c).b();
        }
    }

    @Override // defpackage.kr
    public final void I() {
        ((ip) this.a.c).b();
    }

    @Override // defpackage.kr
    public final void J(int i) {
        jjw jjwVar = this.a;
        ((ip) jjwVar.c).g(jjwVar, i, null);
    }

    @Override // defpackage.kr
    public final void K(int i, Object obj) {
        jjw jjwVar = this.a;
        ((ip) jjwVar.c).g(jjwVar, i, obj);
    }
}
