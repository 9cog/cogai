package defpackage;
/* compiled from: PG */
/* renamed from: hdm  reason: default package */
/* loaded from: classes.dex */
final class hdm implements maa {
    final /* synthetic */ hdo a;

    public hdm(hdo hdoVar) {
        this.a = hdoVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) hdo.b.l().i(th)).j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsImpl$1", "onFailure", 429, "VisualTaskMetricsImpl.java")).s("Logging to Simple Storage failed.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Boolean bool = (Boolean) obj;
        ((lpe) hdo.b.l().j("com/google/android/apps/miphone/aiai/visualcortex/pipeline/impl/VisualTaskMetricsImpl$1", "onSuccess", 419, "VisualTaskMetricsImpl.java")).v("Logging to Simple Storage succeeded. Data written: %b.", bool);
        if (bool.booleanValue()) {
            nzn.N(heq.CONTENT_CAPTURE);
        }
    }
}
