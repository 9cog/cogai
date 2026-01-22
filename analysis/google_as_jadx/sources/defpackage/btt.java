package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
/* compiled from: PG */
/* renamed from: btt  reason: default package */
/* loaded from: classes.dex */
public abstract class btt extends Service implements ndy {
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

    @Override // android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            AttentionCheckService attentionCheckService = (AttentionCheckService) this;
            bkb bkbVar = (bkb) bh();
            hnd hndVar = (hnd) bkbVar.e.F.a();
            attentionCheckService.b = (hdy) bkbVar.e.fZ.a();
            attentionCheckService.d = nec.b(bkbVar.e.gd);
            attentionCheckService.e = nec.b(bkbVar.e.ge);
            attentionCheckService.f = nec.b(bkbVar.e.o);
            attentionCheckService.g = nec.b(bkbVar.e.gf);
            attentionCheckService.i = (ehd) bkbVar.e.i.a();
            attentionCheckService.j = dxc.b();
            hgz hgzVar = (hgz) bkbVar.e.gg.a();
            attentionCheckService.k = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
