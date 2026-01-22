package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: dm  reason: default package */
/* loaded from: classes.dex */
final class dm extends BroadcastReceiver {
    final /* synthetic */ dn a;

    public dm(dn dnVar) {
        this.a = dnVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.b();
    }
}
