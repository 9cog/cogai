package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dbt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dbt implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ dbt(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.a != 0) {
            ((lpe) ((lpe) ((lpe) dbv.a.g()).i((Throwable) obj)).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel", "onCleared", 157, "TtsVoicesViewModel.java")).s("Failed shutting down TTSSynthesizer!");
            return;
        }
        Throwable th = (Throwable) obj;
        ((lpe) ((lpe) dbv.a.g()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel$RemoteLanguageManagerChangeListener", "onLanguageStatesChanged", 208, "TtsVoicesViewModel.java")).s("Failed initializing TTSSynthesizer");
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.a != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
