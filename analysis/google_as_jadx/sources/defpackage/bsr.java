package defpackage;

import android.service.contentcapture.ContentCaptureService;
import com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService;
/* compiled from: PG */
/* renamed from: bsr  reason: default package */
/* loaded from: classes.dex */
public class bsr extends ContentCaptureService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ndy
    /* renamed from: d */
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

    public void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiContentCaptureService aiAiContentCaptureService = (AiAiContentCaptureService) this;
            bkb bkbVar = (bkb) bh();
            aiAiContentCaptureService.b = nec.b(bkbVar.e.eW);
            aiAiContentCaptureService.c = nec.b(bkbVar.e.eX);
            aiAiContentCaptureService.d = nec.b(bkbVar.e.eY);
            aiAiContentCaptureService.e = nec.b(bkbVar.e.eZ);
            aiAiContentCaptureService.f = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
