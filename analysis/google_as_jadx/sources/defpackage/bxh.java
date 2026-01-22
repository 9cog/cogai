package defpackage;

import android.content.ComponentName;
import android.os.SystemClock;
import android.view.autofill.AutofillManager;
import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bxh  reason: default package */
/* loaded from: classes.dex */
public final class bxh implements boe {
    private static final lph b = flb.a;
    public pac a;
    private final bxg c;
    private final bov d;
    private final hdy e;
    private long f;

    public bxh(bxg bxgVar, bov bovVar, hnd hndVar, hdy hdyVar) {
        ogo.e(bxgVar, "responseStrategy");
        ogo.e(bovVar, "dumpHistory");
        ogo.e(hndVar, "clock");
        ogo.e(hdyVar, "configReader");
        this.c = bxgVar;
        this.d = bovVar;
        this.e = hdyVar;
    }

    @Override // defpackage.boe
    public final synchronized List a() {
        pac pacVar = this.a;
        if (pacVar == null) {
            return odc.a;
        }
        lgq e = this.c.e(pacVar);
        ogo.d(e, "getFillEventHistory(...)");
        return e;
    }

    @Override // defpackage.boe
    public final synchronized void b(ComponentName componentName, bqi bqiVar) {
        ogo.e(componentName, "component");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = oiw.b;
        long i2 = ogy.i(elapsedRealtime - this.f, oiy.c);
        boolean z = false;
        if (this.a == null) {
            b.m().s("Skip requestAutofill: No autofillConnectorCallback is set.");
        } else if (this.f != 0 && oiw.a(i2, ((bvh) this.e.f()).c) < 0) {
            b.m().G("Skip requestAutofill: Too frequent proactive request: %s (min interval %s).", new oiw(i2), new oiw(((bvh) this.e.f()).c));
        } else {
            this.f = elapsedRealtime;
            z = this.c.f(this.a, componentName, bqiVar);
        }
        boolean z2 = z;
        bov bovVar = this.d;
        String shortString = componentName.toShortString();
        ogo.d(shortString, "toShortString(...)");
        bovVar.a(new byp(shortString, bqiVar, hnd.K().toEpochMilli(), z2));
    }

    @Override // defpackage.boe
    public final synchronized boolean c(Set set) {
        lhz G;
        ogo.e(set, "packages");
        pac pacVar = this.a;
        boolean z = false;
        if (pacVar == null) {
            return false;
        }
        try {
            ((lpe) AiAiAugmentedAutofillService.a.m().j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1", "setAugmentedAutofillWhitelist", 78, "AiAiAugmentedAutofillService.java")).x("Setting whitelist for augmented autofill (%d packages, %d activities)", set.size(), 0);
            AutofillManager autofillManager = (AutofillManager) ((AiAiAugmentedAutofillService) pacVar.a).getSystemService(AutofillManager.class);
            if (set.isEmpty()) {
                G = null;
            } else {
                G = lhz.G(set);
            }
            autofillManager.setAugmentedAutofillWhitelist(G, null);
            z = true;
        } catch (RuntimeException e) {
            ((lpe) ((lpe) ((lpe) AiAiAugmentedAutofillService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1", "setAugmentedAutofillWhitelist", 'X', "AiAiAugmentedAutofillService.java")).s("Failed to set whitelist for augmented autofill service.");
        }
        return z;
    }
}
