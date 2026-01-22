package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: ddc  reason: default package */
/* loaded from: classes.dex */
final class ddc extends BroadcastReceiver {
    final /* synthetic */ ddf a;

    public ddc(ddf ddfVar) {
        this.a = ddfVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ddf ddfVar = this.a;
        cfd a = ddfVar.d.a();
        if (ddfVar.h(a)) {
            ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl", "onDockStateChanged", 495, "CaptionsTriggerImpl.java")).s("onDockStateChanged(): Not docked in car - starting Captions");
            hgz.at(a);
            ddfVar.d(false, false, a);
        }
    }
}
