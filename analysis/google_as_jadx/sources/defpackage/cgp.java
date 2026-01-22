package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService;
/* compiled from: PG */
/* renamed from: cgp  reason: default package */
/* loaded from: classes.dex */
public abstract class cgp extends Service implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: e */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            CaptionsActivationBoostService captionsActivationBoostService = (CaptionsActivationBoostService) this;
            bkb bkbVar = (bkb) bh();
            captionsActivationBoostService.b = (cot) bkbVar.e.aJ.a();
            captionsActivationBoostService.c = (dle) bkbVar.e.cz.a();
            captionsActivationBoostService.d = dxn.b();
            captionsActivationBoostService.e = (cnt) bkbVar.e.aE.a();
        }
        super.onCreate();
    }
}
