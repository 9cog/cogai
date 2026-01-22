package defpackage;

import com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService;
/* compiled from: PG */
/* renamed from: brt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brt implements Runnable {
    public final /* synthetic */ AiAiContentCaptureService a;
    private final /* synthetic */ int b;

    public /* synthetic */ brt(AiAiContentCaptureService aiAiContentCaptureService, int i) {
        this.b = i;
        this.a = aiAiContentCaptureService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((lpe) ((lpe) AiAiContentCaptureService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onConnected", 104, "AiAiContentCaptureService.java")).s("Connected AiAiContentCaptureService session.");
            AiAiContentCaptureService aiAiContentCaptureService = this.a;
            ((boy) aiAiContentCaptureService.b.a()).i(aiAiContentCaptureService.g);
            return;
        }
        ((lpe) ((lpe) AiAiContentCaptureService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiContentCaptureService", "onDisconnected", 237, "AiAiContentCaptureService.java")).s("Disconnected AiAiContentCaptureService session.");
        ((boy) this.a.b.a()).f();
    }
}
