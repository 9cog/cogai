package defpackage;

import android.app.Service;
import android.content.Context;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cke  reason: default package */
/* loaded from: classes.dex */
public abstract class cke extends Service implements ndy {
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
            CaptionsDownloadService captionsDownloadService = (CaptionsDownloadService) this;
            bkb bkbVar = (bkb) bh();
            captionsDownloadService.c = (Context) bkbVar.e.a.a();
            captionsDownloadService.d = (cto) bkbVar.e.aZ.a();
            captionsDownloadService.e = (epa) bkbVar.e.gM.a();
            captionsDownloadService.f = (dct) bkbVar.e.ba.a();
            captionsDownloadService.g = Optional.of((clv) bkbVar.e.aW.a());
            captionsDownloadService.h = (cji) bkbVar.e.ay.a();
        }
        super.onCreate();
    }
}
