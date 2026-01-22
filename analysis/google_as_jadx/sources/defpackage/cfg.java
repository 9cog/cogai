package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: cfg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cfg implements Runnable {
    public final /* synthetic */ cfh a;
    public final /* synthetic */ pac b;
    private final /* synthetic */ int c;

    public /* synthetic */ cfg(cfh cfhVar, pac pacVar, int i) {
        this.c = i;
        this.a = cfhVar;
        this.b = pacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            cfh cfhVar = this.a;
            if (cfhVar.d != null) {
                ((lpe) ((lpe) cfh.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl", "startPolling", 49, "AudioModeMonitorImpl.java")).s("AudioModeMonitorImpl::startPolling(): Polling already active");
                return;
            }
            pac pacVar = this.b;
            cfhVar.e = cfhVar.b.getMode();
            ((lpe) ((lpe) cfh.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl", "startPolling", 54, "AudioModeMonitorImpl.java")).t("AudioModeMonitorImpl: Start polling (current mode: %d)", cfhVar.e);
            cfhVar.f = 0;
            cfhVar.d = knj.x(new cfg(cfhVar, pacVar, 0), 500L, 500L, TimeUnit.MILLISECONDS, cfhVar.c);
            return;
        }
        cfh cfhVar2 = this.a;
        int mode = cfhVar2.b.getMode();
        if (mode != cfhVar2.e) {
            pac pacVar2 = this.b;
            ((lpe) ((lpe) cfh.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl", "startPolling", 63, "AudioModeMonitorImpl.java")).t("AudioModeMonitorImpl: Found new audio mode: %d", mode);
            if (mode == 3) {
                Object obj = pacVar2.a;
                cfv cfvVar = (cfv) obj;
                cfvVar.g.a();
                cfvVar.j.execute(new cfl(obj, 0));
                mode = 3;
            }
            cfhVar2.e = mode;
        }
        int i = cfhVar2.f + 1;
        cfhVar2.f = i;
        if (i >= 10) {
            ((lpe) ((lpe) cfh.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl", "startPolling", 72, "AudioModeMonitorImpl.java")).s("AudioModeMonitorImpl: Reached max checks, cancelling");
            cfhVar2.a();
        }
    }
}
