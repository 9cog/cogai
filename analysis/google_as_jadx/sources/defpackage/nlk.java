package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nlk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nlk implements Runnable {
    public final /* synthetic */ nlp a;
    private final /* synthetic */ int b;

    public /* synthetic */ nlk(nlp nlpVar, int i) {
        this.b = i;
        this.a = nlpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                ((nln) this.a).l();
                return;
            }
            nlp nlpVar = this.a;
            synchronized (nlpVar) {
                if (nlpVar.A(4)) {
                    nlpVar.u(nlpVar.l, true);
                }
            }
            return;
        }
        nlp nlpVar2 = this.a;
        synchronized (nlpVar2) {
            if (nlpVar2.A(1)) {
                nlpVar2.z(2);
                ((nln) nlpVar2).b.a();
                ((nln) nlpVar2).d = nlpVar2.i.schedule(new nlk(nlpVar2, 2), ((nln) nlpVar2).c, TimeUnit.MILLISECONDS);
            }
        }
    }
}
