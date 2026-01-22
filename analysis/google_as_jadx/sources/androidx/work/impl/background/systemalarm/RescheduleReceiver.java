package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Objects;
/* compiled from: PG */
/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String a = apt.a("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        apt.b();
        Objects.toString(intent);
        try {
            ask c = ask.c(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (ask.a) {
                BroadcastReceiver.PendingResult pendingResult = c.h;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                c.h = goAsync;
                if (c.g) {
                    c.h.finish();
                    c.h = null;
                }
            }
        } catch (IllegalStateException e) {
            apt.b();
            Log.e(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
