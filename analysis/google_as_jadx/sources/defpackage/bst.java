package defpackage;

import android.service.appprediction.AppPredictionService;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
/* compiled from: PG */
/* renamed from: bst  reason: default package */
/* loaded from: classes.dex */
public abstract class bst extends AppPredictionService implements ndy {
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
            AiAiPredictionService aiAiPredictionService = (AiAiPredictionService) this;
            bkb bkbVar = (bkb) bh();
            aiAiPredictionService.a = nec.b(bkbVar.c);
            aiAiPredictionService.b = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
