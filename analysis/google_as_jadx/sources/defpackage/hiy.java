package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hiy  reason: default package */
/* loaded from: classes.dex */
public final class hiy extends hiz {
    private static final Object c = new Object();
    public static final hiy a = new hiy();

    public final void a(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        String c2;
        String d;
        int i3;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            new hix(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                c2 = hlr.e(context, "common_google_play_services_resolution_required_title");
                i2 = 6;
            } else {
                i2 = i;
                c2 = hlr.c(context, i);
            }
            if (c2 == null) {
                c2 = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            if (i2 != 6 && i2 != 19) {
                d = hlr.b(context, i2);
            } else {
                d = hlr.d(context, "common_google_play_services_resolution_required_text", hlr.a(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            grx.n(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            to toVar = new to(context, null);
            toVar.m = true;
            toVar.d(16, true);
            toVar.f(c2);
            tn tnVar = new tn();
            tnVar.a = to.c(d);
            toVar.j(tnVar);
            int i4 = 17301642;
            if (hnb.a(context)) {
                int i5 = context.getApplicationInfo().icon;
                if (i5 != 0) {
                    i4 = i5;
                }
                toVar.i(i4);
                toVar.h = 2;
                if (hnb.c(context)) {
                    toVar.b.add(new tm(IconCompat.f(null, "", R.drawable.common_full_open_on_phone), resources.getString(R.string.common_open_on_phone), pendingIntent, new Bundle(), null));
                } else {
                    toVar.g = pendingIntent;
                }
            } else {
                toVar.i(17301642);
                toVar.q.tickerText = to.c(resources.getString(R.string.common_google_play_services_notification_ticker));
                toVar.q.when = System.currentTimeMillis();
                toVar.g = pendingIntent;
                toVar.e(d);
            }
            synchronized (c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            toVar.p = "com.google.android.gms.availability";
            Notification a2 = toVar.a();
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                i3 = 39789;
            } else {
                hjk.a.set(false);
                i3 = 10436;
            }
            notificationManager.notify(i3, a2);
        }
    }
}
