package defpackage;

import android.content.res.Configuration;
import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
/* compiled from: PG */
/* renamed from: btk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class btk implements Runnable {
    public final /* synthetic */ AttentionCheckService a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ btk(AttentionCheckService attentionCheckService, Object obj, int i) {
        this.c = i;
        this.a = attentionCheckService;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            ((lpe) ((lpe) AttentionCheckService.a.h()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onCheckAttention", 356, "AttentionCheckService.java")).s("Camera was not closed properly. Timeout & close.");
            this.a.e((bdy) this.b, 5);
            return;
        }
        boolean b = hty.b((Configuration) this.b);
        AttentionCheckService attentionCheckService = this.a;
        if (attentionCheckService.y != b) {
            attentionCheckService.y = b;
            hti b2 = htf.b(attentionCheckService, htj.FRONT_IR_FALLBACK_RGB);
            if (b2 == null) {
                ((lpe) ((lpe) AttentionCheckService.a.h()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onConfigurationChanged", 214, "AttentionCheckService.java")).s("Can't read the camera specs");
            } else {
                ((hte) attentionCheckService.e.a()).b(b2);
            }
        }
    }
}
