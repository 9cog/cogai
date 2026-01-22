package com.google.android.apps.miphone.aiai.captions.chip;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.view.accessibility.AccessibilityManager;
import com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsActivationBoostService extends cgp implements cos {
    public static final /* synthetic */ int g = 0;
    private static final lph h = flc.a;
    public String a;
    public cot b;
    public dle c;
    public mar d;
    public cnt e;
    public Optional f = Optional.empty();
    private cgs i;
    private AccessibilityManager j;

    @Override // defpackage.cos
    public final void a(boolean z) {
        if (z && this.b.e()) {
            stopSelf();
        }
    }

    public final void d() {
        if (!this.i.a.get()) {
            return;
        }
        this.i.a();
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ((lpe) ((lpe) h.e()).j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onBind", 124, "CaptionsActivationBoostService.java")).s("onBind");
        return null;
    }

    @Override // defpackage.cgp, android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((lpe) ((lpe) h.e()).j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onCreate", 116, "CaptionsActivationBoostService.java")).s("onCreate");
        this.j = (AccessibilityManager) getSystemService(AccessibilityManager.class);
        this.i = new cgs(this.c.b(0));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ((lpe) ((lpe) h.e()).j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onDestroy", 149, "CaptionsActivationBoostService.java")).s("onDestroy()");
        this.b.c(this);
        cgs cgsVar = this.i;
        cgsVar.c.remove(new cgn(this, 1));
        cgs cgsVar2 = this.i;
        cgsVar2.b.remove(new cgn(this, 0));
        d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        char c;
        lph lphVar = h;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onStartCommand", 130, "CaptionsActivationBoostService.java")).s("onStartCommand");
        String action = intent.getAction();
        hgz.at(action);
        int hashCode = action.hashCode();
        if (hashCode != 902526837) {
            if (hashCode == 1897711632 && action.equals("com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_HIDE_PROMO_CHIP")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (action.equals("com.google.android.apps.miphone.aiai.captions.chip.CaptionsActivationBoostService#ACTION_SHOW_PROMO_CHIP")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onStartCommand", 141, "CaptionsActivationBoostService.java")).v("unexpected action: %s", action);
            } else {
                d();
            }
        } else {
            this.a = intent.getStringExtra("android.intent.extra.PACKAGE_NAME");
            Locale locale = (Locale) intent.getSerializableExtra("extra_locale", Locale.class);
            hgz.at(locale);
            int i3 = us.a;
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("CaptionsActivationBoostService", getString(R.string.captions_live_caption_name), 2));
            Intent intent2 = new Intent("com.android.settings.action.live_caption_from_notification").setPackage("com.google.android.as");
            intent2.setFlags(268468224);
            PendingIntent a = jkf.a(this, 8349, intent2, 67108864);
            String string = getString(R.string.promo_chip_text, new Object[]{locale.getDisplayLanguage(locale)});
            startForeground(659, new Notification.Builder(this, "CaptionsActivationBoostService").setContentTitle(getString(R.string.captions_live_caption_name)).setContentText(string).setSmallIcon(R.drawable.ic_volume_odi_captions).setStyle(new Notification.BigTextStyle().bigText(string)).setContentIntent(a).addAction(new Notification.Action.Builder(Icon.createWithResource(this, (int) R.drawable.gs_info_vd_theme_24), getString(R.string.promo_chip_notification_action_button), a).build()).build(), 2048);
            this.b.a(this);
            this.i.c.add(new cgn(this, 1));
            this.i.b.add(new cgn(this, 0));
            this.i.e = getString(R.string.promo_chip_text, new Object[]{locale.getDisplayLanguage(locale)});
            this.i.b();
            this.f.ifPresent(new cgo(1));
            this.f = Optional.of(mgb.K(new lzb() { // from class: cgm
                @Override // defpackage.lzb
                public final man a() {
                    CaptionsActivationBoostService.this.d();
                    return mai.a;
                }
            }, this.j.getRecommendedTimeoutMillis((int) chw.a.toMillis(), 7), TimeUnit.MILLISECONDS, this.d));
        }
        return 2;
    }

    public final void onTimeout(int i) {
        ((lpe) ((lpe) h.e()).j("com/google/android/apps/miphone/aiai/captions/chip/CaptionsActivationBoostService", "onTimeout", 159, "CaptionsActivationBoostService.java")).s("onTimeout()");
        stopSelf();
    }
}
