package com.google.android.apps.miphone.aiai;

import android.app.Application;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiaiApplication extends bkn implements aos {
    private static final lph f = fkx.a;
    public bjw a;
    public bke b;
    public aql c;
    public nco d;
    public ftc e;

    @Override // defpackage.aos
    public final aot a() {
        jju jjuVar = new jju(null, null);
        jjuVar.a = 1000;
        aql aqlVar = this.c;
        ogo.e(aqlVar, "workerFactory");
        jjuVar.b = aqlVar;
        return new aot(jjuVar);
    }

    @Override // defpackage.bkn, android.app.Application
    public final void onCreate() {
        super.onCreate();
        Object obj = this.e.a;
        if (lqt.a.compareAndSet(false, true)) {
            if (obj == null) {
                obj = lrd.c;
            }
            if (a.r(lqz.d, obj)) {
                lqz.c();
                lra.a.b.set(lrg.a);
                dph.c();
                String processName = getProcessName();
                String processName2 = Application.getProcessName();
                if (!processName2.equals("com.google.android.as") && !processName2.equals("com.google.android.as:nonpersistent") && !processName2.equals("com.google.android.as:captions")) {
                    ((lpe) ((lpe) f.f()).j("com/google/android/apps/miphone/aiai/AiaiApplication", "onCreate", 71, "AiaiApplication.java")).v("AiAi onCreate: process=%s => skipping AiAi init", processName);
                    return;
                }
                lph lphVar = f;
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/AiaiApplication", "onCreate", 74, "AiaiApplication.java")).H("AiAi onCreate: process=%s, isDebug=%b", processName, false);
                Thread.setDefaultUncaughtExceptionHandler(this.b);
                if (dph.c()) {
                    ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/AiaiApplication", "onCreate", 83, "AiaiApplication.java")).v("AiAi onCreate: process=%s => skipping AiAi init (init not required)", processName);
                    return;
                }
                bjw bjwVar = this.a;
                if (dph.d()) {
                    bjwVar.a(bjwVar.a, bnr.MAIN, bns.MAIN_THREAD);
                    bjwVar.a(bjwVar.d, bnr.MAIN, bns.BACKGROUND_THREAD);
                } else {
                    bjwVar.a(bjwVar.b, bnr.NON_PERSISTENT, bns.MAIN_THREAD);
                    bjwVar.a(bjwVar.e, bnr.NON_PERSISTENT, bns.BACKGROUND_THREAD);
                }
                bjwVar.a(bjwVar.c, bnr.ALL_PROCESSES, bns.MAIN_THREAD);
                bjwVar.a(bjwVar.f, bnr.ALL_PROCESSES, bns.BACKGROUND_THREAD);
                int i = eor.a;
                ilj.a("AiAi");
                return;
            }
            throw new IllegalStateException("Logger backends can only be configured once.");
        }
        throw new IllegalStateException("Logger backend configuration may only occur once.");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        ((lpe) ((lpe) f.f()).j("com/google/android/apps/miphone/aiai/AiaiApplication", "onTrimMemory", 97, "AiaiApplication.java")).t("onTrimMemory() with level %d", i);
        ((fqf) this.d.a()).e(i);
    }
}
