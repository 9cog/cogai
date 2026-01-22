package defpackage;
/* compiled from: PG */
/* renamed from: igz  reason: default package */
/* loaded from: classes.dex */
final class igz implements maa {
    final /* synthetic */ iha a;

    public igz(iha ihaVar) {
        this.a = ihaVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        hvs hvsVar = this.a.a.c;
        if (hvsVar == null) {
            hvsVar = hvs.a;
        }
        iey.g(th, "%s: Unable to increment LoggingStateStore network usage for %s", "NetworkUsageMonitor", hvsVar.c);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
        hvs hvsVar = this.a.a.c;
        if (hvsVar == null) {
            hvsVar = hvs.a;
        }
        String str = hvsVar.c;
        int i = iey.a;
    }
}
