package defpackage;

import android.service.notification.NotificationListenerService;
import com.google.android.apps.miphone.aiai.common.notification.service.AiAiNotificationListenerService;
/* compiled from: PG */
/* renamed from: eix  reason: default package */
/* loaded from: classes.dex */
public class eix extends NotificationListenerService implements ndy {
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
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiNotificationListenerService aiAiNotificationListenerService = (AiAiNotificationListenerService) this;
            aiAiNotificationListenerService.b = nec.b(((bkb) bh()).d);
            lph lphVar = dwy.a;
            mar marVar = dwb.a;
            ogl.V(marVar);
            aiAiNotificationListenerService.c = marVar;
        }
        super.onCreate();
    }
}
