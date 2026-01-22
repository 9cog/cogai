package defpackage;

import android.app.prediction.AppPredictionContext;
import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTargetEvent;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import j$.util.stream.Stream;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bsb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bsb implements Runnable {
    public final /* synthetic */ AiAiPredictionService a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ bsb(AiAiPredictionService aiAiPredictionService, Object obj, Object obj2, int i) {
        this.d = i;
        this.a = aiAiPredictionService;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            Stream stream = Collection.EL.stream((Set) this.a.a.a());
            final Object obj = this.c;
            final Object obj2 = this.b;
            stream.forEach(new Consumer() { // from class: bsc
                /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, okh] */
                /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, okh] */
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    if (r3 != 0) {
                        fqf fqfVar = (fqf) obj3;
                        int i = AiAiPredictionService.c;
                        Object obj4 = obj2;
                        ogo.e(obj4, "sessionId");
                        Object obj5 = obj;
                        ogo.e(obj5, "event");
                        ogl.s(fqfVar.b, null, null, new eyc(fqfVar, (AppPredictionSessionId) obj4, (AppTargetEvent) obj5, (oei) null, 1), 3);
                        return;
                    }
                    fqf fqfVar2 = (fqf) obj3;
                    int i2 = AiAiPredictionService.c;
                    Object obj6 = obj2;
                    ogo.e(obj6, "context");
                    Object obj7 = obj;
                    ogo.e(obj7, "sessionId");
                    AppPredictionContext appPredictionContext = (AppPredictionContext) obj6;
                    if (ogo.i(appPredictionContext.getUiSurface(), "share")) {
                        ((eya) fqfVar2.a).d(appPredictionContext, (AppPredictionSessionId) obj7);
                    } else {
                        ogl.s(fqfVar2.b, null, null, new eyc(fqfVar2, appPredictionContext, (AppPredictionSessionId) obj7, (oei) null, 0), 3);
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    if (r3 != 0) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        Stream stream2 = Collection.EL.stream((Set) this.a.a.a());
        final Object obj3 = this.c;
        final Object obj4 = this.b;
        stream2.forEach(new Consumer() { // from class: bsc
            /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, okh] */
            /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, okh] */
            @Override // java.util.function.Consumer
            public final void accept(Object obj32) {
                if (r3 != 0) {
                    fqf fqfVar = (fqf) obj32;
                    int i = AiAiPredictionService.c;
                    Object obj42 = obj4;
                    ogo.e(obj42, "sessionId");
                    Object obj5 = obj3;
                    ogo.e(obj5, "event");
                    ogl.s(fqfVar.b, null, null, new eyc(fqfVar, (AppPredictionSessionId) obj42, (AppTargetEvent) obj5, (oei) null, 1), 3);
                    return;
                }
                fqf fqfVar2 = (fqf) obj32;
                int i2 = AiAiPredictionService.c;
                Object obj6 = obj4;
                ogo.e(obj6, "context");
                Object obj7 = obj3;
                ogo.e(obj7, "sessionId");
                AppPredictionContext appPredictionContext = (AppPredictionContext) obj6;
                if (ogo.i(appPredictionContext.getUiSurface(), "share")) {
                    ((eya) fqfVar2.a).d(appPredictionContext, (AppPredictionSessionId) obj7);
                } else {
                    ogl.s(fqfVar2.b, null, null, new eyc(fqfVar2, appPredictionContext, (AppPredictionSessionId) obj7, (oei) null, 0), 3);
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                if (r3 != 0) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
