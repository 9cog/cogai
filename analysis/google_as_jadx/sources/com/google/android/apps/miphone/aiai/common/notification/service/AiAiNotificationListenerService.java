package com.google.android.apps.miphone.aiai.common.notification.service;

import android.content.Intent;
import android.os.IBinder;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.common.notification.service.AiAiNotificationListenerService;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AiAiNotificationListenerService extends eix {
    public static final lph a = flq.a;
    public nco b;
    public Executor c;

    private static final boolean d(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null && statusBarNotification.getNotification() != null && !TextUtils.isEmpty(statusBarNotification.getPackageName())) {
            return true;
        }
        return false;
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final IBinder onBind(Intent intent) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onBind", 71, "AiAiNotificationListenerService.java")).s("Notification listener bound.");
        return super.onBind(intent);
    }

    @Override // defpackage.eix, android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onCreate", 49, "AiAiNotificationListenerService.java")).s("Notification listener service created.");
        this.c.execute(new Runnable() { // from class: eiw
            @Override // java.lang.Runnable
            public final void run() {
                for (eis eisVar : (Set) AiAiNotificationListenerService.this.b.a()) {
                    eisVar.a();
                }
                ((lpe) AiAiNotificationListenerService.a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onCreate", 58, "AiAiNotificationListenerService.java")).s("Notification listener services processors ready.");
            }
        });
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onDestroy", 77, "AiAiNotificationListenerService.java")).s("Destroyed. If this happens, onCreate should be called after,as this service should always be running.");
        for (eis eisVar : (Set) this.b.a()) {
            eisVar.b();
        }
        super.onDestroy();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onDestroy", 84, "AiAiNotificationListenerService.java")).s("Notification listener service destroyed.");
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(final StatusBarNotification statusBarNotification, final NotificationListenerService.RankingMap rankingMap) {
        if (!d(statusBarNotification)) {
            return;
        }
        this.c.execute(new Runnable() { // from class: eiv
            @Override // java.lang.Runnable
            public final void run() {
                StatusBarNotification statusBarNotification2 = statusBarNotification;
                ((lpe) AiAiNotificationListenerService.a.m().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onNotificationPosted", 97, "AiAiNotificationListenerService.java")).K("Notification posted:\n\tID      : %s\n\tText    : %s\n\tPackage : %s", Integer.valueOf(statusBarNotification2.getId()), statusBarNotification2.getNotification().tickerText, statusBarNotification2.getPackageName());
                for (eis eisVar : (Set) AiAiNotificationListenerService.this.b.a()) {
                    eisVar.c(statusBarNotification2, rankingMap);
                }
            }
        });
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(final StatusBarNotification statusBarNotification, final NotificationListenerService.RankingMap rankingMap, final int i) {
        if (!d(statusBarNotification)) {
            return;
        }
        this.c.execute(new Runnable() { // from class: eiu
            @Override // java.lang.Runnable
            public final void run() {
                lpe lpeVar = (lpe) AiAiNotificationListenerService.a.m().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onNotificationRemoved", 121, "AiAiNotificationListenerService.java");
                StatusBarNotification statusBarNotification2 = statusBarNotification;
                Integer valueOf = Integer.valueOf(statusBarNotification2.getId());
                CharSequence charSequence = statusBarNotification2.getNotification().tickerText;
                int i2 = i;
                lpeVar.L("Notification removed:\n\tID      : %s\n\tText    : %s\n\tPackage : %s\n\tReason  : %d", valueOf, charSequence, statusBarNotification2.getPackageName(), Integer.valueOf(i2));
                for (eis eisVar : (Set) AiAiNotificationListenerService.this.b.a()) {
                    eisVar.d(statusBarNotification2, rankingMap, i2);
                }
            }
        });
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService", "onStartCommand", 64, "AiAiNotificationListenerService.java")).s("Notification listener started.");
        super.onStartCommand(intent, i, i2);
        return 1;
    }
}
