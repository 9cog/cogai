package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
/* compiled from: PG */
/* renamed from: clj  reason: default package */
/* loaded from: classes.dex */
public final class clj extends BroadcastReceiver {
    private final cot a;

    public clj(cot cotVar) {
        this.a = cotVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        String action = intent.getAction();
        if (!"android.os.action.POWER_SAVE_MODE_CHANGED".equals(action)) {
            ((lpe) ((lpe) clk.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsPersistentReceivers$CaptionsPowerSavingBroadcastReceiver", "onReceive", 87, "CaptionsPersistentReceivers.java")).v("Unexpected action '%s'", action);
            return;
        }
        boolean isPowerSaveMode = ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        lpe lpeVar = (lpe) ((lpe) clk.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsPersistentReceivers$CaptionsPowerSavingBroadcastReceiver", "onReceive", 96, "CaptionsPersistentReceivers.java");
        if (true != isPowerSaveMode) {
            str = "off";
        } else {
            str = "on";
        }
        lpeVar.v("onReceive(): Battery saver mode turned %s.", str);
        if (isPowerSaveMode && this.a.e()) {
            this.a.i("Battery saver is on", false);
        }
    }
}
