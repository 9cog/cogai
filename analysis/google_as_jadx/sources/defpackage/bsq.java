package defpackage;

import android.service.autofill.augmented.AugmentedAutofillService;
import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
/* compiled from: PG */
/* renamed from: bsq  reason: default package */
/* loaded from: classes.dex */
public class bsq extends AugmentedAutofillService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ndy
    /* renamed from: a */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    public void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiAugmentedAutofillService aiAiAugmentedAutofillService = (AiAiAugmentedAutofillService) this;
            bkb bkbVar = (bkb) bh();
            aiAiAugmentedAutofillService.b = nec.b(bkbVar.e.ex);
            aiAiAugmentedAutofillService.c = nec.b(bkbVar.e.dT);
            aiAiAugmentedAutofillService.d = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
