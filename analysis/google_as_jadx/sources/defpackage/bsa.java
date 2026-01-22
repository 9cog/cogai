package defpackage;

import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: bsa  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bsa implements Runnable {
    public final /* synthetic */ AiAiPredictionService a;
    private final /* synthetic */ int b;

    public /* synthetic */ bsa(AiAiPredictionService aiAiPredictionService, int i) {
        this.b = i;
        this.a = aiAiPredictionService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                Collection.EL.stream((Set) this.a.a.a()).forEach(new Consumer() { // from class: brx
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r1 != 0) {
                            fqf fqfVar = (fqf) obj;
                        } else {
                            fqf fqfVar2 = (fqf) obj;
                        }
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r1 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return;
            }
            AiAiPredictionService aiAiPredictionService = this.a;
            Collection.EL.stream((Set) aiAiPredictionService.a.a()).forEach(new brz(aiAiPredictionService, 0));
            return;
        }
        Collection.EL.stream((Set) this.a.a.a()).forEach(new Consumer() { // from class: brx
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                if (r1 != 0) {
                    fqf fqfVar = (fqf) obj;
                } else {
                    fqf fqfVar2 = (fqf) obj;
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                if (r1 != 0) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
