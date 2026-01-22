package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cvn  reason: default package */
/* loaded from: classes.dex */
final class cvn implements maa {
    final /* synthetic */ cuf a;
    final /* synthetic */ cvs b;

    public cvn(cvs cvsVar, cuf cufVar) {
        this.a = cufVar;
        this.b = cvsVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.b.g.b(new cug("Failed to check if asr is running built in punctuations", th));
    }

    /* JADX WARN: Type inference failed for: r8v21, types: [cqn, java.lang.Object] */
    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            cuf cufVar = this.a;
            cux cuxVar = (cux) cufVar;
            if (cuxVar.c.X()) {
                if (Locale.US.equals(cuxVar.j.get()) && !cuxVar.v.isPresent()) {
                    try {
                        ((cux) cufVar).v = Optional.of(((cux) cufVar).f.a());
                        mgb.Q(((cux) cufVar).v.get().a(), new cuv(), lzj.a);
                    } catch (cql e) {
                        ((lpe) ((lpe) ((lpe) cux.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "activateExternalPunctuations", (char) 693, "CaptionsEventFuserImpl.java")).s("activateExternalPunctuations(): Failed to start punctuation session");
                    }
                }
            }
            ((lpe) ((lpe) cux.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "activateExternalPunctuations", 669, "CaptionsEventFuserImpl.java")).s("activateExternalPunctuations(): conditions to start external punctuations are not met");
        }
        long a = this.b.o.a();
        ((lpe) ((lpe) cvs.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsSessionImpl$3", "onSuccess", 760, "CaptionsSessionImpl.java")).u("startAsr(): bytesWritten: %d", a);
        cvx cvxVar = this.b.r;
        if (cvxVar != null) {
            cvxVar.k = (long) (a * chw.c);
            cvxVar.c = mzz.a;
        }
    }
}
