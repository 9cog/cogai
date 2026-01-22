package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
/* compiled from: PG */
/* renamed from: dcc  reason: default package */
/* loaded from: classes.dex */
final class dcc extends BroadcastReceiver {
    final /* synthetic */ dce a;

    public dcc(dce dceVar) {
        this.a = dceVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        dce dceVar = this.a;
        if (!chv.a(dceVar.c)) {
            PowerManager powerManager = dceVar.b;
            if (powerManager != null && powerManager.isInteractive()) {
                ((lpe) ((lpe) dce.a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "onScreenOffEvent", 178, "CaptionsTeardownImpl.java")).s("onScreenOffEvent(): Received screen off device is interactive");
                return;
            }
            ((lpe) ((lpe) dce.a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "onScreenOffEvent", 182, "CaptionsTeardownImpl.java")).s("onScreenOffEvent(): Screen is off, closing captions");
            dceVar.e();
            return;
        }
        ((lpe) ((lpe) dce.a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "onScreenOffEvent", 171, "CaptionsTeardownImpl.java")).s("onScreenOffEvent(): Received screen off, NOT turning off captions during an active call.");
    }
}
