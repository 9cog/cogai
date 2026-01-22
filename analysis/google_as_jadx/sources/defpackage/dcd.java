package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: dcd  reason: default package */
/* loaded from: classes.dex */
final class dcd extends BroadcastReceiver {
    final /* synthetic */ dce a;

    public dcd(dce dceVar) {
        this.a = dceVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getIntExtra("android.intent.extra.DOCK_STATE", -1) == 2) {
            dce dceVar = this.a;
            ((lpe) ((lpe) dce.a.f()).j("com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl", "onDockedInCarEvent", 165, "CaptionsTeardownImpl.java")).s("onDockedInCarEvent(): Docked in car, closing captions");
            dceVar.e();
        }
    }
}
