package com.google.android.libraries.mdi.download.foreground.sting;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Intent;
import android.os.IBinder;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ForegroundDownloadService extends hxx {
    public hwb a;

    private final void d(Notification notification, String str) {
        try {
            startForeground(1585575426, notification, 1);
        } catch (ForegroundServiceStartNotAllowedException e) {
            iey.f("%s: Failed to startForeground for Key %s with exception %s", "MDD Foreground Download Service", str, e);
            this.a.i(str);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = iey.a;
        String stringExtra = intent.getStringExtra("key");
        if (hgz.ay(stringExtra)) {
            iey.d("%s: KEY_EXTRA is null or empty!", "MDD Foreground Download Service");
            return 2;
        } else if (intent.getBooleanExtra("stop-service", false)) {
            d(hfc.k(this).a(), stringExtra);
            stopForeground(true);
            stopSelf(i2);
            return 2;
        } else {
            if (intent.hasExtra("cancel-action")) {
                this.a.i(stringExtra);
            }
            d(hfc.k(this).a(), stringExtra);
            return 2;
        }
    }

    public final void onTimeout(int i, int i2) {
        iey.i("%s: onTimeout: %s", "MDD Foreground Download Service", Integer.valueOf(i2));
        super.onTimeout(i, i2);
        stopForeground(true);
        stopSelf(i);
    }
}
