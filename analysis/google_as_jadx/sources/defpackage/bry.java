package defpackage;

import android.app.prediction.AppPredictionSessionId;
import com.google.android.apps.miphone.aiai.app.AiAiPredictionService;
import j$.util.Collection;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bry  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class bry implements Runnable {
    public final /* synthetic */ AiAiPredictionService a;
    public final /* synthetic */ AppPredictionSessionId b;
    private final /* synthetic */ int c;

    public /* synthetic */ bry(AiAiPredictionService aiAiPredictionService, AppPredictionSessionId appPredictionSessionId, int i) {
        this.c = i;
        this.a = aiAiPredictionService;
        this.b = appPredictionSessionId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            Collection.EL.stream((Set) this.a.a.a()).forEach(new brz(this.b, 1));
        } else {
            Collection.EL.stream((Set) this.a.a.a()).forEach(new brz(this.b, 2));
        }
    }
}
