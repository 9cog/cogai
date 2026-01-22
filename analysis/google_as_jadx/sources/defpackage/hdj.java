package defpackage;
/* compiled from: PG */
/* renamed from: hdj  reason: default package */
/* loaded from: classes.dex */
final class hdj implements maa {
    final /* synthetic */ nzn a;

    public hdj(nzn nznVar) {
        this.a = nznVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) hdk.a.l().i(th)).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsFactoryModule$1", "onFailure", 62, "VisualTaskMetricsFactoryModule.java")).s("Registering or unregistering population failed.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() > 0) {
            ((lpe) hdk.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsFactoryModule$1", "onSuccess", 49, "VisualTaskMetricsFactoryModule.java")).s("Registering ContentCapture SimplStorage population during init");
            nzn.N(heq.CONTENT_CAPTURE);
            return;
        }
        ((lpe) hdk.a.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsFactoryModule$1", "onSuccess", 54, "VisualTaskMetricsFactoryModule.java")).s("Unregistering ContentCapture SimplStorage population during init");
        nzn.M(heq.CONTENT_CAPTURE);
    }
}
