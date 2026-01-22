package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Icon;
import com.google.android.apps.miphone.aiai.captions.CaptionsOnboardingService;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: ccm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ccm implements Runnable {
    public final /* synthetic */ CaptionsOnboardingService a;
    private final /* synthetic */ int b;

    public /* synthetic */ ccm(CaptionsOnboardingService captionsOnboardingService, int i) {
        this.b = i;
        this.a = captionsOnboardingService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((lpe) ((lpe) CaptionsOnboardingService.a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService", "onCreate", 115, "CaptionsOnboardingService.java")).s("onCreate(): Starting CaptionsOnboardingService");
            int i = us.a;
            CaptionsOnboardingService captionsOnboardingService = this.a;
            ((NotificationManager) captionsOnboardingService.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("Captions", captionsOnboardingService.getString(R.string.captions_live_caption_name), 2));
            Intent intent = new Intent("com.android.settings.action.live_caption_from_notification").setPackage("com.google.android.as");
            intent.setFlags(268468224);
            PendingIntent a = jkf.a(captionsOnboardingService, 7349, intent, 67108864);
            String string = captionsOnboardingService.getString(R.string.captions_notification_text);
            captionsOnboardingService.startForeground(559, new Notification.Builder(captionsOnboardingService, "Captions").setContentTitle(captionsOnboardingService.getString(R.string.captions_live_caption_name)).setContentText(string).setSmallIcon(R.drawable.ic_volume_odi_captions).setStyle(new Notification.BigTextStyle().bigText(string)).setContentIntent(a).addAction(new Notification.Action.Builder(Icon.createWithResource(captionsOnboardingService, (int) R.drawable.quantum_gm_ic_info_black_24), captionsOnboardingService.getString(R.string.captions_learn_more_button), a).build()).build(), 2048);
            adg.a(captionsOnboardingService).c(new cco(captionsOnboardingService), new IntentFilter("com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING"));
            captionsOnboardingService.c.a(captionsOnboardingService);
            return;
        }
        ((lpe) ((lpe) CaptionsOnboardingService.a.f()).j("com/google/android/apps/miphone/aiai/captions/CaptionsOnboardingService", "onDestroy", 165, "CaptionsOnboardingService.java")).s("onDestroy()");
        CaptionsOnboardingService captionsOnboardingService2 = this.a;
        captionsOnboardingService2.c.c(captionsOnboardingService2);
        captionsOnboardingService2.d.d.c(1);
    }
}
