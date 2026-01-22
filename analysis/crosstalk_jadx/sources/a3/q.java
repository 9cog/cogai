package a3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
/* loaded from: classes.dex */
public final class q extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    Context f88a;

    /* renamed from: b  reason: collision with root package name */
    private final p f89b;

    public q(p pVar) {
        this.f89b = pVar;
    }

    public final void a(Context context) {
        this.f88a = context;
    }

    public final synchronized void b() {
        Context context = this.f88a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.f88a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f89b.a();
            b();
        }
    }
}
