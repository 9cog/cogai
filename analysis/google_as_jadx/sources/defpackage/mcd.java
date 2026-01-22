package defpackage;

import com.google.frameworks.client.data.android.server.aiai.MainProcessEndpointService;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: PG */
/* renamed from: mcd  reason: default package */
/* loaded from: classes.dex */
public class mcd extends abe implements ndy {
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

    @Override // defpackage.abe, android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            MainProcessEndpointService mainProcessEndpointService = (MainProcessEndpointService) this;
            bkb bkbVar = (bkb) bh();
            mainProcessEndpointService.a = new mbx(bkbVar.a, (ScheduledExecutorService) bkbVar.e.eo.a(), (nhf) bkbVar.e.er.a());
            mainProcessEndpointService.b = (nkv) bkbVar.e.em.a();
            lmi lmiVar = lmi.a;
        }
        super.onCreate();
    }
}
