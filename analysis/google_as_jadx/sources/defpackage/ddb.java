package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: ddb  reason: default package */
/* loaded from: classes.dex */
final class ddb extends BroadcastReceiver {
    final /* synthetic */ ddf a;

    public ddb(ddf ddfVar) {
        this.a = ddfVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ddf ddfVar = this.a;
        cfd a = ddfVar.d.a();
        if (a == null) {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onUserPresentEvent", 462, "CaptionsTriggerImpl.java")).s("onUserPresentEvent(): Screen is turned on but there is no active stream.");
        } else if (chv.a(a.b)) {
            ((lpe) ((lpe) ddf.a.e()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onUserPresentEvent", 469, "CaptionsTriggerImpl.java")).s("onUserPresentEvent(): Screen turned on and phone unlocked during a voice or voip call - NOT restarting captions");
        } else if (ddfVar.h(a)) {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onUserPresentEvent", 474, "CaptionsTriggerImpl.java")).s("onUserPresentEvent(): Screen turned on and phone unlocked - starting Captions");
            ddfVar.d(ddfVar.l, false, a);
            ddfVar.l = false;
        } else if (ddfVar.l) {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onUserPresentEvent", 480, "CaptionsTriggerImpl.java")).s("onUserPresentEvent(): Screen turned on and phone unlocked - show onboarding");
            ddfVar.e();
            ddfVar.l = false;
        } else {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onUserPresentEvent", 485, "CaptionsTriggerImpl.java")).s("onUserPresentEvent(): Screen turned on but not eligible to start Captions");
        }
    }
}
