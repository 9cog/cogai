package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService;
/* compiled from: PG */
/* renamed from: eld  reason: default package */
/* loaded from: classes.dex */
public abstract class eld extends Service implements ndy {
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
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            ClearDataService clearDataService = (ClearDataService) this;
            bkb bkbVar = (bkb) bh();
            clearDataService.b = nec.b(bkbVar.e.gS);
            clearDataService.c = (eqg) bkbVar.e.cb.a();
            clearDataService.d = dxs.b();
        }
        super.onCreate();
    }
}
