package defpackage;

import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import java.util.Date;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: itw  reason: default package */
/* loaded from: classes.dex */
public abstract class itw extends Service {
    private static final long ka = TimeUnit.MINUTES.toMillis(3);
    private PowerManager.WakeLock b;
    public boolean e;
    private boolean c = true;
    private final BroadcastReceiver d = new itu(this);
    private final Handler f = new Handler(Looper.getMainLooper(), new itv(this));

    protected abstract Notification a();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h() {
        stopSelf();
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock != null) {
            try {
                wakeLock.release();
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e)).j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService", "finishJob", (char) 205, "AbstractForegroundTaskService.java")).s("Error releasing wakelock");
            }
        }
    }

    protected abstract void i();

    public final void j() {
        long j = ka;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService", "resetTimeout", 301, "AbstractForegroundTaskService.java")).F("Resetting foreground job timeout, deadline: %s (%ds from now)", new Date(System.currentTimeMillis() + j), j / 1000);
        this.f.removeMessages(1);
        Handler handler = this.f;
        handler.sendMessageDelayed(handler.obtainMessage(1), j);
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock != null) {
            try {
                wakeLock.acquire(j);
            } catch (SecurityException e) {
                ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e)).j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService", "resetTimeout", (char) 313, "AbstractForegroundTaskService.java")).s("Failed to acquire foreground service wakelock");
            }
        }
    }

    public final void k(int i) {
        String str;
        lpe lpeVar = (lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService", "stop", 287, "AbstractForegroundTaskService.java");
        if (i != 1) {
            str = "timeout";
        } else {
            str = "cancellation";
        }
        lpeVar.v("Stopping foreground job, reason: %s", str);
        if (this.e) {
            l();
            h();
        }
    }

    protected abstract void l();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.libraries.micore.superpacks.scheduling.fg_cancel");
        intentFilter.addAction("com.google.android.libraries.micore.superpacks.scheduling.fg_reset_timeout");
        adg.a(this).c(this.d, intentFilter);
        int b = tx.b(this, "android.permission.WAKE_LOCK");
        PowerManager powerManager = (PowerManager) getSystemService("power");
        if (powerManager != null && b == 0) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "superpacks:foreground_service");
            this.b = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        }
        this.c = iuo.e(getApplicationContext(), getClass());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        adg.a(this).e(this.d);
        this.f.removeMessages(1);
        this.e = false;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/scheduling/AbstractForegroundTaskService", "start", 263, "AbstractForegroundTaskService.java")).J("Starting foreground job, isStarted: %b (require notification: %b)", this.e, this.c);
        if (!this.e) {
            this.e = true;
            if (this.c) {
                int i3 = us.a;
                Notification a = a();
                hgz.at(a);
                startForeground(536704, a, 2048);
            }
            j();
            i();
            return 2;
        }
        return 2;
    }

    public final void onTimeout(int i) {
        adg.a(this).f(new Intent("com.google.android.libraries.micore.superpacks.scheduling.fg_cancel"));
    }
}
