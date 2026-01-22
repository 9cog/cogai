package defpackage;

import android.app.job.JobService;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.PeriodicCleanupService;
/* compiled from: PG */
/* renamed from: epe  reason: default package */
/* loaded from: classes.dex */
public abstract class epe extends JobService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndy
    /* renamed from: a */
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

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            PeriodicCleanupService periodicCleanupService = (PeriodicCleanupService) this;
            periodicCleanupService.a = nec.b(((bkb) bh()).e.C);
            lph lphVar = dwy.a;
            mar marVar = dwq.a;
            ogl.V(marVar);
            periodicCleanupService.b = marVar;
        }
        super.onCreate();
    }
}
