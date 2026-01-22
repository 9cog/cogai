package defpackage;

import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTarget;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bse  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bse implements Consumer {
    public final /* synthetic */ AppPredictionSessionId a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ bse(AppPredictionSessionId appPredictionSessionId, Object obj, Object obj2, int i) {
        this.d = i;
        this.a = appPredictionSessionId;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.function.Consumer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, okh] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.d != 0) {
            int i = AiAiPredictionService.c;
            AppPredictionSessionId appPredictionSessionId = this.a;
            ogo.e(appPredictionSessionId, "sessionId");
            ?? r3 = this.b;
            ogo.e(r3, "targets");
            ?? r10 = this.c;
            ogo.e(r10, "callback");
            Object obj2 = ((fqf) obj).a;
            ogo.e(appPredictionSessionId, "sessionId");
            ogo.e(r3, "targets");
            ogo.e(r10, "callback");
            fli.a.l().z("InputConnectorImpl::onSortAppTargets targets=[%d] sessionId=[%s]", r3.size(), appPredictionSessionId.toString());
            eya eyaVar = (eya) obj2;
            String b = eyaVar.i.b(appPredictionSessionId);
            if (b != null && eyaVar.a.b().get(b) == bnu.ECHO) {
                jzm jzmVar = eyaVar.j;
                ArrayList arrayList = new ArrayList();
                for (AppTarget appTarget : r3) {
                    ewi o = fha.o(b, appTarget, null, 12);
                    if (o != null) {
                        arrayList.add(o);
                    }
                }
                ewx ewxVar = new ewx(b, obr.au(arrayList));
                exu exuVar = new exu(r10, eyaVar, b);
                fli.a.l().v("ModelCoordinatorImpl::onSortAppTargets uiSurface=[%s]", ewxVar.a);
                if (ogo.i(ewxVar.a, "search")) {
                    for (fff fffVar : jzmVar.d.values()) {
                        fffVar.c(ewxVar, exuVar);
                    }
                    return;
                }
                for (fez fezVar : jzmVar.g.values()) {
                    fezVar.c(ewxVar, exuVar);
                }
                return;
            }
            return;
        }
        fqf fqfVar = (fqf) obj;
        int i2 = AiAiPredictionService.c;
        AppPredictionSessionId appPredictionSessionId2 = this.a;
        ogo.e(appPredictionSessionId2, "sessionId");
        Object obj3 = this.b;
        ogo.e(obj3, "launchLocation");
        ?? r8 = this.c;
        ogo.e(r8, "targetIds");
        ogl.s(fqfVar.b, null, null, new eye(fqfVar, appPredictionSessionId2, (String) obj3, r8, null), 3);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.d != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
