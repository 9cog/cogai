package defpackage;
/* compiled from: PG */
/* renamed from: cyg  reason: default package */
/* loaded from: classes.dex */
final class cyg implements cuh {
    public volatile boolean a = true;
    final /* synthetic */ cyh b;

    public cyg(cyh cyhVar) {
        this.b = cyhVar;
    }

    @Override // defpackage.cuh
    public final void a(chu chuVar) {
        if (this.a) {
            this.b.b.c(chuVar);
            cyh cyhVar = this.b;
            if (cyhVar.e && chuVar.j() == chq.TRANSCRIPTION) {
                chp chpVar = (chp) chuVar;
                for (cdj cdjVar : cyhVar.f) {
                    if (chpVar.c) {
                        cdjVar.b();
                    } else {
                        cdjVar.a();
                    }
                }
            }
        }
    }

    @Override // defpackage.cuh
    public final void b(cug cugVar) {
        lph lphVar = cyh.a;
        int i = cugVar.a;
        if (i != 0) {
            switch (i - 1) {
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    ((lpe) ((lpe) ((lpe) cyh.a.g()).i(cugVar)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$SessionCaptionsListener", "onError", (char) 435, "SessionManagerImpl.java")).s("SessionManagerImpl::SessionCaptionsListener: Error in emotion recognition");
                    this.b.k = cugVar.a;
                    return;
                default:
                    ((lpe) ((lpe) ((lpe) cyh.a.g()).i(cugVar)).j("com/google/android/apps/miphone/aiai/captions/sessionservice/managerimpl/SessionManagerImpl$SessionCaptionsListener", "onError", (char) 441, "SessionManagerImpl.java")).s("SessionManagerImpl::SessionCaptionsListener: Error in captions pipeline, shutting down");
                    cyh cyhVar = this.b;
                    cyhVar.k = cugVar.a;
                    pac pacVar = cyhVar.l;
                    if (pacVar != null) {
                        pacVar.z();
                        return;
                    }
                    return;
            }
        }
        throw null;
    }

    @Override // defpackage.cuh
    public final /* synthetic */ void c(cui cuiVar) {
    }
}
