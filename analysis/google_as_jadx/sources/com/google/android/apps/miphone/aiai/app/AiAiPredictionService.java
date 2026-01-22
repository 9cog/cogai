package com.google.android.apps.miphone.aiai.app;

import android.app.prediction.AppPredictionContext;
import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTargetEvent;
import android.os.CancellationSignal;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiPredictionService extends bst {
    public static final /* synthetic */ int c = 0;
    private static final lph d = fkx.a;
    public nco a;
    public eqg b;

    private static boolean d(Object... objArr) {
        for (int i = 0; i < objArr.length; i++) {
            if (objArr[i] == null) {
                ((lpe) ((lpe) ((lpe) ((lpe) d.g()).g(1, TimeUnit.MINUTES)).k(lpd.MEDIUM)).j("com/google/android/apps/miphone/aiai/app/AiAiPredictionService", "checkNullArgAndLogIfNull", 199, "AiAiPredictionService.java")).t("AiAiPredictionService unexpected null argument at argument %d", i);
                return true;
            }
        }
        return false;
    }

    public final void onAppTargetEvent(AppPredictionSessionId appPredictionSessionId, AppTargetEvent appTargetEvent) {
        if (d(appPredictionSessionId, appTargetEvent)) {
            return;
        }
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onAppTargetEvent");
        eqgVar.h(new bsb(this, appPredictionSessionId, appTargetEvent, 1));
    }

    @Override // defpackage.bst
    public final void onCreate() {
        super.onCreate();
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onCreate");
        eqgVar.h(new bsa(this, 1));
    }

    public final void onCreatePredictionSession(AppPredictionContext appPredictionContext, AppPredictionSessionId appPredictionSessionId) {
        if (d(appPredictionContext, appPredictionSessionId)) {
            return;
        }
        super.onCreatePredictionSession(appPredictionContext, appPredictionSessionId);
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onCreatePredictionSession");
        eqgVar.h(new bsb(this, appPredictionContext, appPredictionSessionId, 0));
    }

    public final void onDestroyPredictionSession(AppPredictionSessionId appPredictionSessionId) {
        if (d(appPredictionSessionId)) {
            return;
        }
        super.onDestroyPredictionSession(appPredictionSessionId);
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onDestroyPredictionSession");
        eqgVar.h(new bry(this, appPredictionSessionId, 1));
    }

    public final void onLaunchLocationShown(final AppPredictionSessionId appPredictionSessionId, final String str, final List list) {
        if (d(appPredictionSessionId, str, list)) {
            return;
        }
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onLaunchLocationShown");
        eqgVar.h(new Runnable() { // from class: bsf
            @Override // java.lang.Runnable
            public final void run() {
                Collection.EL.stream((Set) AiAiPredictionService.this.a.a()).forEach(new bse(appPredictionSessionId, str, list, 0));
            }
        });
    }

    public final void onRequestPredictionUpdate(AppPredictionSessionId appPredictionSessionId) {
        if (d(appPredictionSessionId)) {
            return;
        }
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onRequestPredictionUpdate");
        eqgVar.h(new bry(this, appPredictionSessionId, 0));
    }

    public final void onSortAppTargets(final AppPredictionSessionId appPredictionSessionId, final List list, final CancellationSignal cancellationSignal, final Consumer consumer) {
        if (d(appPredictionSessionId, list, consumer)) {
            return;
        }
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onSortAppTargets");
        eqgVar.h(new Runnable() { // from class: bsg
            @Override // java.lang.Runnable
            public final void run() {
                Collection.EL.stream((Set) AiAiPredictionService.this.a.a()).forEach(new bse(appPredictionSessionId, list, consumer, 1));
            }
        });
    }

    public final void onStartPredictionUpdates() {
        super.onStartPredictionUpdates();
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onStartPredictionUpdates");
        eqgVar.h(new bsa(this, 2));
    }

    public final void onStopPredictionUpdates() {
        super.onStopPredictionUpdates();
        eqg eqgVar = this.b;
        eqgVar.a("AiAiPredictionService", "onStopPredictionUpdates");
        eqgVar.h(new bsa(this, 0));
    }
}
