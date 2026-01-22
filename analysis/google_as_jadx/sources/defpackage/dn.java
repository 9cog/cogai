package defpackage;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dn  reason: default package */
/* loaded from: classes.dex */
public abstract class dn {
    private BroadcastReceiver a;
    final /* synthetic */ ds c;

    public dn(ds dsVar) {
        this.c = dsVar;
    }

    public abstract IntentFilter a();

    public abstract void b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        BroadcastReceiver broadcastReceiver = this.a;
        if (broadcastReceiver != null) {
            try {
                this.c.h.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        c();
        IntentFilter a = a();
        if (a.countActions() == 0) {
            return;
        }
        if (this.a == null) {
            this.a = new dm(this);
        }
        ds dsVar = this.c;
        dsVar.h.registerReceiver(this.a, a);
    }
}
