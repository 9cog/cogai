package com.google.android.apps.miphone.aiai.app;

import android.os.CancellationSignal;
import android.service.autofill.augmented.FillCallback;
import android.service.autofill.augmented.FillController;
import android.service.autofill.augmented.FillRequest;
import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiAugmentedAutofillService extends bsq {
    public static final lph a = flb.a;
    public nco b;
    public nco c;
    public eqg d;
    public final pac e = new pac(this, null);

    protected final void dump(final PrintWriter printWriter, String[] strArr) {
        eqg eqgVar = this.d;
        eqgVar.a("AiAiAugmentedAutofillService", "dump");
        eqgVar.h(new Runnable() { // from class: brp
            @Override // java.lang.Runnable
            public final void run() {
                ((bow) AiAiAugmentedAutofillService.this.b.a()).c(printWriter);
            }
        });
    }

    public final void onConnected() {
        dwy.d((Executor) this.c.a(), new bro(this, 2));
    }

    @Override // defpackage.bsq
    public final void onCreate() {
        super.onCreate();
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService", "onCreate", 120, "AiAiAugmentedAutofillService.java")).s("Created AiAiAugmentedAutofillService.");
    }

    public final void onDisconnected() {
        dwy.d((Executor) this.c.a(), new bro(this, 1));
    }

    public final void onFillRequest(FillRequest fillRequest, CancellationSignal cancellationSignal, FillController fillController, FillCallback fillCallback) {
        dwy.d((Executor) this.c.a(), new brn(this, fillRequest, cancellationSignal, fillController, fillCallback, 0));
    }
}
