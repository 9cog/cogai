package com.google.android.apps.miphone.aiai.screenshot.barcode.impl;

import com.google.android.apps.miphone.aiai.screenshot.barcode.impl.BarcodeReaderInitializer;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class BarcodeReaderInitializer implements bnt {
    private final nco a;
    private final hdy b;
    private final hdy c;

    public BarcodeReaderInitializer(nco ncoVar, hdy hdyVar, hdy hdyVar2) {
        this.a = ncoVar;
        this.b = hdyVar;
        this.c = hdyVar2;
    }

    private final boolean c() {
        if (((fte) this.c.f()).a && ((fte) this.c.f()).l) {
            return true;
        }
        return ((gem) this.b.f()).a;
    }

    public final void b() {
        if (c()) {
            ((geb) this.a.a()).b();
        } else {
            ((geb) this.a.a()).c();
        }
    }

    @Override // defpackage.bnt
    public final void k() {
        if (c()) {
            ((geb) this.a.a()).b();
        }
        this.b.g(new hel(this) { // from class: gec
            public final /* synthetic */ BarcodeReaderInitializer a;

            {
                this.a = this;
            }

            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (r2 != 0) {
                    gem gemVar = (gem) obj;
                    gem gemVar2 = (gem) obj2;
                    this.a.b();
                    return;
                }
                fte fteVar = (fte) obj;
                fte fteVar2 = (fte) obj2;
                this.a.b();
            }
        });
        this.c.g(new hel(this) { // from class: gec
            public final /* synthetic */ BarcodeReaderInitializer a;

            {
                this.a = this;
            }

            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                if (r2 != 0) {
                    gem gemVar = (gem) obj;
                    gem gemVar2 = (gem) obj2;
                    this.a.b();
                    return;
                }
                fte fteVar = (fte) obj;
                fte fteVar2 = (fte) obj2;
                this.a.b();
            }
        });
    }
}
