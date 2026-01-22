package androidx.work.impl.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {
    static {
        apt.a("ForceStopRunnable$Rcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            apt.b();
            long j = axs.a;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            PendingIntent a = axs.a(context, 167772160);
            long currentTimeMillis = System.currentTimeMillis() + axs.a;
            if (alarmManager != null) {
                alarmManager.setExact(0, currentTimeMillis, a);
            }
        }
    }
}
