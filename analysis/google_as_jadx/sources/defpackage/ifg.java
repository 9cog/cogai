package defpackage;
/* compiled from: PG */
/* renamed from: ifg  reason: default package */
/* loaded from: classes.dex */
final class ifg implements maa {
    final /* synthetic */ long a;
    final /* synthetic */ ifh b;
    final /* synthetic */ int c;
    final /* synthetic */ mns d;

    public ifg(ifh ifhVar, int i, mns mnsVar, long j) {
        this.c = i;
        this.d = mnsVar;
        this.a = j;
        this.b = ifhVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        iey.g(th, "%s: failure when sampling log!", "MddEventLogger");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        kzi kziVar = (kzi) obj;
        if (kziVar.e()) {
            this.b.r(this.c, this.d, this.a, (lxh) kziVar.b());
        }
    }
}
