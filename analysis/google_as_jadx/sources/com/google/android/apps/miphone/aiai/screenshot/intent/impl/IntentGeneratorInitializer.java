package com.google.android.apps.miphone.aiai.screenshot.intent.impl;

import com.google.android.apps.miphone.aiai.screenshot.intent.impl.IntentGeneratorInitializer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class IntentGeneratorInitializer implements bnt {
    public final nco a;
    private final hdy b;

    public IntentGeneratorInitializer(nco ncoVar, hdy hdyVar) {
        this.a = ncoVar;
        this.b = hdyVar;
    }

    @Override // defpackage.bnt
    public final void k() {
        if (((gem) this.b.f()).a) {
            ((nvp) this.a.a()).f();
        }
        this.b.g(new hel() { // from class: gey
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gem gemVar = (gem) obj2;
                if (((gem) obj).a) {
                    ((nvp) IntentGeneratorInitializer.this.a.a()).f();
                }
            }
        });
    }
}
