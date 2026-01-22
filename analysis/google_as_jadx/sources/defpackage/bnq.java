package defpackage;

import android.app.job.JobService;
import android.content.Context;
import com.google.android.apps.miphone.aiai.actions.service.ActionRankingDataTtlService;
/* compiled from: PG */
/* renamed from: bnq  reason: default package */
/* loaded from: classes.dex */
public abstract class bnq extends JobService implements ndy {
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
            ActionRankingDataTtlService actionRankingDataTtlService = (ActionRankingDataTtlService) this;
            bkb bkbVar = (bkb) bh();
            actionRankingDataTtlService.c = (bma) bkbVar.e.cS.a();
            actionRankingDataTtlService.d = (Context) bkbVar.e.a.a();
        }
        super.onCreate();
    }
}
