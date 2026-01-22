package defpackage;

import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ctw  reason: default package */
/* loaded from: classes.dex */
final class ctw implements maa {
    final /* synthetic */ cre a;
    final /* synthetic */ boolean b;
    final /* synthetic */ boolean c;
    final /* synthetic */ Set d;
    final /* synthetic */ ctx e;

    public ctw(ctx ctxVar, cre creVar, boolean z, boolean z2, Set set) {
        this.a = creVar;
        this.b = z;
        this.c = z2;
        this.d = set;
        this.e = ctxVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.e.d(3, this.b, this.a, this.c);
        ctx ctxVar = this.e;
        ctxVar.c(th, ctxVar.b.b());
        if ((!(th instanceof RuntimeException) || th.getMessage() == null || !th.getMessage().equals("Task was cancelled.")) && (!(th instanceof cri) || !crg.CANCELLED_TASK.equals(((cri) th).a))) {
            ((lpe) ((lpe) ((lpe) ctx.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl$2", "onFailure", (char) 259, "CaptionsDownloadTriggerImpl.java")).s("maybeDownloadModelAndUpdateComponents(): onFailure() model download was not successful.");
        } else {
            ((lpe) ((lpe) ctx.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/trigger/impl/CaptionsDownloadTriggerImpl$2", "onFailure", 255, "CaptionsDownloadTriggerImpl.java")).s("maybeDownloadModelAndUpdateComponents(): onFailure() model download was cancelled.");
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        crh crhVar;
        Void r5 = (Void) obj;
        oto otoVar = new oto(null, null);
        otoVar.n(Optional.of(Long.valueOf(this.e.b.b())));
        if (this.e.f.aj()) {
            crhVar = crh.SUPERPACKS_AND_AIAI_RECOGNITION_SERVICE;
        } else {
            crhVar = crh.SUPERPACKS;
        }
        ctx ctxVar = this.e;
        otoVar.p(Optional.of(crhVar));
        otoVar.m(Optional.of(this.a));
        ctxVar.c.j(otoVar.l());
        if (this.e.f.I()) {
            this.e.d(2, this.b, this.a, this.c);
        }
        ctx ctxVar2 = this.e;
        Set set = this.d;
        if (!ctxVar2.f.T()) {
            return;
        }
        ctxVar2.g.ifPresent(new cts(set, 0));
    }
}
