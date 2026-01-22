package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = apt.a("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        apt.b();
        try {
            aqi c = aaw.c(context);
            List N = obr.N(nzn.ac(DiagnosticsWorker.class));
            if (!N.isEmpty()) {
                new arv((ask) c, null, apg.KEEP, N, null).h();
                return;
            }
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        } catch (IllegalStateException e) {
            apt.b();
            Log.e(a, "WorkManager is not initialized", e);
        }
    }
}
