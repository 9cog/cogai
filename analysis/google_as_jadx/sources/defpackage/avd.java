package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* compiled from: PG */
/* renamed from: avd  reason: default package */
/* loaded from: classes.dex */
public abstract class avd extends avg {
    private final BroadcastReceiver e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avd(Context context, anm anmVar) {
        super(context, anmVar);
        ogo.e(context, "context");
        this.e = new avc(this);
    }

    public abstract IntentFilter a();

    public abstract void c(Intent intent);

    @Override // defpackage.avg
    public final void d() {
        apt.b();
        int i = ave.a;
        getClass().getSimpleName();
        this.a.registerReceiver(this.e, a());
    }

    @Override // defpackage.avg
    public final void e() {
        apt.b();
        int i = ave.a;
        getClass().getSimpleName();
        this.a.unregisterReceiver(this.e);
    }
}
