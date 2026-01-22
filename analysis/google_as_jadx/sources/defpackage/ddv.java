package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ddv  reason: default package */
/* loaded from: classes.dex */
public final class ddv extends BroadcastReceiver {
    final /* synthetic */ ddw a;

    public ddv(ddw ddwVar) {
        this.a = ddwVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        final int intExtra = intent.getIntExtra("extra_call_state", -1);
        hgz.ab(ddn.a.contains(Integer.valueOf(intExtra)), "Extra value wasn't sent or not valid!");
        this.a.c.execute(new Runnable() { // from class: ddu
            @Override // java.lang.Runnable
            public final void run() {
                int i = intExtra;
                ddv ddvVar = ddv.this;
                if (i != ddvVar.a.e) {
                    ((lpe) ((lpe) ddw.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver$CallStateBroadCastReceiver", "onReceive", 150, "RemoteInCallServiceSourceObserver.java")).x("CallStateBroadCastReceiver.onReceive(): New state: %d. Current state: %d", i, ddvVar.a.e);
                    if (i != 4) {
                        if (i != 7) {
                            ((lpe) ((lpe) ddw.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver$CallStateBroadCastReceiver", "onReceive", 170, "RemoteInCallServiceSourceObserver.java")).t("CallStateBroadCastReceiver.onReceive(): Skipping call state: %d", i);
                            return;
                        } else if (ddvVar.a.e == 4) {
                            ddvVar.a.b(i);
                            ddvVar.a.d.e();
                            return;
                        } else {
                            return;
                        }
                    }
                    ddvVar.a.b(i);
                    ddw ddwVar = ddvVar.a;
                    ddwVar.d.b(Optional.empty(), ddwVar.a(), ddw.b, 0);
                    return;
                }
                ((lpe) ((lpe) ddw.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/audiosource/impl/RemoteInCallServiceSourceObserver$CallStateBroadCastReceiver", "onReceive", 143, "RemoteInCallServiceSourceObserver.java")).t("CallStateBroadCastReceiver.onReceive(): The state [%d] hasn't changed - skipping the event.", ddvVar.a.e);
            }
        });
    }
}
