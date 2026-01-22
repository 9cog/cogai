package defpackage;

import android.app.prediction.AppPredictionSessionId;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.function.BiConsumer$CC;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: brz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class brz implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ brz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, okh] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object, okh] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, okh] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                fqf fqfVar = (fqf) obj;
                int i2 = AiAiPredictionService.c;
                Object obj2 = this.a;
                ogo.e(obj2, "sessionId");
                ogl.s(fqfVar.b, null, null, new eyd(fqfVar, (AppPredictionSessionId) obj2, null, 2, null), 3);
                return;
            }
            fqf fqfVar2 = (fqf) obj;
            int i3 = AiAiPredictionService.c;
            Object obj3 = this.a;
            if (obj3 == null) {
                return;
            }
            ogl.s(fqfVar2.b, null, null, new eyd(fqfVar2, (AppPredictionSessionId) obj3, (oei) null, 0), 3);
            return;
        }
        fqf fqfVar3 = (fqf) obj;
        final AiAiPredictionService aiAiPredictionService = (AiAiPredictionService) this.a;
        ogl.s(fqfVar3.b, null, null, new eyd(fqfVar3, new BiConsumer() { // from class: bsd
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj4, Object obj5) {
                AiAiPredictionService.this.updatePredictions((AppPredictionSessionId) obj4, (List) obj5);
            }

            public final /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
                return BiConsumer$CC.$default$andThen(this, biConsumer);
            }
        }, (oei) null, 1), 3);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
