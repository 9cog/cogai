package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: dky  reason: default package */
/* loaded from: classes.dex */
final class dky extends BroadcastReceiver {
    final /* synthetic */ dkz a;

    public dky(dkz dkzVar) {
        this.a = dkzVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (Objects.equals(intent.getAction(), "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            this.a.b.dismiss();
        }
    }
}
