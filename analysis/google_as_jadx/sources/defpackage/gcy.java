package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gcy  reason: default package */
/* loaded from: classes.dex */
public final class gcy extends BroadcastReceiver {
    final /* synthetic */ gcz a;

    public gcy(gcz gczVar) {
        this.a = gczVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        dwy.e(new Runnable() { // from class: gcx
            @Override // java.lang.Runnable
            public final void run() {
                gcz gczVar = gcy.this.a;
                gczVar.b = gcz.e(gczVar.a);
                gczVar.c = gcz.f(gczVar.a);
            }
        });
    }
}
