package defpackage;

import com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService;
/* compiled from: PG */
/* renamed from: gqz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gqz implements Runnable {
    public final /* synthetic */ QAiaiTextClassifierService a;
    private final /* synthetic */ int b;

    public /* synthetic */ gqz(QAiaiTextClassifierService qAiaiTextClassifierService, int i) {
        this.b = i;
        this.a = qAiaiTextClassifierService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                QAiaiTextClassifierService qAiaiTextClassifierService = this.a;
                dwy.h(new gqz(qAiaiTextClassifierService, 1));
                qAiaiTextClassifierService.d.c(new edb() { // from class: gqy
                    @Override // defpackage.edb
                    public final void a() {
                        lph lphVar = QAiaiTextClassifierService.a;
                        dwy.f(new Runnable() { // from class: gra
                            @Override // java.lang.Runnable
                            public final void run() {
                                gne.a.l();
                                gne.b.l();
                            }
                        });
                    }
                });
                return;
            }
            ((gnv) this.a.b.a()).j();
            return;
        }
        ((gnv) this.a.b.a()).k();
    }
}
