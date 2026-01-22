package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.pecan.service.impl.PecanDumpSysService;
/* compiled from: PG */
/* renamed from: fzq  reason: default package */
/* loaded from: classes.dex */
public abstract class fzq extends Service implements ndy {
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
            PecanDumpSysService pecanDumpSysService = (PecanDumpSysService) this;
            bkb bkbVar = (bkb) bh();
            nzn nznVar = (nzn) bkbVar.e.bN.a();
            ogo.e(nznVar, "diagnosticsLogger");
            ogl.V(nznVar);
            pecanDumpSysService.a = new lmy(nznVar);
            pecanDumpSysService.b = (lxu) bkbVar.e.c.a();
        }
        super.onCreate();
    }
}
