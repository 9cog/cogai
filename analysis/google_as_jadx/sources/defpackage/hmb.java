package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hmb  reason: default package */
/* loaded from: classes.dex */
public final class hmb {
    public static final Object a = new Object();
    public static HandlerThread b;
    public static hmb h;
    public final HashMap c;
    public final Context d;
    public volatile Handler e;
    public final long f;
    public volatile Executor g;
    private final hmd i;
    private final long j;

    public hmb() {
        throw null;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        hma hmaVar = new hma(str, false);
        synchronized (this.c) {
            hmc hmcVar = (hmc) this.c.get(hmaVar);
            if (hmcVar != null) {
                if (hmcVar.a(serviceConnection)) {
                    hmcVar.a.remove(serviceConnection);
                    if (hmcVar.b()) {
                        this.e.sendMessageDelayed(this.e.obtainMessage(0, hmaVar), this.j);
                    }
                } else {
                    throw new IllegalStateException(a.aq(hmaVar.b, "Trying to unbind a GmsServiceConnection  that was not bound before.  config="));
                }
            } else {
                throw new IllegalStateException(a.aq(hmaVar.b, "Nonexistent connection status for service config: "));
            }
        }
    }

    public hmb(Context context, Looper looper) {
        this.c = new HashMap();
        hmd hmdVar = new hmd(this);
        this.i = hmdVar;
        this.d = context.getApplicationContext();
        this.e = new hng(looper, hmdVar);
        if (hmz.b == null) {
            synchronized (hmz.a) {
                if (hmz.b == null) {
                    hmz.b = new hmz();
                }
            }
        }
        grx.n(hmz.b);
        this.j = 5000L;
        this.f = 300000L;
        this.g = null;
    }
}
