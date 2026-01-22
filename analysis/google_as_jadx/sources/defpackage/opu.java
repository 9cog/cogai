package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: opu  reason: default package */
/* loaded from: classes.dex */
final class opu extends ofb implements ofx {
    int a;
    final /* synthetic */ ooa[] b;
    final /* synthetic */ int c;
    final /* synthetic */ AtomicInteger d;
    final /* synthetic */ ond e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opu(ooa[] ooaVarArr, int i, AtomicInteger atomicInteger, ond ondVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = ooaVarArr;
        this.c = i;
        this.d = atomicInteger;
        this.e = ondVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((opu) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        AtomicInteger atomicInteger;
        oeq oeqVar = oeq.a;
        try {
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                ooa[] ooaVarArr = this.b;
                int i = this.c;
                ooa ooaVar = ooaVarArr[i];
                opt optVar = new opt(this.e, i);
                this.a = 1;
                if (ooaVar.bU(optVar, this) == oeqVar) {
                    return oeqVar;
                }
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.e.o(null);
            }
            return ocn.a;
        } finally {
            if (this.d.decrementAndGet() == 0) {
                this.e.o(null);
            }
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new opu(this.b, this.c, this.d, this.e, oeiVar);
    }
}
