package defpackage;

import android.app.prediction.AppPredictionContext;
import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTargetEvent;
/* compiled from: PG */
/* renamed from: eyc  reason: default package */
/* loaded from: classes.dex */
public final class eyc extends ofb implements ofx {
    int a;
    final /* synthetic */ Object b;
    final /* synthetic */ Object c;
    final /* synthetic */ fqf d;
    private final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyc(fqf fqfVar, AppPredictionContext appPredictionContext, AppPredictionSessionId appPredictionSessionId, oei oeiVar, int i) {
        super(2, oeiVar);
        this.e = i;
        this.d = fqfVar;
        this.b = appPredictionContext;
        this.c = appPredictionSessionId;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.e != 0) {
            return ((eyc) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((eyc) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.e != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                fqf fqfVar = this.d;
                Object obj2 = this.b;
                Object obj3 = this.c;
                this.a = 1;
                if (((eya) fqfVar.a).a((AppPredictionSessionId) obj2, (AppTargetEvent) obj3, this) == oeqVar) {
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
            fqf fqfVar2 = this.d;
            Object obj4 = this.b;
            Object obj5 = this.c;
            this.a = 1;
            eya eyaVar = (eya) fqfVar2.a;
            if (((fjw) eyaVar.g.f()).d) {
                AppPredictionSessionId appPredictionSessionId = (AppPredictionSessionId) obj5;
                AppPredictionContext appPredictionContext = (AppPredictionContext) obj4;
                eyaVar.d(appPredictionContext, appPredictionSessionId);
                if (ogo.i(appPredictionContext.getUiSurface(), "home")) {
                }
            }
            Object obj6 = ocn.a;
            if (obj6 == oeqVar2) {
                return oeqVar2;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.e != 0) {
            return new eyc(this.d, (AppPredictionSessionId) this.b, (AppTargetEvent) this.c, oeiVar, 1);
        }
        return new eyc(this.d, (AppPredictionContext) this.b, (AppPredictionSessionId) this.c, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyc(fqf fqfVar, AppPredictionSessionId appPredictionSessionId, AppTargetEvent appTargetEvent, oei oeiVar, int i) {
        super(2, oeiVar);
        this.e = i;
        this.d = fqfVar;
        this.b = appPredictionSessionId;
        this.c = appTargetEvent;
    }
}
