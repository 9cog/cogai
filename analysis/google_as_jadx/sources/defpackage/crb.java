package defpackage;

import android.content.Context;
import android.service.quicksettings.TileService;
import com.google.android.apps.miphone.aiai.captions.quicksetting.CaptionsTileService;
/* compiled from: PG */
/* renamed from: crb  reason: default package */
/* loaded from: classes.dex */
public class crb extends TileService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: f */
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
            CaptionsTileService captionsTileService = (CaptionsTileService) this;
            bkb bkbVar = (bkb) bh();
            captionsTileService.b = (Context) bkbVar.e.a.a();
            captionsTileService.c = (crk) bkbVar.e.aI.a();
            captionsTileService.d = (cot) bkbVar.e.aJ.a();
            captionsTileService.e = (cnt) bkbVar.e.aE.a();
            captionsTileService.f = (cly) bkbVar.e.aH.a();
        }
        super.onCreate();
    }
}
