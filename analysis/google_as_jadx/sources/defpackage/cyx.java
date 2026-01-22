package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cyx  reason: default package */
/* loaded from: classes.dex */
public final class cyx implements crj {
    final /* synthetic */ cly a;
    final /* synthetic */ cyy b;

    public cyx(cyy cyyVar, cly clyVar) {
        this.a = clyVar;
        this.b = cyyVar;
    }

    @Override // defpackage.crj
    public final man a() {
        return this.a.a();
    }

    @Override // defpackage.crj
    public final void b(boolean z) {
        final cix b = cja.b(Boolean.valueOf(z));
        Runnable runnable = new Runnable() { // from class: cyw
            @Override // java.lang.Runnable
            public final void run() {
                cix cixVar = b;
                if (cixVar.a) {
                    ((lpe) ((lpe) cyy.a.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/SettingsModelAvailableViewModel$3", "onResourcesAvailabilityChanged", 176, "SettingsModelAvailableViewModel.java")).v("SettingsModelAvailableViewModel: Model is still not available (%s)", cixVar.b);
                }
                cyx cyxVar = cyx.this;
                cyxVar.b.b.i(Boolean.valueOf(!cixVar.a));
                cyxVar.b.e = null;
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cyy cyyVar = this.b;
        cyyVar.e = ((eeg) cyyVar.d).schedule(runnable, 2000L, timeUnit);
        boolean z2 = b.a;
        Function a = this.b.a();
        if (!z2 && a != null) {
            a.apply(null);
        }
    }
}
