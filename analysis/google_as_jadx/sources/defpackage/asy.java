package defpackage;

import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CancellableContinuationImpl;
/* compiled from: PG */
/* renamed from: asy  reason: default package */
/* loaded from: classes.dex */
public final class asy extends ofb implements ofx {
    int a;
    final /* synthetic */ aps b;
    final /* synthetic */ api c;
    final /* synthetic */ icw d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asy(icw icwVar, aps apsVar, api apiVar, oei oeiVar) {
        super(2, oeiVar);
        this.d = icwVar;
        this.b = apsVar;
        this.c = apiVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((asy) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
        if (r1 != 1) goto L20;
     */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            this.a = 1;
            int i2 = ayf.a;
            if (ocn.a == oeqVar) {
                return oeqVar;
            }
        }
        String str = ata.a;
        apt.b();
        aps apsVar = this.b;
        man a = apsVar.a();
        this.a = 2;
        try {
            if (a.isDone()) {
                obj = ata.a(a);
            } else {
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(ogl.I(this), 1);
                cancellableContinuationImpl.q();
                a.c(new arq(a, cancellableContinuationImpl), apf.a);
                cancellableContinuationImpl.r(new asz(apsVar, a));
                obj = cancellableContinuationImpl.a();
                if (obj == oeq.a) {
                    ogl.F(this);
                }
            }
            if (obj == oeqVar) {
                return oeqVar;
            }
            return obj;
        } catch (ExecutionException e) {
            throw ata.b(e);
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new asy(this.d, this.b, this.c, oeiVar);
    }
}
