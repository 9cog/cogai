package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ehr  reason: default package */
/* loaded from: classes.dex */
public final class ehr implements maa {
    final /* synthetic */ ehs a;

    public ehr(ehs ehsVar) {
        this.a = ehsVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) ehs.a.f()).i(th)).j("com/google/android/apps/miphone/aiai/common/logging/activeusers/schedule/ScheduledExecutorScheduler$1", "onFailure", (char) 149, "ScheduledExecutorScheduler.java")).s("Failed to schedule uploading atoms.");
        mns createBuilder = bgp.a.createBuilder();
        mrz mrzVar = mrz.AIAI_USAGE_SCHEDULED_EXECUTOR_FAILURE;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ehs ehsVar = this.a;
        bgp bgpVar = (bgp) createBuilder.b;
        bgpVar.c = mrzVar.bu;
        bgpVar.b |= 1;
        ehsVar.e.s((bgp) createBuilder.m());
        ehs ehsVar2 = this.a;
        if (ehsVar2.g > ((egu) ehsVar2.c.f()).f) {
            return;
        }
        ehs ehsVar3 = this.a;
        ehsVar3.f = null;
        ehsVar3.g++;
        ehsVar3.b();
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
    }
}
