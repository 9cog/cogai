package defpackage;

import com.google.android.apps.miphone.aiai.common.cpu.CpuUtils;
/* compiled from: PG */
/* renamed from: dvn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dvn implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ dvn(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            lph lphVar = dwy.a;
            try {
                this.a.run();
                return;
            } catch (Throwable th) {
                ((lpe) ((lpe) ((lpe) dwy.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/common/AiAiExecutors", "runIn", 659, "AiAiExecutors.java")).v("AiAiExecutor: found uncaught exception in %s executor", this.b);
                return;
            }
        }
        dvo dvoVar = (dvo) this.a;
        if (dvoVar.c <= 5) {
            if (!CpuUtils.b) {
                ((lpe) ((lpe) ((lpe) CpuUtils.a.g()).k(lpd.MEDIUM)).j("com/google/android/apps/miphone/aiai/common/cpu/CpuUtils", "setAffinityToSmallCores", 82, "CpuUtils.java")).s("Failed to load cpu native lib.");
            } else {
                int affinityToSpecifiedCores = CpuUtils.setAffinityToSpecifiedCores(0, CpuUtils.c);
                if (affinityToSpecifiedCores == 0) {
                    ((lpe) dvo.a.l().j("com/google/android/apps/miphone/aiai/common/AiAiExecutors$CoreAffinityThreadFactory", "newThread", 1041, "AiAiExecutors.java")).v("Thread %s set to cpu affinity small cores successfully.", dvoVar.b);
                } else if (affinityToSpecifiedCores == -1) {
                    ((lpe) ((lpe) ((lpe) CpuUtils.a.g()).k(lpd.MEDIUM)).j("com/google/android/apps/miphone/aiai/common/cpu/CpuUtils", "setAffinityToSmallCores", 90, "CpuUtils.java")).s("Unknown config given to cpu native lib.");
                } else {
                    ((lpe) ((lpe) ((lpe) CpuUtils.a.g()).k(lpd.MEDIUM)).j("com/google/android/apps/miphone/aiai/common/cpu/CpuUtils", "setAffinityToSmallCores", 94, "CpuUtils.java")).t("Set cpu affinity failed with errno %d.", affinityToSpecifiedCores);
                }
            }
            ((lpe) ((lpe) dvo.a.g()).j("com/google/android/apps/miphone/aiai/common/AiAiExecutors$CoreAffinityThreadFactory", "newThread", 1044, "AiAiExecutors.java")).v("Error setting cpu affinity for thread %s.", dvoVar.b);
        }
        this.b.run();
    }
}
