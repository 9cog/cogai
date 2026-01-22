package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: itu  reason: default package */
/* loaded from: classes.dex */
final class itu extends BroadcastReceiver {
    final /* synthetic */ itw a;

    public itu(itw itwVar) {
        this.a = itwVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("com.google.android.libraries.micore.superpacks.scheduling.fg_cancel".equals(action)) {
            this.a.k(1);
        } else if ("com.google.android.libraries.micore.superpacks.scheduling.fg_reset_timeout".equals(action)) {
            itw itwVar = this.a;
            if (itwVar.e) {
                itwVar.j();
            }
        }
    }
}
