package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
/* compiled from: PG */
/* renamed from: auy  reason: default package */
/* loaded from: classes.dex */
public final class auy extends avd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public auy(Context context, anm anmVar) {
        super(context, anmVar);
        ogo.e(context, "context");
    }

    @Override // defpackage.avd
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // defpackage.avg
    public final /* bridge */ /* synthetic */ Object b() {
        Intent registerReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z = false;
        if (registerReceiver == null) {
            apt.b();
            Log.e(auz.a, "getInitialState - null intent received");
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        if (intExtra == 2 || intExtra == 5) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.avd
    public final void c(Intent intent) {
        ogo.e(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            apt.b();
            String str = auz.a;
            switch (action.hashCode()) {
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        f(false);
                        return;
                    }
                    return;
                case -54942926:
                    if (action.equals("android.os.action.DISCHARGING")) {
                        f(false);
                        return;
                    }
                    return;
                case 948344062:
                    if (action.equals("android.os.action.CHARGING")) {
                        f(true);
                        return;
                    }
                    return;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        f(true);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
