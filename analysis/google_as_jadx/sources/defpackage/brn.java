package defpackage;

import android.os.CancellationSignal;
import android.service.autofill.augmented.FillCallback;
import android.service.autofill.augmented.FillController;
import android.service.autofill.augmented.FillRequest;
import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
/* compiled from: PG */
/* renamed from: brn  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brn implements Runnable {
    public final /* synthetic */ AiAiAugmentedAutofillService a;
    public final /* synthetic */ FillRequest b;
    public final /* synthetic */ CancellationSignal c;
    public final /* synthetic */ FillController d;
    public final /* synthetic */ FillCallback e;
    private final /* synthetic */ int f;

    public /* synthetic */ brn(AiAiAugmentedAutofillService aiAiAugmentedAutofillService, FillRequest fillRequest, CancellationSignal cancellationSignal, FillController fillController, FillCallback fillCallback, int i) {
        this.f = i;
        this.a = aiAiAugmentedAutofillService;
        this.b = fillRequest;
        this.c = cancellationSignal;
        this.d = fillController;
        this.e = fillCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f != 0) {
            FillCallback fillCallback = this.e;
            FillController fillController = this.d;
            ((bow) this.a.b.a()).b(this.b, this.c, fillController, fillCallback);
            return;
        }
        AiAiAugmentedAutofillService aiAiAugmentedAutofillService = this.a;
        eqg eqgVar = aiAiAugmentedAutofillService.d;
        String a = eqgVar.a("AiAiAugmentedAutofillService", "onFillRequest.runInAutofillExecutor");
        FillCallback fillCallback2 = this.e;
        FillController fillController2 = this.d;
        eqgVar.c(a, new brn(aiAiAugmentedAutofillService, this.b, this.c, fillController2, fillCallback2, 1));
    }
}
