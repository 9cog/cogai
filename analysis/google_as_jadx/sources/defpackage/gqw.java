package defpackage;

import android.service.textclassifier.TextClassifierService;
import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gqw  reason: default package */
/* loaded from: classes.dex */
public abstract class gqw extends TextClassifierService implements ndy {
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
            QAiaiTextClassifierService qAiaiTextClassifierService = (QAiaiTextClassifierService) this;
            bkb bkbVar = (bkb) bh();
            qAiaiTextClassifierService.b = nec.b(bkbVar.e.dt);
            qAiaiTextClassifierService.c = Optional.empty();
            qAiaiTextClassifierService.d = (edc) bkbVar.e.dF.a();
            qAiaiTextClassifierService.e = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
