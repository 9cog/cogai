package defpackage;
/* compiled from: PG */
/* renamed from: nql  reason: default package */
/* loaded from: classes.dex */
final class nql implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ nqm b;

    public nql(nqm nqmVar, boolean z) {
        this.a = z;
        this.b = nqmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            nqp nqpVar = this.b.b;
            nqpVar.o = true;
            if (nqpVar.l > 0) {
                kzz kzzVar = nqpVar.n;
                kzzVar.c();
                kzzVar.d();
            }
        }
        this.b.b.q = false;
    }
}
