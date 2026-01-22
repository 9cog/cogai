package defpackage;

import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiForegroundTaskService;
/* compiled from: PG */
/* renamed from: epb  reason: default package */
/* loaded from: classes.dex */
public abstract class epb extends ium implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: g */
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

    @Override // defpackage.itw, android.app.Service
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiForegroundTaskService aiAiForegroundTaskService = (AiAiForegroundTaskService) this;
            bkb bkbVar = (bkb) bh();
            aiAiForegroundTaskService.a = bkbVar.a();
            aiAiForegroundTaskService.b = nec.b(bkbVar.e.gM);
            aiAiForegroundTaskService.c = nec.b(bkbVar.e.z);
            aiAiForegroundTaskService.d = dyd.b();
        }
        super.onCreate();
    }
}
