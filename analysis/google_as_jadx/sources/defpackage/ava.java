package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
/* compiled from: PG */
/* renamed from: ava  reason: default package */
/* loaded from: classes.dex */
public final class ava extends avd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ava(Context context, anm anmVar) {
        super(context, anmVar);
        ogo.e(context, "context");
    }

    @Override // defpackage.avd
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // defpackage.avg
    public final /* bridge */ /* synthetic */ Object b() {
        Intent registerReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z = false;
        if (registerReceiver == null) {
            apt.b();
            Log.e(avb.a, "getInitialState - null intent received");
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        float intExtra2 = registerReceiver.getIntExtra("level", -1);
        float intExtra3 = registerReceiver.getIntExtra("scale", -1);
        if (intExtra == 1 || intExtra2 / intExtra3 > 0.15f) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.avd
    public final void c(Intent intent) {
        ogo.e(intent, "intent");
        if (intent.getAction() != null) {
            apt.b();
            String str = avb.a;
            intent.getAction();
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -1980154005) {
                    if (hashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                        f(false);
                    }
                } else if (action.equals("android.intent.action.BATTERY_OKAY")) {
                    f(true);
                }
            }
        }
    }
}
