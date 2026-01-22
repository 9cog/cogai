package defpackage;
/* compiled from: PG */
/* renamed from: nuo  reason: default package */
/* loaded from: classes.dex */
final class nuo implements nih {
    final /* synthetic */ nif a;
    final /* synthetic */ nut b;

    public nuo(nut nutVar, nif nifVar) {
        this.a = nifVar;
        this.b = nutVar;
    }

    @Override // defpackage.nih
    public final void a(ngj ngjVar) {
        nig nuqVar;
        ngi ngiVar = ngjVar.a;
        if (ngiVar != ngi.SHUTDOWN) {
            nut nutVar = this.b;
            if (ngiVar == ngi.TRANSIENT_FAILURE || ngiVar == ngi.IDLE) {
                nutVar.f.e();
            }
            if (nutVar.g == ngi.TRANSIENT_FAILURE) {
                if (ngiVar != ngi.CONNECTING) {
                    if (ngiVar == ngi.IDLE) {
                        nutVar.d();
                        return;
                    }
                } else {
                    return;
                }
            }
            nif nifVar = this.a;
            int ordinal = ngiVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            nuqVar = new nus(nutVar, nifVar);
                        } else {
                            throw new IllegalArgumentException("Unsupported state:".concat(ngiVar.toString()));
                        }
                    } else {
                        nuqVar = new nuq(nic.b(ngjVar.b));
                    }
                } else {
                    nuqVar = new nuq(nic.c(nifVar));
                }
            } else {
                nuqVar = new nuq(nic.a);
            }
            nutVar.f(ngiVar, nuqVar);
        }
    }
}
