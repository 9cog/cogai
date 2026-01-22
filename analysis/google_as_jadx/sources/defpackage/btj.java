package defpackage;

import com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService;
import java.util.concurrent.ScheduledFuture;
/* compiled from: PG */
/* renamed from: btj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class btj implements Runnable {
    public final /* synthetic */ AttentionCheckService a;
    private final /* synthetic */ int b;

    public /* synthetic */ btj(AttentionCheckService attentionCheckService, int i) {
        this.b = i;
        this.a = attentionCheckService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((lpe) ((lpe) AttentionCheckService.a.f()).j("com/google/android/apps/miphone/aiai/attention/service/AttentionCheckService", "onDestroy", 227, "AttentionCheckService.java")).s("AttentionCheckService.onDestroy()");
            AttentionCheckService attentionCheckService = this.a;
            ScheduledFuture scheduledFuture = attentionCheckService.v;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                attentionCheckService.v.cancel(false);
            }
            ScheduledFuture scheduledFuture2 = attentionCheckService.w;
            if (scheduledFuture2 != null && !scheduledFuture2.isDone()) {
                attentionCheckService.w.cancel(false);
                attentionCheckService.a();
                return;
            }
            return;
        }
        ((htn) this.a.d.a()).a();
    }
}
