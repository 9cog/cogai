package defpackage;

import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
/* compiled from: PG */
/* renamed from: bro  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bro implements Runnable {
    public final /* synthetic */ AiAiAugmentedAutofillService a;
    private final /* synthetic */ int b;

    public /* synthetic */ bro(AiAiAugmentedAutofillService aiAiAugmentedAutofillService, int i) {
        this.b = i;
        this.a = aiAiAugmentedAutofillService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((bow) this.a.b.a()).a();
                    ((lpe) ((lpe) AiAiAugmentedAutofillService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService", "onDisconnected", 147, "AiAiAugmentedAutofillService.java")).s("Disconnected AiAiAugmentedAutofillService.");
                    return;
                }
                AiAiAugmentedAutofillService aiAiAugmentedAutofillService = this.a;
                eqg eqgVar = aiAiAugmentedAutofillService.d;
                eqgVar.c(eqgVar.a("AiAiAugmentedAutofillService", "onConnected.runInAutofillExecutor"), new bro(aiAiAugmentedAutofillService, 0));
                return;
            }
            AiAiAugmentedAutofillService aiAiAugmentedAutofillService2 = this.a;
            eqg eqgVar2 = aiAiAugmentedAutofillService2.d;
            eqgVar2.c(eqgVar2.a("AiAiAugmentedAutofillService", "onDisconnected.runInAutofillExecutor"), new bro(aiAiAugmentedAutofillService2, 3));
            return;
        }
        AiAiAugmentedAutofillService aiAiAugmentedAutofillService3 = this.a;
        ((bow) aiAiAugmentedAutofillService3.b.a()).d(aiAiAugmentedAutofillService3.e);
        ((lpe) ((lpe) AiAiAugmentedAutofillService.a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService", "onConnected", 133, "AiAiAugmentedAutofillService.java")).s("Connected AiAiAugmentedAutofillService.");
    }
}
