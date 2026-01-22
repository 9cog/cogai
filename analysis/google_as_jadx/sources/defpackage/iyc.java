package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: iyc  reason: default package */
/* loaded from: classes.dex */
final class iyc extends BroadcastReceiver {
    final /* synthetic */ iyh a;

    public iyc(iyh iyhVar) {
        this.a = iyhVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            this.a.g();
        }
    }
}
