package defpackage;
/* compiled from: PG */
/* renamed from: nvu  reason: default package */
/* loaded from: classes.dex */
final class nvu implements Runnable {
    final /* synthetic */ nvp a;
    final /* synthetic */ nvw b;
    final /* synthetic */ nvv c;

    public nvu(nvv nvvVar, nvp nvpVar, nvw nvwVar) {
        this.a = nvpVar;
        this.b = nvwVar;
        this.c = nvvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.a) {
            nvp nvpVar = this.a;
            if (!nvpVar.b) {
                nvpVar.a();
                nvv nvvVar = this.c;
                nvvVar.b.f.execute(new nvt(this, this.b, 2));
            }
        }
    }
}
