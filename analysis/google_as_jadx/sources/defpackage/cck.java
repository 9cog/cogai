package defpackage;

import android.content.Context;
import android.view.accessibility.CaptioningManager;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
/* compiled from: PG */
/* renamed from: cck  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cck implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cck(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                ((ccl) this.a).a.d();
                return;
            }
            ((lpe) ((lpe) CaptionsForegroundService.a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "onDestroy", 276, "CaptionsForegroundService.java")).s("onDestroy(): Cleaning up resources in CaptionsForegroundService");
            ?? r6 = this.a;
            CaptionsForegroundService captionsForegroundService = (CaptionsForegroundService) r6;
            if (captionsForegroundService.k.ah()) {
                captionsForegroundService.m.x(r6);
            }
            captionsForegroundService.h.n(captionsForegroundService.y);
            captionsForegroundService.d.g();
            if (captionsForegroundService.t != null) {
                ((lpe) ((lpe) CaptionsForegroundService.a.e()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "pauseCaptions", 323, "CaptionsForegroundService.java")).s("pauseCaptions(): Stop listening for user action events");
                adg.a((Context) r6).e(captionsForegroundService.t);
            }
            captionsForegroundService.q.c();
            CaptioningManager captioningManager = captionsForegroundService.r;
            if (captionsForegroundService.s != null && captioningManager != null) {
                ((lpe) ((lpe) CaptionsForegroundService.a.e()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "pauseCaptions", 332, "CaptionsForegroundService.java")).s("onDestroy(): Removing captioning change listener");
                captioningManager.removeCaptioningChangeListener(captionsForegroundService.s);
            }
            captionsForegroundService.e.f();
            captionsForegroundService.c.a();
            captionsForegroundService.f.a();
            return;
        }
        CaptionsForegroundService captionsForegroundService2 = (CaptionsForegroundService) this.a;
        cxl cxlVar = ((cxv) captionsForegroundService2.p).i;
        if (cxlVar != null) {
            cxk cxkVar = new cxk(cxlVar);
            cxkVar.f = true;
            cxl cxlVar2 = new cxl(cxkVar);
            Integer a = captionsForegroundService2.q.a(cxlVar2);
            if (a == null) {
                ((lpe) ((lpe) CaptionsForegroundService.a.g()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "initializeUserInterfaceManager", 568, "CaptionsForegroundService.java")).v("CaptionsForegroundService::initializeUserInterfaceManager(): Can't initialize for source %s - overlay type is undefined.", captionsForegroundService2.u);
                ((lpe) ((lpe) CaptionsForegroundService.a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "maybeStartSessionAfterConfirmation", 593, "CaptionsForegroundService.java")).s("CaptionsForegroundService::maybeStartSessionAfterConfirmation(): Error starting overlay after confirmation dialog");
                return;
            }
            captionsForegroundService2.c.f(a.intValue(), ((cyh) captionsForegroundService2.q).c);
            captionsForegroundService2.q.b(cxlVar2);
            return;
        }
        ((lpe) ((lpe) CaptionsForegroundService.a.h()).j("com/google/android/apps/miphone/aiai/captions/CaptionsForegroundService", "maybeStartSessionAfterConfirmation", 598, "CaptionsForegroundService.java")).s("CaptionsForegroundService::maybeStartSessionAfterConfirmation(): Current session is already closed - cannot start.");
    }
}
