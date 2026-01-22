package defpackage;

import android.content.Context;
import android.os.PowerManager;
/* compiled from: PG */
/* renamed from: ayd  reason: default package */
/* loaded from: classes.dex */
public final class ayd {
    public static final String a = apt.a("WakeLocks");

    public static final PowerManager.WakeLock a(Context context, String str) {
        ogo.e(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        ogo.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (aye.a) {
            String str2 = (String) aye.b.put(newWakeLock, concat);
        }
        ogo.d(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
