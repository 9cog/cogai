package defpackage;
/* compiled from: PG */
/* renamed from: dfo  reason: default package */
/* loaded from: classes.dex */
final class dfo implements cuh {
    final /* synthetic */ dfr a;

    public dfo(dfr dfrVar) {
        this.a = dfrVar;
    }

    @Override // defpackage.cuh
    public final void a(chu chuVar) {
        if (this.a.w) {
            this.a.o.b(chuVar);
        } else {
            ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener", "onCaptionUpdate", 373, "CallSessionImpl.java")).v("CallSessionImpl::onCaptionUpdate(): Waiting for stream to start before handling. Caption: %s", chuVar.j());
        }
    }

    @Override // defpackage.cuh
    public final void b(cug cugVar) {
        if (this.a.w) {
            this.a.o.a.b(cugVar);
        } else {
            ((lpe) ((lpe) ((lpe) dfr.a.g()).i(cugVar)).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener", "onError", 385, "CallSessionImpl.java")).v("CallSessionImpl::onError(): Error during stream start detection process. Closed: %s", Boolean.valueOf(this.a.B()));
        }
    }

    @Override // defpackage.cuh
    public final void c(cui cuiVar) {
        ((lpe) ((lpe) dfr.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener", "onSessionEvent", 393, "CallSessionImpl.java")).v("CallSessionImpl::onSessionEvent(): Session event of type %s is reported.", cuiVar);
        if (cuiVar == cui.a && !this.a.w) {
            ((lpe) ((lpe) dfr.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl$CallSessionCaptionsListener", "onSessionEvent", 398, "CallSessionImpl.java")).s("CallSessionImpl::onSessionEvent(): CALL_ANSWERED is detected. Starting call session.");
            this.a.w = true;
            this.a.G();
        }
    }
}
