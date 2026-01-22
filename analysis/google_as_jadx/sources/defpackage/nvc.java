package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nvc  reason: default package */
/* loaded from: classes.dex */
final class nvc implements Runnable {
    final /* synthetic */ nvd a;
    private final /* synthetic */ int b;

    public nvc(nvd nvdVar, int i) {
        this.b = i;
        this.a = nvdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            nvd nvdVar = this.a;
            if (!nvdVar.e) {
                nvdVar.f = null;
                return;
            }
            long a = nvdVar.a();
            nvd nvdVar2 = this.a;
            long j = nvdVar2.d - a;
            if (j > 0) {
                nvdVar2.f = nvdVar2.a.schedule(new nvc(nvdVar2, 0), j, TimeUnit.NANOSECONDS);
                return;
            }
            nvdVar2.e = false;
            nvdVar2.f = null;
            nvdVar2.c.run();
            return;
        }
        nvd nvdVar3 = this.a;
        nvdVar3.b.execute(new nvc(nvdVar3, 1));
    }
}
