package defpackage;

import android.app.job.JobService;
import android.content.Context;
import com.google.android.apps.miphone.aiai.echo.scheduler.EchoJobService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: fhd  reason: default package */
/* loaded from: classes.dex */
public abstract class fhd extends JobService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: h */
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
            EchoJobService echoJobService = (EchoJobService) this;
            bkb bkbVar = (bkb) bh();
            echoJobService.d = (eyu) bkbVar.e.j.a();
            echoJobService.e = (fjk) bkbVar.e.r.a();
            echoJobService.f = bkbVar.e.P();
            echoJobService.g = (ehd) bkbVar.e.i.a();
            Context context = (Context) bkbVar.e.a.a();
            echoJobService.h = (fil) bkbVar.e.m.a();
            echoJobService.i = (hdy) bkbVar.e.l.a();
            echoJobService.j = (hdy) bkbVar.e.gZ.a();
            echoJobService.k = (hdy) bkbVar.e.v.a();
            echoJobService.l = (okh) bkbVar.e.d.a();
            echoJobService.m = Optional.empty();
            echoJobService.n = (fhq) bkbVar.e.hb.a();
            echoJobService.o = Optional.empty();
            echoJobService.p = Optional.empty();
            echoJobService.q = (eqg) bkbVar.e.cb.a();
            echoJobService.r = Optional.empty();
        }
        super.onCreate();
    }
}
