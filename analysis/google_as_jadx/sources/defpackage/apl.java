package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: apl  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class apl implements qq {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ apl(Executor executor, ofi ofiVar, int i) {
        this.d = i;
        this.c = executor;
        this.a = "loadStatusFuture";
        this.b = ofiVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [oeo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ofi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ofx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.qq
    public final Object a(final qo qoVar) {
        if (this.d != 0) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            qoVar.a(new Runnable() { // from class: apn
                /* JADX WARN: Type inference failed for: r1v1, types: [olm, java.lang.Object] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i = r2;
                    ?? r1 = atomicBoolean;
                    if (i != 0) {
                        ((AtomicBoolean) r1).set(true);
                    } else if (r1 != 0) {
                        r1.s(null);
                    }
                }
            }, apf.a);
            final ?? r1 = this.b;
            this.c.execute(new Runnable() { // from class: apm
                @Override // java.lang.Runnable
                public final void run() {
                    jju.c(atomicBoolean, qoVar, r1);
                }
            });
            return this.a;
        }
        ?? r0 = this.a;
        final olm olmVar = (olm) r0.get(olm.c);
        qoVar.a(new Runnable() { // from class: apn
            /* JADX WARN: Type inference failed for: r1v1, types: [olm, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                int i = r2;
                ?? r12 = olmVar;
                if (i != 0) {
                    ((AtomicBoolean) r12).set(true);
                } else if (r12 != 0) {
                    r12.s(null);
                }
            }
        }, apf.a);
        return ogl.s(ogy.U(r0), null, (oki) this.b, new apo(this.c, qoVar, null), 1);
    }

    public /* synthetic */ apl(oeo oeoVar, oki okiVar, ofx ofxVar, int i) {
        this.d = i;
        this.a = oeoVar;
        this.b = okiVar;
        this.c = ofxVar;
    }
}
