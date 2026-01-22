package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* compiled from: PG */
/* renamed from: avl  reason: default package */
/* loaded from: classes.dex */
public final class avl extends avd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avl(Context context, anm anmVar) {
        super(context, anmVar);
        ogo.e(context, "context");
    }

    @Override // defpackage.avd
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r4.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L14;
     */
    @Override // defpackage.avg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object b() {
        Intent registerReceiver = this.a.registerReceiver(null, a());
        boolean z = true;
        if (registerReceiver != null && registerReceiver.getAction() != null) {
            String action = registerReceiver.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -1181163412) {
                    if (hashCode == -730838620) {
                    }
                } else {
                    action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.avd
    public final void c(Intent intent) {
        ogo.e(intent, "intent");
        if (intent.getAction() != null) {
            apt.b();
            int i = avm.a;
            intent.getAction();
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -1181163412) {
                    if (hashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                        f(true);
                    }
                } else if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                    f(false);
                }
            }
        }
    }
}
