package b3;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l1 extends i {

    /* renamed from: f  reason: collision with root package name */
    private final HashMap f5644f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private final Context f5645g;

    /* renamed from: h  reason: collision with root package name */
    private volatile Handler f5646h;

    /* renamed from: i  reason: collision with root package name */
    private final k1 f5647i;

    /* renamed from: j  reason: collision with root package name */
    private final g3.b f5648j;

    /* renamed from: k  reason: collision with root package name */
    private final long f5649k;

    /* renamed from: l  reason: collision with root package name */
    private final long f5650l;

    /* renamed from: m  reason: collision with root package name */
    private volatile Executor f5651m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(Context context, Looper looper, Executor executor) {
        k1 k1Var = new k1(this, null);
        this.f5647i = k1Var;
        this.f5645g = context.getApplicationContext();
        this.f5646h = new n3.e(looper, k1Var);
        this.f5648j = g3.b.a();
        this.f5649k = 5000L;
        this.f5650l = 300000L;
        this.f5651m = executor;
    }

    @Override // b3.i
    protected final void d(g1 g1Var, ServiceConnection serviceConnection, String str) {
        r.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5644f) {
            i1 i1Var = (i1) this.f5644f.get(g1Var);
            if (i1Var == null) {
                String obj = g1Var.toString();
                throw new IllegalStateException("Nonexistent connection status for service config: " + obj);
            } else if (!i1Var.h(serviceConnection)) {
                String obj2 = g1Var.toString();
                throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + obj2);
            } else {
                i1Var.f(serviceConnection, str);
                if (i1Var.i()) {
                    this.f5646h.sendMessageDelayed(this.f5646h.obtainMessage(0, g1Var), this.f5649k);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b3.i
    public final boolean f(g1 g1Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean j10;
        r.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5644f) {
            i1 i1Var = (i1) this.f5644f.get(g1Var);
            if (executor == null) {
                executor = this.f5651m;
            }
            if (i1Var == null) {
                i1Var = new i1(this, g1Var);
                i1Var.d(serviceConnection, serviceConnection, str);
                i1Var.e(str, executor);
                this.f5644f.put(g1Var, i1Var);
            } else {
                this.f5646h.removeMessages(0, g1Var);
                if (i1Var.h(serviceConnection)) {
                    String obj = g1Var.toString();
                    throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + obj);
                }
                i1Var.d(serviceConnection, serviceConnection, str);
                int a10 = i1Var.a();
                if (a10 == 1) {
                    serviceConnection.onServiceConnected(i1Var.b(), i1Var.c());
                } else if (a10 == 2) {
                    i1Var.e(str, executor);
                }
            }
            j10 = i1Var.j();
        }
        return j10;
    }
}
