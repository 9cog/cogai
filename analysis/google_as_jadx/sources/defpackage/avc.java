package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: PG */
/* renamed from: avc  reason: default package */
/* loaded from: classes.dex */
public final class avc extends BroadcastReceiver {
    final /* synthetic */ avd a;

    public avc(avd avdVar) {
        this.a = avdVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ogo.e(context, "context");
        ogo.e(intent, "intent");
        this.a.c(intent);
    }
}
