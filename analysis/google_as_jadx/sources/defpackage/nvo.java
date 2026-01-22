package defpackage;
/* compiled from: PG */
/* renamed from: nvo  reason: default package */
/* loaded from: classes.dex */
final class nvo extends ngc {
    long b;
    final /* synthetic */ nvy c;
    private final nvw d;

    public nvo(nvy nvyVar, nvw nvwVar) {
        this.c = nvyVar;
        this.d = nvwVar;
    }

    @Override // defpackage.nxl
    public final void W(long j) {
        Runnable runnable;
        if (this.c.q.f == null) {
            synchronized (this.c.l) {
                if (this.c.q.f == null) {
                    nvw nvwVar = this.d;
                    if (!nvwVar.b) {
                        long j2 = this.b + j;
                        this.b = j2;
                        nvy nvyVar = this.c;
                        long j3 = nvyVar.u;
                        if (j2 <= j3) {
                            return;
                        }
                        if (j2 > nvyVar.m) {
                            nvwVar.c = true;
                        } else {
                            long a = nvyVar.F.a(j2 - j3);
                            nvy nvyVar2 = this.c;
                            nvyVar2.u = this.b;
                            if (a > nvyVar2.n) {
                                this.d.c = true;
                            }
                        }
                        nvw nvwVar2 = this.d;
                        if (nvwVar2.c) {
                            runnable = this.c.q(nvwVar2);
                        } else {
                            runnable = null;
                        }
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
            }
        }
    }
}
