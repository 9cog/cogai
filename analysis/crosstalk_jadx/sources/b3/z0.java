package b3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public final class z0 implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    private final int f5701a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ c f5702b;

    public z0(c cVar, int i10) {
        this.f5702b = cVar;
        this.f5701a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        c cVar = this.f5702b;
        if (iBinder == null) {
            c.b0(cVar, 16);
            return;
        }
        obj = cVar.f5550n;
        synchronized (obj) {
            c cVar2 = this.f5702b;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            cVar2.f5551o = (queryLocalInterface == null || !(queryLocalInterface instanceof n)) ? new s0(iBinder) : (n) queryLocalInterface;
        }
        this.f5702b.c0(0, null, this.f5701a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj;
        obj = this.f5702b.f5550n;
        synchronized (obj) {
            this.f5702b.f5551o = null;
        }
        c cVar = this.f5702b;
        int i10 = this.f5701a;
        Handler handler = cVar.f5548l;
        handler.sendMessage(handler.obtainMessage(6, i10, 1));
    }
}
