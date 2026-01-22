package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: ccp  reason: default package */
/* loaded from: classes.dex */
public class ccp extends abe implements ndy {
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

    @Override // defpackage.abe, android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            CaptionsForegroundService captionsForegroundService = (CaptionsForegroundService) this;
            bkb bkbVar = (bkb) bh();
            captionsForegroundService.b = (Context) bkbVar.e.a.a();
            captionsForegroundService.c = (dhw) bkbVar.e.gk.a();
            captionsForegroundService.d = (crk) bkbVar.e.aI.a();
            captionsForegroundService.e = (cfb) bkbVar.e.aV.a();
            captionsForegroundService.f = (dca) bkbVar.e.gi.a();
            captionsForegroundService.g = (cic) bkbVar.e.aK.a();
            captionsForegroundService.h = (cot) bkbVar.e.aJ.a();
            captionsForegroundService.i = (cha) bkbVar.e.gl.a();
            captionsForegroundService.j = Optional.of((csx) bkbVar.e.gm.a());
            captionsForegroundService.k = (cji) bkbVar.e.ay.a();
            lxu lxuVar = (lxu) bkbVar.e.c.a();
            captionsForegroundService.l = Optional.empty();
            captionsForegroundService.w = (icw) bkbVar.e.gK.a();
            captionsForegroundService.x = (fhq) bkbVar.e.gL.a();
            captionsForegroundService.m = (cpc) bkbVar.e.aA.a();
            captionsForegroundService.n = dxv.b();
            captionsForegroundService.o = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
