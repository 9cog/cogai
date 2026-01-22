package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: egw  reason: default package */
/* loaded from: classes.dex */
public final class egw implements egv {
    private static final dph b = new dph();
    private static final lph a = fle.a;

    @Override // defpackage.egv
    public final /* bridge */ /* synthetic */ void b(String str) {
        lph lphVar = a;
        ((lpe) ((lpe) ((lpe) lphVar.h()).g(1, TimeUnit.HOURS)).j("com/google/android/apps/miphone/aiai/common/logging/NoOpCounters", "getCounter", 15, "NoOpCounters.java")).s("Trying to use Clearcut counters (disabled via policy).");
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/common/logging/NoOpCounters", "getCounter", 17, "NoOpCounters.java")).v("Accessing no-op counter [%s]", str);
    }

    @Override // defpackage.egv
    public final dph c() {
        lph lphVar = a;
        ((lpe) ((lpe) ((lpe) lphVar.h()).g(1, TimeUnit.HOURS)).j("com/google/android/apps/miphone/aiai/common/logging/NoOpCounters", "getIntHistogram", 23, "NoOpCounters.java")).s("Trying to use Clearcut counters (disabled via policy).");
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/common/logging/NoOpCounters", "getIntHistogram", 25, "NoOpCounters.java")).v("Accessing no-op counter [%s]", "AiaiTextClassifier.SelectionEventByEventType");
        return b;
    }

    @Override // defpackage.egv
    public final void a() {
    }
}
