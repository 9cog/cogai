package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dcu  reason: default package */
/* loaded from: classes.dex */
final class dcu extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        Context c = dle.c(context);
        if ("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_SERVICE_REMINDER_TOAST".equals(action)) {
            Toast.makeText(c, (int) R.string.captions_toast_service_start_reminder, 1).show();
        } else if ("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_STREAM_OPTED_OUT_TOAST".equals(action)) {
            Toast.makeText(c, (int) R.string.captions_toast_stream_opted_out, 1).show();
        } else if ("com.google.android.apps.miphone.aiai.captions.ACTION_SHOW_FOREGROUND_DOWNLOAD_FAILED_TOAST".equals(action)) {
            Toast.makeText(c, (int) R.string.captions_foreground_download_failed_toast_text, 1).show();
        } else {
            ((lpe) ((lpe) dcv.a.f()).j("com/google/android/apps/miphone/aiai/captions/toasts/impl/PersistentProcessIntentBasedToastManager$CaptionsToastBroadcastReceiver", "onReceive", 103, "PersistentProcessIntentBasedToastManager.java")).v("CaptionsToastBroadcastReceiver:onReceive() Unexpected action '%s'", action);
        }
    }
}
