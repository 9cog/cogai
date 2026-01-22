package defpackage;

import android.app.prediction.AppPredictionSessionId;
import java.util.function.BiConsumer;
/* compiled from: PG */
/* renamed from: eyd  reason: default package */
/* loaded from: classes.dex */
public final class eyd extends ofb implements ofx {
    int a;
    final /* synthetic */ Object b;
    final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(fqf fqfVar, AppPredictionSessionId appPredictionSessionId, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.b = fqfVar;
        this.c = appPredictionSessionId;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                return ((eyd) c((okh) obj, (oei) obj2)).b(ocn.a);
            }
            return ((eyd) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eyd) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.function.BiConsumer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [fjf, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        ocn ocnVar;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                oeq oeqVar = oeq.a;
                int i2 = this.a;
                obr.k(obj);
                if (i2 == 0) {
                    Object obj2 = this.b;
                    Object obj3 = this.c;
                    this.a = 1;
                    if (((eya) ((fqf) obj2).a).e((AppPredictionSessionId) obj3) == oeqVar) {
                        return oeqVar;
                    }
                }
                return ocn.a;
            }
            oeq oeqVar2 = oeq.a;
            if (this.a != 0) {
                obr.k(obj);
            } else {
                obr.k(obj);
                Object obj4 = this.c;
                ?? r2 = this.b;
                this.a = 1;
                eya eyaVar = (eya) ((fqf) obj4).a;
                if (!((fjw) eyaVar.g.f()).d) {
                    ocnVar = ocn.a;
                } else {
                    eyaVar.b.a(r2);
                    ocnVar = ocn.a;
                }
                if (ocnVar == oeqVar2) {
                    return oeqVar2;
                }
            }
            return ocn.a;
        }
        oeq oeqVar3 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            Object obj5 = this.b;
            Object obj6 = this.c;
            this.a = 1;
            eya eyaVar2 = (eya) ((fqf) obj5).a;
            eyaVar2.i.e(obj6);
            eyaVar2.j.a.f();
            if (ocn.a == oeqVar3) {
                return oeqVar3;
            }
        }
        return ocn.a;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.function.BiConsumer, java.lang.Object] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                return new eyd((fqf) this.b, (AppPredictionSessionId) this.c, oeiVar, 2, null);
            }
            return new eyd((fqf) this.c, (BiConsumer) this.b, oeiVar, 1);
        }
        return new eyd((fqf) this.b, (AppPredictionSessionId) this.c, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(fqf fqfVar, AppPredictionSessionId appPredictionSessionId, oei oeiVar, int i, byte[] bArr) {
        super(2, oeiVar);
        this.d = i;
        this.b = fqfVar;
        this.c = appPredictionSessionId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(fqf fqfVar, BiConsumer biConsumer, oei oeiVar, int i) {
        super(2, oeiVar);
        this.d = i;
        this.c = fqfVar;
        this.b = biConsumer;
    }
}
