package m3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
/* loaded from: classes.dex */
public final class h extends androidx.core.content.a {
    @ResultIgnorabilityUnspecified
    @Deprecated
    public static Intent o(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Intent registerReceiver;
        if (g.a()) {
            registerReceiver = context.registerReceiver(broadcastReceiver, intentFilter, true != g.a() ? 0 : 2);
            return registerReceiver;
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
