package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: cli  reason: default package */
/* loaded from: classes.dex */
public final class cli extends BroadcastReceiver {
    private final cfb a;
    private final cot b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public cli(cot cotVar, cfb cfbVar) {
        this.b = cotVar;
        this.a = cfbVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c;
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != 244891622) {
                if (hashCode == 257757490 && action.equals("android.intent.action.DREAMING_STOPPED")) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (action.equals("android.intent.action.DREAMING_STARTED")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c != 1) {
                    ((lpe) ((lpe) clk.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsPersistentReceivers$CaptionsDreamingBroadcastReceiver", "onReceive", 69, "CaptionsPersistentReceivers.java")).v("onReceive(): Unexpected action '%s'", action);
                } else if (this.c.get()) {
                    this.b.k("Exited dreaming state", false);
                }
            } else if (this.b.e()) {
                if (chv.a(this.a.b())) {
                    ((lpe) ((lpe) clk.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsPersistentReceivers$CaptionsDreamingBroadcastReceiver", "onReceive", 52, "CaptionsPersistentReceivers.java")).s("onReceive(): during a call, ignoring dreaming state captions turn off request.");
                    return;
                }
                this.c.set(true);
                this.b.i("Entered dreaming state", false);
            } else {
                this.c.set(false);
            }
        }
    }
}
